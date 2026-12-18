// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zhc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aic b;

    public /* synthetic */ zhc(aic aicVar, byte b) {
        this.a = b;
        this.b = aicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aic aicVar = this.b;
        switch (b) {
            case 0:
                aicVar.F = null;
                if (aicVar.G != -1) {
                    aicVar.H.getNotificationCenter().j(aicVar.G);
                    aicVar.G = -1;
                    break;
                }
                break;
            default:
                aicVar.F = null;
                if (aicVar.G != -1) {
                    aicVar.H.getNotificationCenter().j(aicVar.G);
                    aicVar.G = -1;
                    break;
                }
                break;
        }
    }
}
