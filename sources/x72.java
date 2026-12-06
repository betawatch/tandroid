// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class x72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t82 b;
    public final /* synthetic */ int c;

    public /* synthetic */ x72(t82 t82Var, int i, byte b) {
        this.a = b;
        this.b = t82Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        t82 t82Var = this.b;
        switch (b) {
            case 0:
                t82Var.v0(i, null);
                break;
            case 1:
                t82Var.r0(i);
                break;
            default:
                t82Var.v0(i, null);
                break;
        }
    }
}
