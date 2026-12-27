// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class web implements jhe {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ jhe c;
    public final /* synthetic */ qhe d;

    public /* synthetic */ web(qhe qheVar, boolean[] zArr, jhe jheVar) {
        this.d = qheVar;
        this.b = zArr;
        this.c = jheVar;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        qhe qheVar = this.d;
        jhe jheVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (qheVar != null) {
                    qheVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                jheVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                jheVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (qheVar != null) {
                    qheVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ web(boolean[] zArr, jhe jheVar, qhe qheVar) {
        this.b = zArr;
        this.c = jheVar;
        this.d = qheVar;
    }
}
