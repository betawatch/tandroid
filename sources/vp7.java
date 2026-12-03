// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class vp7 {
    public static final up7 a;
    public static final up7 b;

    static {
        x19 x19Var = x19.c;
        up7 up7Var = null;
        try {
            up7Var = (up7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = up7Var;
        b = new up7();
    }
}
