// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class wq6 implements ma7 {
    public ma7[] a;

    @Override // ma7
    public final xb9 a(Class cls) {
        for (ma7 ma7Var : this.a) {
            if (ma7Var.b(cls)) {
                return ma7Var.a(cls);
            }
        }
        nfc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // ma7
    public final boolean b(Class cls) {
        for (ma7 ma7Var : this.a) {
            if (ma7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
