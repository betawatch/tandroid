// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class y94 {
    public static final x94 a = new x94();
    public static final x94 b;

    static {
        y19 y19Var = y19.c;
        x94 x94Var = null;
        try {
            x94Var = (x94) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = x94Var;
    }
}
