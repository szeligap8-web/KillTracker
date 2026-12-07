package pl.killtracker;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
public class Settings extends Screen {
 private TextFieldWidget field;
 public Settings(){super(Text.literal("KillTracker"));}
 @Override protected void init(){int x=width/2-100;field=new TextFieldWidget(textRenderer,x,45,200,20,Text.literal("Nick"));field.setMaxLength(16);field.setText(Tracker.nick);addDrawableChild(field);addDrawableChild(ButtonWidget.builder(status(),b->{Tracker.enabled=!Tracker.enabled;b.setMessage(status());Tracker.save();}).dimensions(x,70,200,20).build());addDrawableChild(ButtonWidget.builder(Text.literal("Zapisz i zamknij"),b->close()).dimensions(x,95,200,20).build());}
 private Text status(){return Text.literal("Mod: "+(Tracker.enabled?"ON":"OFF"));}
 @Override public void close(){Tracker.nick=field.getText().trim();Tracker.save();super.close();}
 @Override public void render(DrawContext c,int mx,int my,float delta){super.render(c,mx,my,delta);c.drawCenteredTextWithShadow(textRenderer,title,width/2,12,0xffffffff);c.drawCenteredTextWithShadow(textRenderer,Text.literal("Twój nick"),width/2,32,0xffffffff);int y=130;for(String n:Tracker.timers.keySet().stream().sorted().toList()){if(y>height-12)break;String t=Tracker.remaining(n);if(t!=null)c.drawCenteredTextWithShadow(textRenderer,Text.literal(n+"  "+t),width/2,y,0xffff5555);y+=12;}}
 @Override public boolean shouldPause(){return false;}
}
