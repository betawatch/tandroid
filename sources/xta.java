// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class xta implements xjf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ nva b;
    public final /* synthetic */ int c;
    public final /* synthetic */ xjf d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ xjf f;

    public /* synthetic */ xta(nva nvaVar, int i, xjf xjfVar, boolean[] zArr, xjf xjfVar2) {
        this.b = nvaVar;
        this.c = i;
        this.d = xjfVar;
        this.e = zArr;
        this.f = xjfVar2;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        xjf xjfVar = this.f;
        boolean[] zArr = this.e;
        xjf xjfVar2 = this.d;
        int i = this.c;
        nva nvaVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    nvaVar.P();
                }
                if (xjfVar2 != null) {
                    xjfVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (xjfVar != null) {
                    xjfVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    nvaVar.P();
                }
                if (xjfVar2 != null) {
                    xjfVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (xjfVar != null) {
                    xjfVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xta(nva nvaVar, boolean[] zArr, int i, xjf xjfVar, xjf xjfVar2) {
        this.b = nvaVar;
        this.e = zArr;
        this.c = i;
        this.d = xjfVar;
        this.f = xjfVar2;
    }
}
