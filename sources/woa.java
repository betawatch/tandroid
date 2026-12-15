// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class woa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tsa b;
    public final /* synthetic */ int c;

    public /* synthetic */ woa(tsa tsaVar, int i, byte b) {
        this.a = b;
        this.b = tsaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        tsa tsaVar = this.b;
        switch (b) {
            case 0:
                tsaVar.Y0(i, tsaVar.m1, tsaVar.y1);
                break;
            case 1:
                tsaVar.r1(i, false);
                break;
            case 2:
                tsaVar.s1(i);
                break;
            case 3:
                tsaVar.Z0(i, tsaVar.m1, tsaVar.y1);
                break;
            default:
                tsaVar.s1(i);
                break;
        }
    }
}
