// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xwa b;

    public /* synthetic */ vwa(xwa xwaVar, byte b) {
        this.a = b;
        this.b = xwaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xwa xwaVar = this.b;
        switch (b) {
            case 0:
                xwaVar.W0 = false;
                if (!xwaVar.Z0 && xwaVar.X0) {
                    xwaVar.y(true);
                    break;
                }
                break;
            case 1:
                xwaVar.W0 = false;
                break;
            case 2:
                xwaVar.Z0 = false;
                if (!xwaVar.W0 && xwaVar.X0) {
                    xwaVar.y(true);
                    break;
                }
                break;
            default:
                xwaVar.Z0 = false;
                break;
        }
    }
}
