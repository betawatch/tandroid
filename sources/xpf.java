// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class xpf {
    public static final wpf a = new wpf();
    public static final wpf b;

    static {
        wpf wpfVar = null;
        try {
            wpfVar = (wpf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = wpfVar;
    }
}
