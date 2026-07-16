import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;

import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.Desktop;
import javax.swing.ImageIcon;
import javax.swing.UIManager;

public class Main extends JFrame {
    private Area_chat peer;
    private Algoritmo_pearson person;
    private Admin_archivos manager;
    private Algoritmo_bully bully;
    private Algoritmo_anillo anillo;
    private static final long serialVersionUID = 1L;
    private JTextArea area_chat;
    private JTextArea area_consenso;
    private JTextArea area_chat_bully;
    private JTextArea area_chat_anillo;
    private JTextArea area_chat_arch;
    private JPanel area_contenido;
    private JTextField texto_enviar;
    private JTextField area_nick;
    private JLabel labelipshow;
    private JLabel labelshow;
    private JButton boton_enviar;
    
    
 
    
//

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Main frame = new Main();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	
	public Main() {
		setAutoRequestFocus(false);
		setTitle("RED PEER TO PEE-PROYECTO FINAL");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1200, 700);
		area_contenido = new JPanel();
		area_contenido.setBackground(Color.decode("#4c4d4d"));
		area_contenido.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(area_contenido);
		area_contenido.setLayout(null);
		
		JPanel algoritmo_eleccion = new JPanel();
		algoritmo_eleccion.setBackground(Color.gray);
		algoritmo_eleccion.setBounds(10, 60, 240, 500);
		area_contenido.add(algoritmo_eleccion);
		algoritmo_eleccion.setLayout(null);
		
		area_chat_bully = new JTextArea();
		area_chat_bully.setEditable(false);
		area_chat_bully.setFont(new Font("Verdana", Font.PLAIN, 12));
		area_chat_bully.setBackground(Color.decode("#8d8d8d"));
                
		
		JScrollPane scroll_chat_algoritmo_bully = new JScrollPane( area_chat_bully);
		scroll_chat_algoritmo_bully.setBounds(0, 30, 240, 210);
		algoritmo_eleccion.add(scroll_chat_algoritmo_bully);
		
		area_chat_anillo = new JTextArea();
		area_chat_anillo.setFont(new Font("Verdana", Font.PLAIN, 12));
		area_chat_anillo.setEditable(false);
		area_chat_anillo.setBackground(Color.decode("#8d8d8d"));
		
		JScrollPane scroll_chat_algoritmo_anillo = new JScrollPane(area_chat_anillo);
		scroll_chat_algoritmo_anillo.setBounds(0, 290, 240, 210);
		algoritmo_eleccion.add(scroll_chat_algoritmo_anillo);
		
		
		JButton boton_bully = new JButton("Bully");
                boton_bully.setBackground(Color.decode("#ffffff"));
                boton_bully.setOpaque(true); 
                
		boton_bully.setFont(new Font("Century", Font.BOLD, 18));
		boton_bully.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				bully.option_to_send_message(2);
			}
		});
		boton_bully.setBounds(0, 0, 240, 30);
		algoritmo_eleccion.add(boton_bully);
		
		JButton boton_anillo = new JButton("Anillo");
                boton_anillo.setBackground(Color.decode("#ffffff"));
                boton_anillo.setOpaque(true);
                
		boton_anillo.setFont(new Font("Century", Font.BOLD, 18));
		boton_anillo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				anillo.options_of_messagess_to_send(2);
			}
		});
		boton_anillo.setBounds(0, 260, 240, 30);
		algoritmo_eleccion.add(boton_anillo);
		
		JPanel algoritmos_consenso = new JPanel();
		algoritmos_consenso.setBackground(Color.decode("#8d8d8d"));
		algoritmos_consenso.setBounds(280, 60, 240, 500);
		area_contenido.add(algoritmos_consenso);
		algoritmos_consenso.setLayout(null);

		area_consenso = new JTextArea();
		area_consenso.setEditable(false);
		area_consenso.setFont(new Font("Verdana", Font.PLAIN, 12));
		area_consenso.setBackground(Color.decode("#8d8d8d"));
		
		JScrollPane scroll_pow = new JScrollPane(area_consenso);
		scroll_pow.setBounds(0, 0, 240, 500);
		algoritmos_consenso.add(scroll_pow);
		
		JPanel chat_panel = new JPanel();
		chat_panel.setBounds(550, 60, 280, 500);
		area_contenido.add(chat_panel);
		chat_panel.setLayout(null);
		
		area_chat = new JTextArea();
		area_chat.setEditable(false);
		area_chat.setFont(new Font("Verdana", Font.PLAIN, 12));
		area_chat.setBackground(Color.decode("#8d8d8d"));
		
		JScrollPane scroll_chat = new JScrollPane(area_chat);
		scroll_chat.setBounds(0, 0, 280, 440);
		chat_panel.add(scroll_chat);
		
		JPanel panel_enviar = new JPanel();
		panel_enviar.setBounds(0, 470, 230, 30);
		chat_panel.add(panel_enviar);
		panel_enviar.setLayout(new BorderLayout(0, 0));
		
		texto_enviar = new JTextField();
		texto_enviar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				send_message();
			}
		});
		texto_enviar.setFont(new Font("Century", Font.BOLD, 18));
		panel_enviar.add(texto_enviar, BorderLayout.CENTER);
		
		boton_enviar = new JButton("Enviar");
		boton_enviar.setBounds(230, 470, 50, 30);
		boton_enviar.setFont(new Font("Century", Font.BOLD, 18));
		boton_enviar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				send_message();
			}
		});
		
		int width = boton_enviar.getWidth();
        int height = boton_enviar.getHeight();
       
        chat_panel.add(boton_enviar);
		//panel_send_message.add(btn_send_message, BorderLayout.EAST);
		
		JPanel panel_EOD = new JPanel();
		panel_EOD.setBackground(Color.LIGHT_GRAY);
		panel_EOD.setBounds(860, 60, 240, 500);
		area_contenido.add(panel_EOD);
		panel_EOD.setLayout(null);
                
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {
                    e.printStackTrace();
                }
             
		
		JButton boton_enviar = new JButton("Subir");
                boton_enviar.setBackground(Color.decode("#d6df5f"));
                boton_enviar.setOpaque(true);   
                
		boton_enviar.setFont(new Font("Century", Font.BOLD, 18));
		boton_enviar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFileChooser fileChooser = new JFileChooser();
                int returnValue = fileChooser.showOpenDialog(null);
                if (returnValue == JFileChooser.APPROVE_OPTION) {
                    File selectedFile = fileChooser.getSelectedFile();
                    boolean file_validated = validate_file(selectedFile.getName());
                    if(file_validated) {
                    	manager.send_file(selectedFile.getAbsolutePath(), selectedFile.getName());
                    	JOptionPane.showMessageDialog(null, "Enviado ");
                    }
                    else {
                    	JOptionPane.showMessageDialog(null, "Error al enviar archivo ");
                    }
                }
				
			}
		});
		boton_enviar.setBounds(0, 470, 120, 30);
		
		int width_upload = 40;//btn_upload_file.getWidth();
        int height_upload = 40;//btn_upload_file.getHeight();
        
        
		panel_EOD.add(boton_enviar);
		
		JButton boton_ver = new JButton("Ver");
                boton_ver.setBackground(Color.decode("#d6df5f"));
                boton_ver.setOpaque(true); 
                
		boton_ver.setFont(new Font("Century", Font.BOLD, 18));
		boton_ver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String ruta = "/Archivos_recibido";
				String defau = System.getProperty("user.dir");
				// Verificar si el Desktop es soportado
				if (Desktop.isDesktopSupported()) {
					Desktop desktop = Desktop.getDesktop();
					File directorio = new File(defau + ruta);
					
					try {
						// Abrir el directorio en el explorador de archivos
						desktop.open(directorio);
					} catch (IOException error) {
						error.printStackTrace();
					}
				} else {
					System.out.println("La computadora no fue aprobada.");
				}
			}
		});
		boton_ver.setBounds(120, 470, 120, 30);
		
		int width_show_files = 40;//btn_show_files.getWidth();
        int height_show_files = 40;//btn_show_files.getHeight();
       
		panel_EOD.add(boton_ver);
		
		area_chat_arch = new JTextArea();
		area_chat_arch.setFont(new Font("Verdana", Font.PLAIN, 12));
		area_chat_arch.setBackground(Color.decode("#8d8d8d"));
		area_chat_arch.setEditable(false);
		
		JScrollPane scroll_chat_files = new JScrollPane(area_chat_arch);
		scroll_chat_files.setBounds(0, 0, 240, 470);
		panel_EOD.add(scroll_chat_files);
		
		
		JLabel label_eleccion = new JLabel("Algoritmos de eleccion");
                label_eleccion.setBackground(Color.decode("#d6df5f"));
                label_eleccion.setOpaque(true); 
                
		label_eleccion.setFont(new Font("Century", Font.BOLD, 18));
		label_eleccion.setHorizontalAlignment(SwingConstants.CENTER);
		label_eleccion.setBounds(10, 10, 240, 45);
		area_contenido.add(label_eleccion);
		
		JLabel label_consenso = new JLabel("Algortimos de consenso");
                label_consenso.setBackground(Color.decode("#d6df5f"));
                label_consenso.setOpaque(true); 
                
		label_consenso.setHorizontalAlignment(SwingConstants.CENTER);
		label_consenso.setFont(new Font("Century", Font.BOLD, 18));
		label_consenso.setBounds(280, 10, 240, 45);
		area_contenido.add(label_consenso);
		
		JLabel labelchat = new JLabel("Chat");
                labelchat.setBackground(Color.decode("#d6df5f"));
                labelchat.setOpaque(true); 
                
                
		labelchat.setHorizontalAlignment(SwingConstants.CENTER);
		labelchat.setFont(new Font("Century", Font.BOLD, 18));
		labelchat.setBounds(550, 10, 280, 45);
		area_contenido.add(labelchat);
		
		JLabel label_chat_espacio = new JLabel("Espacio de objetos distribuido");
                label_chat_espacio.setBackground(Color.decode("#d6df5f"));
                label_chat_espacio.setOpaque(true); 
                
		label_chat_espacio.setHorizontalAlignment(SwingConstants.CENTER);
		label_chat_espacio.setFont(new Font("Century", Font.BOLD, 18));
		label_chat_espacio.setBounds(860, 10, 240, 45);
		area_contenido.add(label_chat_espacio);
		
		JLabel label_nick = new JLabel("NICKNAME:");
                
                
		label_nick.setBackground(Color.decode("#d6df5f"));
                label_nick.setOpaque(true);   
                
		label_nick.setFont(new Font("Century", Font.BOLD, 12));
		label_nick.setHorizontalAlignment(SwingConstants.CENTER);
		label_nick.setBounds(0, 440, 110, 30);
		chat_panel.add(label_nick);
		
		area_nick = new JTextField();
		area_nick.setFont(new Font("Century", Font.BOLD, 14));
		area_nick.setBounds(110, 440, 170, 30);
		chat_panel.add(area_nick);
               
                chat_panel.setVisible(true);
                
		area_nick.setColumns(10);
		
		JButton boton_salir = new JButton("Salir");
                boton_salir.setBackground(Color.decode("#d6df5f"));
                boton_salir.setOpaque(true);   
                
                
		boton_salir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				bully.option_to_send_message(4);
				System.exit(0);
			}
		});
		boton_salir.setFont(new Font("Century", Font.BOLD, 18));
		boton_salir.setBounds(300, 570, 150, 30);
		area_contenido.add(boton_salir);                                                                                                                                                                       
		
		JLabel label_id = new JLabel("ID:");
		label_id.setFont(new Font("Century", Font.BOLD, 18));
		label_id.setHorizontalAlignment(SwingConstants.CENTER);
		label_id.setBounds(450, 570, 60, 30);
		area_contenido.add(label_id);
		
		JLabel label_ip = new JLabel("IP:");
		label_ip.setHorizontalAlignment(SwingConstants.CENTER);
		label_ip.setFont(new Font("Century", Font.BOLD, 18));
		label_ip.setBounds(600, 570, 60, 30);
		area_contenido.add(label_ip);
		
		labelshow = new JLabel("");
		labelshow.setHorizontalAlignment(SwingConstants.CENTER);
		labelshow.setFont(new Font("Century", Font.BOLD, 18));
		labelshow.setBounds(480, 570, 100, 30);
		area_contenido.add(labelshow);
		
		labelipshow = new JLabel("");
		labelipshow.setHorizontalAlignment(SwingConstants.CENTER);
		labelipshow.setFont(new Font("Century", Font.BOLD, 18));
		labelipshow.setBounds(680, 570, 140, 30);
		area_contenido.add(labelipshow);

		
		
		start_objects("224.0.0.4", 5000);
		
	}
	
	
	private void start_objects(String host, int port) {
		int ID = -1;
		String IP = "";
		try {
			ID = Integer.parseInt(InetAddress.getLocalHost().getHostAddress().substring(7).replace(".", ""));
			IP = String.valueOf(InetAddress.getLocalHost().getHostAddress());
			labelshow.setText(String.valueOf(ID));
			labelipshow.setText(IP);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		peer = new Area_chat(host, port, area_chat, IP);	
		peer.start();
		manager = new Admin_archivos(host, port + 500, area_chat_arch);
		manager.start();
		anillo = new Algoritmo_anillo(host, port + 1000, area_chat_anillo, ID, IP);
		anillo.start();
		bully = new Algoritmo_bully(host, port + 1500, area_chat_bully, ID, IP);
		bully.start();
		
	}
	

	private void send_message() {
		person = new Algoritmo_pearson(area_nick.getText(), texto_enviar.getText());
		peer.send_message(person);
		texto_enviar.setText("");
    }
	
	private boolean validate_file(String name) {
		short size = (short) name.length();
		String extention_file = name.substring(size - 3);
		
		if (	extention_file.equals("pdf")
				|| extention_file.equals("jpg")
				|| extention_file.equals("mp3")
				|| extention_file.equals("mp4")
				|| extention_file.equals("png")
				|| extention_file.equals("docx"))	return true;
		
		return false;
	}
}
