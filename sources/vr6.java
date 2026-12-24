// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class vr6 {
    public static final ur6 a;
    public static final ur6 b;

    static {
        q79 q79Var = q79.c;
        ur6 ur6Var = null;
        try {
            ur6Var = (ur6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ur6Var;
        b = new ur6();
    }
}
