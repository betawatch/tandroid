// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class x15 implements eoc {
    public int a;
    public final /* synthetic */ h24 b;
    public final /* synthetic */ f25 c;

    public x15(f25 f25Var, h24 h24Var) {
        this.c = f25Var;
        this.b = h24Var;
        this.a = h24Var.getScrollX();
    }

    @Override // eoc
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // eoc
    public final void c(int i) {
        this.c.g++;
    }

    @Override // eoc
    public final void a(int i) {
    }
}
