
import java.awt.Color;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import java.awt.Font;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JLabel;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JTable;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class MyFrame extends JFrame {
	String[] columns = {"Number", "Name", "Hours", "Grade"};
	Object[][] data = new Object[100][4];
	int dataCount = 0;
	GPA myGPA;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTable table;
	private JButton btnReset;
	private JButton btnSaveAndExit;
	private JButton btnNewButton;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_1_1;
	private JComboBox comboBox;
	private JButton btnAdd_1;
	private JButton btnAdd;
	private JScrollPane scrollPane;
	private DefaultTableModel model;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {	
					MyFrame frame = new MyFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public MyFrame() {
		myGPA = load();
		setTitle("GPA Calculator");
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		addWindowListener(new WindowAdapter() {
		    @Override
		    public void windowClosing(WindowEvent w) {
		        int choice = JOptionPane.showConfirmDialog(
		            null,
		            "Do you want to save before exiting?",
		            "Confirm Exit",
		            JOptionPane.YES_NO_CANCEL_OPTION,
		            JOptionPane.QUESTION_MESSAGE
		        );

		        if (choice == JOptionPane.YES_OPTION) {
		            // Call your save method
		            save(myGPA);
		            System.exit(0);
		        } else if (choice == JOptionPane.NO_OPTION) {
		            System.exit(0);
		        }
		        // Cancel means do nothing (stay in the app)
		    }
		});
		setVisible(true);
		setResizable(false);
		setBounds(100, 100, 984, 562);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().setBackground(Color.GRAY);

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		btnNewButton = new JButton("Delete");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int viewRow = table.getSelectedRow();
				deleteCourse(viewRow);
			}
		});
		btnNewButton.setBounds(651, 450, 103, 34);
		contentPane.add(btnNewButton);
		
		btnReset = new JButton("Reset");
		btnReset.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				int result = JOptionPane.showConfirmDialog(
					    null,
					    "Are you sure you want to reset?",
					    "Confirm reset",
					    JOptionPane.YES_NO_OPTION,
					    JOptionPane.WARNING_MESSAGE
					);

					if (result == JOptionPane.YES_OPTION) {
						int counter =  myGPA.getCoursesCount();
						for(int i = 0; i < counter; i++ ) {
							deleteCourse(0);
						}
						myGPA.setPreviousHours(0);
						myGPA.setPreviousGPA(0);
						lblNewLabel_1.setText("5.0");
						lblNewLabel_1_1.setText("Excellent");
						textField.setText("0.0");
						textField_1.setText("0");
						
					}
			}
		});
		btnReset.setBounds(764, 450, 103, 34);
		contentPane.add(btnReset);
		
		btnSaveAndExit = new JButton("Save and exit");
		btnSaveAndExit.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnSaveAndExit.setBounds(175, 442, 158, 51);
		btnSaveAndExit.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				save(myGPA);
				System.exit(0);
			}
			
		});
		contentPane.add(btnSaveAndExit);
		
		lblNewLabel = new JLabel("GPA = ");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 37));
		lblNewLabel.setBounds(72, 39, 123, 81);
		contentPane.add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("5.0");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 37));
		lblNewLabel_1.setBounds(194, 54, 158, 51);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Grade: ");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 37));
		lblNewLabel_2.setBounds(72, 102, 123, 59);
		contentPane.add(lblNewLabel_2);
		
		lblNewLabel_1_1 = new JLabel("Excellent");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 37));
		lblNewLabel_1_1.setBounds(194, 106, 299, 51);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_3 = new JLabel("Previous GPA");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_3.setBounds(33, 191, 107, 29); 
		contentPane.add(lblNewLabel_3);
		
		textField = new JTextField();
		textField.setFont(new Font("Tahoma", Font.PLAIN, 16));
		textField.setText(myGPA.getPreviousGPA()+"");
		textField.setBounds(144, 191, 63, 29);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JLabel lblNewLabel_3_1 = new JLabel("Previous hours");
		lblNewLabel_3_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_3_1.setBounds(229, 191, 107, 29);
		contentPane.add(lblNewLabel_3_1);
		
		textField_1 = new JTextField();
		textField_1.setText(myGPA.getPreviousHours()+"");
		textField_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		textField_1.setColumns(10);
		textField_1.setBounds(359, 191, 63, 29);
		contentPane.add(textField_1);
		
		btnAdd = new JButton("Add");
		btnAdd.setBounds(451, 191, 103, 29);
		btnAdd.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent a) {
				String getTextGPA = textField.getText().trim();
				String getTextHours = textField_1.getText().trim();
				try {
				double gpa = Double.parseDouble(getTextGPA);
				int hours = Integer.parseInt(getTextHours);
				if(gpa >= 0 && gpa <= 5 && hours >= 0) {
					myGPA.setPreviousGPA(gpa);
					myGPA.setPreviousHours(hours);
					myGPA.calculateGPA();
					BigDecimal bd = new BigDecimal(myGPA.getGpa());
				    bd = bd.setScale(2, RoundingMode.HALF_UP);
				    lblNewLabel_1.setText(Double.toString(bd.doubleValue()));
					setTotalGrade();
				}
				else {
					JOptionPane.showMessageDialog(null, "Incorrect field!");
				}
				}
				catch(NumberFormatException e) {
					JOptionPane.showMessageDialog(null, "Incorrect field!");
				}
				
			}
			
		});
		contentPane.add(btnAdd);
		
		JLabel lblNewLabel_3_2 = new JLabel("Name");
		lblNewLabel_3_2.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_3_2.setBounds(33, 252, 52, 29);
		contentPane.add(lblNewLabel_3_2);
		
		textField_2 = new JTextField();
		textField_2.setFont(new Font("Tahoma", Font.PLAIN, 16));
		textField_2.setColumns(10);
		textField_2.setBounds(77, 252, 63, 29);
		contentPane.add(textField_2);
		
		JLabel lblNewLabel_3_2_1 = new JLabel("Hours");
		lblNewLabel_3_2_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_3_2_1.setBounds(167, 252, 52, 29);
		contentPane.add(lblNewLabel_3_2_1);
		
		textField_3 = new JTextField();
		textField_3.setFont(new Font("Tahoma", Font.PLAIN, 16));
		textField_3.setColumns(10);
		textField_3.setBounds(214, 254, 63, 29);
		contentPane.add(textField_3);
		
		JLabel lblNewLabel_3_2_1_1 = new JLabel("Grade");
		lblNewLabel_3_2_1_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_3_2_1_1.setBounds(304, 252, 52, 29);
		contentPane.add(lblNewLabel_3_2_1_1);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"A+", "A", "B+", "B", "C+", "C", "D+", "D", "F"}));
		comboBox.setMaximumRowCount(9);
		comboBox.setFont(new Font("Tahoma", Font.PLAIN, 13));
		comboBox.setBounds(359, 254, 53, 29);
		contentPane.add(comboBox);
		
		btnAdd_1 = new JButton("Add");
		btnAdd_1.setBounds(451, 252, 103, 29);
		btnAdd_1.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				addACourseGUI();
			}
		});
		contentPane.add(btnAdd_1);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(578, 39, 357, 400);
		contentPane.add(scrollPane);
		
		model = new DefaultTableModel(columns, 0) {
		    @Override
		    public boolean isCellEditable(int row, int column) {
		        return false; // make all cells uneditable
		    }
		};
		table = new JTable(model);
		table.setFont(new Font("Tahoma", Font.PLAIN, 14));
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		table.setRowSelectionAllowed(true);
		table.setColumnSelectionAllowed(false);
		table.setDragEnabled(false);
		
		scrollPane.setViewportView(table);
		if(myGPA.getCoursesCount() != 0 || myGPA.getPreviousGPA() != 0 ) {
		for(int i = 0; i < myGPA.getCoursesCount(); i++) {
			Object[] row = {model.getRowCount() + 1,myGPA.getACourse(i).getName(), myGPA.getACourse(i).getHours(), reswitchGrade(myGPA.getACourse(i).getWeighedGrade())};
			model.addRow(row);
			
		}
		myGPA.calculateGPA();
		BigDecimal bd = new BigDecimal(myGPA.getGpa());
		bd = bd.setScale(2, RoundingMode.HALF_UP);
		lblNewLabel_1.setText(Double.toString(bd.doubleValue()));
		setTotalGrade();
		}
	}
	public void addACourseGUI() {
		if(myGPA.getCoursesCount() == 100) {
			JOptionPane.showMessageDialog(null, "Limit reached cannot add more courses.");
			return;
		}
		String name = textField_2.getText();
		int hours;
		String grade = comboBox.getSelectedItem().toString();
		if(myGPA.getCoursesCount() == 100) return;
		try {
			hours = Integer.parseInt(textField_3.getText());
			
		}
		catch(NumberFormatException e) {
			JOptionPane.showMessageDialog(null, "Please enter hours in integer format");
			return;
		}
		if(name.length() > 0 && hours != 0 && textField_2.getText() != null) {
			
			myGPA.addCourse(new Course(name, Math.abs(hours), switchGrade(grade)));
			Object[] row = {model.getRowCount() + 1,name, Math.abs(hours), grade};
			model.addRow(row);
			BigDecimal bd = new BigDecimal(myGPA.getGpa());
			bd = bd.setScale(2, RoundingMode.HALF_UP);
			lblNewLabel_1.setText(Double.toString(bd.doubleValue()));
			setTotalGrade();
			
		}
		
	}
	public static double switchGrade(String grade) {
		switch(grade) {
		case "A+":
			return 5.0;
		case "A":
			return 4.75;
		case "B+":
			return 4.5;
		case "B":
            return 4.0;
        case "C+":
            return 3.5;
        case "C":
            return 3.0;
        case "D+":
            return 2.5;
        case "D":
            return 2.0;
        case "F":
            return 1.0;
		default:
			return 5.0;
		}
	}
	public static String reswitchGrade(double grade) {
		if (grade == 5.0) return "A+";
		else if (grade >= 4.75) return "A";
		else if (grade >= 4.50) return "B+";
		else if (grade >= 4.00) return "B";
		else if (grade >= 3.50) return "C+";
		else if (grade >= 3.00) return "C";
		else if (grade >= 2.50) return "D+";
		else if (grade >= 2.00) return "D";
		else return "F";
		
	}
	public void deleteCourse(int n) {
		if (n != -1) {
		    int modelRow = table.convertRowIndexToModel(n);

		    if (myGPA.removeCourse(modelRow)) {
		        model.removeRow(modelRow);

		        // Update index numbers in the first column
		        for (int i = modelRow; i < table.getRowCount(); i++) {
		            model.setValueAt(i + 1, i, 0); // Updated numbering starting from modelRow
		        }
		    }

		    if (myGPA.getCoursesCount() == 0) {
		    	if(myGPA.getPreviousHours() != 0) {
		    		myGPA.calculateGPA();
					BigDecimal bd = new BigDecimal(myGPA.getGpa());
				    bd = bd.setScale(2, RoundingMode.HALF_UP);
				    lblNewLabel_1.setText(Double.toString(bd.doubleValue()));
					setTotalGrade();
		    	}
		    	else {
		    	lblNewLabel_1.setText("5.0");
		    	return;
		    	}
		    }

		    myGPA.calculateGPA();
		    setTotalGrade();
		    BigDecimal bd = new BigDecimal(myGPA.getGpa());
		    bd = bd.setScale(2, RoundingMode.HALF_UP);
		    lblNewLabel_1.setText(Double.toString(bd.doubleValue()));
		}
	}
	public void setTotalGrade() {
		if(myGPA.getGpa() >= 4.5) {
			lblNewLabel_1_1.setText("Excellent");
			
		}
		else if(myGPA.getGpa() >= 3.75) {
			lblNewLabel_1_1.setText("Very good");
		}
		else if(myGPA.getGpa() >= 2.75) {
			lblNewLabel_1_1.setText("Good");
		}
		else if(myGPA.getGpa() >= 2){
			lblNewLabel_1_1.setText("Acceptable");
		}
		else {
			lblNewLabel_1_1.setText("Unsatisfactory");
		}
	}
	public static void save(GPA gpa) {
		ObjectOutputStream oos = null;
		try {
			oos = new ObjectOutputStream(new FileOutputStream("Save.dat"));
			oos.writeObject(gpa);
		}
		catch(IOException e) {
			
		}
		finally {
			if(oos != null) {
				try {
					oos.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
		
	}
	public static GPA load() {
		ObjectInputStream ois = null;
		GPA temp = new GPA(100);
		try {
			ois = new ObjectInputStream(new FileInputStream("Save.dat"));
			temp = (GPA)ois.readObject();
		}
		catch (FileNotFoundException e) {
			
		}
		catch (IOException e){
			
		} 
		catch (ClassNotFoundException e) {
			
		}
		finally {
			if(ois != null) {
				try {
					ois.close();
				} catch (IOException e) {
				}
			}
			
			
		}
		return temp;
		
	}
	
}
