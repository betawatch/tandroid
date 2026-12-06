// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ co3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ yn3(co3 co3Var, int i, byte b) {
        this.a = b;
        this.b = co3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                co3 co3Var = this.b;
                co3Var.postOnAnimation(new yn3(co3Var, this.c, b));
                break;
            default:
                co3 co3Var2 = this.b;
                int i = this.c;
                if (co3Var2.e && !co3Var2.r && i == co3Var2.F) {
                    co3Var2.y = true;
                    co3Var2.requestRender();
                    break;
                }
                break;
        }
    }
}
