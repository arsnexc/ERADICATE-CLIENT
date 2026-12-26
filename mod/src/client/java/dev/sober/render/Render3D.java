package dev.sober.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

/**
 * World-space drawing handed to modules' render hooks.
 *
 * <p>Primitives are queued in world coordinates during a frame's submit
 * collection and flushed as custom geometry through the level renderer's
 * {@link SubmitNodeCollector} (dispatched from Fabric's
 * {@code LevelRenderEvents.COLLECT_SUBMITS}). The caller translates the
 * pose stack by the negative camera position before flushing, so queued
 * coordinates stay in plain world space.
 *
 * <p>Both stock debug render types depth-test against the world, so the
 * depth-test toggle is recorded for API compatibility but through-wall
 * rendering still occludes until a no-depth pipeline variant is wired up.
 */
public class Render3D {

    private record Quad(double x1, double y1, double z1,
                        double x2, double y2, double z2,
                        double x3, double y3, double z3,
                        double x4, double y4, double z4,
                        int argb) {
    }

    private record Line(double x1, double y1, double z1,
                        double x2, double y2, double z2,
                        int argb, float width) {
    }

    private final SubmitNodeCollector collector;
    private final List<Quad> quads = new ArrayList<>();
    private final List<Line> lines = new ArrayList<>();
    private Vec3 camPos = Vec3.ZERO;
    private boolean depthTest = true;
    private float lineWidth = 2.0f;

    public Render3D(SubmitNodeCollector collector) {
        this.collector = collector;
    }

    /** Sets the camera position used as the tracer origin for this frame. */
    public void setCameraPos(Vec3 camPos) {
        this.camPos = camPos;
    }

    public void setDepthTest(boolean depthTest) {
        this.depthTest = depthTest;
    }

    public boolean depthTest() {
        return depthTest;
    }

    public void setLineWidth(float lineWidth) {
        this.lineWidth = lineWidth;
    }

    public void line(double x1, double y1, double z1,
                      double x2, double y2, double z2, Color color) {
        lines.add(new Line(x1, y1, z1, x2, y2, z2, color.packed(), lineWidth));
    }

    /** Queues a single coloured quad from four world-space corners. */
    public void quad(double x1, double y1, double z1,
                      double x2, double y2, double z2,
                      double x3, double y3, double z3,
                      double x4, double y4, double z4,
                      Color color) {
        quads.add(new Quad(x1, y1, z1, x2, y2, z2, x3, y3, z3, x4, y4, z4, color.packed()));
    }

    /** Queues a translucent box outline (12 edges). */
    public void boxLines(double minX, double minY, double minZ,
                         double maxX, double maxY, double maxZ, Color color) {
        line(minX, minY, minZ, maxX, minY, minZ, color);
        line(maxX, minY, minZ, maxX, minY, maxZ, color);
        line(maxX, minY, maxZ, minX, minY, maxZ, color);
        line(minX, minY, maxZ, minX, minY, minZ, color);
        line(minX, maxY, minZ, maxX, maxY, minZ, color);
        line(maxX, maxY, minZ, maxX, maxY, maxZ, color);
        line(maxX, maxY, maxZ, minX, maxY, maxZ, color);
        line(minX, maxY, maxZ, minX, maxY, minZ, color);
        line(minX, minY, minZ, minX, maxY, minZ, color);
        line(maxX, minY, minZ, maxX, maxY, minZ, color);
        line(maxX, minY, maxZ, maxX, maxY, maxZ, color);
        line(minX, minY, maxZ, minX, maxY, maxZ, color);
    }

    /** Queues filled box faces (outward winding). */
    public void boxSides(double minX, double minY, double minZ,
                         double maxX, double maxY, double maxZ, Color color) {
        // Bottom (-Y)
        quad(minX, minY, minZ, maxX, minY, minZ, maxX, minY, maxZ, minX, minY, maxZ, color);
        // Top (+Y)
        quad(minX, maxY, minZ, minX, maxY, maxZ, maxX, maxY, maxZ, maxX, maxY, minZ, color);
        // North (-Z)
        quad(minX, minY, minZ, minX, maxY, minZ, maxX, maxY, minZ, maxX, minY, minZ, color);
        // South (+Z)
        quad(minX, minY, maxZ, maxX, minY, maxZ, maxX, maxY, maxZ, minX, maxY, maxZ, color);
        // West (-X)
        quad(minX, minY, minZ, minX, minY, maxZ, minX, maxY, maxZ, minX, maxY, minZ, color);
        // East (+X)
        quad(maxX, minY, minZ, maxX, maxY, minZ, maxX, maxY, maxZ, maxX, minY, maxZ, color);
    }

    public void box(double minX, double minY, double minZ,
                    double maxX, double maxY, double maxZ,
                    Color fill, Color lineColor, ShapeMode mode) {
        if (mode == ShapeMode.Sides || mode == ShapeMode.Both) {
            boxSides(minX, minY, minZ, maxX, maxY, maxZ, fill);
        }
        if (mode == ShapeMode.Lines || mode == ShapeMode.Both) {
            boxLines(minX, minY, minZ, maxX, maxY, maxZ, lineColor);
        }
    }

    public void box(AABB box, Color fill, Color lineColor, ShapeMode mode) {
        box(box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ, fill, lineColor, mode);
    }

    /** Queues a line from the camera to a world point (esp tracer). */
    public void tracer(double x, double y, double z, Color color) {
        line(camPos.x, camPos.y, camPos.z, x, y, z, color);
    }

    /** Queues a vertical translucent prism (spawner beam); alpha scaled by {@code pulse}. */
    public void beam(double cx, double cz, double yBottom, double yTop,
                     double radius, Color color, double pulse) {
        Color faded = color.scaleAlpha(pulse);
        int segments = 6;
        for (int i = 0; i < segments; i++) {
            double a1 = Math.toRadians(i * 60.0);
            double a2 = Math.toRadians((i + 1) * 60.0);
            double x1 = cx + Math.cos(a1) * radius;
            double z1 = cz + Math.sin(a1) * radius;
            double x2 = cx + Math.cos(a2) * radius;
            double z2 = cz + Math.sin(a2) * radius;
            quad(x1, yBottom, z1, x2, yBottom, z2, x2, yTop, z2, x1, yTop, z1, faded);
        }
    }

    /** Queues two camera-facing quads (outer then inner) centred on a point. */
    public void billboardGlow(double x, double y, double z, double size,
                              Color inner, Color outer, int segments) {
        Vec3 toPoint = new Vec3(x - camPos.x, y - camPos.y, z - camPos.z);
        if (toPoint.lengthSqr() < 1.0e-6) {
            return;
        }
        Vec3 forward = toPoint.normalize();
        Vec3 right = forward.cross(new Vec3(0.0, 1.0, 0.0));
        if (right.lengthSqr() < 1.0e-6) {
            right = new Vec3(1.0, 0.0, 0.0);
        } else {
            right = right.normalize();
        }
        Vec3 up = right.cross(forward).normalize();
        billboardQuad(x, y, z, size, right, up, outer);
        billboardQuad(x, y, z, size * 0.55, right, up, inner);
    }

    private void billboardQuad(double x, double y, double z, double half,
                               Vec3 right, Vec3 up, Color color) {
        quad(x - right.x * half - up.x * half,
                y - right.y * half - up.y * half,
                z - right.z * half - up.z * half,
                x + right.x * half - up.x * half,
                y + right.y * half - up.y * half,
                z + right.z * half - up.z * half,
                x + right.x * half + up.x * half,
                y + right.y * half + up.y * half,
                z + right.z * half + up.z * half,
                x - right.x * half + up.x * half,
                y - right.y * half + up.y * half,
                z - right.z * half + up.z * half,
                color);
    }

    /** Submits every queued primitive under the given camera-translated pose. */
    public void flush(PoseStack pose) {
        if (!quads.isEmpty()) {
            List<Quad> batch = List.copyOf(quads);
            quads.clear();
            collector.submitCustomGeometry(pose, RenderTypes.debugFilledBox(), (p, buffer) -> {
                for (Quad q : batch) {
                    buffer.addVertex(p, (float) q.x1(), (float) q.y1(), (float) q.z1()).setColor(q.argb());
                    buffer.addVertex(p, (float) q.x2(), (float) q.y2(), (float) q.z2()).setColor(q.argb());
                    buffer.addVertex(p, (float) q.x3(), (float) q.y3(), (float) q.z3()).setColor(q.argb());
                    buffer.addVertex(p, (float) q.x4(), (float) q.y4(), (float) q.z4()).setColor(q.argb());
                }
            });
        }
        if (!lines.isEmpty()) {
            List<Line> batch = List.copyOf(lines);
            lines.clear();
            collector.submitCustomGeometry(pose, RenderTypes.lines(), (p, buffer) -> {
                for (Line l : batch) {
                    double dx = l.x2() - l.x1();
                    double dy = l.y2() - l.y1();
                    double dz = l.z2() - l.z1();
                    double len = Math.sqrt(dx * dx + dy * dy + dz * dz);
                    float nx = len > 0.0 ? (float) (dx / len) : 0.0f;
                    float ny = len > 0.0 ? (float) (dy / len) : 1.0f;
                    float nz = len > 0.0 ? (float) (dz / len) : 0.0f;
                    buffer.setLineWidth(l.width());
                    buffer.addVertex(p, (float) l.x1(), (float) l.y1(), (float) l.z1())
                            .setColor(l.argb()).setNormal(nx, ny, nz);
                    buffer.addVertex(p, (float) l.x2(), (float) l.y2(), (float) l.z2())
                            .setColor(l.argb()).setNormal(nx, ny, nz);
                }
            });
        }
    }
}
