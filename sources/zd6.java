// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class zd6 {
    public static final yd6 a;
    public static final yd6 b;

    static {
        u59 u59Var = u59.c;
        yd6 yd6Var = null;
        try {
            yd6Var = (yd6) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = yd6Var;
        b = new yd6();
    }
}
