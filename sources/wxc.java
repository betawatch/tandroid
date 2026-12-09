// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ozc b;

    public /* synthetic */ wxc(ozc ozcVar, byte b) {
        this.a = b;
        this.b = ozcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c85 c85Var;
        c85 c85Var2;
        byte b = this.a;
        ozc ozcVar = this.b;
        switch (b) {
            case 0:
                ozcVar.presentFragment(new c2d());
                break;
            case 1:
                ozcVar.presentFragment(new gqb());
                break;
            case 2:
                ozcVar.A0();
                break;
            case 3:
                ozcVar.B0();
                break;
            case 4:
                ozcVar.K0(false);
                break;
            case 5:
                ozcVar.l1();
                break;
            case 6:
                t1d t1dVar = ozcVar.p0;
                if (t1dVar != null && (c85Var = ozcVar.M0) != null) {
                    t1dVar.a0(c85Var);
                }
                c85 c85Var3 = ozcVar.M0;
                boolean z = (c85Var3 == null || c85Var3.a.isEmpty()) ? false : true;
                if (ozcVar.l0 != z) {
                    ozcVar.R0(z);
                }
                if (z && ozcVar.N0) {
                    i2d i2dVar = ozcVar.o0;
                    if (i2dVar != null) {
                        i2dVar.b(false);
                    }
                    if (ozcVar.l0) {
                        ozcVar.N0 = false;
                        ozcVar.k0 = 1;
                        ts1 ts1Var = ozcVar.x0;
                        if (ts1Var != null) {
                            ts1Var.setPosition(1);
                        }
                    } else {
                        ozcVar.N0 = true;
                    }
                }
                za zaVar = ozcVar.a;
                if (zaVar != null && zaVar.h3 != null) {
                    ozcVar.f1(true);
                    break;
                }
                break;
            case 7:
                ozcVar.i0(false);
                break;
            case 8:
                ozcVar.I0();
                break;
            case 9:
                gic gicVar = ozcVar.z0[1];
                if (ozcVar.k0 == 1 && gicVar != null && gicVar.H && (c85Var2 = ozcVar.M0) != null && !c85Var2.i && !c85Var2.g && c85Var2.m == null && gicVar.g3.M0() >= gicVar.h3.E.size() - 3) {
                    ozcVar.M0.e();
                    break;
                }
                break;
            case 10:
                ozcVar.K0(true);
                break;
            case 11:
                ozcVar.K0(false);
                break;
            case 12:
                ozcVar.K0(false);
                break;
            case 13:
                if (ozcVar.S.isAttachedToWindow()) {
                    if (!ozcVar.a.canScrollVertically(-1)) {
                        ozcVar.a.g3.g1(0, 0);
                    }
                    ozcVar.S.requestLayout();
                    break;
                }
                break;
            case 14:
                ozcVar.V0 = null;
                break;
            case 15:
                ozcVar.j0();
                break;
            case 16:
                ozcVar.b1();
                break;
            case 17:
                m41.b0(ozcVar).N(kh6.M0(2131745525, null), kh6.M0(2131751063, null)).j();
                break;
            case 18:
                ozcVar.S.post(new wxc(ozcVar, (byte) 13));
                break;
            default:
                ozcVar.z0();
                break;
        }
    }
}
