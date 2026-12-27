// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w95 implements yme {
    public int a;
    public final /* synthetic */ y64 b;
    public final /* synthetic */ da5 c;

    public w95(da5 da5Var, y64 y64Var) {
        this.c = da5Var;
        this.b = y64Var;
        this.a = y64Var.getScrollX();
    }

    @Override // yme
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // yme
    public final void c(int i) {
        this.c.g++;
    }

    @Override // yme
    public final void a(int i) {
    }
}
