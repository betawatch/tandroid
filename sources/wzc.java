// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wzc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ yzc b;
    public final /* synthetic */ xzc c;
    public final /* synthetic */ nzc d;

    public /* synthetic */ wzc(yzc yzcVar, nzc nzcVar, xzc xzcVar) {
        this.b = yzcVar;
        this.d = nzcVar;
        this.c = xzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nzc nzcVar = this.d;
        xzc xzcVar = this.c;
        yzc yzcVar = this.b;
        switch (b) {
            case 0:
                if (nzcVar == null) {
                    if (xzcVar.e == null) {
                        yzcVar.e(xzcVar);
                        break;
                    } else {
                        yzcVar.c(xzcVar);
                        break;
                    }
                } else {
                    yzcVar.a(xzcVar, nzcVar);
                    break;
                }
            default:
                yzcVar.a(xzcVar, nzcVar);
                break;
        }
    }

    public /* synthetic */ wzc(yzc yzcVar, xzc xzcVar, nzc nzcVar) {
        this.b = yzcVar;
        this.c = xzcVar;
        this.d = nzcVar;
    }
}
