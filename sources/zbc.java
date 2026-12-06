// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class zbc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tcc b;
    public final /* synthetic */ String c;
    public final /* synthetic */ k97 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ zbc(tcc tccVar, String str, k97 k97Var, long j, int i, byte b) {
        this.a = b;
        this.b = tccVar;
        this.c = str;
        this.d = k97Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                tcc tccVar = this.b;
                k97 k97Var = this.d;
                long j = this.e;
                int i = this.f;
                e0f.b(str, new dcc(tccVar, k97Var, j, i), new dcc(tccVar, k97Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                k97 k97Var2 = this.d;
                k97Var2.k.originalLanguage = str;
                tcc tccVar2 = this.b;
                tccVar2.getMessagesStorage().a2(this.e, k97Var2.k);
                tccVar2.x.remove(Integer.valueOf(this.f));
                tccVar2.f(k97Var2);
                break;
        }
    }
}
