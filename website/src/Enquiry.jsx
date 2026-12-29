import { useState } from 'react'
import { company } from './config.js'

const areas = [
  'Technology and digital',
  'Business, finance and admin',
  'Construction and repairs',
  'Fashion, beauty and events',
  'Health and education',
  'Transport and logistics',
  'Something else',
]

function buildMessage(type, form) {
  const intro = type === 'hire' ? 'I need a person or service' : 'I offer skills or services'
  return [
    `Hello ${company.name}`,
    `${intro}.`,
    '',
    `Name: ${form.get('name').trim()}`,
    `Location: ${form.get('location').trim()}`,
    `Area: ${form.get('area')}`,
    '',
    form.get('details').trim(),
  ].join('\r\n')
}

export default function Enquiry({ type, setType }) {
  const [status, setStatus] = useState('')
  const { email } = company
  const hiring = type === 'hire'

  function submit(event) {
    event.preventDefault()
    const message = buildMessage(type, new FormData(event.currentTarget))
    const text = encodeURIComponent(message)
    window.location.href = `mailto:${email}?subject=${encodeURIComponent('Website enquiry')}&body=${text}`
    setStatus(`Your email app should now be open. Press send there to finish. If it did not open, write to ${email}.`)
  }

  return (
    <form onSubmit={submit}>
      <fieldset className="choice">
        <legend>What brings you here?</legend>
        <label>
          <input type="radio" name="type" checked={hiring} onChange={() => setType('hire')} />
          <span>I need someone</span>
        </label>
        <label>
          <input type="radio" name="type" checked={!hiring} onChange={() => setType('offer')} />
          <span>I offer skills</span>
        </label>
      </fieldset>

      <div className="pair">
        <label>
          Your name or business
          <input id="name" name="name" autoComplete="name" maxLength="80" pattern=".*\S.*" required />
        </label>
        <label>
          City and state
          <input id="location" name="location" maxLength="80" pattern=".*\S.*" required />
        </label>
      </div>

      <label>
        Area of work
        <select id="area" name="area" defaultValue="" required>
          <option value="" disabled>Choose one</option>
          {areas.map((area) => <option key={area}>{area}</option>)}
        </select>
      </label>

      <label>
        {hiring ? 'What do you need, and by when?' : 'What do you do, and how long have you done it?'}
        <textarea id="details" name="details" rows="4" maxLength="1000" required />
      </label>

      <div className="actions">
        <button className="button">Continue by email</button>
      </div>
      <p className="status" role="status">{status}</p>
    </form>
  )
}
