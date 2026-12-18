// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class v85 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ cfa c;
    public final /* synthetic */ b95 d;

    public v85(b95 b95Var, cfa cfaVar) {
        this.d = b95Var;
        this.c = cfaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cfa cfaVar = this.c;
        int scrollX = cfaVar.getScrollX();
        int scrollY = cfaVar.getScrollY();
        b95 b95Var = this.d;
        b95Var.k = (scrollX - this.a) + b95Var.k;
        b95Var.l = (scrollY - this.b) + b95Var.l;
        this.a = scrollX;
        this.b = scrollY;
        b95Var.g++;
    }
}
