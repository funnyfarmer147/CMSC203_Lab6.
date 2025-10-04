public class Television {
      private String manufacturer = "";
    private int screenSize = 0;

    private boolean powerOn;
    private int channel;
    private int volume;
   public Television(String manufacturer1, int screenSize2) 
   {
        manufacturer = manufacturer1;
        screenSize = screenSize2;
        powerOn = false;     
        channel = 2;         
        volume = 20;         
    }

   public void setChannel(int value)
   {
      channel = value;
   }

   public void power()
   {
      powerOn = true;
   }

   public void powerOff()
   {
      powerOn = false;
   }

   public void increaseVolume()
   {
      volume++;  
   }

   public void decreaseVolume()
   {
      volume--;  
   }

   public boolean getPower()
   {
      return powerOn;
   }

   public int getChannel()
   {
      return channel;
   }

   public int getVolume()
   {
      return volume;
   }

   public String getManufacturer()
   {
      return manufacturer;
   }

   public int getScreenSize()
   {
      return screenSize;
   }
}
