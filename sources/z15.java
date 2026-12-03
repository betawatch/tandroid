// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
