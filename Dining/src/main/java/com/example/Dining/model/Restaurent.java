package com.example.Dining.model;

// import org.hibernate.annotations.Generated;

// import jakarta.annotation.Ge÷nerated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="rest")
public class Restaurent {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    Long id;
    String name;
    Double peanutRating;
    Double eggRating;
    Double dairyRating;
    Double overAllScore;

    public void setPeanutRating(Double peanutRating){
        this.peanutRating = peanutRating;

    }
    public void setEggRating(Double eggRating){
        this.eggRating = eggRating;
    }
    public void setDairyRating(Double dairyRating){
        this.dairyRating = dairyRating;
    }
    public void calculateOverallRating(){
        int cnt=0;
        Double sum=0.0;
        if(peanutRating!=null){
            cnt++;
            sum+=peanutRating;
        }
        if(eggRating!=null){
            cnt++;
            sum+=eggRating;
        }
        if(dairyRating!=null){
            cnt++;
            sum+=dairyRating;
        }
      if(cnt>0){
        this.overAllScore = sum/(double)cnt;
      }else{
        overAllScore = null;
      }
    }
    
}
