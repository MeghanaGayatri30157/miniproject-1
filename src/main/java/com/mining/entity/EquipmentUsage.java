package com.mining.entity;



import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "equipmentusage")
public class EquipmentUsage {

    @Id
    private int usageId;

    
        private int mineId;
        private int equipmentId;

        @Temporal(TemporalType.DATE)
        private Date usageDate;

        private double runningHours;
        private char breakdown;
        private double downtimeHours;

        public int getUsageId() {
            return usageId;
        }

        public void setUsageId(int usageId) {
            this.usageId = usageId;
        }

        public int getMineId() {
            return mineId;
        }

        public void setMineId(int mineId) {
            this.mineId = mineId;
        }

        public int getEquipmentId() {
            return equipmentId;
        }

        public void setEquipmentId(int equipmentId) {
            this.equipmentId = equipmentId;
        }

        public Date getUsageDate() {
            return usageDate;
        }

        public void setUsageDate(Date usageDate) {
            this.usageDate = usageDate;
        }

        public double getRunningHours() {
            return runningHours;
        }

        public void setRunningHours(double runningHours) {
            this.runningHours = runningHours;
        }

        public char getBreakdown() {
            return breakdown;
        }

        public void setBreakdown(char breakdown) {
            this.breakdown = breakdown;
        }

        public double getDowntimeHours() {
            return downtimeHours;
        }

        public void setDowntimeHours(double downtimeHours) {
            this.downtimeHours = downtimeHours;
        }
    }
