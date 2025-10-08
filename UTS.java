import java.util.*;
class Motor{
    String merk; 
    String warna;
    int tahun;
    public void tampilkanInfo (){
        System.out.println("Merk: " + merk);
        System.out.println("Warna: " + warna);
        System.out.println("Tahun: " + tahun);
    }
    public int hitungUsia() {
        int CalendarNow=Calendar.getInstance().get(Calendar.YEAR);
        return CalendarNow-tahun;
    }
    public Motor (String inputMerk, String inputWarna, int inputTahun){
        //merk=inputMerk;
        merk=inputMerk;
        warna=inputWarna;
        tahun=inputTahun;
    }
}

     public class UTS {
        public static void main(String[]args){;
        Motor[] MotorList=new Motor[3];
        MotorList[0]=new Motor("Honda","Merah",2021);
        MotorList[1]=new Motor("Yamaha","Hitam",2020);
        MotorList[2]=new Motor("Suzuki","Biru",2019);
        for (int i, x=0;  x<MotorList.length; x++)
        {
            System.out.println("Informasi Motor Ke-"+ (x+1));
            MotorList[x].tampilkanInfo();
            System.out.println("Usia Motor: " + MotorList[x].hitungUsia()+"tahun\n");
        }
    }
}