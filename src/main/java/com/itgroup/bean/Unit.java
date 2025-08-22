package com.itgroup.bean;

// This is step 1. I create the bean, which is a direct reflection of the table I want to interact with.
// after declaring the variables, create getters, setters, constructor and tostring
public class Unit {
    private String unit_code;
    private String faction_id;
    private String unit_name;
    private String type_id;
    private String unit_size;
    private int is_flying;
    private int is_ranged;
    private int entity_count;
    private int hp_per_entity;
    private int armour;
    private int leadership;
    private int melee_attack;
    private int melee_defense;
    private int speed;
    private int weapon_strength_base;
    private int weapon_strength_ap;
    private int ranged_weapon_strength_base;
    private int ranged_weapon_strength_ap;
    private int charge_bonus;

    public String getUnit_code() {
        return unit_code;
    }

    public void setUnit_code(String unit_code) {
        this.unit_code = unit_code;
    }

    public String getFaction_id() {
        return faction_id;
    }

    public void setFaction_id(String faction_id) {
        this.faction_id = faction_id;
    }

    public String getUnit_name() {
        return unit_name;
    }

    public void setUnit_name(String unit_name) {
        this.unit_name = unit_name;
    }

    public String getType_id() {
        return type_id;
    }

    public void setType_id(String type_id) {
        this.type_id = type_id;
    }

    public String getUnit_size() {
        return unit_size;
    }

    public void setUnit_size(String unit_size) {
        this.unit_size = unit_size;
    }

    public int getIs_flying() {
        return is_flying;
    }

    public void setIs_flying(int is_flying) {
        this.is_flying = is_flying;
    }

    public int getIs_ranged() {
        return is_ranged;
    }

    public void setIs_ranged(int is_ranged) {
        this.is_ranged = is_ranged;
    }

    public int getEntity_count() {
        return entity_count;
    }

    public void setEntity_count(int entity_count) {
        this.entity_count = entity_count;
    }

    public int getHp_per_entity() {
        return hp_per_entity;
    }

    public void setHp_per_entity(int hp_per_entity) {
        this.hp_per_entity = hp_per_entity;
    }

    public int getArmour() {
        return armour;
    }

    public void setArmour(int armour) {
        this.armour = armour;
    }

    public int getLeadership() {
        return leadership;
    }

    public void setLeadership(int leadership) {
        this.leadership = leadership;
    }

    public int getMelee_attack() {
        return melee_attack;
    }

    public void setMelee_attack(int melee_attack) {
        this.melee_attack = melee_attack;
    }

    public int getMelee_defense() {
        return melee_defense;
    }

    public void setMelee_defense(int melee_defense) {
        this.melee_defense = melee_defense;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getWeapon_strength_base() {
        return weapon_strength_base;
    }

    public void setWeapon_strength_base(int weapon_strength_base) {
        this.weapon_strength_base = weapon_strength_base;
    }

    public int getWeapon_strength_ap() {
        return weapon_strength_ap;
    }

    public void setWeapon_strength_ap(int weapon_strength_ap) {
        this.weapon_strength_ap = weapon_strength_ap;
    }

    public int getRanged_weapon_strength_base() {
        return ranged_weapon_strength_base;
    }

    public void setRanged_weapon_strength_base(int ranged_weapon_strength_base) {
        this.ranged_weapon_strength_base = ranged_weapon_strength_base;
    }

    public int getRanged_weapon_strength_ap() {
        return ranged_weapon_strength_ap;
    }

    public void setRanged_weapon_strength_ap(int ranged_weapon_strength_ap) {
        this.ranged_weapon_strength_ap = ranged_weapon_strength_ap;
    }

    public int getCharge_bonus() {
        return charge_bonus;
    }

    public void setCharge_bonus(int charge_bonus) {
        this.charge_bonus = charge_bonus;
    }

    @Override
    public String toString() {
        return  unit_code + "\t" +
                faction_id + "\t" +
                unit_name + "\t" +
                type_id + "\t" +
                unit_size + "\t" +
                is_flying + "\t" +
                is_ranged + "\t" +
                entity_count + "\t" +
                hp_per_entity + "\t" +
                armour + "\t" +
                leadership + "\t" +
                melee_attack + "\t" +
                melee_defense + "\t" +
                speed + "\t" +
                weapon_strength_base + "\t" +
                weapon_strength_ap + "\t" +
                ranged_weapon_strength_base + "\t" +
                ranged_weapon_strength_ap + "\t" +
                charge_bonus;
    }
    public Unit() {
    }
}
