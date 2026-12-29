// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class v7i {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            i3g.j("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            i3g.j(zt6.o("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
