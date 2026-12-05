// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y2b implements fkc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ o4b b;
    public final /* synthetic */ int c;
    public final /* synthetic */ fkc d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ fkc f;

    public /* synthetic */ y2b(o4b o4bVar, int i, fkc fkcVar, boolean[] zArr, fkc fkcVar2) {
        this.b = o4bVar;
        this.c = i;
        this.d = fkcVar;
        this.e = zArr;
        this.f = fkcVar2;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        fkc fkcVar = this.f;
        boolean[] zArr = this.e;
        fkc fkcVar2 = this.d;
        int i = this.c;
        o4b o4bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    o4bVar.P();
                }
                if (fkcVar2 != null) {
                    fkcVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (fkcVar != null) {
                    fkcVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    o4bVar.P();
                }
                if (fkcVar2 != null) {
                    fkcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (fkcVar != null) {
                    fkcVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ y2b(o4b o4bVar, boolean[] zArr, int i, fkc fkcVar, fkc fkcVar2) {
        this.b = o4bVar;
        this.e = zArr;
        this.c = i;
        this.d = fkcVar;
        this.f = fkcVar2;
    }
}
