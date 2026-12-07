package pl.killtracker;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;
import java.io.*;
public class Tracker implements ClientModInitializer {
 public static String nick=""; public static boolean enabled=true;
 public static final Map<String,Long> timers=new HashMap<>();
 private static final Path FILE=FabricLoader.getInstance().getConfigDir().resolve("killtracker.properties");
 private static final Pattern KILL=Pattern.compile("(?i)([a-z0-9_]{1,16})\\s*\\([^)]*\\)\\s*zabił\\s*(?:\\[[^]]*]\\s*)*([a-z0-9_]{1,16})\\b");
 private static boolean down;
 public void onInitializeClient(){
  load();
  ClientReceiveMessageEvents.GAME.register((message,overlay)->{if(!overlay) receive(message.getString());});
  ClientTickEvents.END_CLIENT_TICK.register(client->{
   boolean pressed=GLFW.glfwGetKey(client.getWindow().getHandle(),GLFW.GLFW_KEY_F7)==GLFW.GLFW_PRESS;
   if(pressed&&!down&&client.currentScreen==null) client.setScreen(new Settings());
   down=pressed;
   if(timers.values().removeIf(t->t<=System.currentTimeMillis())) save();
  });
 }
 public static void receive(String text){
  if(!enabled||nick.isBlank()) return;
  Matcher m=KILL.matcher(text.replaceAll("§.",""));
  if(m.find()&&m.group(1).equalsIgnoreCase(nick)){timers.put(m.group(2).toLowerCase(Locale.ROOT),System.currentTimeMillis()+1800000);save();}
 }
 public static String remaining(String name){long sec=(timers.getOrDefault(name.toLowerCase(Locale.ROOT),0L)-System.currentTimeMillis()+999)/1000;return sec>0?String.format(Locale.ROOT,"%02d:%02d",sec/60,sec%60):null;}
 public static void save(){try{Properties p=new Properties();p.setProperty("nick",nick);p.setProperty("enabled",Boolean.toString(enabled));timers.forEach((k,v)->p.setProperty("timer."+k,v.toString()));Files.createDirectories(FILE.getParent());Path tmp=FILE.resolveSibling("killtracker.tmp");try(OutputStream out=Files.newOutputStream(tmp)){p.store(out,"KillTracker");}Files.move(tmp,FILE,StandardCopyOption.REPLACE_EXISTING);}catch(IOException e){System.err.println("KillTracker save: "+e);}}
 private static void load(){if(!Files.exists(FILE))return;try(InputStream in=Files.newInputStream(FILE)){Properties p=new Properties();p.load(in);nick=p.getProperty("nick","");enabled=Boolean.parseBoolean(p.getProperty("enabled","true"));for(String k:p.stringPropertyNames())if(k.startsWith("timer."))try{long t=Long.parseLong(p.getProperty(k));if(t>System.currentTimeMillis())timers.put(k.substring(6),t);}catch(NumberFormatException ignored){}}catch(IOException e){System.err.println("KillTracker load: "+e);}}
}
