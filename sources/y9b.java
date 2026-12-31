// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class y9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qab b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ y9b(qab qabVar, int i, int i2, byte b) {
        this.a = b;
        this.b = qabVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        qab qabVar = this.b;
        switch (b) {
            case 0:
                qabVar.g(i2 + 1, i + 1);
                break;
            default:
                if (!qabVar.i && i2 == qabVar.h) {
                    if (qabVar.m == i) {
                        qabVar.m = -1;
                    }
                    qabVar.A = false;
                    qabVar.q();
                    break;
                }
                break;
        }
    }
}
