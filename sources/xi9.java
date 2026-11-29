// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xi9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj9 b;

    public /* synthetic */ xi9(qj9 qj9Var, byte b) {
        this.a = b;
        this.b = qj9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        po9 P2;
        so9 q;
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final qj9 qj9Var = this.b;
        switch (b) {
            case 0:
                qj9Var.o0();
                break;
            case 1:
                qj9Var.v0();
                break;
            case 2:
                if (!qj9Var.Q.D2()) {
                    qj9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                uj9 uj9Var = qj9Var.Q.R3;
                if (uj9Var != null) {
                    uj9Var.k();
                    break;
                }
                break;
            case 4:
                uj9 uj9Var2 = qj9Var.Q.R3;
                if (uj9Var2 != null) {
                    uj9Var2.i();
                    break;
                }
                break;
            case 5:
                qj9Var.l0();
                break;
            case 6:
                qj9 qj9Var2 = this.b;
                if (!qj9Var2.C0) {
                    if (qj9Var2.B0 == null) {
                        t34 t34Var = new t34(qj9Var2, true, false, false, qj9Var2.getParentActivity(), true, null, qj9Var2.P, true, qj9Var2.getResourceProvider(), false, false);
                        qj9Var2.B0 = t34Var;
                        t34Var.setVisibility(8);
                        t34 t34Var2 = qj9Var2.B0;
                        t34Var2.x2 = false;
                        t34Var2.setDelegate(new ij9(qj9Var2));
                        int indexOfChild = qj9Var2.P.indexOfChild(qj9Var2.b0);
                        if (indexOfChild < 0) {
                            indexOfChild = qj9Var2.P.getChildCount();
                        }
                        FrameLayout.LayoutParams e = dve.e(-1, qj9Var2.g0(), 87);
                        e.bottomMargin = qj9Var2.U0;
                        qj9Var2.P.addView(qj9Var2.B0, indexOfChild, e);
                    }
                    int g0 = qj9Var2.g0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qj9Var2.B0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = dve.e(-1, g0, 87);
                    } else {
                        layoutParams.height = g0;
                    }
                    layoutParams.bottomMargin = qj9Var2.U0;
                    qj9Var2.B0.setLayoutParams(layoutParams);
                    qj9Var2.B0.setVisibility(0);
                    qj9Var2.C0 = true;
                    qj9Var2.E0 = g0 + qj9Var2.U0;
                    vi9 N2 = qj9Var2.Q.N2();
                    if (N2 != null) {
                        hm.t1(N2);
                    }
                    qj9Var2.e0();
                    qj9Var2.c0.j(f02.d, true);
                    break;
                } else {
                    qj9Var2.h0(true);
                    vi9 N22 = qj9Var2.Q.N2();
                    if (N22 != null) {
                        N22.O();
                        hm.E3(N22);
                        break;
                    }
                }
                break;
            case 7:
                bw5 bw5Var = qj9Var.y0;
                if (bw5Var != null) {
                    bw5Var.u();
                    qj9Var.y0 = null;
                }
                final bw5 I = bw5.I(qj9Var, view);
                I.W = true;
                ml0 O2 = qj9Var.Q.O2();
                I.i(O2 == null || !O2.b(), R.drawable.field_carret_empty, null, nd6.M0(2131753960, null), new wi9(qj9Var, O2, (byte) 6));
                I.i((O2 == null || !O2.b() || O2.a() || O2.c()) ? false : true, R.drawable.iv_list, null, nd6.M0(2131753966, null), new wi9(qj9Var, O2, (byte) 7));
                I.i(O2 != null && O2.b() && !O2.a() && O2.c(), R.drawable.iv_ordered_list, null, nd6.M0(2131753963, null), new wi9(qj9Var, O2, (byte) 8));
                I.i(O2 != null && O2.b() && O2.a() && !O2.c(), R.drawable.iv_todo, null, nd6.M0(2131753965, null), new wi9(qj9Var, O2, (byte) 9));
                boolean z = O2 != null && (O2.b instanceof TL_iv.pageBlockDetails);
                String M0 = nd6.M0(2131753948, null);
                hl9 hl9Var = qj9Var.Q;
                Objects.requireNonNull(hl9Var);
                I.i(z, R.drawable.iv_details, null, M0, new p82(hl9Var, (byte) 1));
                boolean j2 = qj9Var.Q.j2();
                boolean m2 = qj9Var.Q.m2();
                if (j2 || m2) {
                    I.j();
                    if (j2) {
                        I.b(R.drawable.iv_list_tab, nd6.M0(2131753974, null), new Runnable() { // from class: ej9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                bw5 bw5Var2 = I;
                                qj9 qj9Var3 = qj9Var;
                                switch (b4) {
                                    case 0:
                                        qj9Var3.Q.p3(false);
                                        bw5Var2.u();
                                        break;
                                    default:
                                        qj9Var3.Q.p3(true);
                                        bw5Var2.u();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (m2) {
                        I.b(R.drawable.iv_list_untab, nd6.M0(2131753959, null), new Runnable() { // from class: ej9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                bw5 bw5Var2 = I;
                                qj9 qj9Var3 = qj9Var;
                                switch (b4) {
                                    case 0:
                                        qj9Var3.Q.p3(false);
                                        bw5Var2.u();
                                        break;
                                    default:
                                        qj9Var3.Q.p3(true);
                                        bw5Var2.u();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                I.a0 = true;
                I.a0();
                qj9Var.y0 = I;
                break;
            case 8:
                bw5 bw5Var2 = qj9Var.y0;
                if (bw5Var2 != null) {
                    bw5Var2.u();
                    qj9Var.y0 = null;
                }
                hl9 hl9Var2 = qj9Var.Q;
                po9 po9Var = hl9Var2.q4;
                if (po9Var == null && (P2 = hl9Var2.P2()) != null && P2.getModel() != null) {
                    View findFocus = qj9Var.Q.findFocus();
                    if ((findFocus instanceof vi9) && (q = P2.q((vi9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        qj9Var.Q.d2(P2);
                        if (P2.I.add(pagetablecell)) {
                            P2.w.invalidate();
                            P2.v();
                        }
                        po9Var = P2;
                    }
                }
                if (po9Var != null && po9Var.getModel() != null && !po9Var.I.isEmpty()) {
                    qj9Var.Q.J4(po9Var);
                    break;
                } else {
                    qj9Var.Q.P1(cp9.t(2, 2));
                    break;
                }
                break;
            case 9:
                bw5 bw5Var3 = qj9Var.y0;
                if (bw5Var3 != null) {
                    bw5Var3.u();
                    qj9Var.y0 = null;
                }
                ml0 O22 = qj9Var.Q.O2();
                if (O22 != null) {
                    TL_iv.PageBlock pageBlock = O22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                y82.W(qj9Var.getParentActivity(), (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) ? "" : pageblockmath.source, new i45(qj9Var, pageblockmath, (byte) 28), qj9Var.getResourceProvider());
                break;
            case 10:
                qj9Var.v0();
                r87 r87Var = qj9Var.P0;
                if (r87Var != null) {
                    r87Var.f(true);
                    qj9Var.P0 = null;
                    break;
                }
                break;
            case 11:
                qj9Var.Q.j4 = null;
                qj9Var.q0(90, 0);
                break;
            case 12:
                qj9Var.Q.V4();
                qj9Var.D0();
                break;
            case 13:
                qj9Var.Q.b4(view);
                break;
            case 14:
                qj9Var.Q.c4();
                break;
            case 15:
                qj9Var.Q.Z3();
                break;
            default:
                qj9Var.Q.d4();
                break;
        }
    }
}
