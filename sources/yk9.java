// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yk9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ql9 b;

    public /* synthetic */ yk9(ql9 ql9Var, byte b) {
        this.a = b;
        this.b = ql9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        qq9 T2;
        tq9 q;
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final ql9 ql9Var = this.b;
        switch (b) {
            case 0:
                ql9Var.n0();
                break;
            case 1:
                ql9Var.u0();
                break;
            case 2:
                if (!ql9Var.Q.H2()) {
                    ql9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                ul9 ul9Var = ql9Var.Q.R3;
                if (ul9Var != null) {
                    ul9Var.k();
                    break;
                }
                break;
            case 4:
                ul9 ul9Var2 = ql9Var.Q.R3;
                if (ul9Var2 != null) {
                    ul9Var2.i();
                    break;
                }
                break;
            case 5:
                ql9Var.k0();
                break;
            case 6:
                ql9 ql9Var2 = this.b;
                if (!ql9Var2.C0) {
                    if (ql9Var2.B0 == null) {
                        x34 x34Var = new x34(ql9Var2, true, false, false, ql9Var2.getParentActivity(), true, null, ql9Var2.P, true, ql9Var2.getResourceProvider(), false, false);
                        ql9Var2.B0 = x34Var;
                        x34Var.setVisibility(8);
                        x34 x34Var2 = ql9Var2.B0;
                        x34Var2.x2 = false;
                        x34Var2.setDelegate(new jl9(ql9Var2));
                        int indexOfChild = ql9Var2.P.indexOfChild(ql9Var2.b0);
                        if (indexOfChild < 0) {
                            indexOfChild = ql9Var2.P.getChildCount();
                        }
                        FrameLayout.LayoutParams e = uxe.e(-1, ql9Var2.f0(), 87);
                        e.bottomMargin = ql9Var2.U0;
                        ql9Var2.P.addView(ql9Var2.B0, indexOfChild, e);
                    }
                    int f0 = ql9Var2.f0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ql9Var2.B0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = uxe.e(-1, f0, 87);
                    } else {
                        layoutParams.height = f0;
                    }
                    layoutParams.bottomMargin = ql9Var2.U0;
                    ql9Var2.B0.setLayoutParams(layoutParams);
                    ql9Var2.B0.setVisibility(0);
                    ql9Var2.C0 = true;
                    ql9Var2.E0 = f0 + ql9Var2.U0;
                    wk9 R2 = ql9Var2.Q.R2();
                    if (R2 != null) {
                        gl.u1(R2);
                    }
                    ql9Var2.d0();
                    ql9Var2.c0.j(uz1.d, true);
                    break;
                } else {
                    ql9Var2.g0(true);
                    wk9 R22 = ql9Var2.Q.R2();
                    if (R22 != null) {
                        R22.O();
                        gl.F3(R22);
                        break;
                    }
                }
                break;
            case 7:
                ix5 ix5Var = ql9Var.y0;
                if (ix5Var != null) {
                    ix5Var.v();
                    ql9Var.y0 = null;
                }
                final ix5 K = ix5.K(ql9Var, view);
                K.b0 = true;
                xk0 S2 = ql9Var.Q.S2();
                K.i(S2 == null || !S2.b(), R.drawable.field_carret_empty, null, ve6.M0(2131753984, null), new xk9(ql9Var, S2, (byte) 6));
                K.i((S2 == null || !S2.b() || S2.a() || S2.c()) ? false : true, R.drawable.iv_list, null, ve6.M0(2131753990, null), new xk9(ql9Var, S2, (byte) 7));
                K.i(S2 != null && S2.b() && !S2.a() && S2.c(), R.drawable.iv_ordered_list, null, ve6.M0(2131753987, null), new xk9(ql9Var, S2, (byte) 8));
                K.i(S2 != null && S2.b() && S2.a() && !S2.c(), R.drawable.iv_todo, null, ve6.M0(2131753989, null), new xk9(ql9Var, S2, (byte) 9));
                boolean z = S2 != null && (S2.b instanceof TL_iv.pageBlockDetails);
                String M0 = ve6.M0(2131753972, null);
                hn9 hn9Var = ql9Var.Q;
                Objects.requireNonNull(hn9Var);
                K.i(z, R.drawable.iv_details, null, M0, new o82(hn9Var, (byte) 1));
                boolean n2 = ql9Var.Q.n2();
                boolean q2 = ql9Var.Q.q2();
                if (n2 || q2) {
                    K.k();
                    if (n2) {
                        K.b(R.drawable.iv_list_tab, ve6.M0(2131753998, null), new Runnable() { // from class: fl9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                ix5 ix5Var2 = K;
                                ql9 ql9Var3 = ql9Var;
                                switch (b4) {
                                    case 0:
                                        ql9Var3.Q.t3(false);
                                        ix5Var2.v();
                                        break;
                                    default:
                                        ql9Var3.Q.t3(true);
                                        ix5Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (q2) {
                        K.b(R.drawable.iv_list_untab, ve6.M0(2131753983, null), new Runnable() { // from class: fl9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                ix5 ix5Var2 = K;
                                ql9 ql9Var3 = ql9Var;
                                switch (b4) {
                                    case 0:
                                        ql9Var3.Q.t3(false);
                                        ix5Var2.v();
                                        break;
                                    default:
                                        ql9Var3.Q.t3(true);
                                        ix5Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                K.f0 = true;
                K.c0();
                ql9Var.y0 = K;
                break;
            case 8:
                ix5 ix5Var2 = ql9Var.y0;
                if (ix5Var2 != null) {
                    ix5Var2.v();
                    ql9Var.y0 = null;
                }
                hn9 hn9Var2 = ql9Var.Q;
                qq9 qq9Var = hn9Var2.q4;
                if (qq9Var == null && (T2 = hn9Var2.T2()) != null && T2.getModel() != null) {
                    View findFocus = ql9Var.Q.findFocus();
                    if ((findFocus instanceof wk9) && (q = T2.q((wk9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        ql9Var.Q.h2(T2);
                        if (T2.I.add(pagetablecell)) {
                            T2.w.invalidate();
                            T2.v();
                        }
                        qq9Var = T2;
                    }
                }
                if (qq9Var != null && qq9Var.getModel() != null && !qq9Var.I.isEmpty()) {
                    ql9Var.Q.N4(qq9Var);
                    break;
                } else {
                    ql9Var.Q.T1(dr9.t(2, 2));
                    break;
                }
                break;
            case 9:
                ix5 ix5Var3 = ql9Var.y0;
                if (ix5Var3 != null) {
                    ix5Var3.v();
                    ql9Var.y0 = null;
                }
                xk0 S22 = ql9Var.Q.S2();
                if (S22 != null) {
                    TL_iv.PageBlock pageBlock = S22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                w82.o0(ql9Var.getParentActivity(), (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) ? "" : pageblockmath.source, new a65(ql9Var, pageblockmath, (byte) 28), ql9Var.getResourceProvider());
                break;
            case 10:
                ql9Var.u0();
                aa7 aa7Var = ql9Var.P0;
                if (aa7Var != null) {
                    aa7Var.f(true);
                    ql9Var.P0 = null;
                    break;
                }
                break;
            case 11:
                ql9Var.Q.j4 = null;
                ql9Var.p0(90, 0);
                break;
            case 12:
                ql9Var.Q.Z4();
                ql9Var.C0();
                break;
            case 13:
                ql9Var.Q.f4(view);
                break;
            case 14:
                ql9Var.Q.g4();
                break;
            case 15:
                ql9Var.Q.d4();
                break;
            default:
                ql9Var.Q.h4();
                break;
        }
    }
}
