// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class y38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a48 b;
    public final /* synthetic */ jy c;

    public /* synthetic */ y38(a48 a48Var, jy jyVar, byte b) {
        this.a = b;
        this.b = a48Var;
        this.c = jyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jy jyVar = this.c;
        a48 a48Var = this.b;
        switch (b) {
            case 0:
                a48Var.p(jyVar, true);
                break;
            default:
                a48Var.f.f(new y38(a48Var, jyVar, (byte) 0));
                break;
        }
    }
}
