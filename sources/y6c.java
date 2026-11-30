// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class y6c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r7c b;
    public final /* synthetic */ String c;
    public final /* synthetic */ y57 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ y6c(r7c r7cVar, String str, y57 y57Var, long j, int i, byte b) {
        this.a = b;
        this.b = r7cVar;
        this.c = str;
        this.d = y57Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                r7c r7cVar = this.b;
                y57 y57Var = this.d;
                long j = this.e;
                int i = this.f;
                ute.b(str, new c7c(r7cVar, y57Var, j, i), new c7c(r7cVar, y57Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                y57 y57Var2 = this.d;
                y57Var2.k.originalLanguage = str;
                r7c r7cVar2 = this.b;
                r7cVar2.getMessagesStorage().Z1(this.e, y57Var2.k);
                r7cVar2.w.remove(Integer.valueOf(this.f));
                r7cVar2.e(y57Var2);
                break;
        }
    }
}
