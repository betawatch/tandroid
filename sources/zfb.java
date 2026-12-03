// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nhb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ zfb(nhb nhbVar, boolean z, byte b) {
        this.a = b;
        this.b = nhbVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        nhb nhbVar = this.b;
        switch (b) {
            case 0:
                nhbVar.S = null;
                nhbVar.e = false;
                nhbVar.p(z);
                break;
            case 1:
                nhbVar.d(z);
                break;
            default:
                if (!z) {
                    nhbVar.K0.b(false, false);
                    break;
                }
                break;
        }
    }
}
