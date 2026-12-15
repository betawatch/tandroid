// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ye implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xmc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ ye(byte b, xmc xmcVar, boolean[] zArr) {
        this.a = b;
        this.b = xmcVar;
        this.c = zArr;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        xmc xmcVar = this.b;
        switch (b) {
            case 0:
                xmcVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                xmcVar.a(Boolean.TRUE);
                zArr[0] = true;
                deVar.dismiss();
                break;
        }
    }
}
