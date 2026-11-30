// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wrc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ otc b;

    public /* synthetic */ wrc(otc otcVar, byte b) {
        this.a = b;
        this.b = otcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u35 u35Var;
        u35 u35Var2;
        byte b = this.a;
        otc otcVar = this.b;
        switch (b) {
            case 0:
                tvc tvcVar = otcVar.k0;
                if (tvcVar != null && (u35Var = otcVar.H0) != null) {
                    tvcVar.a0(u35Var);
                }
                u35 u35Var3 = otcVar.H0;
                boolean z = (u35Var3 == null || u35Var3.a.isEmpty()) ? false : true;
                if (otcVar.g0 != z) {
                    otcVar.N0(z);
                }
                if (z && otcVar.I0) {
                    hwc hwcVar = otcVar.j0;
                    if (hwcVar != null) {
                        hwcVar.b(false);
                    }
                    if (otcVar.g0) {
                        otcVar.I0 = false;
                        otcVar.f0 = 1;
                        kr1 kr1Var = otcVar.s0;
                        if (kr1Var != null) {
                            kr1Var.setPosition(1);
                        }
                    } else {
                        otcVar.I0 = true;
                    }
                }
                va vaVar = otcVar.a;
                if (vaVar != null && vaVar.g3 != null) {
                    otcVar.a1(true);
                    break;
                }
                break;
            case 1:
                otcVar.g0(false);
                break;
            case 2:
                otcVar.F0();
                break;
            case 3:
                hcc hccVar = otcVar.u0[1];
                if (otcVar.f0 == 1 && hccVar != null && hccVar.H && (u35Var2 = otcVar.H0) != null && !u35Var2.i && !u35Var2.g && u35Var2.m == null && hccVar.f3.M0() >= hccVar.g3.E.size() - 3) {
                    otcVar.H0.e();
                    break;
                }
                break;
            case 4:
                if (otcVar.S.isAttachedToWindow()) {
                    if (!otcVar.a.canScrollVertically(-1)) {
                        otcVar.a.f3.g1(0, 0);
                    }
                    otcVar.S.requestLayout();
                    break;
                }
                break;
            case 5:
                otcVar.h0();
                break;
            case 6:
                otcVar.W0();
                break;
            case 7:
                otcVar.Q0 = null;
                break;
            case 8:
                otcVar.S.post(new wrc(otcVar, (byte) 4));
                break;
            case 9:
                e31.b0(otcVar).N(sc6.M0(2131745581, null), sc6.M0(2131751062, null)).j();
                break;
            case 10:
                otcVar.y0();
                break;
            case 11:
                otcVar.presentFragment(new cwc());
                break;
            default:
                otcVar.presentFragment(new ikb());
                break;
        }
    }
}
