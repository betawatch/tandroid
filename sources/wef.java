// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class wef {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            c9d.i("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            c9d.i(bh4.y("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
