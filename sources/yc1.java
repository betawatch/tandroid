// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class yc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zc1 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ yc1(zc1 zc1Var, boolean z, byte b) {
        this.a = b;
        this.b = zc1Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        zc1 zc1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    zc1Var.V0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    zc1Var.Z0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
