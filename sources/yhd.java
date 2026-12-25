// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class yhd implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ aid b;
    public final /* synthetic */ zhd c;
    public final /* synthetic */ ohd d;

    public /* synthetic */ yhd(aid aidVar, ohd ohdVar, zhd zhdVar) {
        this.b = aidVar;
        this.d = ohdVar;
        this.c = zhdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ohd ohdVar = this.d;
        zhd zhdVar = this.c;
        aid aidVar = this.b;
        switch (b) {
            case 0:
                if (ohdVar == null) {
                    if (zhdVar.e == null) {
                        aidVar.e(zhdVar);
                        break;
                    } else {
                        aidVar.c(zhdVar);
                        break;
                    }
                } else {
                    aidVar.a(zhdVar, ohdVar);
                    break;
                }
            default:
                aidVar.a(zhdVar, ohdVar);
                break;
        }
    }

    public /* synthetic */ yhd(aid aidVar, zhd zhdVar, ohd ohdVar) {
        this.b = aidVar;
        this.c = zhdVar;
        this.d = ohdVar;
    }
}
