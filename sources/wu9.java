// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class wu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zu9 b;

    public /* synthetic */ wu9(zu9 zu9Var, byte b) {
        this.a = b;
        this.b = zu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zu9 zu9Var = this.b;
        switch (b) {
            case 0:
                if (zu9Var.W != 0) {
                    zu9Var.V = true;
                    break;
                }
                break;
            default:
                zu9Var.c();
                break;
        }
    }
}
