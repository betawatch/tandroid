// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class zw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ox9 b;
    public final /* synthetic */ lx9 c;

    public /* synthetic */ zw9(ox9 ox9Var, lx9 lx9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = ox9Var;
        this.c = lx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.e.c(this.c.a);
                return;
            case 1:
                this.b.e.c(this.c.a);
                return;
            default:
                ox9 ox9Var = this.b;
                lx9 lx9Var = this.c;
                gfe gfeVar = ox9Var.e;
                long j = lx9Var.a;
                synchronized (gfeVar) {
                    gfeVar.c(j);
                }
                return;
        }
    }

    public /* synthetic */ zw9(ox9 ox9Var, lx9 lx9Var, int i, byte b) {
        this.a = b;
        this.b = ox9Var;
        this.c = lx9Var;
    }
}
