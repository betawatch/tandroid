// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fma b;

    public /* synthetic */ wla(fma fmaVar, byte b) {
        this.a = b;
        this.b = fmaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fma fmaVar = this.b;
        switch (b) {
            case 0:
                fmaVar.W0(false);
                break;
            case 1:
                fmaVar.W0(true);
                break;
            case 2:
                hdb hdbVar = new hdb(fmaVar.getContext(), fmaVar.S1, fmaVar.T1, fmaVar.K0, null);
                long j = fmaVar.W1.id;
                String str = fmaVar.Z1;
                hdbVar.r3 = true;
                tfb.v(hdbVar.a, false).H(j, new qt9(hdbVar, str, (byte) 15));
                break;
            case 3:
                t10.X0(fmaVar.K0, fmaVar.getContext(), fmaVar.W1);
                break;
            case 4:
                new nhb(fmaVar.getContext(), fmaVar.K0).show();
                break;
            default:
                fmaVar.dismiss();
                break;
        }
    }
}
