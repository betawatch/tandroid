// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zq6 implements pa7 {
    public pa7[] a;

    @Override // pa7
    public final ac9 a(Class cls) {
        for (pa7 pa7Var : this.a) {
            if (pa7Var.b(cls)) {
                return pa7Var.a(cls);
            }
        }
        rfc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // pa7
    public final boolean b(Class cls) {
        for (pa7 pa7Var : this.a) {
            if (pa7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
