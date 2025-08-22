package com.itgroup.dao;
import com.itgroup.bean.Unit;

import java.util.List;
//this is step 2. Here we create DAO Interface. This dictates what needs to be done. first of all, import the dependencies

public interface UnitDao{
    Boolean addUnit(Unit unit);
    Unit getUnitByCode(String unit_code);
    List<Unit> getAllUnits();
    boolean updateUnit(Unit unit);
    boolean deleteUnit(String unit_code);
    int getUnitCount();

}
