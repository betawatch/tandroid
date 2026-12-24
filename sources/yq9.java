// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yq9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sr9 b;

    public /* synthetic */ yq9(sr9 sr9Var, byte b) {
        this.a = b;
        this.b = sr9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        qw9 V2;
        tw9 q;
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final sr9 sr9Var = this.b;
        switch (b) {
            case 0:
                sr9Var.p0();
                break;
            case 1:
                sr9Var.w0();
                break;
            case 2:
                if (!sr9Var.Q.J2()) {
                    sr9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                wr9 wr9Var = sr9Var.Q.R3;
                if (wr9Var != null) {
                    wr9Var.k();
                    break;
                }
                break;
            case 4:
                wr9 wr9Var2 = sr9Var.Q.R3;
                if (wr9Var2 != null) {
                    wr9Var2.i();
                    break;
                }
                break;
            case 5:
                sr9Var.l0();
                break;
            case 6:
                sr9 sr9Var2 = this.b;
                if (!sr9Var2.C0) {
                    if (sr9Var2.B0 == null) {
                        n54 n54Var = new n54(sr9Var2, true, false, false, sr9Var2.getParentActivity(), true, null, sr9Var2.P, true, sr9Var2.getResourceProvider(), false, false);
                        sr9Var2.B0 = n54Var;
                        n54Var.setVisibility(8);
                        n54 n54Var2 = sr9Var2.B0;
                        n54Var2.w2 = false;
                        n54Var2.setDelegate(new lr9(sr9Var2));
                        int indexOfChild = sr9Var2.P.indexOfChild(sr9Var2.b0);
                        if (indexOfChild < 0) {
                            indexOfChild = sr9Var2.P.getChildCount();
                        }
                        FrameLayout.LayoutParams e = n6f.e(-1, sr9Var2.g0(), 87);
                        e.bottomMargin = sr9Var2.U0;
                        sr9Var2.P.addView(sr9Var2.B0, indexOfChild, e);
                    }
                    int g0 = sr9Var2.g0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sr9Var2.B0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = n6f.e(-1, g0, 87);
                    } else {
                        layoutParams.height = g0;
                    }
                    layoutParams.bottomMargin = sr9Var2.U0;
                    sr9Var2.B0.setLayoutParams(layoutParams);
                    sr9Var2.B0.setVisibility(0);
                    sr9Var2.C0 = true;
                    sr9Var2.E0 = g0 + sr9Var2.U0;
                    wq9 T2 = sr9Var2.Q.T2();
                    if (T2 != null) {
                        bm.x1(T2);
                    }
                    sr9Var2.e0();
                    sr9Var2.c0.j(g02.d, true);
                    break;
                } else {
                    sr9Var2.h0(true);
                    wq9 T22 = sr9Var2.Q.T2();
                    if (T22 != null) {
                        T22.P();
                        bm.I3(T22);
                        break;
                    }
                }
                break;
            case 7:
                g16 g16Var = sr9Var.y0;
                if (g16Var != null) {
                    g16Var.v();
                    sr9Var.y0 = null;
                }
                final g16 K = g16.K(sr9Var, view);
                K.h0 = true;
                vl0 U2 = sr9Var.Q.U2();
                K.i(U2 == null || !U2.b(), R.drawable.field_carret_empty, null, wi6.M0(2131753984, null), new xq9(sr9Var, U2, (byte) 6));
                K.i((U2 == null || !U2.b() || U2.a() || U2.c()) ? false : true, R.drawable.iv_list, null, wi6.M0(2131753990, null), new xq9(sr9Var, U2, (byte) 7));
                K.i(U2 != null && U2.b() && !U2.a() && U2.c(), R.drawable.iv_ordered_list, null, wi6.M0(2131753987, null), new xq9(sr9Var, U2, (byte) 8));
                K.i(U2 != null && U2.b() && U2.a() && !U2.c(), R.drawable.iv_todo, null, wi6.M0(2131753989, null), new xq9(sr9Var, U2, (byte) 9));
                boolean z = U2 != null && (U2.b instanceof TL_iv.pageBlockDetails);
                String M0 = wi6.M0(2131753972, null);
                ht9 ht9Var = sr9Var.Q;
                Objects.requireNonNull(ht9Var);
                K.i(z, R.drawable.iv_details, null, M0, new d92(ht9Var, (byte) 1));
                boolean p2 = sr9Var.Q.p2();
                boolean s2 = sr9Var.Q.s2();
                if (p2 || s2) {
                    K.k();
                    if (p2) {
                        K.b(R.drawable.iv_list_tab, wi6.M0(2131753998, null), new Runnable() { // from class: hr9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                g16 g16Var2 = K;
                                sr9 sr9Var3 = sr9Var;
                                switch (b4) {
                                    case 0:
                                        sr9Var3.Q.v3(false);
                                        g16Var2.v();
                                        break;
                                    default:
                                        sr9Var3.Q.v3(true);
                                        g16Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (s2) {
                        K.b(R.drawable.iv_list_untab, wi6.M0(2131753983, null), new Runnable() { // from class: hr9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                g16 g16Var2 = K;
                                sr9 sr9Var3 = sr9Var;
                                switch (b4) {
                                    case 0:
                                        sr9Var3.Q.v3(false);
                                        g16Var2.v();
                                        break;
                                    default:
                                        sr9Var3.Q.v3(true);
                                        g16Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                sr9Var.y0 = K;
                break;
            case 8:
                g16 g16Var2 = sr9Var.y0;
                if (g16Var2 != null) {
                    g16Var2.v();
                    sr9Var.y0 = null;
                }
                ht9 ht9Var2 = sr9Var.Q;
                qw9 qw9Var = ht9Var2.q4;
                if (qw9Var == null && (V2 = ht9Var2.V2()) != null && V2.getModel() != null) {
                    View findFocus = sr9Var.Q.findFocus();
                    if ((findFocus instanceof wq9) && (q = V2.q((wq9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        sr9Var.Q.j2(V2);
                        if (V2.I.add(pagetablecell)) {
                            V2.w.invalidate();
                            V2.v();
                        }
                        qw9Var = V2;
                    }
                }
                if (qw9Var != null && qw9Var.getModel() != null && !qw9Var.I.isEmpty()) {
                    sr9Var.Q.P4(qw9Var);
                    break;
                } else {
                    sr9Var.Q.V1(dx9.t(2, 2));
                    break;
                }
                break;
            case 9:
                g16 g16Var3 = sr9Var.y0;
                if (g16Var3 != null) {
                    g16Var3.v();
                    sr9Var.y0 = null;
                }
                vl0 U22 = sr9Var.Q.U2();
                if (U22 != null) {
                    TL_iv.PageBlock pageBlock = U22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                l92.p0(sr9Var.getParentActivity(), (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) ? "" : pageblockmath.source, new co9(sr9Var, pageblockmath, (byte) 3), sr9Var.getResourceProvider());
                break;
            case 10:
                sr9Var.w0();
                fe7 fe7Var = sr9Var.P0;
                if (fe7Var != null) {
                    fe7Var.f(true);
                    sr9Var.P0 = null;
                    break;
                }
                break;
            case 11:
                sr9Var.Q.j4 = null;
                sr9Var.r0(90, 0);
                break;
            case 12:
                sr9Var.Q.b5();
                sr9Var.E0();
                break;
            case 13:
                sr9Var.Q.h4(view);
                break;
            case 14:
                sr9Var.Q.i4();
                break;
            case 15:
                sr9Var.Q.f4();
                break;
            default:
                sr9Var.Q.j4();
                break;
        }
    }
}
