// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x55 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ m8a c;
    public final /* synthetic */ d65 d;

    public x55(d65 d65Var, m8a m8aVar) {
        this.d = d65Var;
        this.c = m8aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m8a m8aVar = this.c;
        int scrollX = m8aVar.getScrollX();
        int scrollY = m8aVar.getScrollY();
        d65 d65Var = this.d;
        d65Var.k = (scrollX - this.a) + d65Var.k;
        d65Var.l = (scrollY - this.b) + d65Var.l;
        this.a = scrollX;
        this.b = scrollY;
        d65Var.g++;
    }
}
