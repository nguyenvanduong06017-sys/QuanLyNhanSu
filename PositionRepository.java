/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import java.util.ArrayList;
import java.util.List;
import model.Position;

/**
 *
 * @author Admin
 */
public class PositionRepository {
    private List<Position> listPosition = new ArrayList();
    public PositionRepository(){
    listPosition.add(new Position("CV01", "Developer",  2000000.0));
    listPosition.add(new Position("CV02", "Tester",  3000000.0));
    listPosition.add(new Position("CV03", "Manager",  4000000.0));
   }
}
