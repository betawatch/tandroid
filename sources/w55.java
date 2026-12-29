// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class w55 implements yif {
    public int a;
    public final /* synthetic */ q34 b;
    public final /* synthetic */ d65 c;

    public w55(d65 d65Var, q34 q34Var) {
        this.c = d65Var;
        this.b = q34Var;
        this.a = q34Var.getScrollX();
    }

    @Override // yif
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // yif
    public final void c(int i) {
        this.c.g++;
    }

    @Override // yif
    public final void a(int i) {
    }
}
