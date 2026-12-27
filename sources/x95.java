// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class x95 implements noe {
    public int a;
    public final /* synthetic */ z64 b;
    public final /* synthetic */ ea5 c;

    public x95(ea5 ea5Var, z64 z64Var) {
        this.c = ea5Var;
        this.b = z64Var;
        this.a = z64Var.getScrollX();
    }

    @Override // noe
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // noe
    public final void c(int i) {
        this.c.g++;
    }

    @Override // noe
    public final void a(int i) {
    }
}
