import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.*;

public class LoginFrame extends JFrame{

    public LoginFrame () {
        super("登录");
    }

    public void widget_init () {
        JFrame login_frame = this;
        JPanel jPanel = new JPanel();
        jPanel.add(new JLabel("用户名"));
        JTextField textField = new JTextField("admin",20);
        jPanel.add(textField);
        jPanel.add(new JLabel("密码"));
        JPasswordField passwordField = new JPasswordField("123",20);
        jPanel.add(passwordField);

        JButton bt_login = new JButton("登录");
        bt_login.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("登录");
                try {
                    //System.out.println(passwordField.getPassword().);
                    if (JDBCHelper.GetInstance().Login(textField.getText(), new String(passwordField.getPassword()))) {
                        login_frame.setVisible(false);
                        MainFrame main_frame = new MainFrame();
                        main_frame.widget_init();
                    } else {
                        JOptionPane.showMessageDialog(null, "用户名或密码错误");
                    }
                    
                } catch (ClassNotFoundException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                } catch (SQLException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
                
            }
        });

        jPanel.add(bt_login);

        this.setContentPane(jPanel);
        this.setSize(250, 128);
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   
    }
}
