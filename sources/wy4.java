// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yy4 b;

    public /* synthetic */ wy4(yy4 yy4Var, byte b) {
        this.a = b;
        this.b = yy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yy4 yy4Var = this.b;
        switch (b) {
            case 0:
                yy4Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + yy4Var.h;
                jl3 jl3Var = new jl3(of4.l(3, "onlySelect", "dialogsType", true));
                jl3Var.H2 = new sv3(yy4Var, str, (byte) 7);
                yy4Var.e.presentFragment(jl3Var);
                ((zy4) yy4Var).r.dismiss();
                break;
        }
    }
}
