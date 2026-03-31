import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class AddScoreDialog extends JDialog {
    public AddScoreDialog (JFrame parent) {
        super(parent, "添加成绩", true); // 设置对话框为模态

        setLayout(new FlowLayout());

        add(new JLabel("序号"));
        JTextField textField_id = new JTextField(20);
        add(textField_id);
        add(new JLabel("学生姓名"));
        JTextField textField_name = new JTextField(20);
        add(textField_name);
        add(new JLabel("课程名称"));
        JTextField textField_cource_id = new JTextField(20);
        add(textField_cource_id);
        
        
        add(new JLabel("成绩"));
        JTextField textField_score = new JTextField(20);
        add(textField_score);

        JButton button = new JButton("增加");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    JDBCHelper.GetInstance().add_score(textField_id.getText(), textField_name.getText(),textField_cource_id.getText(),textField_score.getText());
                    dispose();
                } catch (ClassNotFoundException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                } catch (SQLException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
            }
        });

        add(button);
        //this.setSize(400, 300);
        pack();
        //setLocationRelativeTo(parent); // 设置对话框位置居中
    }
}
