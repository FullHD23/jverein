/**********************************************************************
 * Copyright (c) by Heiner Jostkleigrewe
 * This program is free software: you can redistribute it and/or modify it under the terms of the
 * GNU General Public License as published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 *
 *  This program is distributed in the hope that it will be useful,  but WITHOUT ANY WARRANTY; without
 *  even the implied warranty of  MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See
 *  the GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License along with this program.  If not,
 * see <http://www.gnu.org/licenses/>.
 *
 * heiner@jverein.de
 * www.jverein.de
 **********************************************************************/
package de.jost_net.JVerein.gui.view;

import de.jost_net.JVerein.gui.control.JahresvergleichControl;
import de.jost_net.JVerein.gui.parts.HelpButton;
import de.willuhn.jameica.gui.AbstractView;
import de.willuhn.jameica.gui.GUI;
import de.willuhn.jameica.gui.parts.ButtonArea;
import de.willuhn.jameica.gui.util.LabelGroup;
import de.willuhn.jameica.gui.util.SimpleContainer;

/** Oberfläche zum Erstellen des Jahresvergleichs. */
public class JahresvergleichView extends AbstractView
{
  @Override
  public void bind() throws Exception
  {
    GUI.getView().setTitle("Jahresvergleich");
    JahresvergleichControl control = new JahresvergleichControl(this);

    LabelGroup zeitraum = new LabelGroup(getParent(), "Bericht konfigurieren");
    SimpleContainer eingaben = new SimpleContainer(zeitraum.getComposite(),
        true, 2);
    eingaben.addLabelPair("Geschäftsjahr", control.getAktuellesJahrInput());
    eingaben.addLabelPair("Vergleichsjahr", control.getVorjahrInput());
    eingaben.addLabelPair("Zeitraum", control.getZeitraumAktuellInput());
    eingaben.addLabelPair("Vergleichszeitraum",
        control.getZeitraumVorjahrInput());
    eingaben.addLabelPair("1. Gesamtübersicht",
        control.getGesamtUebersichtInput());
    eingaben.addLabelPair("2. Buchungsartenvergleich",
        control.getBuchungsartenvergleichInput());
    eingaben.addLabelPair("3. Projektvergleich",
        control.getProjektvergleichInput());

    LabelGroup vorschau = new LabelGroup(getParent(), "Jahresvergleich");
    control.getVergleichTablePart().paint(vorschau.getComposite());

    ButtonArea buttons = new ButtonArea();
    buttons.addButton(new HelpButton(DokumentationUtil.JAHRESABSCHLUSS));
    buttons.addButton(control.getPDFButton());
    buttons.paint(getParent());
  }
}
