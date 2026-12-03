// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class x15 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ x3a c;
    public final /* synthetic */ d25 d;

    public x15(d25 d25Var, x3a x3aVar) {
        this.d = d25Var;
        this.c = x3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x3a x3aVar = this.c;
        int scrollX = x3aVar.getScrollX();
        int scrollY = x3aVar.getScrollY();
        d25 d25Var = this.d;
        d25Var.k = (scrollX - this.a) + d25Var.k;
        d25Var.l = (scrollY - this.b) + d25Var.l;
        this.a = scrollX;
        this.b = scrollY;
        d25Var.g++;
    }
}
