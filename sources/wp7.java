// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class wp7 {
    public static final vp7 a;
    public static final vp7 b;

    static {
        y19 y19Var = y19.c;
        vp7 vp7Var = null;
        try {
            vp7Var = (vp7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = vp7Var;
        b = new vp7();
    }
}
