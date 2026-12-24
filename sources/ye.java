// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ye implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cqc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ ye(byte b, cqc cqcVar, boolean[] zArr) {
        this.a = b;
        this.b = cqcVar;
        this.c = zArr;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        cqc cqcVar = this.b;
        switch (b) {
            case 0:
                cqcVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                cqcVar.a(Boolean.TRUE);
                zArr[0] = true;
                deVar.dismiss();
                break;
        }
    }
}
