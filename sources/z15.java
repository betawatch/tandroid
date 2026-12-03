// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class z15 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ y3a c;
    public final /* synthetic */ f25 d;

    public z15(f25 f25Var, y3a y3aVar) {
        this.d = f25Var;
        this.c = y3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y3a y3aVar = this.c;
        int scrollX = y3aVar.getScrollX();
        int scrollY = y3aVar.getScrollY();
        f25 f25Var = this.d;
        f25Var.k = (scrollX - this.a) + f25Var.k;
        f25Var.l = (scrollY - this.b) + f25Var.l;
        this.a = scrollX;
        this.b = scrollY;
        f25Var.g++;
    }
}
