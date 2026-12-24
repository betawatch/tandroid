// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h82 b;
    public final /* synthetic */ iw5 c;

    public /* synthetic */ z72(h82 h82Var, iw5 iw5Var, byte b) {
        this.a = b;
        this.b = h82Var;
        this.c = iw5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iw5 iw5Var = this.c;
        h82 h82Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((rq2) iw5Var).x();
                } catch (Exception unused) {
                }
                cn.g3(new z72(h82Var, iw5Var, (byte) 1));
                break;
            default:
                h82Var.i0(iw5Var);
                break;
        }
    }
}
