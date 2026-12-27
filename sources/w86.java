// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b96 b;
    public final /* synthetic */ xjc c;
    public final /* synthetic */ long d;

    public /* synthetic */ w86(b96 b96Var, xjc xjcVar, long j, byte b) {
        this.a = b;
        this.b = b96Var;
        this.c = xjcVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xjc xjcVar = this.c;
        b96 b96Var = this.b;
        switch (b) {
            case 0:
                wp7.w1(b96Var.a).q4(xjcVar.users, false);
                vs0.b(b96Var.a).c(this.d, xjcVar.bot_id, xjcVar.query_id, false);
                break;
            default:
                wp7.w1(b96Var.a).q4(xjcVar.users, false);
                vs0.b(b96Var.a).c(this.d, xjcVar.bot_id, xjcVar.query_id, false);
                break;
        }
    }
}
