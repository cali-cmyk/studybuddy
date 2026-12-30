import { defineStore } from 'pinia'
import api from '../services/api'

const SCHLUESSEL = 'studybuddy-profil-id'

// Das eigene Profil. Der Browser merkt sich nur die Nummer, die Daten liegen im Backend.
export const useProfilStore = defineStore('profil', {
  state: () => ({ profil: null }),
  actions: {
    async lade() {
      const id = sessionStorage.getItem(SCHLUESSEL)
      if (this.profil || !id) return
      try {
        this.profil = await api.holeProfil(id)
      } catch (e) {
        if (e.status !== 404) throw e
        sessionStorage.removeItem(SCHLUESSEL)
      }
    },
    async speichere(eingaben) {
      const daten = { ...eingaben, id: this.profil?.id }
      try {
        this.profil = await api.speichereProfil(daten)
      } catch (e) {
        // Nach einem Neustart kennt das Backend das Profil nicht mehr, dann neu anlegen
        if (e.status !== 404 || !daten.id) throw e
        this.profil = await api.speichereProfil({ ...daten, id: undefined })
      }
      sessionStorage.setItem(SCHLUESSEL, this.profil.id)
    }
  }
})
