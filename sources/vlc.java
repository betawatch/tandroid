// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vlc implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ amc b;

    public /* synthetic */ vlc(amc amcVar, byte b) {
        this.a = b;
        this.b = amcVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        amc amcVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                amcVar.dismiss();
                break;
            default:
                amcVar.e2 = (String) obj;
                bua buaVar = amcVar.l2;
                bm.r(buaVar);
                bm.g3(buaVar, 350L);
                break;
        }
    }
}
