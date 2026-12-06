// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class wb6 {
    public static final vb6 a;
    public static final vb6 b;

    static {
        o39 o39Var = o39.c;
        vb6 vb6Var = null;
        try {
            vb6Var = (vb6) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = vb6Var;
        b = new vb6();
    }
}
