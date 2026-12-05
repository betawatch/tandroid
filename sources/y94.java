// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class y94 {
    public static final x94 a = new x94();
    public static final x94 b;

    static {
        f39 f39Var = f39.c;
        x94 x94Var = null;
        try {
            x94Var = (x94) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = x94Var;
    }
}
