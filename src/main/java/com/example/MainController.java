package com.example;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import java.util.List;
import java.util.ArrayList;
import javafx.scene.control.TextField;

public class MainController {


    @FXML
    private TableColumn<Employee, String> cityCol;

    
    @FXML
    private TextField cityField;

        @FXML
    private TextField idField;

        @FXML
    private TextField nameField;

        @FXML
    private TextField salaryField;

    @FXML
    private TableView<Employee> employeeTable;

    @FXML
    private TableColumn<Employee, Integer> idCol;

    @FXML
    private TableColumn<Employee, String> nameCol;

    @FXML
    private TableColumn<Employee, Integer> salaryCol;

    @FXML
    void onClickAddButton(ActionEvent event) {
        Employee emp = new Employee();
        emp.setId(Integer.parseInt(idField.getText()));
        emp.setName(nameField.getText());
        emp.setCity(cityField.getText());
        emp.setSalary(Integer.parseInt(salaryField.getText()));
        
        employeeTable.getItems().add(emp);
        clearFields();
        
    }


    void clearFields(){
        
        idField.clear();
        nameField.clear();
        cityField.clear();
        salaryField.clear();
    }

    @FXML 
    void initialize(){
        System.out.println("Mukodik");

        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        cityCol.setCellValueFactory(new PropertyValueFactory<>("city"));
        salaryCol.setCellValueFactory(new PropertyValueFactory<>("salary"));

        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee(1, "John Doe", "New York", 50000));
        employeeList.add(new Employee(2, "Jane Smith", "Los Angeles", 60000));
        employeeList.add(new Employee(3, "Mike Johnson", "Chicago", 55000));

        employeeTable.getItems().addAll(employeeList);
        

    }
}
