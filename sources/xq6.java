// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xq6 implements na7 {
    public na7[] a;

    @Override // na7
    public final yb9 a(Class cls) {
        for (na7 na7Var : this.a) {
            if (na7Var.b(cls)) {
                return na7Var.a(cls);
            }
        }
        pfc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // na7
    public final boolean b(Class cls) {
        for (na7 na7Var : this.a) {
            if (na7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
