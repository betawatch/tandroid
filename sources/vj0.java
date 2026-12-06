// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ CharSequence c;
    public final /* synthetic */ fk0 d;

    public /* synthetic */ vj0(fk0 fk0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = fk0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        fk0 fk0Var = this.d;
        switch (b) {
            case 0:
                qk0 qk0Var = fk0Var.m0;
                q1e q1eVar = qk0Var.c;
                if (q1eVar == null) {
                    q1eVar = new nk0();
                    qk0Var.c = q1eVar;
                }
                q1eVar.a(i, charSequence);
                break;
            default:
                fk0Var.U(i, charSequence);
                break;
        }
    }
}
