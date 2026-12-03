// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xxb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hyb b;

    public /* synthetic */ xxb(hyb hybVar, byte b) {
        this.a = b;
        this.b = hybVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hyb hybVar = this.b;
        switch (b) {
            case 0:
                fyb fybVar = hybVar.N;
                if (fybVar != null) {
                    long j = fybVar.a;
                    if (j > 0) {
                        hybVar.I = j;
                        break;
                    }
                }
                break;
            case 1:
                ayb aybVar = hybVar.a;
                if (aybVar != null) {
                    aybVar.S1();
                    break;
                }
                break;
            default:
                ayb aybVar2 = hybVar.a;
                if (aybVar2 != null) {
                    aybVar2.V();
                    break;
                }
                break;
        }
    }
}
