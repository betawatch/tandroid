// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ye implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qmc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ ye(byte b, qmc qmcVar, boolean[] zArr) {
        this.a = b;
        this.b = qmcVar;
        this.c = zArr;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        qmc qmcVar = this.b;
        switch (b) {
            case 0:
                qmcVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                qmcVar.a(Boolean.TRUE);
                zArr[0] = true;
                deVar.dismiss();
                break;
        }
    }
}
