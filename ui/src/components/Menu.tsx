import { useEffect, useLayoutEffect, useRef, useState, type ReactNode, type RefObject } from 'react'
import { createPortal } from 'react-dom'
import { Icon } from '../data/icons'

export interface MenuEntry {
  id: string
  label: ReactNode
  icon?: string
  selected?: boolean
  danger?: boolean
  onSelect: () => void
}

interface Props {
  anchor: RefObject<HTMLElement | null>
  entries: MenuEntry[]
  title?: string
  onClose: () => void
  /** render inline options instead of an action list */
  align?: 'start' | 'end'
}

/** One popover primitive for dropdowns, "⋯" menus and colour pickers. */
export function Menu({ anchor, entries, title, onClose, align = 'end' }: Props) {
  const ref = useRef<HTMLDivElement>(null)
  const [box, setBox] = useState({ top: 0, left: 0, width: 190 })

  useLayoutEffect(() => {
    const a = anchor.current
    const m = ref.current
    if (!a || !m) return
    const r = a.getBoundingClientRect()
    const w = Math.max(190, Math.min(280, m.scrollWidth + 12))
    const left = align === 'end' ? Math.min(r.right - w, window.innerWidth - w - 12) : r.left
    const openUp = r.bottom + 300 > window.innerHeight && r.top > 320
    setBox({ top: openUp ? r.top - 8 - m.offsetHeight : r.bottom + 8, left: Math.max(12, left), width: w })
  }, [align, entries.length])

  useEffect(() => {
    const down = (e: MouseEvent) => {
      if (ref.current && !ref.current.contains(e.target as Node) && !anchor.current?.contains(e.target as Node)) onClose()
    }
    const key = (e: KeyboardEvent) => e.key === 'Escape' && onClose()
    document.addEventListener('mousedown', down)
    document.addEventListener('keydown', key)
    return () => {
      document.removeEventListener('mousedown', down)
      document.removeEventListener('keydown', key)
    }
  }, [anchor, onClose])

  // portal to <body>: module cards clip overflow, so an in-tree popover would be cut off
  return createPortal(
    <div className="menu" ref={ref} style={{ top: box.top, left: box.left, width: box.width, position: 'fixed' }}>
      {title && <div className="menu-title">{title}</div>}
      {entries.map((e) => (
        <button
          key={e.id}
          className={`menu-item${e.selected ? ' sel' : ''}`}
          style={e.danger ? { color: 'var(--bad)' } : undefined}
          onClick={() => {
            e.onSelect()
            onClose()
          }}
        >
          {e.icon && <Icon name={e.icon} />}
          <span style={{ overflow: 'hidden', textOverflow: 'ellipsis', whiteSpace: 'nowrap' }}>{e.label}</span>
        </button>
      ))}
    </div>,
    document.body,
  )
}
