// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yjb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nlb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ yjb(nlb nlbVar, boolean z, byte b) {
        this.a = b;
        this.b = nlbVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        nlb nlbVar = this.b;
        switch (b) {
            case 0:
                nlbVar.S = null;
                nlbVar.e = false;
                nlbVar.p(z);
                break;
            case 1:
                nlbVar.d(z);
                break;
            default:
                if (!z) {
                    nlbVar.K0.b(false, false);
                    break;
                }
                break;
        }
    }
}
