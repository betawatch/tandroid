// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class yq6 implements ja7 {
    public ja7[] a;

    @Override // ja7
    public final kb9 a(Class cls) {
        for (ja7 ja7Var : this.a) {
            if (ja7Var.b(cls)) {
                return ja7Var.a(cls);
            }
        }
        qwf.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // ja7
    public final boolean b(Class cls) {
        for (ja7 ja7Var : this.a) {
            if (ja7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
