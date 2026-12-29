// Hero picture: a patchwork inspired by adire, Nigerian indigo-dyed cloth,
// with a different trade drawn in each square.
const trades = [
  // laptop
  <><path d="M26 30h48v32H26zM18 70h64" /><path d="m43 39-7 7 7 7M57 39l7 7-7 7" /></>,
  // scissors
  <><circle cx="35" cy="69" r="8" /><circle cx="65" cy="69" r="8" /><path d="M40 62 65 24M60 62 35 24" /></>,
  // book
  <path d="M50 34c-8-7-19-8-29-6v39c10-2 21-1 29 6 8-7 19-8 29-6V28c-10-2-21-1-29 6zv39" />,
  // lightning bolt
  <path d="M55 20 30 55h18l-4 26 26-36H52z" />,
  // truck
  <><path d="M17 33h38v32H17zM55 43h15l13 12v10H55" /><circle cx="32" cy="68" r="7" className="solid" /><circle cx="68" cy="68" r="7" className="solid" /></>,
  // bar chart
  <path d="M22 76h56M29 68V52M43 68V40M57 68V47M71 68V26" />,
  // camera
  <><path d="M20 36h15l6-9h18l6 9h15v37H20z" /><circle cx="50" cy="53" r="11" /></>,
  // cooking pot
  <><path d="M26 47h48v18c0 6-4 10-10 10H36c-6 0-10-4-10-10zM17 47h66" /><path d="M40 37c-5-6 5-8 0-15M58 37c-5-6 5-8 0-15" /></>,
  // hammer
  <path d="M30 26h31c8 0 12 5 13 12H30zM42 38h12v40H42z" />,
  // leaf
  <path d="M27 72C20 40 42 24 76 25c1 34-17 54-49 47zM22 79l34-34" />,
  // megaphone
  <path d="M24 43h14l32-17v46L38 57H24zM34 57l5 20h9l-5-18M78 42v14" />,
  // medical cross
  <path d="M41 23h18v18h18v18H59v18H41V59H23V41h18z" />,
]

export default function Cloth() {
  return (
    <div className="cloth" role="img" aria-label="Indigo patchwork showing twelve trades, from tailoring to software">
      {trades.map((art, i) => (
        <svg key={i} viewBox="0 0 100 100" aria-hidden="true">
          <rect x="7" y="7" width="86" height="86" className="stitch" />
          {art}
        </svg>
      ))}
    </div>
  )
}
