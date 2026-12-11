// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xe implements ud {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xkc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ xe(byte b, xkc xkcVar, boolean[] zArr) {
        this.a = b;
        this.b = xkcVar;
        this.c = zArr;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        xkc xkcVar = this.b;
        switch (b) {
            case 0:
                xkcVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                xkcVar.a(Boolean.TRUE);
                zArr[0] = true;
                ceVar.dismiss();
                break;
        }
    }
}
