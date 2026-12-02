// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class y15 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ y3a c;
    public final /* synthetic */ e25 d;

    public y15(e25 e25Var, y3a y3aVar) {
        this.d = e25Var;
        this.c = y3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y3a y3aVar = this.c;
        int scrollX = y3aVar.getScrollX();
        int scrollY = y3aVar.getScrollY();
        e25 e25Var = this.d;
        e25Var.k = (scrollX - this.a) + e25Var.k;
        e25Var.l = (scrollY - this.b) + e25Var.l;
        this.a = scrollX;
        this.b = scrollY;
        e25Var.g++;
    }
}
