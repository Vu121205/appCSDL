package qlsv;

import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import java.sql.PreparedStatement;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import java.sql.DriverManager;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author ADMIN
 */
public class ManHinhLop extends javax.swing.JFrame {
    private DefaultTableModel tableModel = new DefaultTableModel();
    Connection connection = ConnectedDatabase.connectDatabase();
    private Map<Integer, String> departmentIdMap; // Lưu trữ id khoa tương ứng với tên khoa
    
    
    public ManHinhLop() {
        initComponents();
        tableModel = new DefaultTableModel(new String[]{"Mã lớp", "Tên lớp", "Khoa"}, 0);
        loadClass();
        loadDepartments();
        // Tạo bảng
    }
    
    // Hàm để lấy danh sách lớp từ cơ sở dữ liệu và hiển thị trong bảng
    private void loadClass() {
        try {
            // Reset lại dữ liệu cũ trong bảng, giúp bảng không bị trùng dữ liệu khi tải lại
            tableModel.setRowCount(0);

            // Câu lệnh SQL để lấy thông tin lớp và khoa
            String query = "SELECT class.class_id, class.class_name, department.department_name " +
                           "FROM class " +
                           "INNER JOIN department ON class.department_id = department.department_id";

            // Tạo một đối tượng Statement để thực thi câu lệnh SQL
            Statement statement = connection.createStatement();

            // Thực thi câu lệnh SQL và lưu kết quả vào ResultSet
            ResultSet resultSet = statement.executeQuery(query);

            // Duyệt qua từng dòng trong ResultSet và thêm thông tin vào bảng
            while (resultSet.next()) {
                // Lấy dữ liệu từ ResultSet theo tên cột, trả về giá trị kiểu dữ liệu tương ứng
                int id = resultSet.getInt("class_id"); // Lấy mã lớp từ cột "class_id"
                String className = resultSet.getString("class_name"); // Lấy tên lớp từ cột "class_name"
                String departmentName = resultSet.getString("department_name"); // Lấy tên khoa từ cột "department_name"

                // Thêm một dòng mới vào bảng, bao gồm mã lớp, tên lớp và tên khoa
                tableModel.addRow(new Object[]{id, className, departmentName});
            }

            // Cập nhật bảng bằng dữ liệu mới trong tableModel
            tableListClass.setModel(tableModel);
        } catch (SQLException e) {
            // Nếu có lỗi xảy ra trong quá trình truy vấn cơ sở dữ liệu, in ra lỗi
            e.printStackTrace();
        }
    }
    
     // Lấy danh sách khoa từ CSDL và thêm vào JComboBox
    private void loadDepartments() {
        departmentIdMap = new HashMap<>(); // Khởi tạo HashMap để lưu mã khoa và tên khoa
        // Query lấy danh sách khoa từ bảng 'department'
        String query = "SELECT department_id, department_name FROM department";  
        try (Statement statement = connection.createStatement(); // Tạo Statement để thực thi query
             ResultSet resultSet = statement.executeQuery(query)) { // Thực thi câu lệnh SQL và lấy kết quả
            // Lặp qua kết quả và thêm tên khoa vào JComboBox
            while (resultSet.next()) {
                int id = resultSet.getInt("department_id"); // Lấy mã khoa từ kết quả
                String departmentName = resultSet.getString("department_name"); // Lấy tên khoa từ kết quả
                departmentIdMap.put(id, departmentName);  // Lưu mã khoa và tên khoa vào HashMap
                cbDepartment.addItem(departmentName); // Thêm tên khoa vào JComboBox
            }
        } catch (SQLException e) {
            e.printStackTrace(); // In ra lỗi nếu có sự cố với truy vấn CSDL
        }
    }
    
     // Hàm thêm lớp
    private void addClass(String className, int departmentId) {
        try {
            // Query để thêm một lớp vào bảng 'class'
            String query = "INSERT INTO class (class_name, department_id) VALUES (?, ?)";
            PreparedStatement statement = connection.prepareStatement(query); // Tạo PreparedStatement để thực thi câu lệnh
            statement.setString(1, className); // Gán tên lớp vào vị trí đầu tiên trong câu lệnh
            statement.setInt(2, departmentId); // Gán mã khoa vào vị trí thứ hai
            statement.executeUpdate(); // Thực thi câu lệnh thêm lớp
        } catch (SQLException e) {
            e.printStackTrace(); // In ra lỗi nếu có sự cố khi thêm dữ liệu vào CSDL
        }
    }
// Lấy mã khoa từ HashMap dựa trên chỉ số chọn trong JComboBox
    
    private int getDepartmentId(int index) {
        // Lấy mã khoa từ HashMap dựa trên chỉ số chọn trong JComboBox
        return (int) departmentIdMap.keySet().toArray()[index]; // Trả về mã khoa tương ứng với chỉ số
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        tvSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableListClass = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        txtClassName = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        btnAdd = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        cbDepartment = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setAlwaysOnTop(true);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setText("Tìm kiếm");

        tvSearch.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        tvSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tvSearchActionPerformed(evt);
            }
        });

        btnSearch.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnSearch.setText("Tìm kiếm");
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setText("Danh sách lớp");

        tableListClass.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Mã lớp", "Tên lớp", "Khoa"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tableListClass.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableListClassMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableListClass);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setText("Tên lớp");

        txtClassName.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setText("Khoa");

        btnAdd.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnAdd.setText("Thêm");
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });

        btnEdit.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnEdit.setText("Sửa");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });

        btnDelete.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnDelete.setText("Xóa");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        cbDepartment.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cbDepartment.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Chọn khoa" }));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(135, 135, 135)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 444, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(54, 54, 54)
                        .addComponent(tvSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(72, 72, 72)
                        .addComponent(btnSearch))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(btnEdit)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(31, 31, 31)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtClassName, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(cbDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(124, 124, 124)
                                    .addComponent(btnAdd))))
                        .addComponent(btnDelete)))
                .addContainerGap(128, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tvSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch))
                .addGap(57, 57, 57)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtClassName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(btnAdd)
                    .addComponent(cbDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnEdit)
                .addGap(18, 18, 18)
                .addComponent(btnDelete)
                .addGap(63, 63, 63))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tvSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tvSearchActionPerformed

    }//GEN-LAST:event_tvSearchActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        // Hàm xử lý sự kiện khi nhấn nút Thêm
        // Lấy tên lớp từ JTextField tvName
        String className = txtClassName.getText();
        // Lấy chỉ số của khoa đã chọn trong JComboBox
        int departmentIndex = cbDepartment.getSelectedIndex();
        // Kiểm tra nếu người dùng vẫn chọn "Chọn khoa"
        if (departmentIndex == 0) {
            // Hiển thị thông báo yêu cầu người dùng chọn khoa
            JOptionPane.showMessageDialog(this, "Vui lòng chọn khoa.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return; // Dừng lại nếu chưa chọn khoa
        }
        
        // Lấy mã khoa từ HashMap dựa trên chỉ số chọn trong JComboBox
        int departmentId = getDepartmentId(departmentIndex);
        // Gọi hàm addClass() để thêm lớp vào cơ sở dữ liệu
        addClass(className, departmentId);
        // Tải lại danh sách lớp sau khi thêm
        loadClass();
        // Xóa nội dung trong JTextField tvName sau khi thêm lớp mới
        txtClassName.setText("");
        loadDepartments();

    }//GEN-LAST:event_btnAddActionPerformed

    
    private void editClass(int ClassId, String name, int departmentId) {
        try {
            // Query để cập nhật thông tin lớp
            String query = "UPDATE class SET class_name = ?, department_id = ? WHERE class_id = ?";
            PreparedStatement statement = connection.prepareStatement(query); // Tạo PreparedStatement để thực thi câu lệnh
            statement.setString(1, name); // Gán tên lớp vào vị trí đầu tiên
            statement.setInt(2, departmentId); // Gán mã khoa vào vị trí thứ hai
            statement.setInt(3, ClassId); // Gán mã lớp cần sửa
            statement.executeUpdate(); // Thực thi câu lệnh cập nhật thông tin lớp
        } catch (SQLException e) {
            e.printStackTrace(); // In ra lỗi nếu có sự cố khi sửa thông tin lớp
        }
    }
    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
       // Hàm xử lý sự kiện khi nhấn nút Sửa
         // Lấy dòng được chọn trong bảng
        int selectedRow = tableListClass.getSelectedRow();
        // Kiểm tra nếu có dòng nào được chọn
        if (selectedRow >= 0) {
            // Lấy mã lớp từ cột 0 (Mã lớp) trong bảng
            int id = (int) tableModel.getValueAt(selectedRow, 0);
            // Lấy tên lớp từ JTextField tvName
            String name = txtClassName.getText();
            // Lấy chỉ số của khoa đã chọn trong JComboBox
            int departmentIndex = cbDepartment.getSelectedIndex();
            // Kiểm tra nếu người dùng vẫn chọn "Chọn khoa"
            if (departmentIndex == 0) {
                // Hiển thị thông báo yêu cầu người dùng chọn khoa
                JOptionPane.showMessageDialog(this, "Vui lòng chọn khoa.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return; // Dừng lại nếu chưa chọn khoa
            }
            // Lấy mã khoa từ HashMap dựa trên chỉ số chọn trong JComboBox
            int departmentId = getDepartmentId(departmentIndex);
            // Gọi hàm editClass() để cập nhật thông tin lớp trong cơ sở dữ liệu
            editClass(id, name, departmentId);
            // Tải lại danh sách lớp sau khi cập nhật
            loadClass();
            // Xóa nội dung trong JTextField tvName sau khi sửa thông tin lớp
            txtClassName.setText("");
        }

    }//GEN-LAST:event_btnEditActionPerformed

    
    private void removeClass(int id) {
        try {
            // Query để xóa một lớp theo mã lớp
            String query = "DELETE FROM class WHERE class_id = ?";
            PreparedStatement statement = connection.prepareStatement(query); // Tạo PreparedStatement để thực thi câu lệnh
            statement.setInt(1, id); // Gán mã lớp cần xóa
            statement.executeUpdate(); // Thực thi câu lệnh xóa lớp
        } catch (SQLException e) {
            e.printStackTrace(); // In ra lỗi nếu có sự cố khi xóa dữ liệu trong CSDL
        }
    }
    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        // Hàm xử lý sự kiện khi nhấn nút Xóa
        // Lấy dòng được chọn trong bảng
        int selectedRow = tableListClass.getSelectedRow();
        // Kiểm tra nếu có dòng được chọn
        if (selectedRow >= 0) {
            // Lấy mã lớp từ cột 0 (Mã lớp) trong bảng
            int id = (int) tableModel.getValueAt(selectedRow, 0);
            // Gọi hàm để xóa lớp có mã id từ cơ sở dữ liệu
            removeClass(id);
            // Tải lại danh sách lớp sau khi xóa
            loadClass();
            // Xóa nội dung trong JTextField tvName sau khi thêm lớp mới
            txtClassName.setText("");
            // tải lại danh sách khoa
            loadDepartments();
        }

    }//GEN-LAST:event_btnDeleteActionPerformed

    private void searchClass(String name) {
        try {
            tableModel.setRowCount(0); // Reset bảng trước khi thêm dữ liệu mới
            // Query để tìm kiếm lớp theo tên lớp hoặc tên khoa
            String query = "SELECT class.class_id, class.class_name, department.department_name " +
                           "FROM class " +
                           "INNER JOIN department ON class.department_id = department.department_id " +
                           "WHERE class.class_name LIKE ? OR department.department_name LIKE ?";
            // Tạo PreparedStatement để thực thi câu lệnh
            PreparedStatement statement = connection.prepareStatement(query);
            // Sử dụng ký tự '%' để tìm kiếm tên lớp và tên khoa gần giống
            statement.setString(1, "%" + name + "%"); // Tìm kiếm tên lớp
            statement.setString(2, "%" + name + "%"); // Tìm kiếm tên khoa
            ResultSet resultSet = statement.executeQuery(); // Thực thi câu lệnh và lấy kết quả
            // Duyệt qua kết quả và thêm vào bảng
            while (resultSet.next()) {
                int id = resultSet.getInt("class_id"); // Lấy mã lớp
                String className = resultSet.getString("class_name"); // Lấy tên lớp
                String departmentName = resultSet.getString("department_name"); // Lấy tên khoa
                // Thêm dòng kết quả vào bảng
                tableModel.addRow(new Object[]{id, className, departmentName});
            }
        } catch (SQLException e) {
            e.printStackTrace(); // In ra lỗi nếu có sự cố khi tìm kiếm dữ liệu trong CSDL
        }
    }
    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
       // Hàm xử lý sự kiện khi nhấn nút Tìm kiếm
        // Lấy nội dung tìm kiếm từ JTextField và chuyển về chữ thường để tìm kiếm không phân biệt chữ hoa/thường
        String searchName = tvSearch.getText().toLowerCase();
        // Gọi hàm searchClass() để thực hiện tìm kiếm lớp theo tên
        searchClass(searchName);

    }//GEN-LAST:event_btnSearchActionPerformed

    private void tableListClassMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableListClassMouseClicked
     // Lấy dòng được chọn trong bảng
        int selectedRow = tableListClass.getSelectedRow();
        // Kiểm tra nếu có dòng nào được chọn
        if (selectedRow >= 0) {
            // Lấy tên lớp từ cột 2 (Tên lớp)
            String className = tableListClass.getValueAt(selectedRow, 1).toString();
            txtClassName.setText(className); // Điền tên lớp vào JTextField tvName
            // Lấy mã khoa từ cột 3 (Khoa)
            String departmentName = tableListClass.getValueAt(selectedRow, 2).toString();
            // Cập nhật JComboBox để chọn khoa đúng
            for (int i = 0; i < cbDepartment.getItemCount(); i++) {
                if (cbDepartment.getItemAt(i).equals(departmentName)) {
                    cbDepartment.setSelectedIndex(i); // Chọn khoa trong JComboBox
                    break;
                }
            }
        }
    }//GEN-LAST:event_tableListClassMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ManHinhLop.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ManHinhLop.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ManHinhLop.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ManHinhLop.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
       java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ManHinhLop().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnSearch;
    private javax.swing.JComboBox<String> cbDepartment;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tableListClass;
    private javax.swing.JTextField tvSearch;
    private javax.swing.JTextField txtClassName;
    // End of variables declaration//GEN-END:variables
}
