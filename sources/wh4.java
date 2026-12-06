// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi4 b;

    public /* synthetic */ wh4(vi4 vi4Var, byte b) {
        this.a = b;
        this.b = vi4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vi4 vi4Var = this.b;
        switch (b) {
            case 0:
                vi4Var.p0();
                break;
            default:
                vi4Var.o0();
                break;
        }
    }
}
