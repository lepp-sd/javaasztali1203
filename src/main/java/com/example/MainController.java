package com.example;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import java.util.List;
import java.util.ArrayList;

public class MainController {


    @FXML
    private TableColumn<Employee, String> cityCol;

    @FXML
    private TableView<Employee> employeeTable;

    @FXML
    private TableColumn<Employee, Integer> idCol;

    @FXML
    private TableColumn<Employee, String> nameCol;

    @FXML
    private TableColumn<Employee, Integer> salaryCol;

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
