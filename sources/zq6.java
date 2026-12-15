// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class zq6 {
    public static final yq6 a;
    public static final yq6 b;

    static {
        q59 q59Var = q59.c;
        yq6 yq6Var = null;
        try {
            yq6Var = (yq6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = yq6Var;
        b = new yq6();
    }
}
