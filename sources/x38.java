// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class x38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a48 b;

    public /* synthetic */ x38(a48 a48Var, byte b) {
        this.a = b;
        this.b = a48Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a48 a48Var = this.b;
        switch (b) {
            case 0:
                a48Var.c = null;
                cp8 cp8Var = a48Var.a;
                if (cp8Var != null) {
                    cp8Var.Y();
                    break;
                }
                break;
            default:
                a48Var.b();
                break;
        }
    }
}
