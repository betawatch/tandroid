// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
