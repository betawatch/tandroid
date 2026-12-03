// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class z94 {
    public static final y94 a = new y94();
    public static final y94 b;

    static {
        y19 y19Var = y19.c;
        y94 y94Var = null;
        try {
            y94Var = (y94) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = y94Var;
    }
}
