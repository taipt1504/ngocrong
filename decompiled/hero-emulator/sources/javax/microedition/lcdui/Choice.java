package javax.microedition.lcdui;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/Choice.class */
public interface Choice {
    public static final /* synthetic */ int MULTIPLE = 2;
    public static final /* synthetic */ int EXCLUSIVE = 1;
    public static final /* synthetic */ int TEXT_WRAP_ON = 1;
    public static final /* synthetic */ int IMPLICIT = 3;
    public static final /* synthetic */ int TEXT_WRAP_DEFAULT = 0;
    public static final /* synthetic */ int POPUP = 4;
    public static final /* synthetic */ int TEXT_WRAP_OFF = 2;

    Font getFont(int i);

    void set(int i, String str, Image image);

    String getString(int i);

    void delete(int i);

    void setFitPolicy(int i);

    int getSelectedFlags(boolean[] zArr);

    boolean isSelected(int i);

    int getSelectedIndex();

    void deleteAll();

    void insert(int i, String str, Image image);

    int size();

    void setFont(int i, Font font);

    void setSelectedIndex(int i, boolean z);

    int getFitPolicy();

    void setSelectedFlags(boolean[] zArr);

    int append(String str, Image image);

    Image getImage(int i);
}
