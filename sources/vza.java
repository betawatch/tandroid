// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3b b;
    public final /* synthetic */ long c;

    public /* synthetic */ vza(h3b h3bVar, long j, byte b) {
        this.a = b;
        this.b = h3bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        long j = this.c;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                h3bVar.T1(j);
                break;
            case 1:
                h3bVar.T1(j);
                break;
            case 2:
                tza tzaVar = h3bVar.p3;
                h3bVar.v2(1, true, null);
                if (j > 0) {
                    bm.r(tzaVar);
                    bm.f3(tzaVar);
                    break;
                }
                break;
            case 3:
                h3bVar.T1(j);
                break;
            case 4:
                h3bVar.T1(j);
                break;
            case 5:
                h3bVar.P1(j);
                break;
            case 6:
                h3bVar.T1(j);
                break;
            case 7:
                m7b m7bVar = new m7b(h3bVar.getContext(), h3bVar.H0, this.c, 10, null, new fqa(h3bVar, new boolean[]{false}, (byte) 13), 0L);
                m7bVar.setOnDismissListener(new q0b(h3bVar, b2));
                m7bVar.show();
                break;
            case 8:
                h3bVar.P1(j);
                break;
            case 9:
                h3bVar.T1(j);
                break;
            case 10:
                h3bVar.P1(j);
                break;
            case 11:
                h3bVar.T1(j);
                break;
            default:
                h3bVar.P1(j);
                break;
        }
    }
}
