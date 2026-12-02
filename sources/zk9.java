// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zk9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl9 b;

    public /* synthetic */ zk9(rl9 rl9Var, byte b) {
        this.a = b;
        this.b = rl9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        rq9 T2;
        uq9 q;
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final rl9 rl9Var = this.b;
        switch (b) {
            case 0:
                rl9Var.o0();
                break;
            case 1:
                rl9Var.v0();
                break;
            case 2:
                if (!rl9Var.Q.H2()) {
                    rl9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                vl9 vl9Var = rl9Var.Q.R3;
                if (vl9Var != null) {
                    vl9Var.k();
                    break;
                }
                break;
            case 4:
                vl9 vl9Var2 = rl9Var.Q.R3;
                if (vl9Var2 != null) {
                    vl9Var2.i();
                    break;
                }
                break;
            case 5:
                rl9Var.l0();
                break;
            case 6:
                rl9 rl9Var2 = this.b;
                if (!rl9Var2.C0) {
                    if (rl9Var2.B0 == null) {
                        w34 w34Var = new w34(rl9Var2, true, false, false, rl9Var2.getParentActivity(), true, null, rl9Var2.P, true, rl9Var2.getResourceProvider(), false, false);
                        rl9Var2.B0 = w34Var;
                        w34Var.setVisibility(8);
                        w34 w34Var2 = rl9Var2.B0;
                        w34Var2.x2 = false;
                        w34Var2.setDelegate(new kl9(rl9Var2));
                        int indexOfChild = rl9Var2.P.indexOfChild(rl9Var2.b0);
                        if (indexOfChild < 0) {
                            indexOfChild = rl9Var2.P.getChildCount();
                        }
                        FrameLayout.LayoutParams e = vxe.e(-1, rl9Var2.g0(), 87);
                        e.bottomMargin = rl9Var2.U0;
                        rl9Var2.P.addView(rl9Var2.B0, indexOfChild, e);
                    }
                    int g0 = rl9Var2.g0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) rl9Var2.B0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = vxe.e(-1, g0, 87);
                    } else {
                        layoutParams.height = g0;
                    }
                    layoutParams.bottomMargin = rl9Var2.U0;
                    rl9Var2.B0.setLayoutParams(layoutParams);
                    rl9Var2.B0.setVisibility(0);
                    rl9Var2.C0 = true;
                    rl9Var2.E0 = g0 + rl9Var2.U0;
                    xk9 R2 = rl9Var2.Q.R2();
                    if (R2 != null) {
                        gl.u1(R2);
                    }
                    rl9Var2.e0();
                    rl9Var2.c0.j(uz1.d, true);
                    break;
                } else {
                    rl9Var2.h0(true);
                    xk9 R22 = rl9Var2.Q.R2();
                    if (R22 != null) {
                        R22.O();
                        gl.F3(R22);
                        break;
                    }
                }
                break;
            case 7:
                hx5 hx5Var = rl9Var.y0;
                if (hx5Var != null) {
                    hx5Var.v();
                    rl9Var.y0 = null;
                }
                final hx5 K = hx5.K(rl9Var, view);
                K.b0 = true;
                xk0 S2 = rl9Var.Q.S2();
                K.i(S2 == null || !S2.b(), R.drawable.field_carret_empty, null, ue6.M0(2131753984, null), new yk9(rl9Var, S2, (byte) 6));
                K.i((S2 == null || !S2.b() || S2.a() || S2.c()) ? false : true, R.drawable.iv_list, null, ue6.M0(2131753990, null), new yk9(rl9Var, S2, (byte) 7));
                K.i(S2 != null && S2.b() && !S2.a() && S2.c(), R.drawable.iv_ordered_list, null, ue6.M0(2131753987, null), new yk9(rl9Var, S2, (byte) 8));
                K.i(S2 != null && S2.b() && S2.a() && !S2.c(), R.drawable.iv_todo, null, ue6.M0(2131753989, null), new yk9(rl9Var, S2, (byte) 9));
                boolean z = S2 != null && (S2.b instanceof TL_iv.pageBlockDetails);
                String M0 = ue6.M0(2131753972, null);
                in9 in9Var = rl9Var.Q;
                Objects.requireNonNull(in9Var);
                K.i(z, R.drawable.iv_details, null, M0, new o82(in9Var, (byte) 1));
                boolean n2 = rl9Var.Q.n2();
                boolean q2 = rl9Var.Q.q2();
                if (n2 || q2) {
                    K.k();
                    if (n2) {
                        K.b(R.drawable.iv_list_tab, ue6.M0(2131753998, null), new Runnable() { // from class: gl9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                hx5 hx5Var2 = K;
                                rl9 rl9Var3 = rl9Var;
                                switch (b4) {
                                    case 0:
                                        rl9Var3.Q.t3(false);
                                        hx5Var2.v();
                                        break;
                                    default:
                                        rl9Var3.Q.t3(true);
                                        hx5Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (q2) {
                        K.b(R.drawable.iv_list_untab, ue6.M0(2131753983, null), new Runnable() { // from class: gl9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                hx5 hx5Var2 = K;
                                rl9 rl9Var3 = rl9Var;
                                switch (b4) {
                                    case 0:
                                        rl9Var3.Q.t3(false);
                                        hx5Var2.v();
                                        break;
                                    default:
                                        rl9Var3.Q.t3(true);
                                        hx5Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                K.f0 = true;
                K.c0();
                rl9Var.y0 = K;
                break;
            case 8:
                hx5 hx5Var2 = rl9Var.y0;
                if (hx5Var2 != null) {
                    hx5Var2.v();
                    rl9Var.y0 = null;
                }
                in9 in9Var2 = rl9Var.Q;
                rq9 rq9Var = in9Var2.q4;
                if (rq9Var == null && (T2 = in9Var2.T2()) != null && T2.getModel() != null) {
                    View findFocus = rl9Var.Q.findFocus();
                    if ((findFocus instanceof xk9) && (q = T2.q((xk9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        rl9Var.Q.h2(T2);
                        if (T2.I.add(pagetablecell)) {
                            T2.w.invalidate();
                            T2.v();
                        }
                        rq9Var = T2;
                    }
                }
                if (rq9Var != null && rq9Var.getModel() != null && !rq9Var.I.isEmpty()) {
                    rl9Var.Q.N4(rq9Var);
                    break;
                } else {
                    rl9Var.Q.T1(er9.t(2, 2));
                    break;
                }
                break;
            case 9:
                hx5 hx5Var3 = rl9Var.y0;
                if (hx5Var3 != null) {
                    hx5Var3.v();
                    rl9Var.y0 = null;
                }
                xk0 S22 = rl9Var.Q.S2();
                if (S22 != null) {
                    TL_iv.PageBlock pageBlock = S22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                w82.o0(rl9Var.getParentActivity(), (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) ? "" : pageblockmath.source, new z55(rl9Var, pageblockmath, (byte) 28), rl9Var.getResourceProvider());
                break;
            case 10:
                rl9Var.v0();
                z97 z97Var = rl9Var.P0;
                if (z97Var != null) {
                    z97Var.f(true);
                    rl9Var.P0 = null;
                    break;
                }
                break;
            case 11:
                rl9Var.Q.j4 = null;
                rl9Var.q0(90, 0);
                break;
            case 12:
                rl9Var.Q.Z4();
                rl9Var.D0();
                break;
            case 13:
                rl9Var.Q.f4(view);
                break;
            case 14:
                rl9Var.Q.g4();
                break;
            case 15:
                rl9Var.Q.d4();
                break;
            default:
                rl9Var.Q.h4();
                break;
        }
    }
}
