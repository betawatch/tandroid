// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ybh {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            j9f.i("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            j9f.i(cz6.n("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
