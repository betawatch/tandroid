// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class xva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zxa b;
    public final /* synthetic */ pqd c;

    public /* synthetic */ xva(zxa zxaVar, pqd pqdVar, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = pqdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pqd pqdVar = this.c;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                gg7.w1(zxaVar.a).d4(pqdVar.updates, false);
                break;
            default:
                gg7.w1(zxaVar.a).d4(pqdVar.updates, false);
                break;
        }
    }
}
