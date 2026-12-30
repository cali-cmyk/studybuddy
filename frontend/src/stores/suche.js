import { defineStore } from 'pinia'
import api from '../services/api'

const leereFilter = () => ({ fach: '', format: '', studiengang: '', semester: '' })
let letzteSuche = 0

export const useSucheStore = defineStore('suche', {
  state: () => ({
    suchbegriff: '',
    filter: leereFilter(),
    auswahl: { faecher: [], studiengaenge: [], semester: [] },
    treffer: null, // null = noch nicht geladen
    fehler: ''
  }),
  getters: {
    filterAktiv: state => Object.values(state.filter).some(wert => wert !== '')
  },
  actions: {
    async ladeAuswahl() {
      try {
        this.auswahl = await api.meta()
      } catch (e) {
        this.fehler = e.message
      }
    },
    async suche() {
      const nummer = ++letzteSuche
      const parameter = Object.entries({ q: this.suchbegriff.trim(), ...this.filter }).filter(([, wert]) => wert !== '')
      try {
        const treffer = await api.suche(parameter)
        // Beim schnellen Tippen kann eine ältere Antwort später ankommen
        if (nummer !== letzteSuche) return
        this.treffer = treffer
        this.fehler = ''
      } catch (e) {
        if (nummer === letzteSuche) this.fehler = e.message
      }
    },
    zuruecksetzen() {
      this.filter = leereFilter()
    }
  }
})
