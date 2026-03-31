import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame {
    CardLayout cardLayout; 
    JPanel cardPanel;
    JScrollPane scrollPane; 

    public MainFrame() {
         super("学生成绩管理系统");
    }

    public void widget_init () {
        JPanel jPanel = new JPanel();
        this.cardLayout = new CardLayout();
        this.cardPanel = new JPanel(this.cardLayout);
         
        // 添加面板到卡片面板
        cardPanel.add(Get_panel_cource(), "card1");
        cardPanel.add(Get_panel_score(), "card2");


        jPanel.setLayout(new BorderLayout());
        jPanel.add(add_menu(),BorderLayout.NORTH);
        jPanel.add(cardPanel,BorderLayout.CENTER);

        this.setContentPane(jPanel);
        //this.setSize(400, 300);
        this.pack();
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   
    }

    private JMenuBar add_menu () {
        // 创建菜单栏
        JMenuBar menu_bar = new JMenuBar();

        // 创建菜单
        JMenu menu = new JMenu("菜单");

        // 创建菜单项
        JMenuItem menu_cource = new JMenuItem("课程管理");
        JMenuItem menu_score = new JMenuItem("成绩管理");

        menu_cource.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "card1");
            }
        });

        menu_score.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "card2");
            }
        });

        menu.add(menu_cource);
        menu.add(menu_score);
        menu_bar.add(menu);

        return menu_bar;
    }

    private JPanel Get_panel_cource () {
        JFrame frame = this;

        JPanel panel = new JPanel();

        

        JButton button_add = new JButton("增加");
        JButton button_del = new JButton("删除");
        JButton button_sta = new JButton("统计");

        JPanel panel_east = new JPanel(new GridLayout(3, 1));

        button_add.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO Auto-generated method stub
                AddCourceDialog dialog = new AddCourceDialog(frame);
                dialog.addWindowListener(new WindowAdapter() {

                    @Override
                    public void windowClosed(WindowEvent e) {
                        // TODO Auto-generated method stub
                        panel.remove(scrollPane);
                        scrollPane =  Get_cource_table();
                        panel.add(scrollPane,BorderLayout.CENTER);
                        panel.revalidate();
                    }

                });
                dialog.setVisible(true);
            }
            
        });

        button_del.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO Auto-generated method stub
                JTable table = (JTable)scrollPane.getViewport().getView();
                int row = table.getSelectedRow();
                String id = table.getValueAt(row, 1).toString();
                try {
                    JDBCHelper.GetInstance().del_cource(id);
                    panel.remove(scrollPane);
                    scrollPane =  Get_cource_table();
                    panel.add(scrollPane,BorderLayout.CENTER);
                    panel.revalidate();
                } catch (ClassNotFoundException | SQLException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
            }
            
        });

        button_sta.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO Auto-generated method stub
                StaDialog dialog = new StaDialog(frame);
                dialog.setVisible(true);
            }
            
        });

        panel_east.add(button_add);
        panel_east.add(button_del);
        panel_east.add(button_sta);

        panel.setLayout(new BorderLayout());
        scrollPane = Get_cource_table();
        panel.add(scrollPane,BorderLayout.CENTER);
        panel.add(panel_east,BorderLayout.EAST);
        

        return panel;
    }

    private JPanel Get_panel_score () {
        // 创建两个面板作为卡片
        JFrame frame = this;

        JPanel panel = new JPanel();
        JButton button_add = new JButton("增加");
        JButton button_del = new JButton("删除");

        JPanel panel_east = new JPanel(new GridLayout(2, 1));



        button_add.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO Auto-generated method stub
                AddScoreDialog dialog = new AddScoreDialog(frame);
                dialog.addWindowListener(new WindowAdapter() {

                    @Override
                    public void windowClosed(WindowEvent e) {
                        // TODO Auto-generated method stub
                        panel.remove(scrollPane);
                        scrollPane =  Get_table_score();
                        panel.add(scrollPane,BorderLayout.CENTER);
                        panel.revalidate();
                    }

                });
                dialog.setVisible(true);
            }
            
        });

        button_del.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO Auto-generated method stub
                JTable table = (JTable)scrollPane.getViewport().getView();
                int row = table.getSelectedRow();
                String id = table.getValueAt(row, 0).toString();
                try {
                    JDBCHelper.GetInstance().del_score(id);
                    panel.remove(scrollPane);
                    scrollPane =  Get_table_score();
                    panel.add(scrollPane,BorderLayout.CENTER);
                    panel.revalidate();
                } catch (ClassNotFoundException | SQLException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
            }
            
        });
       


        panel_east.add(button_add);
        panel_east.add(button_del);

        panel.setLayout(new BorderLayout());
        scrollPane=Get_table_score();
        panel.add(scrollPane,BorderLayout.CENTER);
        panel.add(panel_east,BorderLayout.EAST);
        

        return panel;
    }

    private JScrollPane Get_cource_table () {
        Object[][] tableData = null;
        /* 
        Object[][] tableData = {
            {1, "40032A", "面向对象程序设计"},
            {2, "40067A", "模拟电路"},
            {3, "40022A", "WEB开发"},
            {4, "40011A", "数据库原理与应用"}
        };
        */
        try {
            tableData = JDBCHelper.GetInstance().Get_cource();
        } catch (ClassNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        // 创建表格列名
        String[] columnNames = {"序号", "课程ID", "课程名称"};

        // 创建表格模型
        DefaultTableModel tableModel = new DefaultTableModel(tableData, columnNames);

        // 创建表格组件
        JTable table = new JTable(tableModel);

        // 将表格放置在滚动窗格中
        JScrollPane scrollPane = new JScrollPane(table);

        return scrollPane;
    }

    private JScrollPane Get_table_score () {
        Object[][] tableData = null;
        /* 
        Object[][] tableData = {
            {1, "王同学", "面向对象程序设计", 99},
            {2, "王同学", "模拟电路", 88},
            {3, "王同学", "WEB开发", 77},
            {4, "王同学", "数据库原理与应用", 66},
            {5, "张同学", "模拟电路", 55},
            {6, "李同学", "WEB开发", 44},
            {7, "孙同学", "数据库原理与应用", 22}
            
        };
        */
        try {
            tableData = JDBCHelper.GetInstance().Get_score();
        } catch (ClassNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        // 创建表格列名
        String[] columnNames = { "序号","学生姓名", "课程名称", "分数"};

        // 创建表格模型
        DefaultTableModel tableModel = new DefaultTableModel(tableData, columnNames);

        // 创建表格组件
        JTable table = new JTable(tableModel);
        // 将表格放置在滚动窗格中
        JScrollPane scrollPane = new JScrollPane(table);

        return scrollPane;
    }
}
