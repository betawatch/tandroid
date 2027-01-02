// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class x78 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f98 b;

    public /* synthetic */ x78(f98 f98Var, byte b) {
        this.a = b;
        this.b = f98Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        f98 f98Var = this.b;
        switch (b) {
            case 0:
                f98Var.getClass();
                f98Var.o3 = ((Long) obj).longValue();
                d88 d88Var = f98Var.F1;
                if (d88Var != null) {
                    d88Var.Q(true);
                    f98Var.F1.S2();
                }
                f98Var.b0(true);
                break;
            default:
                usd usdVar = (usd) obj;
                if (usdVar != null) {
                    f98Var.m3 = usdVar;
                    rd7.w1(f98Var.g2).I0().W(f98Var.f1, usdVar, new m55(f98Var, usdVar, (byte) 22));
                    break;
                } else {
                    v9b v9bVar = f98Var.n0;
                    if (v9bVar != null) {
                        v9bVar.n1 = false;
                        v9bVar.U();
                        break;
                    }
                }
                break;
        }
    }
}
