// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class zn7 {
    public static final yn7 a;
    public static final yn7 b;

    static {
        dz8 dz8Var = dz8.c;
        yn7 yn7Var = null;
        try {
            yn7Var = (yn7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = yn7Var;
        b = new yn7();
    }
}
