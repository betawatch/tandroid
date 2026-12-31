// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class xya implements yjf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ l0b b;
    public final /* synthetic */ int c;
    public final /* synthetic */ yjf d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ yjf f;

    public /* synthetic */ xya(l0b l0bVar, int i, yjf yjfVar, boolean[] zArr, yjf yjfVar2) {
        this.b = l0bVar;
        this.c = i;
        this.d = yjfVar;
        this.e = zArr;
        this.f = yjfVar2;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        yjf yjfVar = this.f;
        boolean[] zArr = this.e;
        yjf yjfVar2 = this.d;
        int i = this.c;
        l0b l0bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    l0bVar.P();
                }
                if (yjfVar2 != null) {
                    yjfVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (yjfVar != null) {
                    yjfVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    l0bVar.P();
                }
                if (yjfVar2 != null) {
                    yjfVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (yjfVar != null) {
                    yjfVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xya(l0b l0bVar, boolean[] zArr, int i, yjf yjfVar, yjf yjfVar2) {
        this.b = l0bVar;
        this.e = zArr;
        this.c = i;
        this.d = yjfVar;
        this.f = yjfVar2;
    }
}
