// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ze implements wd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yvc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ ze(byte b, yvc yvcVar, boolean[] zArr) {
        this.a = b;
        this.b = yvcVar;
        this.c = zArr;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        yvc yvcVar = this.b;
        switch (b) {
            case 0:
                yvcVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                yvcVar.a(Boolean.TRUE);
                zArr[0] = true;
                eeVar.dismiss();
                break;
        }
    }
}
