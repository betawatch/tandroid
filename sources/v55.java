// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class v55 implements bff {
    public int a;
    public final /* synthetic */ p34 b;
    public final /* synthetic */ c65 c;

    public v55(c65 c65Var, p34 p34Var) {
        this.c = c65Var;
        this.b = p34Var;
        this.a = p34Var.getScrollX();
    }

    @Override // bff
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // bff
    public final void c(int i) {
        this.c.g++;
    }

    @Override // bff
    public final void a(int i) {
    }
}
