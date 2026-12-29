import { useState } from 'react'
import { company } from './config.js'
import Cloth from './Cloth.jsx'
import Enquiry from './Enquiry.jsx'

const services = [
  {
    title: 'Skilled people',
    text: 'Hire for a permanent role, a short contract or a single job. Tell us the skills, place and budget, and we look for people who fit.',
  },
  {
    title: 'Professional services',
    text: 'Get work done by an independent professional or a small firm, from websites and accounts to repairs, training and events.',
  },
  {
    title: 'Opportunities',
    text: 'Share your skills with us once. When a job, contract or partnership matches what you do, we contact you.',
  },
]

const steps = [
  ['Tell us what you need', 'Send a short enquiry. It opens in your email app, so there is no account to create.'],
  ['We look for a match', 'We go through your request, ask any questions and suggest a suitable person, service or opportunity.'],
  ['You agree and start', 'You speak to each other, settle the terms and decide whether to go ahead.'],
]

export default function App() {
  const [type, setType] = useState('hire')

  return (
    <>
      <a className="skip" href="#main">Skip to content</a>
      <header>
        <a className="brand" href="#top">
          <img src="/favicon.svg" alt="" width="36" height="36" />
          Ambassadors Resources
        </a>
        <nav aria-label="Main">
          <a href="#services">Services</a>
          <a href="#how">How it works</a>
          <a href="#contact">Contact</a>
        </nav>
      </header>

      <main id="main">
        <section className="hero" id="top">
          <div className="hero-text">
            <h1><span>Find the right people.</span> <span>Find the right work.</span></h1>
            <p>
              We connect businesses, organisations and individuals across Nigeria with
              skilled people, professional services and opportunities.
            </p>
            <div className="actions">
              <a className="button" href="#contact" onClick={() => setType('hire')}>I need someone</a>
              <a className="button outline" href="#contact" onClick={() => setType('offer')}>I offer skills</a>
            </div>
          </div>
          <Cloth />
        </section>

        <section className="band" id="services">
          <h2>What we help with</h2>
          <div className="services">
            {services.map((s) => (
              <article key={s.title}>
                <h3>{s.title}</h3>
                <p>{s.text}</p>
              </article>
            ))}
          </div>
        </section>

        <section className="band how" id="how">
          <h2>How it works</h2>
          <ol>
            {steps.map(([title, text]) => (
              <li key={title}>
                <h3>{title}</h3>
                <p>{text}</p>
              </li>
            ))}
          </ol>
        </section>

        <section className="band africa">
          <h2>Starting in Nigeria, building for Africa</h2>
          <p>
            Good people and good work often miss each other because nobody made the
            introduction. We are using technology to fix that at home first, then
            country by country across the continent.
          </p>
        </section>

        <section className="band contact" id="contact">
          <div>
            <h2>Tell us what you are looking for</h2>
            <p>A few details are enough to start. You can check the message before you send it.</p>
            <p><a className="email" href={`mailto:${company.email}`}>{company.email}</a></p>
          </div>
          <Enquiry type={type} setType={setType} />
        </section>
      </main>

      <footer>
        <p>© {new Date().getFullYear()} {company.name}</p>
        <a href="/privacy.html">Privacy policy</a>
        <a href="#top">Back to top</a>
      </footer>
    </>
  )
}
