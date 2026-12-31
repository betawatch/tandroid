// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class wb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ jxb c;
    public final /* synthetic */ long d;

    public /* synthetic */ wb7(gg7 gg7Var, jxb jxbVar, long j, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = jxbVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        jxb jxbVar = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                gg7Var.D(j, jxbVar.text);
                ws7.f(gg7Var.currentAccount).k(ws7.N5, Long.valueOf(j));
                break;
            default:
                gg7Var.D(j, jxbVar.text);
                gg7Var.q1.remove(Long.valueOf(j));
                break;
        }
    }
}
