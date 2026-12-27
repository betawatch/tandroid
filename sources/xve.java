// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xve implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pxe b;

    public /* synthetic */ xve(pxe pxeVar, byte b) {
        this.a = b;
        this.b = pxeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        me5 me5Var;
        me5 me5Var2;
        byte b = this.a;
        pxe pxeVar = this.b;
        switch (b) {
            case 0:
                pxeVar.presentFragment(new f0f());
                break;
            case 1:
                pxeVar.presentFragment(new ild());
                break;
            case 2:
                pxeVar.I0();
                break;
            case 3:
                pxeVar.J0();
                break;
            case 4:
                pxeVar.U0(false);
                break;
            case 5:
                pxeVar.w1();
                break;
            case 6:
                uze uzeVar = pxeVar.s0;
                if (uzeVar != null && (me5Var = pxeVar.P0) != null) {
                    uzeVar.a0(me5Var);
                }
                me5 me5Var3 = pxeVar.P0;
                boolean z = (me5Var3 == null || me5Var3.a.isEmpty()) ? false : true;
                if (pxeVar.o0 != z) {
                    pxeVar.b1(z);
                }
                if (z && pxeVar.Q0) {
                    k0f k0fVar = pxeVar.r0;
                    if (k0fVar != null) {
                        k0fVar.b(false);
                    }
                    if (pxeVar.o0) {
                        pxeVar.Q0 = false;
                        pxeVar.n0 = 1;
                        zt1 zt1Var = pxeVar.A0;
                        if (zt1Var != null) {
                            zt1Var.setPosition(1);
                        }
                    } else {
                        pxeVar.Q0 = true;
                    }
                }
                za zaVar = pxeVar.a;
                if (zaVar != null && zaVar.j3 != null) {
                    pxeVar.q1(true);
                    break;
                }
                break;
            case 7:
                pxeVar.q0(false);
                break;
            case 8:
                pxeVar.S0();
                break;
            case 9:
                cee ceeVar = pxeVar.C0[1];
                if (pxeVar.n0 == 1 && ceeVar != null && ceeVar.K && (me5Var2 = pxeVar.P0) != null && !me5Var2.i && !me5Var2.g && me5Var2.m == null && ceeVar.i3.M0() >= ceeVar.j3.H.size() - 3) {
                    pxeVar.P0.f();
                    break;
                }
                break;
            case 10:
                pxeVar.U0(true);
                break;
            case 11:
                pxeVar.U0(false);
                break;
            case 12:
                pxeVar.U0(false);
                break;
            case 13:
                if (pxeVar.V.isAttachedToWindow()) {
                    if (!pxeVar.a.canScrollVertically(-1)) {
                        pxeVar.a.i3.g1(0, 0);
                    }
                    pxeVar.V.requestLayout();
                    break;
                }
                break;
            case 14:
                pxeVar.Y0 = null;
                break;
            case 15:
                pxeVar.r0();
                break;
            case 16:
                pxeVar.m1();
                break;
            case 17:
                pxeVar.V.post(new xve(pxeVar, (byte) 13));
                break;
            case 18:
                x51.b0(pxeVar).N(qo6.M0(2131745423, null), qo6.M0(2131751028, null)).j();
                break;
            default:
                pxeVar.H0();
                break;
        }
    }
}
