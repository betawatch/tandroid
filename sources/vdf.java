// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class vdf {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            b8d.i("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            b8d.i(wx6.o("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
