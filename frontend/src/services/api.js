// Alle HTTP-Aufrufe an das Backend. Fehler kommen als Error mit status und fehler (Liste von Texten).
async function anfrage(pfad, method = 'GET', body) {
  let antwort
  try {
    antwort = await fetch('/api' + pfad, {
      method,
      headers: body && { 'Content-Type': 'application/json' },
      body: body && JSON.stringify(body)
    })
  } catch {
    throw fehler(0)
  }
  const daten = await antwort.json().catch(() => null)
  if (!antwort.ok) throw fehler(antwort.status, daten?.fehler)
  return daten
}

function fehler(status, texte = ['Das Backend antwortet nicht. Läuft es auf Port 8080?']) {
  return Object.assign(new Error(texte.join(' ')), { status, fehler: texte })
}

export default {
  meta: () => anfrage('/meta'),
  suche: parameter => anfrage('/suche?' + new URLSearchParams(parameter)),
  holeProfil: id => anfrage(`/profile/${id}`),
  speichereProfil: profil => profil.id
    ? anfrage(`/profile/${profil.id}`, 'PUT', profil)
    : anfrage('/profile', 'POST', profil)
}
