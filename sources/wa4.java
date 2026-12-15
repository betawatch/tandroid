// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class wa4 {
    public static final va4 a = new va4();
    public static final va4 b;

    static {
        u59 u59Var = u59.c;
        va4 va4Var = null;
        try {
            va4Var = (va4) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = va4Var;
    }
}
