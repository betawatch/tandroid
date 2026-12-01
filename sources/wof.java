// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class wof {
    public static final vof a = new vof();
    public static final vof b;

    static {
        vof vofVar = null;
        try {
            vofVar = (vof) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = vofVar;
    }
}
