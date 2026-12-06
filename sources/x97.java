// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class x97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ga7 b;

    public /* synthetic */ x97(ga7 ga7Var, byte b) {
        this.a = b;
        this.b = ga7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ga7 ga7Var = this.b;
        switch (b) {
            case 0:
                boolean z = ga7Var.d0.d.r;
                xu xuVar = ga7Var.f;
                if (!z) {
                    xuVar.B0(xuVar.computeVerticalScrollRange() - (xuVar.computeVerticalScrollExtent() + xuVar.computeVerticalScrollOffset()), yt7.Y3, uc2.V);
                    break;
                } else {
                    xuVar.B0(-xuVar.computeVerticalScrollOffset(), yt7.Y3, uc2.V);
                    break;
                }
            default:
                ga7Var.g(true, false);
                break;
        }
    }
}
