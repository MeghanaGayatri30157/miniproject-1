package com.mining.entity;



import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "productionlog")
public class ProductionLog {

    @Id
    private int prodId;

   
        private int mineId;
        private Integer shiftId;

        @Temporal(TemporalType.DATE)
        private Date logDate;

        private double tonnes;
        private double grade;

        public int getProdId() {
            return prodId;
        }

        public void setProdId(int prodId) {
            this.prodId = prodId;
        }

        public int getMineId() {
            return mineId;
        }

        public void setMineId(int mineId) {
            this.mineId = mineId;
        }

        public Integer getShiftId() {
            return shiftId;
        }

        public void setShiftId(Integer shiftId) {
            this.shiftId = shiftId;
        }

        public Date getLogDate() {
            return logDate;
        }

        public void setLogDate(Date logDate) {
            this.logDate = logDate;
        }

        public double getTonnes() {
            return tonnes;
        }

        public void setTonnes(double tonnes) {
            this.tonnes = tonnes;
        }

        public double getGrade() {
            return grade;
        }

        public void setGrade(double grade) {
            this.grade = grade;
        }
    }
