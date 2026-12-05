// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wwc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pyc b;

    public /* synthetic */ wwc(pyc pycVar, byte b) {
        this.a = b;
        this.b = pycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q65 q65Var;
        q65 q65Var2;
        byte b = this.a;
        pyc pycVar = this.b;
        switch (b) {
            case 0:
                pycVar.presentFragment(new c1d());
                break;
            case 1:
                pycVar.presentFragment(new cpb());
                break;
            case 2:
                pycVar.A0();
                break;
            case 3:
                pycVar.B0();
                break;
            case 4:
                pycVar.K0(false);
                break;
            case 5:
                pycVar.l1();
                break;
            case 6:
                t0d t0dVar = pycVar.p0;
                if (t0dVar != null && (q65Var = pycVar.M0) != null) {
                    t0dVar.a0(q65Var);
                }
                q65 q65Var3 = pycVar.M0;
                boolean z = (q65Var3 == null || q65Var3.a.isEmpty()) ? false : true;
                if (pycVar.l0 != z) {
                    pycVar.R0(z);
                }
                if (z && pycVar.N0) {
                    h1d h1dVar = pycVar.o0;
                    if (h1dVar != null) {
                        h1dVar.b(false);
                    }
                    if (pycVar.l0) {
                        pycVar.N0 = false;
                        pycVar.k0 = 1;
                        is1 is1Var = pycVar.x0;
                        if (is1Var != null) {
                            is1Var.setPosition(1);
                        }
                    } else {
                        pycVar.N0 = true;
                    }
                }
                wa waVar = pycVar.a;
                if (waVar != null && waVar.g3 != null) {
                    pycVar.f1(true);
                    break;
                }
                break;
            case 7:
                pycVar.i0(false);
                break;
            case 8:
                pycVar.I0();
                break;
            case 9:
                fhc fhcVar = pycVar.z0[1];
                if (pycVar.k0 == 1 && fhcVar != null && fhcVar.H && (q65Var2 = pycVar.M0) != null && !q65Var2.i && !q65Var2.g && q65Var2.m == null && fhcVar.f3.M0() >= fhcVar.g3.E.size() - 3) {
                    pycVar.M0.e();
                    break;
                }
                break;
            case 10:
                pycVar.K0(true);
                break;
            case 11:
                pycVar.K0(false);
                break;
            case 12:
                pycVar.K0(false);
                break;
            case 13:
                if (pycVar.S.isAttachedToWindow()) {
                    if (!pycVar.a.canScrollVertically(-1)) {
                        pycVar.a.f3.g1(0, 0);
                    }
                    pycVar.S.requestLayout();
                    break;
                }
                break;
            case 14:
                pycVar.V0 = null;
                break;
            case 15:
                pycVar.j0();
                break;
            case 16:
                pycVar.b1();
                break;
            case 17:
                c41.b0(pycVar).N(ag6.M0(2131745533, null), ag6.M0(2131751062, null)).j();
                break;
            case 18:
                pycVar.S.post(new wwc(pycVar, (byte) 13));
                break;
            default:
                pycVar.z0();
                break;
        }
    }
}
