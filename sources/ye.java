// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ye implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cnc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ ye(byte b, cnc cncVar, boolean[] zArr) {
        this.a = b;
        this.b = cncVar;
        this.c = zArr;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        cnc cncVar = this.b;
        switch (b) {
            case 0:
                cncVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                cncVar.a(Boolean.TRUE);
                zArr[0] = true;
                deVar.dismiss();
                break;
        }
    }
}
