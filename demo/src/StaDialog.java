import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class StaDialog extends JDialog {
    public StaDialog(JFrame parent) {
        super(parent, "统计分析", true); // 设置对话框为模态

        setLayout(new BorderLayout());

        

        JButton closeButton = new JButton("关闭");
        closeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); // 关闭对话框
            }
        });

        add(Get_statistic_table(), BorderLayout.CENTER);
        add(closeButton, BorderLayout.SOUTH);
        //this.setSize(400, 300);
        pack();
        //setLocationRelativeTo(parent); // 设置对话框位置居中
    }

    private JScrollPane Get_statistic_table () {
        /* 
        Object[][] tableData = {
            {1, "40032A", "面向对象程序设计", 1,2,3,4,5},
            {2, "40067A", "模拟电路", 1,2,3,4,5},
            {3, "40022A", "WEB开发", 1,2,3,4,5},
            {4, "40011A", "数据库原理与应用", 1,2,3,4,5}
        };
        */
        Object[][] tableData = null;
        try {
            tableData = JDBCHelper.GetInstance().Get_statistic();
        } catch (ClassNotFoundException | SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        // 创建表格列名
        String[] columnNames = {"序号", "课程ID", "课程名称", "总人数", "平均分", "最高分", "最低分"};

        // 创建表格模型
        DefaultTableModel tableModel = new DefaultTableModel(tableData, columnNames);

        // 创建表格组件
        JTable table = new JTable(tableModel);

        // 将表格放置在滚动窗格中
        JScrollPane scrollPane = new JScrollPane(table);

        return scrollPane;
    }
}
