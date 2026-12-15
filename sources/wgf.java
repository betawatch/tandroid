// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class wgf {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            bbd.f("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            bbd.f(jo4.x("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
