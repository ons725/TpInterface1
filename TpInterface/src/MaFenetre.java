import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class FenText extends JFrame implements ActionListener
{
    private JTextField saisie, copie;
    private JTextField nombre1, nombre2, resultat;
    private JButton boutonCopier, boutonAddition;
    private JLabel label1, label2, label3;

    public FenText()
    {
        setTitle("Saisie de texte + Addition");
        setSize(700, 250);

        Container contenu = getContentPane();
        contenu.setLayout(new FlowLayout());

        // Partie 1 : Copier texte
        saisie = new JTextField(20);
        contenu.add(saisie);
        saisie.addActionListener(this);

        boutonCopier = new JButton("COPIER");
        contenu.add(boutonCopier);
        boutonCopier.addActionListener(this);

        copie = new JTextField(20);
        copie.setEditable(false);
        contenu.add(copie);

        // Partie 2 : Addition de deux nombres
        label1 = new JLabel("Nombre 1 :");
        contenu.add(label1);

        nombre1 = new JTextField(10);
        contenu.add(nombre1);

        label2 = new JLabel("Nombre 2 :");
        contenu.add(label2);

        nombre2 = new JTextField(10);
        contenu.add(nombre2);

        boutonAddition = new JButton("ADDITIONNER");
        contenu.add(boutonAddition);
        boutonAddition.addActionListener(this);

        label3 = new JLabel("Somme :");
        contenu.add(label3);

        resultat = new JTextField(10);
        resultat.setEditable(false);
        contenu.add(resultat);
    }

    public void actionPerformed(ActionEvent e)
    {
        // Copier le texte
        if (e.getSource() == boutonCopier)
        {
            String texte = saisie.getText();
            copie.setText(texte);
        }

        // Faire l’addition
        if (e.getSource() == boutonAddition)
        {
            int n1 = Integer.parseInt(nombre1.getText());
            int n2 = Integer.parseInt(nombre2.getText());

            int somme = n1 + n2;

            resultat.setText(String.valueOf(somme));
        }
    }
}

