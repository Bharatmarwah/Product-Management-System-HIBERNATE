package in.bm.entity;

import javax.persistence.*;

@Entity
@Table
public class Puser {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    public long id;
@Column
    public String name;
@Column

    public double prize;
@Column

    public int quantity;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrize() {
        return prize;
    }

    public void setPrize(double prize) {
        this.prize = prize;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
