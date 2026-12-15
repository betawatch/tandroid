// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rbc b;

    public /* synthetic */ zac(rbc rbcVar, byte b) {
        this.a = b;
        this.b = rbcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rbc rbcVar = this.b;
        switch (b) {
            case 0:
                if (rbcVar.i()) {
                    rbcVar.j();
                    break;
                }
                break;
            default:
                hbc hbcVar = rbcVar.K;
                hbcVar.G1(true);
                fbc fbcVar = rbcVar.y;
                fbcVar.G1(true);
                rbcVar.N.a(true, true);
                bm.Y3(fbcVar);
                bm.Y3(hbcVar);
                break;
        }
    }
}
