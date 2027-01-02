// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class vta implements qjf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ xjf b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ qjf d;

    public /* synthetic */ vta(xjf xjfVar, boolean[] zArr, qjf qjfVar) {
        this.b = xjfVar;
        this.c = zArr;
        this.d = qjfVar;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        qjf qjfVar = this.d;
        boolean[] zArr = this.c;
        xjf xjfVar = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                zArr[0] = true;
                qjfVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (xjfVar != null) {
                    xjfVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (xjfVar != null) {
                    xjfVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                qjfVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
        }
    }

    public /* synthetic */ vta(boolean[] zArr, qjf qjfVar, xjf xjfVar) {
        this.c = zArr;
        this.d = qjfVar;
        this.b = xjfVar;
    }
}
