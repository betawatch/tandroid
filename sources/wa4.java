// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class wa4 {
    public static final va4 a = new va4();
    public static final va4 b;

    static {
        w59 w59Var = w59.c;
        va4 va4Var = null;
        try {
            va4Var = (va4) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = va4Var;
    }
}
