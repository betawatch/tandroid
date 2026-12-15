// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class va4 {
    public static final ua4 a = new ua4();
    public static final ua4 b;

    static {
        t59 t59Var = t59.c;
        ua4 ua4Var = null;
        try {
            ua4Var = (ua4) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = ua4Var;
    }
}
