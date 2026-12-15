// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ye implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zmc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ ye(byte b, zmc zmcVar, boolean[] zArr) {
        this.a = b;
        this.b = zmcVar;
        this.c = zArr;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        zmc zmcVar = this.b;
        switch (b) {
            case 0:
                zmcVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                zmcVar.a(Boolean.TRUE);
                zArr[0] = true;
                deVar.dismiss();
                break;
        }
    }
}
