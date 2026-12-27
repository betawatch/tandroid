// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y95 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ lga c;
    public final /* synthetic */ ea5 d;

    public y95(ea5 ea5Var, lga lgaVar) {
        this.d = ea5Var;
        this.c = lgaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lga lgaVar = this.c;
        int scrollX = lgaVar.getScrollX();
        int scrollY = lgaVar.getScrollY();
        ea5 ea5Var = this.d;
        ea5Var.k = (scrollX - this.a) + ea5Var.k;
        ea5Var.l = (scrollY - this.b) + ea5Var.l;
        this.a = scrollX;
        this.b = scrollY;
        ea5Var.g++;
    }
}
