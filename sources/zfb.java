// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ zfb(ohb ohbVar, boolean z, byte b) {
        this.a = b;
        this.b = ohbVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohbVar.S = null;
                ohbVar.e = false;
                ohbVar.p(z);
                break;
            case 1:
                ohbVar.d(z);
                break;
            default:
                if (!z) {
                    ohbVar.K0.b(false, false);
                    break;
                }
                break;
        }
    }
}
