// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class y3b implements xkc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ o5b b;
    public final /* synthetic */ int c;
    public final /* synthetic */ xkc d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ xkc f;

    public /* synthetic */ y3b(o5b o5bVar, int i, xkc xkcVar, boolean[] zArr, xkc xkcVar2) {
        this.b = o5bVar;
        this.c = i;
        this.d = xkcVar;
        this.e = zArr;
        this.f = xkcVar2;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        xkc xkcVar = this.f;
        boolean[] zArr = this.e;
        xkc xkcVar2 = this.d;
        int i = this.c;
        o5b o5bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    o5bVar.P();
                }
                if (xkcVar2 != null) {
                    xkcVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (xkcVar != null) {
                    xkcVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    o5bVar.P();
                }
                if (xkcVar2 != null) {
                    xkcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (xkcVar != null) {
                    xkcVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ y3b(o5b o5bVar, boolean[] zArr, int i, xkc xkcVar, xkc xkcVar2) {
        this.b = o5bVar;
        this.e = zArr;
        this.c = i;
        this.d = xkcVar;
        this.f = xkcVar2;
    }
}
