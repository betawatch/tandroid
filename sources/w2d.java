// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class w2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8b b;
    public final /* synthetic */ ye3 c;

    public /* synthetic */ w2d(s8b s8bVar, ye3 ye3Var, byte b) {
        this.a = b;
        this.b = s8bVar;
        this.c = ye3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                s8b s8bVar = this.b;
                ye3 ye3Var = this.c;
                x2d x2dVar = (x2d) s8bVar.c;
                String str = ayc.a;
                nf3 nf3Var = ((ud4) x2dVar).a.s;
                pl U = nf3Var.U();
                nf3Var.V(U, 1015, new jf3(U, ye3Var, (byte) 28));
                break;
            default:
                s8b s8bVar2 = this.b;
                ye3 ye3Var2 = this.c;
                synchronized (ye3Var2) {
                }
                x2d x2dVar2 = (x2d) s8bVar2.c;
                String str2 = ayc.a;
                ae4 ae4Var = ((ud4) x2dVar2).a;
                nf3 nf3Var2 = ae4Var.s;
                pl R = nf3Var2.R((fd7) nf3Var2.d.e);
                nf3Var2.V(R, 1020, new wq2(R, ye3Var2, (byte) 18));
                ae4Var.S = null;
                break;
        }
    }
}
