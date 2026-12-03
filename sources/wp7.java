// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
