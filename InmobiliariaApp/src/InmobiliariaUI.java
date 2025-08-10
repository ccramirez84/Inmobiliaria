package ui;

import Controller.InmobiliariaController;
import model.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Vector;
import java.util.stream.Collectors; // Necesario para el filtro

public class InmobiliariaUI extends JFrame {

    private InmobiliariaController controller = new InmobiliariaController();
    private final Font LABEL_FONT = new Font("Arial", Font.PLAIN, 12);
    private final Font FIELD_FONT = new Font("Arial", Font.PLAIN, 12);
    private final Font BUTTON_FONT = new Font("Arial", Font.BOLD, 15);
    private final Font TITLE_FONT = new Font("Arial", Font.BOLD, 14);

    public InmobiliariaUI() {
        setTitle("🏢 Sistema de Gestión Inmobiliaria");
        setSize(950, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
             try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 14));

        tabbedPane.addTab("🧑 Registrar Cliente", crearPanelRegistrarCliente());
        tabbedPane.addTab("🏠 Registrar Propiedad", crearPanelRegistrarPropiedad());
        tabbedPane.addTab("📄 Registrar Alquiler", crearPanelRegistrarAlquiler());
        tabbedPane.addTab("🔎 Buscar Propiedades", crearPanelBusqueda());
        tabbedPane.addTab("🔄 Actualizar Cliente", crearPanelActualizarCliente());
        tabbedPane.addTab("🛠️ Actualizar Propiedad", crearPanelActualizarPropiedad());
        tabbedPane.addTab("📋 Listar Clientes", crearPanelListarClientes());
        tabbedPane.addTab("📊 Listar Propiedades", crearPanelListarPropiedades());

        add(tabbedPane);
    }

    // --- Métodos de Ayuda para la Creación de Componentes UI ---
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(LABEL_FONT);
        return label;
    }

    private JTextField createTextField(int columns, String tooltip) {
        JTextField textField = new JTextField(columns);
        textField.setFont(FIELD_FONT);
        textField.setToolTipText(tooltip);
        return textField;
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(BUTTON_FONT);
        button.setBackground(bgColor);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(false);
        return button;
    }

    private JPanel createFormPanel(String title, int rows, int cols) {
        // Este método ya no se usará para el panel de alquiler directamente
        JPanel panel = new JPanel(new GridLayout(rows, cols, 10, 8));
        panel.setBorder(new TitledBorder(BorderFactory.createEtchedBorder(), title, TitledBorder.LEFT, TitledBorder.TOP, TITLE_FONT));
        return panel;
    }

    // --- Paneles de la Interfaz ---

    private JPanel crearPanelRegistrarCliente() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel formPanel = createFormPanel("Datos del Nuevo Cliente", 11, 2);

        JTextField tfNombre = createTextField(20, null);
        JTextField tfCedula = createTextField(20, "Cédula de identidad única del cliente");
        JTextField tfTelefono = createTextField(20, null);
        JTextField tfDireccion = createTextField(20, null);
        JTextField tfProfesion = createTextField(20, null);
        JTextField tfTrabajo = createTextField(20, null);
        JTextField tfSalario = createTextField(20, "Salario mensual del cliente (solo números)");
        JTextField tfBarrio = createTextField(20, null);
        JTextField tfZona = createTextField(20, null);
        String[] tipos = {"Arrendador", "Arrendatario"};
        JComboBox<String> cbTipo = new JComboBox<>(tipos);
        cbTipo.setFont(FIELD_FONT);
        cbTipo.setToolTipText("Seleccione el tipo de cliente: Arrendador (dueño de propiedad) o Arrendatario (quien alquila)");


        formPanel.add(createLabel("Nombre Completo:")); formPanel.add(tfNombre);
        formPanel.add(createLabel("Cédula:")); formPanel.add(tfCedula);
        formPanel.add(createLabel("Teléfono:")); formPanel.add(tfTelefono);
        formPanel.add(createLabel("Dirección Residencia:")); formPanel.add(tfDireccion);
        formPanel.add(createLabel("Profesión:")); formPanel.add(tfProfesion);
        formPanel.add(createLabel("Lugar de Trabajo:")); formPanel.add(tfTrabajo);
        formPanel.add(createLabel("Salario Mensual:")); formPanel.add(tfSalario);
        formPanel.add(createLabel("Barrio:")); formPanel.add(tfBarrio);
        formPanel.add(createLabel("Zona:")); formPanel.add(tfZona);
        formPanel.add(createLabel("Tipo de Cliente:")); formPanel.add(cbTipo);

        JButton btnGuardar = createStyledButton("💾 Registrar Nuevo Cliente", new Color(92, 184, 92)); // Verde
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(btnGuardar);

        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        btnGuardar.addActionListener(e -> {
            try {
                if (tfNombre.getText().isEmpty() || tfCedula.getText().isEmpty() || tfSalario.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Por favor, complete al menos Nombre, Cédula y Salario.", "Campos Requeridos", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                Cliente c = new Cliente(
                        tfNombre.getText(),
                        tfCedula.getText(),
                        tfTelefono.getText(),
                        tfDireccion.getText(),
                        tfProfesion.getText(),
                        tfTrabajo.getText(),
                        Integer.parseInt(tfSalario.getText()),
                        tfBarrio.getText(),
                        tfZona.getText(),
                        cbTipo.getSelectedItem().toString()
                );
                controller.registrarCliente(c);
                JOptionPane.showMessageDialog(this, "¡Cliente '" + c.getNombre() + "' registrado exitosamente!", "Registro Exitoso", JOptionPane.INFORMATION_MESSAGE);
                tfNombre.setText(""); tfCedula.setText(""); tfTelefono.setText("");
                tfDireccion.setText(""); tfProfesion.setText(""); tfTrabajo.setText("");
                tfSalario.setText(""); tfBarrio.setText(""); tfZona.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error de formato: El 'Salario Mensual' debe ser un número entero válido.", "Error de Entrada", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, "Error de datos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Ocurrió un error inesperado al registrar el cliente: " + ex.getMessage(), "Error General", JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel;
    }

    private JPanel crearPanelRegistrarPropiedad() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel formPanel = createFormPanel("Datos de la Nueva Propiedad", 8, 2);

        JTextField tfSnr = createTextField(20, "Número de registro de la propiedad (único)");
        JTextField tfDireccion = createTextField(20, null);
        JTextField tfTelefono = createTextField(20, null);
        JTextField tfDescripcion = createTextField(20, null);
        JTextField tfBarrio = createTextField(20, null);
        JTextField tfZona = createTextField(20, null);
        JTextField tfPrecio = createTextField(20, "Valor del alquiler mensual (solo números)");
        JTextField tfCedulaProp = createTextField(20, "Cédula del cliente propietario de esta propiedad");


        formPanel.add(createLabel("Número SNR:")); formPanel.add(tfSnr);
        formPanel.add(createLabel("Dirección Completa:")); formPanel.add(tfDireccion);
        formPanel.add(createLabel("Teléfono Contacto:")); formPanel.add(tfTelefono);
        formPanel.add(createLabel("Descripción (ej. #habitaciones):")); formPanel.add(tfDescripcion);
        formPanel.add(createLabel("Barrio:")); formPanel.add(tfBarrio);
        formPanel.add(createLabel("Zona:")); formPanel.add(tfZona);
        formPanel.add(createLabel("Precio de Alquiler:")); formPanel.add(tfPrecio);
        formPanel.add(createLabel("Cédula Propietario:")); formPanel.add(tfCedulaProp);

        JButton btnGuardar = createStyledButton("🏠 Registrar Nueva Propiedad", new Color(66, 139, 202)); // Azul

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(btnGuardar);

        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        btnGuardar.addActionListener(e -> {
            try {
                 if (tfSnr.getText().isEmpty() || tfDireccion.getText().isEmpty() || tfPrecio.getText().isEmpty() || tfCedulaProp.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Por favor, complete al menos SNR, Dirección, Precio y Cédula del Propietario.", "Campos Requeridos", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                Cliente propietario = controller.buscarClientePorCedula(tfCedulaProp.getText());
                if (propietario == null || !propietario.getTipo().equals("Arrendador")) {
                    JOptionPane.showMessageDialog(this, "Error: La cédula de propietario no corresponde a un cliente registrado como Arrendador.", "Error de Validación", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Propiedad p = new Propiedad(
                        tfSnr.getText(),
                        tfDireccion.getText(),
                        tfTelefono.getText(),
                        tfDescripcion.getText(),
                        tfBarrio.getText(),
                        tfZona.getText(),
                        Integer.parseInt(tfPrecio.getText()),
                        true,
                        tfCedulaProp.getText()
                );
                controller.registrarPropiedad(p);
                JOptionPane.showMessageDialog(this, "¡Propiedad en '" + p.getDireccion() + "' registrada exitosamente!", "Registro Exitoso", JOptionPane.INFORMATION_MESSAGE);
                tfSnr.setText(""); tfDireccion.setText(""); tfTelefono.setText("");
                tfDescripcion.setText(""); tfBarrio.setText(""); tfZona.setText("");
                tfPrecio.setText(""); tfCedulaProp.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error de formato: El 'Precio de Alquiler' debe ser un número entero válido.", "Error de Entrada", JOptionPane.ERROR_MESSAGE);
            }
            catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, "Error de datos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
            catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Ocurrió un error inesperado al registrar la propiedad: " + ex.getMessage(), "Error General", JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel;
    }

    private JPanel crearPanelRegistrarAlquiler() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        // Nuevo formPanel usando GridBagLayout para mejor control
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new TitledBorder(BorderFactory.createEtchedBorder(), "Registrar Nuevo Alquiler", TitledBorder.LEFT, TitledBorder.TOP, TITLE_FONT));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10); // Espacio entre componentes
        gbc.fill = GridBagConstraints.HORIZONTAL; // Estirar horizontalmente

        JTextField tfSnr = createTextField(10, "Número SNR de la propiedad a alquilar"); // Tamaño más adecuado
        JTextField tfCedula = createTextField(10, "Cédula del cliente que va a alquilar la propiedad (debe ser Arrendatario)"); // Tamaño más adecuado

        // Fila 0: Etiqueta SNR
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST; // Alinear a la izquierda
        formPanel.add(createLabel("SNR de la Propiedad:"), gbc);

        // Fila 0: Campo de texto SNR
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.5; // Permite que el campo se expanda un poco pero no ocupe todo el ancho
        formPanel.add(tfSnr, gbc);

        // Fila 1: Etiqueta Cédula
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0; // Reiniciar weightx para la etiqueta
        formPanel.add(createLabel("Cédula del Arrendatario:"), gbc);

        // Fila 1: Campo de texto Cédula
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 0.5; // Permite que el campo se expanda un poco
        formPanel.add(tfCedula, gbc);

        JButton btnRegistrar = createStyledButton("📝 Confirmar Alquiler", new Color(240, 173, 78)); // Naranja

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(btnRegistrar);

        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);


        btnRegistrar.addActionListener(e -> {
            try {
                if (tfSnr.getText().isEmpty() || tfCedula.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Por favor, ingrese el SNR de la propiedad y la Cédula del Arrendatario.", "Campos Requeridos", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                Propiedad prop = controller.buscarPropiedadPorSnr(tfSnr.getText());
                if (prop == null) {
                    JOptionPane.showMessageDialog(this, "Error: Propiedad con SNR '" + tfSnr.getText() + "' no encontrada.", "Error de Alquiler", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (!prop.isDisponible()) {
                    JOptionPane.showMessageDialog(this, "Error: La propiedad en '" + prop.getDireccion() + "' ya está alquilada.", "Error de Alquiler", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                Cliente arrendatario = controller.buscarClientePorCedula(tfCedula.getText());
                if (arrendatario == null || !arrendatario.getTipo().equals("Arrendatario")) {
                    JOptionPane.showMessageDialog(this, "Error: Cliente con cédula '" + tfCedula.getText() + "' no encontrado o no es un arrendatario válido.", "Error de Alquiler", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Alquiler a = new Alquiler( //
                        tfSnr.getText(),
                        tfCedula.getText(),
                        LocalDate.now(),
                        null
                );
                controller.registrarAlquiler(a); //
                JOptionPane.showMessageDialog(this, "¡Alquiler registrado exitosamente para la propiedad en: " + prop.getDireccion() + "!", "Alquiler Confirmado", JOptionPane.INFORMATION_MESSAGE);
                tfSnr.setText(""); tfCedula.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Ocurrió un error inesperado al registrar el alquiler: " + ex.getMessage(), "Error General", JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel;
    }

    private JPanel crearPanelBusqueda() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel inputPanel = createFormPanel("Buscar Propiedades por Criterios", 3, 2);

        JTextField tfZona = createTextField(15, "Ej. 'Norte', 'Centro', 'Sur'");
        JTextField tfPrecioMax = createTextField(15, "Valor máximo de alquiler (ej. 1500000)");
        JTextField tfPrecioExacto = createTextField(15, "Valor exacto de alquiler (ej. 1000000)");

        JButton btnBuscarZonaPrecio = createStyledButton("🔍 Buscar por Zona y Precio Máximo", new Color(50, 118, 177)); // Azul oscuro
        btnBuscarZonaPrecio.setFont(new Font("Arial", Font.BOLD, 13)); // Ajuste de fuente para este botón

        JButton btnBuscarPrecioExacto = createStyledButton("🔎 Buscar por Precio Exacto", new Color(68, 157, 68)); // Verde oscuro
        btnBuscarPrecioExacto.setFont(new Font("Arial", Font.BOLD, 13)); // Ajuste de fuente para este botón


        inputPanel.add(createLabel("Zona Deseada:")); inputPanel.add(tfZona);
        inputPanel.add(createLabel("Precio Máximo:")); inputPanel.add(tfPrecioMax);
        inputPanel.add(new JLabel()); inputPanel.add(btnBuscarZonaPrecio);

        JPanel exactPricePanel = new JPanel(new GridLayout(1, 2, 10, 8));
        exactPricePanel.add(createLabel("Precio Exacto:")); exactPricePanel.add(tfPrecioExacto);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.add(btnBuscarPrecioExacto);

        JPanel topPanel = new JPanel(new BorderLayout(0, 10));
        topPanel.add(inputPanel, BorderLayout.NORTH);
        topPanel.add(exactPricePanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        JTextArea taResultado = new JTextArea(15, 50);
        taResultado.setEditable(false);
        taResultado.setFont(new Font("Monospaced", Font.PLAIN, 13));
        taResultado.setBackground(new Color(245, 245, 245));
        taResultado.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(taResultado), BorderLayout.CENTER);

        btnBuscarZonaPrecio.addActionListener(e -> {
            try {
                String zona = tfZona.getText().trim();
                int precio;

                if (zona.isEmpty() && tfPrecioMax.getText().isEmpty()) {
                     JOptionPane.showMessageDialog(this, "Por favor, ingrese al menos una 'Zona Deseada' o un 'Precio Máximo'.", "Campos Requeridos", JOptionPane.WARNING_MESSAGE);
                     return;
                }
                
                if (tfPrecioMax.getText().isEmpty()) {
                    precio = Integer.MAX_VALUE;
                } else {
                    precio = Integer.parseInt(tfPrecioMax.getText());
                }

                StringBuilder sb = new StringBuilder("=== Resultados de Búsqueda ===\n\n");
                List<Propiedad> resultados = controller.buscarPorZonaYPrecio(zona, precio); //
                if (resultados.isEmpty()) {
                    sb.append("No se encontraron propiedades disponibles que coincidan con los criterios.");
                } else {
                    for (int i = 0; i < resultados.size(); i++) {
                        Propiedad p = resultados.get(i);
                        sb.append(String.format("%d. Dirección: %s\n", (i + 1), p.getDireccion()));
                        sb.append(String.format("   Precio: $%,d\n", p.getPrecioAlquiler())); //
                        sb.append(String.format("   Zona: %s\n", p.getZona())); //
                        sb.append("--------------------------------------\n");
                    }
                }
                taResultado.setText(sb.toString());
                taResultado.setCaretPosition(0);
            }
            catch (NumberFormatException ex) { 
                JOptionPane.showMessageDialog(this, "Error de formato: El 'Precio Máximo' debe ser un número entero válido.", "Error de Entrada", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Ocurrió un error inesperado durante la búsqueda: " + ex.getMessage(), "Error General", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnBuscarPrecioExacto.addActionListener(e -> {
            try {
                if (tfPrecioExacto.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Por favor, ingrese un 'Precio Exacto' para buscar.", "Campo Requerido", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int precio = Integer.parseInt(tfPrecioExacto.getText());

                StringBuilder sb = new StringBuilder("=== Resultados de Búsqueda por Precio Exacto ===\n\n");
                List<Propiedad> resultados = controller.buscarPorPrecio(precio); //
                if (resultados.isEmpty()) {
                    sb.append("No se encontraron propiedades disponibles con ese precio exacto.");
                } else {
                    for (int i = 0; i < resultados.size(); i++) {
                        Propiedad p = resultados.get(i);
                        sb.append(String.format("%d. Dirección: %s\n", (i + 1), p.getDireccion()));
                        sb.append(String.format("   SNR: %s\n", p.getSnr())); //
                        sb.append(String.format("   Zona: %s\n", p.getZona())); //
                        sb.append("--------------------------------------\n");
                    }
                }
                taResultado.setText(sb.toString());
                taResultado.setCaretPosition(0);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error de formato: El 'Precio Exacto' debe ser un número entero válido.", "Error de Entrada", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Ocurrió un error inesperado durante la búsqueda: " + ex.getMessage(), "Error General", JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel;
    }

    private JPanel crearPanelActualizarCliente() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        searchPanel.setBorder(new TitledBorder(BorderFactory.createEtchedBorder(), "Buscar Cliente a Actualizar", TitledBorder.LEFT, TitledBorder.TOP, TITLE_FONT));
        JTextField tfCedulaBuscar = createTextField(15, "Cédula del cliente que desea modificar");
        JButton btnCargarCliente = createStyledButton("🔍 Cargar Cliente", new Color(217, 83, 79)); // Rojo
        btnCargarCliente.setFont(new Font("Arial", Font.BOLD, 13)); // Ajuste de fuente para este botón


        searchPanel.add(createLabel("Cédula del Cliente:"));
        searchPanel.add(tfCedulaBuscar);
        searchPanel.add(btnCargarCliente);

        JPanel formPanel = createFormPanel("Datos del Cliente (Edición)", 10, 2);

        JTextField tfNombre = createTextField(20, null);
        JTextField tfCedula = createTextField(20, null);
        JTextField tfTelefono = createTextField(20, null);
        JTextField tfDireccion = createTextField(20, null);
        JTextField tfProfesion = createTextField(20, null);
        JTextField tfTrabajo = createTextField(20, null);
        JTextField tfSalario = createTextField(20, "Salario mensual del cliente (solo números)");
        JTextField tfBarrio = createTextField(20, null);
        JTextField tfZona = createTextField(20, null);
        String[] tipos = {"Arrendador", "Arrendatario"};
        JComboBox<String> cbTipo = new JComboBox<>(tipos);
        cbTipo.setFont(FIELD_FONT);

        tfCedula.setEditable(false);
        tfCedula.setBackground(new Color(230, 230, 230));

        formPanel.add(createLabel("Nombre Completo:")); formPanel.add(tfNombre);
        formPanel.add(createLabel("Cédula (No editable):")); formPanel.add(tfCedula);
        formPanel.add(createLabel("Teléfono:")); formPanel.add(tfTelefono);
        formPanel.add(createLabel("Dirección Residencia:")); formPanel.add(tfDireccion);
        formPanel.add(createLabel("Profesión:")); formPanel.add(tfProfesion);
        formPanel.add(createLabel("Lugar de Trabajo:")); formPanel.add(tfTrabajo);
        formPanel.add(createLabel("Salario Mensual:")); formPanel.add(tfSalario);
        formPanel.add(createLabel("Barrio:")); formPanel.add(tfBarrio);
        formPanel.add(createLabel("Zona:")); formPanel.add(tfZona);
        formPanel.add(createLabel("Tipo de Cliente:")); formPanel.add(cbTipo);

        JButton btnActualizar = createStyledButton("🔄 Actualizar Datos del Cliente", new Color(2, 117, 216)); // Azul

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(btnActualizar);
        
        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        btnCargarCliente.addActionListener(e -> {
            String cedulaBusqueda = tfCedulaBuscar.getText().trim();
            if (cedulaBusqueda.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, ingrese la cédula del cliente a buscar.", "Campo Requerido", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Cliente cliente = controller.buscarClientePorCedula(cedulaBusqueda);
            if (cliente != null) {
                tfNombre.setText(cliente.getNombre());
                tfCedula.setText(cliente.getCedula()); //
                tfTelefono.setText(cliente.getTelefono());
                tfDireccion.setText(cliente.getDireccion());
                tfProfesion.setText(cliente.getProfesion());
                tfTrabajo.setText(cliente.getLugarTrabajo());
                tfSalario.setText(String.valueOf(cliente.getSalario()));
                tfBarrio.setText(cliente.getBarrio());
                tfZona.setText(cliente.getZona());
                cbTipo.setSelectedItem(cliente.getTipo());
                JOptionPane.showMessageDialog(this, "¡Cliente '" + cliente.getNombre() + "' cargado exitosamente para edición!", "Carga Exitosa", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Cliente con cédula '" + cedulaBusqueda + "' no encontrado.", "Cliente No Encontrado", JOptionPane.ERROR_MESSAGE);
                tfNombre.setText(""); tfCedula.setText(""); tfTelefono.setText("");
                tfDireccion.setText(""); tfProfesion.setText(""); tfTrabajo.setText("");
                tfSalario.setText(""); tfBarrio.setText(""); tfZona.setText("");
                cbTipo.setSelectedIndex(0);
            }
        });

        btnActualizar.addActionListener(e -> {
            try {
                String cedulaOriginal = tfCedula.getText().trim();
                if (cedulaOriginal.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Primero debe cargar un cliente para actualizar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                if (tfNombre.getText().isEmpty() || tfSalario.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Los campos Nombre y Salario no pueden estar vacíos.", "Campos Requeridos", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                Cliente clienteActualizado = new Cliente( //
                        tfNombre.getText(),
                        cedulaOriginal,
                        tfTelefono.getText(),
                        tfDireccion.getText(),
                        tfProfesion.getText(),
                        tfTrabajo.getText(),
                        Integer.parseInt(tfSalario.getText()),
                        tfBarrio.getText(),
                        tfZona.getText(),
                        cbTipo.getSelectedItem().toString()
                );
                controller.actualizarCliente(cedulaOriginal, clienteActualizado); //
                JOptionPane.showMessageDialog(this, "¡Datos del cliente '" + clienteActualizado.getNombre() + "' actualizados exitosamente!", "Actualización Exitosa", JOptionPane.INFORMATION_MESSAGE);
                tfCedulaBuscar.setText("");
                tfNombre.setText(""); tfCedula.setText(""); tfTelefono.setText("");
                tfDireccion.setText(""); tfProfesion.setText(""); tfTrabajo.setText("");
                tfSalario.setText(""); tfBarrio.setText(""); tfZona.setText("");
                cbTipo.setSelectedIndex(0);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error de formato: El 'Salario Mensual' debe ser un número entero válido.", "Error de Entrada", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, "Error de datos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Ocurrió un error inesperado al actualizar el cliente: " + ex.getMessage(), "Error General", JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel;
    }

    private JPanel crearPanelActualizarPropiedad() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        searchPanel.setBorder(new TitledBorder(BorderFactory.createEtchedBorder(), "Buscar Propiedad a Actualizar", TitledBorder.LEFT, TitledBorder.TOP, TITLE_FONT));
        JTextField tfSnrBuscar = createTextField(15, "Número SNR de la propiedad que desea modificar");
        JButton btnCargarPropiedad = createStyledButton("🔍 Cargar Propiedad", new Color(217, 83, 79)); // Rojo
        btnCargarPropiedad.setFont(new Font("Arial", Font.BOLD, 13)); // Ajuste de fuente para este botón


        searchPanel.add(createLabel("SNR de la Propiedad:"));
        searchPanel.add(tfSnrBuscar);
        searchPanel.add(btnCargarPropiedad);

        JPanel formPanel = createFormPanel("Datos de la Propiedad (Edición)", 9, 2);

        JTextField tfSnr = createTextField(20, null);
        JTextField tfDireccion = createTextField(20, null);
        JTextField tfTelefono = createTextField(20, null);
        JTextField tfDescripcion = createTextField(20, null);
        JTextField tfBarrio = createTextField(20, null);
        JTextField tfZona = createTextField(20, null);
        JTextField tfPrecio = createTextField(20, "Valor del alquiler mensual (solo números)");
        JTextField tfCedulaProp = createTextField(20, null);
        JCheckBox chkDisponible = new JCheckBox("Disponible para Alquilar");
        chkDisponible.setFont(LABEL_FONT);
        chkDisponible.setToolTipText("Marque si la propiedad está disponible para alquilar, desmarque si está alquilada");

        tfSnr.setEditable(false);
        tfSnr.setBackground(new Color(230, 230, 230));

        formPanel.add(createLabel("SNR (No editable):")); formPanel.add(tfSnr);
        formPanel.add(createLabel("Dirección Completa:")); formPanel.add(tfDireccion);
        formPanel.add(createLabel("Teléfono Contacto:")); formPanel.add(tfTelefono);
        formPanel.add(createLabel("Descripción:")); formPanel.add(tfDescripcion);
        formPanel.add(createLabel("Barrio:")); formPanel.add(tfBarrio);
        formPanel.add(createLabel("Zona:")); formPanel.add(tfZona);
        formPanel.add(createLabel("Precio de Alquiler:")); formPanel.add(tfPrecio);
        formPanel.add(createLabel("Cédula Propietario:")); formPanel.add(tfCedulaProp);
        formPanel.add(createLabel("Estado de Disponibilidad:")); formPanel.add(chkDisponible);

        JButton btnActualizar = createStyledButton("🛠️ Actualizar Datos de Propiedad", new Color(2, 117, 216));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(btnActualizar);

        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        btnCargarPropiedad.addActionListener(e -> {
            String snrBusqueda = tfSnrBuscar.getText().trim();
            if (snrBusqueda.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, ingrese el SNR de la propiedad a buscar.", "Campo Requerido", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Propiedad propiedad = controller.buscarPropiedadPorSnr(snrBusqueda);
            if (propiedad != null) {
                tfSnr.setText(propiedad.getSnr()); //
                tfDireccion.setText(propiedad.getDireccion());
                tfTelefono.setText(propiedad.getTelefono());
                tfDescripcion.setText(propiedad.getDescripcion());
                tfBarrio.setText(propiedad.getBarrio());
                tfZona.setText(propiedad.getZona()); //
                tfPrecio.setText(String.valueOf(propiedad.getPrecioAlquiler())); //
                tfCedulaProp.setText(propiedad.getCedulaPropietario());
                chkDisponible.setSelected(propiedad.isDisponible()); //
                JOptionPane.showMessageDialog(this, "¡Propiedad en '" + propiedad.getDireccion() + "' cargada exitosamente para edición!", "Carga Exitosa", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Propiedad con SNR '" + snrBusqueda + "' no encontrada.", "Propiedad No Encontrada", JOptionPane.ERROR_MESSAGE);
                tfSnr.setText(""); tfDireccion.setText(""); tfTelefono.setText("");
                tfDescripcion.setText(""); tfBarrio.setText(""); tfZona.setText("");
                tfPrecio.setText(""); tfCedulaProp.setText("");
                chkDisponible.setSelected(false);
            }
        });

        btnActualizar.addActionListener(e -> {
            try {
                String snrOriginal = tfSnr.getText().trim();
                if (snrOriginal.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Primero debe cargar una propiedad para actualizar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                if (tfDireccion.getText().isEmpty() || tfPrecio.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Los campos Dirección y Precio de Alquiler no pueden estar vacíos.", "Campos Requeridos", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                Cliente propietario = controller.buscarClientePorCedula(tfCedulaProp.getText());
                if (propietario == null || !propietario.getTipo().equals("Arrendador")) {
                    JOptionPane.showMessageDialog(this, "Error: La cédula de propietario no corresponde a un cliente registrado como Arrendador.", "Error de Validación", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Propiedad propiedadActualizada = new Propiedad( //
                        snrOriginal,
                        tfDireccion.getText(),
                        tfTelefono.getText(),
                        tfDescripcion.getText(),
                        tfBarrio.getText(),
                        tfZona.getText(),
                        Integer.parseInt(tfPrecio.getText()),
                        chkDisponible.isSelected(),
                        tfCedulaProp.getText()
                );
                controller.actualizarPropiedad(snrOriginal, propiedadActualizada); //
                JOptionPane.showMessageDialog(this, "¡Datos de la propiedad en '" + propiedadActualizada.getDireccion() + "' actualizados exitosamente!", "Actualización Exitosa", JOptionPane.INFORMATION_MESSAGE);
                tfSnrBuscar.setText("");
                tfSnr.setText(""); tfDireccion.setText(""); tfTelefono.setText("");
                tfDescripcion.setText(""); tfBarrio.setText(""); tfZona.setText("");
                tfPrecio.setText(""); tfCedulaProp.setText("");
                chkDisponible.setSelected(false);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error de formato: El 'Precio de Alquiler' debe ser un número entero válido.", "Error de Entrada", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, "Error de datos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Ocurrió un error inesperado al actualizar la propiedad: " + ex.getMessage(), "Error General", JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel;
    }

    private JPanel crearPanelListarClientes() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        String[] columnNames = {"Nombre", "Cédula", "Tipo", "Teléfono", "Dirección", "Profesión", "Lugar Trabajo", "Salario", "Barrio", "Zona"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(tableModel);
        table.setFillsViewportHeight(true);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        table.setRowHeight(20);
        table.setAutoCreateRowSorter(true);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));


        JButton btnMostrar = createStyledButton("👥 Mostrar Todos los Clientes", new Color(23, 162, 184)); // Turquesa

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(btnMostrar);

        panel.add(buttonPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        btnMostrar.addActionListener(e -> {
            tableModel.setRowCount(0);

            List<Cliente> todosLosClientes = controller.getClientes(); //
            if (todosLosClientes.isEmpty()) {
                Vector<String> emptyRow = new Vector<>();
                emptyRow.add("No hay clientes registrados en el sistema.");
                for(int i = 1; i < columnNames.length; i++) emptyRow.add("");
                tableModel.addRow(emptyRow);
            } else {
                for (Cliente c : todosLosClientes) {
                    Vector<Object> row = new Vector<>();
                    row.add(c.getNombre());
                    row.add(c.getCedula()); //
                    row.add(c.getTipo());
                    row.add(c.getTelefono());
                    row.add(c.getDireccion());
                    row.add(c.getProfesion());
                    row.add(c.getLugarTrabajo());
                    row.add(String.format("%,d", c.getSalario()));
                    row.add(c.getBarrio());
                    row.add(c.getZona());
                    tableModel.addRow(row);
                }
            }
        });

        return panel;
    }

    private JPanel crearPanelListarPropiedades() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        String[] columnNames = {"SNR", "Dirección", "Precio", "Zona", "Estado", "Propietario Cédula", "Descripción", "Teléfono"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(tableModel);
        table.setFillsViewportHeight(true);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        table.setRowHeight(20);
        table.setAutoCreateRowSorter(true);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));


        JButton btnMostrarTodas = createStyledButton("🏡 Mostrar Todas las Propiedades", new Color(108, 117, 125)); // Gris oscuro
        // Nuevo botón para filtrar disponibles
        JButton btnMostrarDisponibles = createStyledButton("✅ Mostrar Propiedades Disponibles", new Color(40, 167, 69)); // Verde para disponibles


        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(btnMostrarTodas);
        buttonPanel.add(btnMostrarDisponibles); // Añadir el nuevo botón

        panel.add(buttonPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Acción para el botón "Mostrar Todas"
        btnMostrarTodas.addActionListener(e -> {
            tableModel.setRowCount(0); // Limpiar la tabla

            List<Propiedad> todasLasPropiedades = controller.getPropiedades(); //
            if (todasLasPropiedades.isEmpty()) {
                Vector<String> emptyRow = new Vector<>();
                emptyRow.add("No hay propiedades registradas en el sistema.");
                for(int i = 1; i < columnNames.length; i++) emptyRow.add("");
                tableModel.addRow(emptyRow);
            } else {
                for (Propiedad p : todasLasPropiedades) {
                    Vector<Object> row = new Vector<>();
                    row.add(p.getSnr()); //
                    row.add(p.getDireccion());
                    row.add(String.format("%,d", p.getPrecioAlquiler())); //
                    row.add(p.getZona()); //
                    row.add(p.isDisponible() ? "Disponible" : "Alquilada"); //
                    row.add(p.getCedulaPropietario());
                    row.add(p.getDescripcion());
                    row.add(p.getTelefono());
                    tableModel.addRow(row);
                }
            }
        });

        // Acción para el nuevo botón "Mostrar Propiedades Disponibles"
        btnMostrarDisponibles.addActionListener(e -> {
            tableModel.setRowCount(0); // Limpiar la tabla

            List<Propiedad> todasLasPropiedades = controller.getPropiedades(); //
            // Filtrar solo las propiedades disponibles
            List<Propiedad> propiedadesDisponibles = todasLasPropiedades.stream()
                                                            .filter(Propiedad::isDisponible) //
                                                            .collect(Collectors.toList());

            if (propiedadesDisponibles.isEmpty()) {
                Vector<String> emptyRow = new Vector<>();
                emptyRow.add("No hay propiedades disponibles en el sistema.");
                for(int i = 1; i < columnNames.length; i++) emptyRow.add("");
                tableModel.addRow(emptyRow);
            } else {
                for (Propiedad p : propiedadesDisponibles) {
                    Vector<Object> row = new Vector<>();
                    row.add(p.getSnr()); //
                    row.add(p.getDireccion());
                    row.add(String.format("%,d", p.getPrecioAlquiler())); //
                    row.add(p.getZona()); //
                    row.add(p.isDisponible() ? "Disponible" : "Alquilada"); // Siempre será "Disponible" aquí
                    row.add(p.getCedulaPropietario());
                    row.add(p.getDescripcion());
                    row.add(p.getTelefono());
                    tableModel.addRow(row);
                }
            }
        });


        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InmobiliariaUI().setVisible(true));
    }
}