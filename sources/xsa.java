// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xsa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ysa b;
    public final /* synthetic */ int c;

    public /* synthetic */ xsa(ysa ysaVar, int i, byte b) {
        this.a = b;
        this.b = ysaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        ysa ysaVar = this.b;
        switch (b) {
            case 0:
                ysaVar.post(new xsa(ysaVar, i, b2));
                break;
            default:
                if (i == ysaVar.h) {
                    ysaVar.f = false;
                    ysaVar.d = true;
                    ysaVar.b();
                    break;
                }
                break;
        }
    }
}
