// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qz4 b;
    public final /* synthetic */ ngc c;

    public /* synthetic */ wy4(qz4 qz4Var, ngc ngcVar, byte b) {
        this.a = b;
        this.b = qz4Var;
        this.c = ngcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ngc ngcVar = this.c;
        qz4 qz4Var = this.b;
        switch (b) {
            case 0:
                if (ngcVar != null) {
                    ngcVar.a(Boolean.FALSE);
                }
                qz4Var.dismiss();
                break;
            case 1:
                if (ngcVar != null) {
                    ngcVar.a(Boolean.FALSE);
                }
                qz4Var.dismiss();
                break;
            default:
                if (ngcVar != null) {
                    ngcVar.a(Boolean.FALSE);
                }
                qz4Var.dismiss();
                break;
        }
    }
}
