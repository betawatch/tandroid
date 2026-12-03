// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
