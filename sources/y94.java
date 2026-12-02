// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class y94 {
    public static final x94 a = new x94();
    public static final x94 b;

    static {
        y19 y19Var = y19.c;
        x94 x94Var = null;
        try {
            x94Var = (x94) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = x94Var;
    }
}
