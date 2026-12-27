// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xsb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nub b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ xsb(nub nubVar, boolean z, byte b) {
        this.a = b;
        this.b = nubVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        nub nubVar = this.b;
        switch (b) {
            case 0:
                nubVar.V = null;
                nubVar.e = false;
                nubVar.p(z);
                break;
            case 1:
                nubVar.d(z);
                break;
            default:
                if (!z) {
                    nubVar.N0.b(false, false);
                    break;
                }
                break;
        }
    }
}
