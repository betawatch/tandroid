// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fna b;

    public /* synthetic */ wma(fna fnaVar, byte b) {
        this.a = b;
        this.b = fnaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fna fnaVar = this.b;
        switch (b) {
            case 0:
                fnaVar.W0(false);
                break;
            case 1:
                fnaVar.W0(true);
                break;
            case 2:
                geb gebVar = new geb(fnaVar.getContext(), fnaVar.S1, fnaVar.T1, fnaVar.K0, null);
                long j = fnaVar.W1.id;
                String str = fnaVar.Z1;
                gebVar.r3 = true;
                sgb.v(gebVar.a, false).H(j, new pu9(gebVar, str, (byte) 15));
                break;
            case 3:
                t10.X0(fnaVar.K0, fnaVar.getContext(), fnaVar.W1);
                break;
            case 4:
                new mib(fnaVar.getContext(), fnaVar.K0).show();
                break;
            default:
                fnaVar.dismiss();
                break;
        }
    }
}
