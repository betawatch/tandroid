// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class woa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nsa b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ woa(nsa nsaVar, boolean z, byte b) {
        this.a = b;
        this.b = nsaVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        nsa nsaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    nsaVar.p0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    nsaVar.t0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
