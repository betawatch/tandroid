// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zoa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qsa b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ zoa(qsa qsaVar, boolean z, byte b) {
        this.a = b;
        this.b = qsaVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        qsa qsaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    qsaVar.p0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    qsaVar.t0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
