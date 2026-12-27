// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d96 b;
    public final /* synthetic */ flc c;
    public final /* synthetic */ long d;

    public /* synthetic */ y86(d96 d96Var, flc flcVar, long j, byte b) {
        this.a = b;
        this.b = d96Var;
        this.c = flcVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        flc flcVar = this.c;
        d96 d96Var = this.b;
        switch (b) {
            case 0:
                kq7.w1(d96Var.a).q4(flcVar.users, false);
                vs0.b(d96Var.a).c(this.d, flcVar.bot_id, flcVar.query_id, false);
                break;
            default:
                kq7.w1(d96Var.a).q4(flcVar.users, false);
                vs0.b(d96Var.a).c(this.d, flcVar.bot_id, flcVar.query_id, false);
                break;
        }
    }
}
