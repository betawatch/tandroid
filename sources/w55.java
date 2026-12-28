// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class w55 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ q6a c;
    public final /* synthetic */ c65 d;

    public w55(c65 c65Var, q6a q6aVar) {
        this.d = c65Var;
        this.c = q6aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q6a q6aVar = this.c;
        int scrollX = q6aVar.getScrollX();
        int scrollY = q6aVar.getScrollY();
        c65 c65Var = this.d;
        c65Var.k = (scrollX - this.a) + c65Var.k;
        c65Var.l = (scrollY - this.b) + c65Var.l;
        this.a = scrollX;
        this.b = scrollY;
        c65Var.g++;
    }
}
