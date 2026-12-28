// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class vd6 {
    public final sd6 a;
    public final o8f b = new o8f(0.0f);
    public final o8f c = new o8f(0.0f);
    public final o8f d = new o8f(0.0f);
    public final o8f e = new o8f(0.0f);
    public final o8f f = new o8f(0.0f);
    public final o8f g = new o8f(0.0f);

    public vd6(wd6 wd6Var, sd6 sd6Var) {
        this.a = sd6Var;
    }

    public final void a(int i, boolean z) {
        o8f o8fVar = this.c;
        o8f o8fVar2 = this.b;
        if (z) {
            o8fVar2.c = i;
            o8fVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            o8fVar2.d(i);
            o8fVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
