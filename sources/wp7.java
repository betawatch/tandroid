// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
