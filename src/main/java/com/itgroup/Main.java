package com.itgroup;

import com.itgroup.bean.Unit;
import com.itgroup.dao.UnitDao;
import com.itgroup.dao.UnitDaoImpl;
import com.itgroup.util.DbUtil;

import java.util.List;
import java.util.Scanner;

import java.sql.*;

// CREATE USER sabaha IDENTIFIED BY oracle DEFAULT TABLESPACE users TEMPORARY TABLESPACE temp;
//GRANT connect, resource TO sabaha;
//ALTER USER sabaha ACCOUNT UNLOCK;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose Choose Menu");
        System.out.println("0. View All Units" + "\t" + "1. View Unit by ID" + "\t" + "2. Add Unit" + "\t" + "3. Update Unit" + "\t" + "4. Delete Unit" + "\t" + "5. View Unit Total" + "\t" + "6. Close Menu");
        int menu = scanner.nextInt();
        UnitDao dao = new UnitDaoImpl();
        switch(menu){
            case 0:
                List<Unit> allUnits = dao.getAllUnits();
                if (allUnits.isEmpty()){
                    System.out.println("No units found");
                }else{
                    System.out.println("Code\tFaction\tName\tType\tSize\tFlying\tRanged\tEntity\tHpPerEntity\tArmour\tLeadership\tMelee Attack\tMelee Defense\tSpeed\tWeapon Strength Base\tWeapon Strength AP\tRanged Weapon Strength Base\tRanged Weapon Strength AP\tCharge Bonus");
                    System.out.println("----------------------------------------------------------------");
                    for(Unit unit : allUnits){
                        System.out.println(unit);
                    }
                }
                break;
            case 1:
                System.out.println("Enter the Unit Code: ");
                String codeToFind =scanner.next();
                Unit foundUnit = dao.getUnitByCode(codeToFind);
                if (foundUnit != null){
                    System.out.println("Code\tFaction\tName\tType\tSize\tFlying\tRanged\tEntity\tHpPerEntity\tArmour\tLeadership\tMelee Attack\tMelee Defense\tSpeed\tWeapon Strength Base\tWeapon Strength AP\tRanged Weapon Strength Base\tRanged Weapon Strength AP\tCharge Bonus");
                    System.out.println("----------------------------------------------------------------");
                    System.out.println(foundUnit);
                }else{
                    System.out.println("Error. Unit not found");
                }
                break;
            case 2:
                Unit newUnit = new Unit();
                Scanner scan = new Scanner(System.in);

                System.out.println("Adding New Unit");
                System.out.println("---------------");

                System.out.println("Unit Code: ");
                String unit_code = scan.next();
                System.out.println("Unit Faction: ");
                String faction_id = scan.next();
                System.out.println("Unit Name: ");
                String unit_name = scan.next();
                System.out.println("Unit Type: ");
                String type_id = scan.next();
                System.out.println("Unit Size: ");
                String unit_size = scan.next();
                System.out.println("Unit Flying(1 true): ");
                int is_flying = scan.nextInt();
                System.out.println("Unit Ranged(1 true): ");
                int is_ranged = scan.nextInt();
                System.out.println("Unit Entity Count: ");
                int entity_count = scan.nextInt();
                System.out.println("Unit HP Per Entity: ");
                int hp_per_entity = scan.nextInt();
                System.out.println("Unit Armour: ");
                int armour = scan.nextInt();
                System.out.println("Unit Leadership: ");
                int leadership = scan.nextInt();
                System.out.println("Unit Melee Attack: ");
                int melee_attack = scan.nextInt();
                System.out.println("Unit Melee Defense: ");
                int melee_defense = scan.nextInt();
                System.out.println("Unit Speed: ");
                int speed = scan.nextInt();
                System.out.println("Unit Weapon Strength Base: ");
                int weapon_strength_base = scan.nextInt();
                System.out.println("Unit Weapon Strength AP: ");
                int weapon_strength_ap = scan.nextInt();
                System.out.println("Unit Ranged Weapon Strength Base: ");
                int ranged_weapon_strength_base = scan.nextInt();
                System.out.println("Unit Ranged Weapon Strength AP: ");
                int ranged_weapon_strength_ap = scan.nextInt();
                System.out.println("Unit Charge Bonus: ");
                int charge_bonus = scan.nextInt();

                newUnit.setUnit_code(unit_code);
                newUnit.setFaction_id(faction_id);
                newUnit.setUnit_name(unit_name);
                newUnit.setType_id(type_id);
                newUnit.setUnit_size(unit_size);
                newUnit.setIs_flying(is_flying);
                newUnit.setIs_ranged(is_ranged);
                newUnit.setEntity_count(entity_count);
                newUnit.setHp_per_entity(hp_per_entity);
                newUnit.setArmour(armour);
                newUnit.setLeadership(leadership);
                newUnit.setMelee_attack(melee_attack);
                newUnit.setMelee_defense(melee_defense);
                newUnit.setSpeed(speed);
                newUnit.setWeapon_strength_base(weapon_strength_base);
                newUnit.setWeapon_strength_ap(weapon_strength_ap);
                newUnit.setRanged_weapon_strength_base(ranged_weapon_strength_base);
                newUnit.setRanged_weapon_strength_ap(ranged_weapon_strength_ap);
                newUnit.setCharge_bonus(charge_bonus);

                try{
                    Boolean success = dao.addUnit(newUnit);
                    if(success){
                        System.out.println("New Unit Added");
                    }else{
                        System.out.println("Error: Unit Addition Failure");
                    }
                }catch (Exception e){
                    System.out.println("Error: " + e.getMessage());
                    e.printStackTrace();
                }

                //print out state message
                //call dao method


                break;
            case 3:
                scan = new Scanner(System.in);
                System.out.println("Update Unit Data");
                System.out.println("________________");
                System.out.println("Enter target Unit Code: ");
                String targetCode = scanner.next();
                //1. fetch unit info from the database. This is possible because I already wrote getUnitByCode
                Unit unitToUpdate = dao.getUnitByCode(targetCode);

                if (unitToUpdate == null){
                    System.out.println("Error: Unit Code " + targetCode + " not found");
                    break;
                }
                System.out.println("Choose Stat to Update for " + unitToUpdate.getUnit_name());
                System.out.println("0: Unit Code\n1: Faction\n2: Name \n3: Type\n4: Size\n5: Flying\n6: Ranged\n7: Entity Count\n8: HP per Entity\n9: Armour\n10: Leadership\n11: Melee Attack\n12: Melee Defense\n13: Speed\n14: Weapon Strength Base\n15: Weapon Strength AP\n16: Ranged Weapon Strength Base\n17: Ranged Weapon Strength  AP\n18: Charge Bonus");
                int statChoice = scan.nextInt();
                scanner.nextLine();
                //2. Modify
                switch(statChoice){
                    case 1:
                        System.out.println("Enter New Faction: ");
                        String newFaction = scanner.nextLine();
                        unitToUpdate.setFaction_id(newFaction);
                        break;
                    case 2:
                        System.out.println("Enter New Name: ");
                        String newName = scanner.nextLine();
                        unitToUpdate.setUnit_name(newName);
                        break;
                    case 3:
                        System.out.println("Enter New Type: ");
                        String newType = scanner.nextLine();
                        unitToUpdate.setType_id(newType);
                        break;
                    case 4:
                        System.out.println("Enter New Size: ");
                        String newSize = scanner.nextLine();
                        unitToUpdate.setUnit_size(newSize);
                        break;
                    case 5:
                        System.out.println("Enter New Flying: ");
                        int newFly = scanner.nextInt();
                        unitToUpdate.setIs_flying(newFly);
                        break;
                    case 6:
                        System.out.println("Enter New Ranged: ");
                        int newRanged = scanner.nextInt();
                        unitToUpdate.setIs_ranged(newRanged);
                        break;
                    case 7:
                        System.out.println("Enter New Entity Count: ");
                        int newEntity = scanner.nextInt();
                        unitToUpdate.setEntity_count(newEntity);
                        break;
                    case 8:
                        System.out.println("Enter New HP per Entity: ");
                        int newHpEntity = scanner.nextInt();
                        unitToUpdate.setHp_per_entity(newHpEntity);
                        break;
                    case 9:
                        System.out.println("Enter New Armour: ");
                        int newArmour = scanner.nextInt();
                        unitToUpdate.setArmour(newArmour);
                        break;
                    case 10:
                        System.out.println("Enter New Leadership: ");
                        int newLeadership = scanner.nextInt();
                        unitToUpdate.setLeadership(newLeadership);
                        break;
                    case 11:
                        System.out.println("Enter New Melee Attack: ");
                        int newMeleeAttack = scanner.nextInt();
                        unitToUpdate.setMelee_attack(newMeleeAttack);
                        break;
                    case 12:
                        System.out.println("Enter New Melee Defense: ");
                        int newMeleeDefense = scanner.nextInt();
                        unitToUpdate.setMelee_defense(newMeleeDefense);
                        break;
                    case 13:
                        System.out.println("Enter New Speed: ");
                        int newSpeed = scanner.nextInt();
                        unitToUpdate.setSpeed(newSpeed);
                        break;
                    case 14:
                        System.out.println("Enter New Base Weapon Strength: ");
                        int newWeaponStrengthB = scanner.nextInt();
                        unitToUpdate.setWeapon_strength_base(newWeaponStrengthB);
                        break;
                    case 15:
                        System.out.println("Enter New Armour Piercing Weapon Strength: ");
                        int newWeaponStrengthAP = scanner.nextInt();
                        unitToUpdate.setWeapon_strength_ap(newWeaponStrengthAP);
                        break;
                    case 16:
                        System.out.println("Enter New Ranged Base Weapon Strength: ");
                        int newRangedWeaponBase = scanner.nextInt();
                        unitToUpdate.setRanged_weapon_strength_base(newRangedWeaponBase);
                        break;
                    case 17:
                        System.out.println("Enter New Ranged Armour Piercing Weapon Strength: ");
                        int newRangedWeaponAP = scanner.nextInt();
                        unitToUpdate.setRanged_weapon_strength_ap(newRangedWeaponAP);
                        break;
                    case 18:
                        System.out.println("Enter New Charge Bonus: ");
                        int newChargeBonus = scanner.nextInt();
                        unitToUpdate.setCharge_bonus(newChargeBonus);
                        break;
                    default:
                        System.out.println("Invalid Choice");
                        break;
                }
                //3. Now let's UPDATE the database by passing the modified object
                boolean success = dao.updateUnit(unitToUpdate);
                if (success) {
                    System.out.println("Unit updated successfully!");
                } else {
                    System.out.println("Error: Failed to update the unit.");
                }
                break;
            case 4:
                scan = new Scanner(System.in);
                System.out.println("Delete Unit from Data");
                System.out.println("________________");
                System.out.println("Enter target Unit Code: ");
                String deleteCode = scan.next();
                //1. fetch unit info from the database. This is possible because I already wrote getUnitByCode
                boolean deletionSuccess = dao.deleteUnit(deleteCode);
                if (deletionSuccess){
                    System.out.println(deleteCode + " successfully deleted");
                }else{
                    System.out.println("Deletion Error");
                }
                break;
            case 5:
                System.out.println("Total Units: " + dao.getUnitCount());
                break;
            case 6:
                System.out.println("Menu Closed");
                break;
        }
    }
}