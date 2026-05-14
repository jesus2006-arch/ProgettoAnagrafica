package progetto;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AnagraficaGUI extends JFrame {
    private JTextField txtNome, txtCognome, txtEmail;
    private DefaultTableModel tableModel;

    public AnagraficaGUI() {
        setTitle("Gestione Anagrafica CSV");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel pnlInput = new JPanel(new GridLayout(4, 2, 5, 5));
        pnlInput.add(new JLabel(" Nome:"));
        txtNome = new JTextField(); pnlInput.add(txtNome);
        pnlInput.add(new JLabel(" Cognome:"));
        txtCognome = new JTextField(); pnlInput.add(txtCognome);
        pnlInput.add(new JLabel(" Email:"));
        txtEmail = new JTextField(); pnlInput.add(txtEmail);

        JButton btnSalva = new JButton("Salva nel CSV");
        pnlInput.add(btnSalva);
        add(pnlInput, BorderLayout.NORTH);

        String[] colonne = {"Nome", "Cognome", "Email"};
        tableModel = new DefaultTableModel(colonne, 0);
        JTable tabella = new JTable(tableModel);
        add(new JScrollPane(tabella), BorderLayout.CENTER);

        btnSalva.addActionListener(e -> {
            String n = txtNome.getText();
            String c = txtCognome.getText();
            String em = txtEmail.getText();

            if (!n.isEmpty() && !c.isEmpty()) {
                Persona p = new Persona(n, c, em);
                GestoreFile.salvaPersona(p); // Salva su file
                tableModel.addRow(new Object[]{n, c, em}); // Aggiorna tabella
                // Pulisci i campi
                txtNome.setText(""); txtCognome.setText(""); txtEmail.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Nome e Cognome obbligatori!");
            }
        });

        caricaDatiInTabella();
    }

    private void caricaDatiInTabella() {
        List<Persona> persone = GestoreFile.caricaPersone();
        for (Persona p : persone) {
            tableModel.addRow(new Object[]{p.getNome(), p.getCognome(), p.getEmail()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AnagraficaGUI().setVisible(true));
    }
}
