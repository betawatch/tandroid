// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eca b;

    public /* synthetic */ vba(eca ecaVar, byte b) {
        this.a = b;
        this.b = ecaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eca ecaVar = this.b;
        switch (b) {
            case 0:
                ecaVar.V0(false);
                break;
            case 1:
                ecaVar.V0(true);
                break;
            case 2:
                m2b m2bVar = new m2b(ecaVar.getContext(), ecaVar.P1, ecaVar.Q1, ecaVar.H0, null);
                long j = ecaVar.T1.id;
                String str = ecaVar.W1;
                m2bVar.h3 = true;
                x4b.v(m2bVar.a, false).H(j, new iy9(m2bVar, str, (byte) 9));
                break;
            case 3:
                j00.W0(ecaVar.H0, ecaVar.getContext(), ecaVar.T1);
                break;
            case 4:
                new r6b(ecaVar.getContext(), ecaVar.H0).show();
                break;
            default:
                ecaVar.dismiss();
                break;
        }
    }
}
