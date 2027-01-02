// default package

import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class z9f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qaf b;
    public final /* synthetic */ int c;
    public final /* synthetic */ h1d d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;

    public /* synthetic */ z9f(qaf qafVar, int i, h1d h1dVar, String str, String str2, byte b) {
        this.a = b;
        this.b = qafVar;
        this.c = i;
        this.d = h1dVar;
        this.e = str;
        this.f = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qaf qafVar = this.b;
                int i = qafVar.R1;
                int i2 = this.c;
                if (i2 == i) {
                    eg8 eg8Var = qafVar.x1;
                    x76 x76Var = qafVar.y1;
                    if (qafVar.Q1 == null) {
                        hab habVar = new hab(qafVar.getContext());
                        qafVar.Q1 = habVar;
                        habVar.setPadding(pm.M(22.0f), pm.M(12.0f), pm.M(22.0f), pm.M(6.0f));
                        qafVar.Q1.getPaint().setTextSize(pm.M(yda.S0));
                        qafVar.Q1.setTextColor(eve.u0(eve.d5, qafVar.K0));
                        qafVar.Q1.setLinkColor(eve.u0(eve.Rc, qafVar.K0));
                        qafVar.Q1.d(x76Var);
                        qafVar.Q1.setUntranslatedAlpha(0.2f);
                    }
                    x76Var.setBreakStrategy(0);
                    h1d h1dVar = new h1d();
                    h1d h1dVar2 = this.d;
                    String str = this.e;
                    String str2 = this.f;
                    rc6 e = d3i.e(h1dVar2, h1dVar, str, str2);
                    qafVar.Q1.setOnSettled(null);
                    qafVar.Q1.setOriginal(qafVar.J0(h1dVar2));
                    qafVar.Q1.c("", 0, e.e, e.f, e.g, false);
                    if (qafVar.Q1.getParent() != eg8Var) {
                        pm.F2(qafVar.Q1);
                        eg8Var.addView(qafVar.Q1, f2i.c(-2.0f, -1));
                    }
                    x76Var.setMinHeight(0);
                    x76Var.setVisibility(8);
                    qafVar.Q1.setVisibility(0);
                    qafVar.G1.D(eg8Var);
                    z9f z9fVar = new z9f(qafVar, i2, h1dVar2, str, str2, (byte) 1);
                    if (!qafVar.S1) {
                        if (qafVar.T1 == null) {
                            pm.i3(qafVar.U1, 700L);
                        }
                        qafVar.T1 = z9fVar;
                        break;
                    } else {
                        z9fVar.run();
                        break;
                    }
                }
                break;
            default:
                qaf qafVar2 = this.b;
                int i3 = qafVar2.R1;
                int i4 = this.c;
                if (i4 == i3) {
                    qafVar2.P1 = LocalTranslate.m(this.d, this.e, this.f, true, new pe((Object) qafVar2, i4, (byte) 22));
                    break;
                }
                break;
        }
    }
}
