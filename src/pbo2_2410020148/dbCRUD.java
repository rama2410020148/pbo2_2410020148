/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo2_2410020148;

import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import java.util.Date;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

/**
 *
 * @author Hp
 */
public class dbCRUD {
String jdbcUrl ="jdbc:mysql://localhost:3306/uaspbo";
    String username="root";
    String password="";
    
    public dbCRUD(){}
    
    public dbCRUD(String url, String user, String pass){      
        
        
        try (Connection Koneksi = DriverManager.getConnection(url, user, pass)) {        
            
            
            Driver mysqldriver = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(mysqldriver);
            
            
            System.out.println("Berhasil");
        } catch (SQLException error) {
            System.err.println(error.toString());
        }
    }
    
    public Connection getKoneksi() throws SQLException{
        try {
            Driver mysqldriver = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(mysqldriver); 
            
        } catch (SQLException error) {
            System.err.println(error.toString());
        }
        
        return DriverManager.getConnection(this.jdbcUrl, this.username, this.password);
    }
    
    public boolean duplicateKey(String table, String PrimaryKey, String value) {
        boolean hasil=false;
        
        try {
            Statement sts = getKoneksi().createStatement();
            ResultSet rs = sts.executeQuery("SELECT*FROM "+table+" WHERE "+PrimaryKey+" ='"+value+"'");
            
            hasil = rs.next();
            
            rs.close();
            sts.close();
            getKoneksi().close();
        } catch (Exception e) {
            System.err.println(e.toString());
        }
        
        return hasil;
    }
    
    public void SimpanDinamis(String Table,String[] fields,String[] isi ){
        
        try {
            String SQL ="INSERT INTO "+Table+" "+DapatkanFields(fields)+" VALUES "+DapatkanValue(isi)+"";
            Statement perintah = getKoneksi().createStatement();
            perintah.executeUpdate(SQL);
            perintah.close();
            getKoneksi().close();  
            JOptionPane.showMessageDialog(null,"Data Berhasil Disimpan");
        } catch (Exception e) {
            System.out.println(e.toString());
        }
    }
    
    public String DapatkanValue(String[] fields){
        String hasil="";
        int index =fields.length-1;
        try {
            for (int i = 0; i < fields.length; i++) {
                
                if (i==index){
                    
                    hasil=hasil+"'"+fields[i]+"'";
                }else{
                    hasil = hasil +"'"+ fields[i]+"'" +",";
                }
            }
        } catch (Exception e) {
            System.out.println(e.toString());
        }
        
        return "("+hasil+")";
    }
    
    public String DapatkanFields(String[] fields){
        String hasil="";
        int index =fields.length-1;
        try {
            for (int i = 0; i < fields.length; i++) {
                
                if (i==index){
                    
                    hasil=hasil+fields[i];
                }else{
                    hasil = hasil + fields[i]+",";
                }
            }
        } catch (Exception e) {
            System.out.println(e.toString());
        }
        
        return "("+hasil+")";
    }
    
    public void HapusDinamis(String Table,String PrimaryKey,String isiPrimary){
        try {
            String SQLHapus = "DELETE FROM "+Table+" WHERE "+PrimaryKey+"='"+isiPrimary+"'";
            Statement perintah = getKoneksi().createStatement();
            perintah.executeUpdate(SQLHapus);
            perintah.close();
            getKoneksi().close();  
            JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus");
        } catch (Exception e) {
            System.out.println(e.toString());
        }
    }
    
    public String gabungFieldValue (String[] field, String[] isi){
        String hasil = "";
        int index = field.length-1;
        try {
            for (int i = 0; i < field.length; i++) {
                if (i==index){
                    hasil=hasil+field[i]+"='"+isi[i]+"'";
                } else {
                    hasil=hasil+field[i]+"='"+isi[i]+"',";
                }
            }
        } catch (Exception e) {
            System.out.println(e.toString());
        }
        
        return hasil;
    }
    
    public void ubahDinamis(String tabel, String[] field, String[] isi, String Primary, String isiPrimary){
        try{
            String SQLUbah ="UPDATE "+tabel+" SET "+gabungFieldValue(field, isi)+" WHERE "+Primary+"='"+isiPrimary+"'";
            Statement perintah = getKoneksi().createStatement();
            perintah.executeUpdate(SQLUbah);
            perintah.close();
            getKoneksi().close();  
            JOptionPane.showMessageDialog(null, "Data Berhasil diubah");
        }catch (Exception e) {
            System.out.println(e.toString());
        }
    }
    
    public void setJudulTabel(JTable Tabelnya,String[] JudulKolomnya){
        try {
            DefaultTableModel modelnya = new DefaultTableModel();
            Tabelnya.setModel(modelnya);
            for (int i = 0; i < JudulKolomnya.length; i++) {
                modelnya.addColumn(JudulKolomnya[i]);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
    }
    
    public void setLebarKolom(JTable tabelnya,int[] JudulKolom){
        try {
            TableColumn Kolomnya = new TableColumn();
            for (int i = 0; i < JudulKolom.length; i++) {
                Kolomnya = tabelnya.getColumnModel().getColumn(i);
                Kolomnya.setPreferredWidth(JudulKolom[i]);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
    }
    
    }
    
    public Object[][] isiTabel(String SQL, int jumlah){
      Object[][] data =null;
      try {
         Statement perintah = getKoneksi().createStatement();
         ResultSet dataset = perintah.executeQuery(SQL);
         dataset.last();
         int baris = dataset.getRow();
         dataset.beforeFirst();
         int j =0;
         
         data = new Object[baris][jumlah];
         
         while (dataset.next()){
             for (int i = 0; i < jumlah; i++) {
                 data[j][i]=dataset.getString(i+1);
             }
             j++;
         }
         
      } catch (Exception e) {
      }
      
      return data;
    }
  
    public void tampilTabel(JTable Tabelnya, String SQL, String[] Judul){
      try {
        Tabelnya.setModel(new DefaultTableModel(isiTabel(SQL,Judul.length), Judul));
      } catch (Exception e) {
          System.out.println(e.toString());
      }
    }
   
//    public void SimpanTes(String[]field,String[] values) {
//        try {
//            if (duplicateKey("DVD","KodeDVD",field[0])){
//                JOptionPane.showMessageDialog(null, "Kode DVD sudah Terdaftar");
//            } else {
//                String SQL ="INSERT INTO DVD ("+getMyField(field)+") VALUES ("+getMyParams (field.length)+")";
//                PreparedStatement simpan = getKoneksi().prepareStatement(SQL);
//                    for (int i = 0; i < field.length; i++) {
//                        simpan.setString(i+1,values[i]);
//                    }
//                    simpan.executeUpdate();
//                    System.out.println("Data Behasil Disimpan");
//                    simpan.close();
//                    getKoneksi().close();
//            } 
//        } catch (Exception e) {
//            System.out.println(e.toString());
//        }
//    }
    
    public String getMyParams(int jumlah){
        String hasil="";
        int index=jumlah-1;
        try {
            for (int i = 0; i < jumlah; i++) {
                if (i==index) {
                    hasil=hasil+"?";
                } else{
                    hasil=hasil+"?"+",";
                }
            }
        } catch (Exception e) {
            
        }
        return hasil;
    }
    
   }
