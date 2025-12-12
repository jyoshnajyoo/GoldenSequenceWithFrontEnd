package basicgoldenSequence;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class GoldenSequenceofFibonacci extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField n;
	private JTextField gold;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GoldenSequenceofFibonacci frame = new GoldenSequenceofFibonacci();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public GoldenSequenceofFibonacci() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel l2 = new JLabel("Fibonacci Golden series App");
		l2.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
		l2.setBounds(113, 10, 276, 40);
		contentPane.add(l2);
		
		JLabel number = new JLabel("Enter a Number");
		number.setFont(new Font("Tahoma", Font.PLAIN, 18));
		number.setBounds(37, 60, 189, 34);
		contentPane.add(number);
		
		n = new JTextField();
		n.setFont(new Font("Tahoma", Font.PLAIN, 18));
		n.setBounds(184, 60, 242, 34);
		contentPane.add(n);
		n.setColumns(10);
		
		JButton b1 = new JButton("goldenSeries Converter");
		b1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String num =n.getText();
				int number=Integer.parseInt(num);
				
				gold.setText("The " + number + "th Fibonacci number is ");

				int a = 0;

				int b = 1;

				int c = 0;

				if ( number ==0) {

					gold.setText(String.valueOf(a));

				}

				else if ( number ==1) {

				gold.setText(String.valueOf(b));

				}

				else {

				int i = 1;

				while (i <= number) {

				a = b;

				b = c;

				c = a + b;

				i ++;

				}
				
				gold.setText(String.valueOf(c));
				}
				
			}
		});
		b1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		b1.setBounds(109, 112, 232, 34);
		contentPane.add(b1);
		
		gold = new JTextField();
		gold.setFont(new Font("Tahoma", Font.PLAIN, 18));
		gold.setBounds(54, 174, 372, 64);
		contentPane.add(gold);
		gold.setColumns(10);

	}

}
