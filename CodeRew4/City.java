// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.HashMap;
import java.util.Map;

public class City {
   private String name;
   private Map<City, Integer> paths;

   public City(String name) {
      this.name = name;
      this.paths = new HashMap();
   }

   public City(String name, Map<City, Integer> paths) {
      this.name = name;
      this.paths = new HashMap(paths);
   }

   public void addPath(City city, int cost) {
      this.paths.put(city, cost);
   }

   public String getName() {
      return this.name;
   }

   public String toString() {
      StringBuilder result = new StringBuilder();
      result.append(this.name).append(":\n");

      for(Map.Entry<City, Integer> entry : this.paths.entrySet()) {
         result.append("  ").append(((City)entry.getKey()).getName()).append(": ").append(entry.getValue()).append("\n");
      }

      return result.toString();
   }
}
