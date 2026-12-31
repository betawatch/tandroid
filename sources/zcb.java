// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class zcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ neb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ zcb(neb nebVar, boolean z, byte b) {
        this.a = b;
        this.b = nebVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        neb nebVar = this.b;
        switch (b) {
            case 0:
                nebVar.V = null;
                nebVar.e = false;
                nebVar.p(z);
                break;
            case 1:
                nebVar.d(z);
                break;
            default:
                if (!z) {
                    nebVar.N0.b(false, false);
                    break;
                }
                break;
        }
    }
}
