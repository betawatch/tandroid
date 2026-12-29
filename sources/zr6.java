// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class zr6 {
    public static final yr6 a;
    public static final yr6 b;

    static {
        x69 x69Var = x69.c;
        yr6 yr6Var = null;
        try {
            yr6Var = (yr6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = yr6Var;
        b = new yr6();
    }
}
