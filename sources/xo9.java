// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xo9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pp9 b;

    public /* synthetic */ xo9(pp9 pp9Var, byte b) {
        this.a = b;
        this.b = pp9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        pu9 U2;
        su9 q;
        byte b = this.a;
        final byte b2 = 0;
        TL_iv.pageTableCell pagetablecell = null;
        r5 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final byte b3 = 1;
        final pp9 pp9Var = this.b;
        switch (b) {
            case 0:
                pp9Var.p0();
                break;
            case 1:
                pp9Var.w0();
                break;
            case 2:
                if (!pp9Var.Q.I2()) {
                    pp9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                tp9 tp9Var = pp9Var.Q.S3;
                if (tp9Var != null) {
                    tp9Var.k();
                    break;
                }
                break;
            case 4:
                tp9 tp9Var2 = pp9Var.Q.S3;
                if (tp9Var2 != null) {
                    tp9Var2.i();
                    break;
                }
                break;
            case 5:
                pp9Var.m0();
                break;
            case 6:
                pp9 pp9Var2 = this.b;
                if (!pp9Var2.C0) {
                    if (pp9Var2.B0 == null) {
                        m54 m54Var = new m54(pp9Var2, true, false, false, pp9Var2.getParentActivity(), true, null, pp9Var2.P, true, pp9Var2.getResourceProvider(), false, false);
                        pp9Var2.B0 = m54Var;
                        m54Var.setVisibility(8);
                        m54 m54Var2 = pp9Var2.B0;
                        m54Var2.x2 = false;
                        m54Var2.setDelegate(new ip9(pp9Var2));
                        int indexOfChild = pp9Var2.P.indexOfChild(pp9Var2.b0);
                        if (indexOfChild < 0) {
                            indexOfChild = pp9Var2.P.getChildCount();
                        }
                        FrameLayout.LayoutParams e = x2f.e(-1, pp9Var2.h0(), 87);
                        e.bottomMargin = pp9Var2.U0;
                        pp9Var2.P.addView(pp9Var2.B0, indexOfChild, e);
                    }
                    int h0 = pp9Var2.h0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pp9Var2.B0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = x2f.e(-1, h0, 87);
                    } else {
                        layoutParams.height = h0;
                    }
                    layoutParams.bottomMargin = pp9Var2.U0;
                    pp9Var2.B0.setLayoutParams(layoutParams);
                    pp9Var2.B0.setVisibility(0);
                    pp9Var2.C0 = true;
                    pp9Var2.E0 = h0 + pp9Var2.U0;
                    vo9 S2 = pp9Var2.Q.S2();
                    if (S2 != null) {
                        bm.w1(S2);
                    }
                    pp9Var2.f0();
                    pp9Var2.c0.j(n02.d, true);
                    break;
                } else {
                    pp9Var2.i0(true);
                    vo9 S22 = pp9Var2.Q.S2();
                    if (S22 != null) {
                        S22.P();
                        bm.H3(S22);
                        break;
                    }
                }
                break;
            case 7:
                q06 q06Var = pp9Var.y0;
                if (q06Var != null) {
                    q06Var.v();
                    pp9Var.y0 = null;
                }
                final q06 K = q06.K(pp9Var, view);
                K.h0 = true;
                wl0 T2 = pp9Var.Q.T2();
                K.i(T2 == null || !T2.b(), R.drawable.field_carret_empty, null, fi6.M0(2131753984, null), new wo9(pp9Var, T2, (byte) 6));
                K.i((T2 == null || !T2.b() || T2.a() || T2.c()) ? false : true, R.drawable.iv_list, null, fi6.M0(2131753990, null), new wo9(pp9Var, T2, (byte) 7));
                K.i(T2 != null && T2.b() && !T2.a() && T2.c(), R.drawable.iv_ordered_list, null, fi6.M0(2131753987, null), new wo9(pp9Var, T2, (byte) 8));
                K.i(T2 != null && T2.b() && T2.a() && !T2.c(), R.drawable.iv_todo, null, fi6.M0(2131753989, null), new wo9(pp9Var, T2, (byte) 9));
                boolean z = T2 != null && (T2.b instanceof TL_iv.pageBlockDetails);
                String M0 = fi6.M0(2131753972, null);
                gr9 gr9Var = pp9Var.Q;
                Objects.requireNonNull(gr9Var);
                K.i(z, R.drawable.iv_details, null, M0, new i92(gr9Var, (byte) 1));
                boolean o2 = pp9Var.Q.o2();
                boolean r2 = pp9Var.Q.r2();
                if (o2 || r2) {
                    K.k();
                    if (o2) {
                        K.b(R.drawable.iv_list_tab, fi6.M0(2131753998, null), new Runnable() { // from class: ep9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                q06 q06Var2 = K;
                                pp9 pp9Var3 = pp9Var;
                                switch (b4) {
                                    case 0:
                                        pp9Var3.Q.u3(false);
                                        q06Var2.v();
                                        break;
                                    default:
                                        pp9Var3.Q.u3(true);
                                        q06Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (r2) {
                        K.b(R.drawable.iv_list_untab, fi6.M0(2131753983, null), new Runnable() { // from class: ep9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                q06 q06Var2 = K;
                                pp9 pp9Var3 = pp9Var;
                                switch (b4) {
                                    case 0:
                                        pp9Var3.Q.u3(false);
                                        q06Var2.v();
                                        break;
                                    default:
                                        pp9Var3.Q.u3(true);
                                        q06Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                pp9Var.y0 = K;
                break;
            case 8:
                q06 q06Var2 = pp9Var.y0;
                if (q06Var2 != null) {
                    q06Var2.v();
                    pp9Var.y0 = null;
                }
                gr9 gr9Var2 = pp9Var.Q;
                pu9 pu9Var = gr9Var2.r4;
                if (pu9Var == null && (U2 = gr9Var2.U2()) != null && U2.getModel() != null) {
                    View findFocus = pp9Var.Q.findFocus();
                    if ((findFocus instanceof vo9) && (q = U2.q((vo9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        pp9Var.Q.i2(U2);
                        if (U2.I.add(pagetablecell)) {
                            U2.w.invalidate();
                            U2.v();
                        }
                        pu9Var = U2;
                    }
                }
                if (pu9Var != null && pu9Var.getModel() != null && !pu9Var.I.isEmpty()) {
                    pp9Var.Q.O4(pu9Var);
                    break;
                } else {
                    pp9Var.Q.U1(cv9.t(2, 2));
                    break;
                }
                break;
            case 9:
                q06 q06Var3 = pp9Var.y0;
                if (q06Var3 != null) {
                    q06Var3.v();
                    pp9Var.y0 = null;
                }
                wl0 T22 = pp9Var.Q.T2();
                if (T22 != null) {
                    TL_iv.PageBlock pageBlock = T22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                q92.p0(pp9Var.getParentActivity(), (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) ? "" : pageblockmath.source, new qo9(pp9Var, pageblockmath, (byte) 1), pp9Var.getResourceProvider());
                break;
            case 10:
                pp9Var.w0();
                yc7 yc7Var = pp9Var.P0;
                if (yc7Var != null) {
                    yc7Var.f(true);
                    pp9Var.P0 = null;
                    break;
                }
                break;
            case 11:
                pp9Var.Q.k4 = null;
                pp9Var.r0(90, 0);
                break;
            case 12:
                pp9Var.Q.a5();
                pp9Var.E0();
                break;
            case 13:
                pp9Var.Q.g4(view);
                break;
            case 14:
                pp9Var.Q.h4();
                break;
            case 15:
                pp9Var.Q.e4();
                break;
            default:
                pp9Var.Q.i4();
                break;
        }
    }
}
