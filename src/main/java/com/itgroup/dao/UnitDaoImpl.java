package com.itgroup.dao;
import com.itgroup.bean.Unit;
import com.itgroup.util.DbUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UnitDaoImpl implements UnitDao{
    private Scanner scan = null;

    @Override //done
    public Boolean addUnit(Unit newUnit) { //the newUnit is from Main
        /*
        0. Declare String SQL line
        1. Get connection
        2. Create pstmt with insert sql
        3. create scanner object to take in user input
        4. execute update
        5. 4 returns int, so use this to print different messages
        6. close resources
         */
        String sql = "insert into tww3_units (unit_code, faction_id, unit_name, type_id, unit_size, is_flying, is_ranged, entity_count, hp_per_entity, armour, leadership, melee_attack, melee_defense, speed, weapon_strength_base, weapon_strength_ap, ranged_weapon_strength_base, ranged_weapon_strength_ap, charge_bonus)";
        sql += " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        int cnt = -1;

        try(Connection conn = DbUtil.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql)){
            //Here, I need to give the placeholders value
            pstmt.setString(1,newUnit.getUnit_code());
            pstmt.setString(2,newUnit.getFaction_id());
            pstmt.setString(3,newUnit.getUnit_name());
            pstmt.setString(4,newUnit.getType_id());
            pstmt.setString(5,newUnit.getUnit_size());
            pstmt.setInt(6,newUnit.getIs_flying());
            pstmt.setInt(7,newUnit.getIs_ranged());
            pstmt.setInt(8,newUnit.getEntity_count());
            pstmt.setInt(9,newUnit.getHp_per_entity());
            pstmt.setInt(10,newUnit.getArmour());
            pstmt.setInt(11,newUnit.getLeadership());
            pstmt.setInt(12,newUnit.getMelee_attack());
            pstmt.setInt(13,newUnit.getMelee_defense());
            pstmt.setInt(14,newUnit.getSpeed());
            pstmt.setInt(15,newUnit.getWeapon_strength_base());
            pstmt.setInt(16,newUnit.getWeapon_strength_ap());
            pstmt.setInt(17,newUnit.getRanged_weapon_strength_base());
            pstmt.setInt(18,newUnit.getRanged_weapon_strength_ap());
            pstmt.setInt(19,newUnit.getCharge_bonus());

            //now that we've replaced the placeholders, let's executeupdate

            cnt = pstmt.executeUpdate();
            conn.commit();

        }catch(SQLException e){
            e.printStackTrace();
        }
        return cnt > 0;
    }

    @Override //done
    public Unit getUnitByCode(String unit_code) {
        /*
        1. Get connection
        2. Create pstmt with insert sql select,where unit_code=?
        3. set unit_code parameter
        4. execute update, get resultset
        5. create new unit object from rs data
        6. close resources
        7. return the product object
         */
        String sql = "Select * from tww3_units where unit_code = ?";
        Unit unit = null;

        try(Connection conn = DbUtil.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            //set the placeholder value
            pstmt.setString(1, unit_code);
            try(ResultSet rs = pstmt.executeQuery()){
                if(rs.next()){
                    unit = new Unit(); //Create object is here because we only want it to do so when there is a match
                    unit.setUnit_code(rs.getString("unit_code"));
                    unit.setFaction_id(rs.getString("faction_id"));
                    unit.setUnit_name(rs.getString("unit_name"));
                    unit.setType_id(rs.getString("type_id"));
                    unit.setUnit_size(rs.getString("unit_size"));
                    unit.setIs_flying(rs.getInt("is_flying"));
                    unit.setIs_ranged(rs.getInt("is_ranged"));
                    unit.setEntity_count(rs.getInt("entity_count"));
                    unit.setHp_per_entity(rs.getInt("hp_per_entity"));
                    unit.setArmour(rs.getInt("armour"));
                    unit.setLeadership(rs.getInt("leadership"));
                    unit.setMelee_attack(rs.getInt("melee_attack"));
                    unit.setMelee_defense(rs.getInt("melee_defense"));
                    unit.setSpeed(rs.getInt("speed"));
                    unit.setWeapon_strength_base(rs.getInt("weapon_strength_base"));
                    unit.setWeapon_strength_ap(rs.getInt("weapon_strength_ap"));
                    unit.setRanged_weapon_strength_base(rs.getInt("ranged_weapon_strength_base"));
                    unit.setRanged_weapon_strength_ap(rs.getInt("ranged_weapon_strength_ap"));
                    unit.setCharge_bonus(rs.getInt("charge_bonus"));
                }
            }
        }catch (SQLException e){
        e.printStackTrace();
    }
        return unit; //this should now be populated unless not found
    }

    @Override //done
    public List<Unit> getAllUnits() {
        /*
        0. initialize a list. this is the basket to hold data in
        1. Create pstmt with select sql select *
        2. Get connection
        3. execute query, get resultset
        4. create new list object from rs data
        5. close resources
        6. populate the list with for loop
        6. return the List
         */

        List<Unit> units = new ArrayList<>(); //0
        String sql = "Select * from tww3_units"; //1
        try(Connection conn = DbUtil.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery()){
            while(rs.next()){
                Unit unit = new Unit();
                unit.setUnit_code(rs.getString("unit_code"));
                unit.setFaction_id(rs.getString("faction_id"));
                unit.setUnit_name(rs.getString("unit_name"));
                unit.setType_id(rs.getString("type_id"));
                unit.setUnit_size(rs.getString("unit_size"));
                unit.setIs_flying(rs.getInt("is_flying"));
                unit.setIs_ranged(rs.getInt("is_ranged"));
                unit.setEntity_count(rs.getInt("entity_count"));
                unit.setHp_per_entity(rs.getInt("hp_per_entity"));
                unit.setArmour(rs.getInt("armour"));
                unit.setLeadership(rs.getInt("leadership"));
                unit.setMelee_attack(rs.getInt("melee_attack"));
                unit.setMelee_defense(rs.getInt("melee_defense"));
                unit.setSpeed(rs.getInt("speed"));
                unit.setWeapon_strength_base(rs.getInt("weapon_strength_base"));
                unit.setWeapon_strength_ap(rs.getInt("weapon_strength_ap"));
                unit.setRanged_weapon_strength_base(rs.getInt("ranged_weapon_strength_base"));
                unit.setRanged_weapon_strength_ap(rs.getInt("ranged_weapon_strength_ap"));
                unit.setCharge_bonus(rs.getInt("charge_bonus"));
                units.add(unit);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return units;
    }

    @Override //done
    public boolean updateUnit(Unit unitToUpdate) {
        String sql = "UPDATE tww3_units SET faction_id = ?, unit_name = ?, type_id = ?, unit_size = ?, is_flying = ?, is_ranged = ?, entity_count = ?, hp_per_entity = ?, armour = ?, leadership = ?, melee_attack = ?, melee_defense = ?, speed = ?, weapon_strength_base = ?, weapon_strength_ap = ?, ranged_weapon_strength_base = ?, ranged_weapon_strength_ap = ?, charge_bonus = ? WHERE unit_code = ?";
        int cnt = -1;

        try(Connection conn = DbUtil.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            //Here, I need to give the placeholders value, which should be coming from Main
            pstmt.setString(1,unitToUpdate.getFaction_id());
            pstmt.setString(2,unitToUpdate.getUnit_name());
            pstmt.setString(3,unitToUpdate.getType_id());
            pstmt.setString(4,unitToUpdate.getUnit_size());
            pstmt.setInt(5,unitToUpdate.getIs_flying());
            pstmt.setInt(6,unitToUpdate.getIs_ranged());
            pstmt.setInt(7,unitToUpdate.getEntity_count());
            pstmt.setInt(8,unitToUpdate.getHp_per_entity());
            pstmt.setInt(9,unitToUpdate.getArmour());
            pstmt.setInt(10,unitToUpdate.getLeadership());
            pstmt.setInt(11,unitToUpdate.getMelee_attack());
            pstmt.setInt(12,unitToUpdate.getMelee_defense());
            pstmt.setInt(13,unitToUpdate.getSpeed());
            pstmt.setInt(14,unitToUpdate.getWeapon_strength_base());
            pstmt.setInt(15,unitToUpdate.getWeapon_strength_ap());
            pstmt.setInt(16,unitToUpdate.getRanged_weapon_strength_base());
            pstmt.setInt(17,unitToUpdate.getRanged_weapon_strength_ap());
            pstmt.setInt(18,unitToUpdate.getCharge_bonus());
            pstmt.setString(19,unitToUpdate.getUnit_code());

            //now that we've replaced the placeholders, let's executeupdate

            cnt = pstmt.executeUpdate();
            conn.commit();

        }catch(SQLException e){
            e.printStackTrace();
        }
        return cnt > 0;
    }

    @Override //done!
    public boolean deleteUnit(String unit_code) {
        String sql = "delete from tww3_units where unit_code = ?";
        int cnt = -1;
        try(Connection conn = DbUtil.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){

            pstmt.setString(1,unit_code);
            cnt = pstmt.executeUpdate();
            conn.commit();

        }catch (SQLException e){
            e.printStackTrace();
        }
        return cnt > 0;
    }

    @Override //done
    public int getUnitCount() {
        String sql = "SELECT COUNT(*) FROM tww3_units";
        int count = 0;
        try (Connection conn = DbUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return count;
    }
}
