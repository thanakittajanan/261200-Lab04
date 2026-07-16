public class HealthRecord {
  // Instance field
  private int height;  // person's height in centimeters
  
  
  
  // Constants (static final)
  private static final int MIN_PERMITTED_HEIGHT = 30;
  private static final int MAX_PERMITTED_HEIGHT = 275;
  private static final int DEFAULT_HEIGHT = 165;
  
  
  // TODO: Initialize appropriately
  // Class-level tracking (static)
  
  private static int tallestHeight = MAX_PERMITTED_HEIGHT;
  private static int shortestHeight = MIN_PERMITTED_HEIGHT;
  private static int counter = 0; //        
  private static double averageHeight; // track average height
  private static double average;
  private static double sumHeight = 0;
  
  public HealthRecord(int height) {
    counter++;
    setHeight(height);
    
    
  }
  
  public int getHeight() {
    return this.height;
  }

  public void setHeight(int height) {

    // TODO: Validate height is within permitted range
    if (height > MIN_PERMITTED_HEIGHT && height < MAX_PERMITTED_HEIGHT) {
      this.height = height;
    } else {
      this.height = DEFAULT_HEIGHT;
    }

    // TODO: Update tallest and shortest heights
    if (this.height > tallestHeight) {
      tallestHeight = this.height;
    }
    if (this.height < shortestHeight) {
      shortestHeight = this.height;
    }
    
    
    average = (sumHeight += this.height)/(counter); 
    averageHeight = ((average * counter) + this.height)/(counter + 1);
    
  }

  public static int getTallestHeight() {
    return tallestHeight;
  }
  public static int getShortestHeight() {
      return shortestHeight;
  }
  
  public static double getAverageHeight() {
      return averageHeight;
  }
  
   public String getDetails() {
    return "Height (cm): " + getHeight();
  }

  public static String getClassDetails() {
    return "The tallest height (cm): " + getTallestHeight() + "\n" +
           "The shortest height (cm): " + getShortestHeight() + "\n" +
           "The average height (cm): " + getAverageHeight() + "\n";
  }
}
  
    
