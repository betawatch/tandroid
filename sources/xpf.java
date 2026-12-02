// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
