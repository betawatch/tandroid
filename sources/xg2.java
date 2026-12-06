// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wh2 b;

    public /* synthetic */ xg2(wh2 wh2Var, byte b) {
        this.a = b;
        this.b = wh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wh2 wh2Var = this.b;
        switch (b) {
            case 0:
                wh2Var.u0();
                break;
            default:
                wh2Var.getMessagesController().e3(0, wh2Var.N, true);
                break;
        }
    }
}
