package dev.sober.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Immediate-mode world-space drawing handed to modules' render hooks.
 *
 * <p>Coordinates are world-space; vertices are emitted camera-relative
 * through the supplied pose stack (camera rotation only), matching how the
 * level renderer draws. Drawing goes through the stock line and debug-quad
 * render types, so the depth-test toggle is currently recorded for API
 * compatibility but through-wall rendering still depth-tests against the
 * world until a no-depth pipeline variant is wired up.
 */
public class Render3D {

    private final PoseStack pose;
    private final Vec3 camPos;
    private final MultiBufferSource.BufferSource buffers;
    private boolean depthTest = true;
    private float lineWidth = 2.0f;

    public Render3D(PoseStack pose, Vec3 camPos, MultiBufferSource.BufferSource buffers) {
        this.pose = pose;
        this.camPos = camPos;
        this.buffers = buffers;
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

    /** Submits everything queued so far. */
    public void flush() {
        buffers.endBatch();
    }

    private VertexConsumer lines() {
        return buffers.getBuffer(RenderType.lines());
    }

    private VertexConsumer quads() {
        return buffers.getBuffer(RenderType.debugQuads());
    }

    private VertexConsumer vertex(VertexConsumer consumer, double x, double y, double z,
                                  Color color, double nx, double ny, double nz) {
        return consumer.addVertex(pose.last(),
                        (float) (x - camPos.x), (float) (y - camPos.y), (float) (z - camPos.z))
                .setColor(color.r(), color.g(), color.b(), color.a())
                .setNormal((float) nx, (float) ny, (float) nz);
    }

    private void line(VertexConsumer consumer, double x1, double y1, double z1,
                      double x2, double y2, double z2, Color color) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        double dz = z2 - z1;
        double len = Math.sqrt(dx * dx + dy * dy + dz * dz);
        double nx = len > 0.0 ? dx / len : 0.0;
        double ny = len > 0.0 ? dy / len : 1.0;
        double nz = len > 0.0 ? dz / len : 0.0;
        consumer.setLineWidth(lineWidth);
        vertex(consumer, x1, y1, z1, color, nx, ny, nz);
        vertex(consumer, x2, y2, z2, color, nx, ny, nz);
    }

    private void quad(VertexConsumer consumer,
                      double x1, double y1, double z1,
                      double x2, double y2, double z2,
                      double x3, double y3, double z3,
                      double x4, double y4, double z4,
                      Color color) {
        double ux = x2 - x1;
        double uy = y2 - y1;
        double uz = z2 - z1;
        double vx = x4 - x1;
        double vy = y4 - y1;
        double vz = z4 - z1;
        double nx = uy * vz - uz * vy;
        double ny = uz * vx - ux * vz;
        double nz = ux * vy - uy * vx;
        double len = Math.sqrt(nx * nx + ny * ny + nz * nz);
        if (len > 0.0) {
            nx /= len;
            ny /= len;
            nz /= len;
        }
        vertex(consumer, x1, y1, z1, color, nx, ny, nz);
        vertex(consumer, x2, y2, z2, color, nx, ny, nz);
        vertex(consumer, x3, y3, z3, color, nx, ny, nz);
        vertex(consumer, x4, y4, z4, color, nx, ny, nz);
    }

    /** Draws a translucent box outline (12 edges). */
    public void boxLines(double minX, double minY, double minZ,
                         double maxX, double maxY, double maxZ, Color color) {
        VertexConsumer consumer = lines();
        line(consumer, minX, minY, minZ, maxX, minY, minZ, color);
        line(consumer, maxX, minY, minZ, maxX, minY, maxZ, color);
        line(consumer, maxX, minY, maxZ, minX, minY, maxZ, color);
        line(consumer, minX, minY, maxZ, minX, minY, minZ, color);
        line(consumer, minX, maxY, minZ, maxX, maxY, minZ, color);
        line(consumer, maxX, maxY, minZ, maxX, maxY, maxZ, color);
        line(consumer, maxX, maxY, maxZ, minX, maxY, maxZ, color);
        line(consumer, minX, maxY, maxZ, minX, maxY, minZ, color);
        line(consumer, minX, minY, minZ, minX, maxY, minZ, color);
        line(consumer, maxX, minY, minZ, maxX, maxY, minZ, color);
        line(consumer, maxX, minY, maxZ, maxX, maxY, maxZ, color);
        line(consumer, minX, minY, maxZ, minX, maxY, maxZ, color);
    }

    /** Draws filled box faces (outward winding). */
    public void boxSides(double minX, double minY, double minZ,
                         double maxX, double maxY, double maxZ, Color color) {
        VertexConsumer consumer = quads();
        // Bottom (-Y)
        quad(consumer, minX, minY, minZ, maxX, minY, minZ, maxX, minY, maxZ, minX, minY, maxZ, color);
        // Top (+Y)
        quad(consumer, minX, maxY, minZ, minX, maxY, maxZ, maxX, maxY, maxZ, maxX, maxY, minZ, color);
        // North (-Z)
        quad(consumer, minX, minY, minZ, minX, maxY, minZ, maxX, maxY, minZ, maxX, minY, minZ, color);
        // South (+Z)
        quad(consumer, minX, minY, maxZ, maxX, minY, maxZ, maxX, maxY, maxZ, minX, maxY, maxZ, color);
        // West (-X)
        quad(consumer, minX, minY, minZ, minX, minY, maxZ, minX, maxY, maxZ, minX, maxY, minZ, color);
        // East (+X)
        quad(consumer, maxX, minY, minZ, maxX, maxY, minZ, maxX, maxY, maxZ, maxX, minY, maxZ, color);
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

    /** A line from the camera to a world point (esp tracer). */
    public void tracer(double x, double y, double z, Color color) {
        line(lines(), camPos.x, camPos.y, camPos.z, x, y, z, color);
    }

    /** A vertical translucent prism (spawner beam); alpha scaled by {@code pulse}. */
    public void beam(double cx, double cz, double yBottom, double yTop,
                     double radius, Color color, double pulse) {
        Color faded = color.scaleAlpha(pulse);
        VertexConsumer consumer = quads();
        int segments = 6;
        for (int i = 0; i < segments; i++) {
            double a1 = Math.toRadians(i * 60.0);
            double a2 = Math.toRadians((i + 1) * 60.0);
            double x1 = cx + Math.cos(a1) * radius;
            double z1 = cz + Math.sin(a1) * radius;
            double x2 = cx + Math.cos(a2) * radius;
            double z2 = cz + Math.sin(a2) * radius;
            quad(consumer, x1, yBottom, z1, x2, yBottom, z2, x2, yTop, z2, x1, yTop, z1, faded);
        }
    }

    /** Two camera-facing quads (outer then inner) centred on a point. */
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
        VertexConsumer consumer = quads();
        double x1 = x - right.x * half - up.x * half;
        double y1 = y - right.y * half - up.y * half;
        double z1 = z - right.z * half - up.z * half;
        double x2 = x + right.x * half - up.x * half;
        double y2 = y + right.y * half - up.y * half;
        double z2 = z + right.z * half - up.z * half;
        double x3 = x + right.x * half + up.x * half;
        double y3 = y + right.y * half + up.y * half;
        double z3 = z + right.z * half + up.z * half;
        double x4 = x - right.x * half + up.x * half;
        double y4 = y - right.y * half + up.y * half;
        double z4 = z - right.z * half + up.z * half;
        quad(consumer, x1, y1, z1, x2, y2, z2, x3, y3, z3, x4, y4, z4, color);
    }
}
