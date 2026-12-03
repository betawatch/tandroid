// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class y94 {
    public static final x94 a = new x94();
    public static final x94 b;

    static {
        x19 x19Var = x19.c;
        x94 x94Var = null;
        try {
            x94Var = (x94) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = x94Var;
    }
}
