// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ywa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ axa b;

    public /* synthetic */ ywa(axa axaVar, byte b) {
        this.a = b;
        this.b = axaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        axa axaVar = this.b;
        switch (b) {
            case 0:
                axaVar.W0 = false;
                if (!axaVar.Z0 && axaVar.X0) {
                    axaVar.y(true);
                    break;
                }
                break;
            case 1:
                axaVar.W0 = false;
                break;
            case 2:
                axaVar.Z0 = false;
                if (!axaVar.W0 && axaVar.X0) {
                    axaVar.y(true);
                    break;
                }
                break;
            default:
                axaVar.Z0 = false;
                break;
        }
    }
}
