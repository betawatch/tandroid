// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vm9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nn9 b;

    public /* synthetic */ vm9(nn9 nn9Var, byte b) {
        this.a = b;
        this.b = nn9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ls9 T2;
        os9 q;
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        final nn9 nn9Var = this.b;
        switch (b) {
            case 0:
                nn9Var.o0();
                break;
            case 1:
                nn9Var.v0();
                break;
            case 2:
                if (!nn9Var.Q.H2()) {
                    nn9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                rn9 rn9Var = nn9Var.Q.R3;
                if (rn9Var != null) {
                    rn9Var.k();
                    break;
                }
                break;
            case 4:
                rn9 rn9Var2 = nn9Var.Q.R3;
                if (rn9Var2 != null) {
                    rn9Var2.i();
                    break;
                }
                break;
            case 5:
                nn9Var.l0();
                break;
            case 6:
                nn9 nn9Var2 = this.b;
                if (!nn9Var2.C0) {
                    if (nn9Var2.B0 == null) {
                        s44 s44Var = new s44(nn9Var2, true, false, false, nn9Var2.getParentActivity(), true, null, nn9Var2.P, true, nn9Var2.getResourceProvider(), false, false);
                        nn9Var2.B0 = s44Var;
                        s44Var.setVisibility(8);
                        s44 s44Var2 = nn9Var2.B0;
                        s44Var2.x2 = false;
                        s44Var2.setDelegate(new gn9(nn9Var2));
                        int indexOfChild = nn9Var2.P.indexOfChild(nn9Var2.b0);
                        if (indexOfChild < 0) {
                            indexOfChild = nn9Var2.P.getChildCount();
                        }
                        FrameLayout.LayoutParams e = j0f.e(-1, nn9Var2.g0(), 87);
                        e.bottomMargin = nn9Var2.U0;
                        nn9Var2.P.addView(nn9Var2.B0, indexOfChild, e);
                    }
                    int g0 = nn9Var2.g0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nn9Var2.B0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = j0f.e(-1, g0, 87);
                    } else {
                        layoutParams.height = g0;
                    }
                    layoutParams.bottomMargin = nn9Var2.U0;
                    nn9Var2.B0.setLayoutParams(layoutParams);
                    nn9Var2.B0.setVisibility(0);
                    nn9Var2.C0 = true;
                    nn9Var2.E0 = g0 + nn9Var2.U0;
                    tm9 R2 = nn9Var2.Q.R2();
                    if (R2 != null) {
                        pl.v1(R2);
                    }
                    nn9Var2.e0();
                    nn9Var2.c0.j(h02.d, true);
                    break;
                } else {
                    nn9Var2.h0(true);
                    tm9 R22 = nn9Var2.Q.R2();
                    if (R22 != null) {
                        R22.P();
                        pl.G3(R22);
                        break;
                    }
                }
                break;
            case 7:
                ny5 ny5Var = nn9Var.y0;
                if (ny5Var != null) {
                    ny5Var.v();
                    nn9Var.y0 = null;
                }
                final ny5 K = ny5.K(nn9Var, view);
                K.g0 = true;
                kl0 S2 = nn9Var.Q.S2();
                K.i(S2 == null || !S2.b(), R.drawable.field_carret_empty, null, ag6.M0(2131753984, null), new um9(nn9Var, S2, (byte) 6));
                K.i((S2 == null || !S2.b() || S2.a() || S2.c()) ? false : true, R.drawable.iv_list, null, ag6.M0(2131753990, null), new um9(nn9Var, S2, (byte) 7));
                K.i(S2 != null && S2.b() && !S2.a() && S2.c(), R.drawable.iv_ordered_list, null, ag6.M0(2131753987, null), new um9(nn9Var, S2, (byte) 8));
                K.i(S2 != null && S2.b() && S2.a() && !S2.c(), R.drawable.iv_todo, null, ag6.M0(2131753989, null), new um9(nn9Var, S2, (byte) 9));
                boolean z = S2 != null && (S2.b instanceof TL_iv.pageBlockDetails);
                String M0 = ag6.M0(2131753972, null);
                dp9 dp9Var = nn9Var.Q;
                Objects.requireNonNull(dp9Var);
                K.i(z, R.drawable.iv_details, null, M0, new b92(dp9Var, (byte) 1));
                boolean n2 = nn9Var.Q.n2();
                boolean q2 = nn9Var.Q.q2();
                if (n2 || q2) {
                    K.k();
                    if (n2) {
                        K.b(R.drawable.iv_list_tab, ag6.M0(2131753998, null), new Runnable() { // from class: cn9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                ny5 ny5Var2 = K;
                                nn9 nn9Var3 = nn9Var;
                                switch (b4) {
                                    case 0:
                                        nn9Var3.Q.t3(false);
                                        ny5Var2.v();
                                        break;
                                    default:
                                        nn9Var3.Q.t3(true);
                                        ny5Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (q2) {
                        K.b(R.drawable.iv_list_untab, ag6.M0(2131753983, null), new Runnable() { // from class: cn9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                ny5 ny5Var2 = K;
                                nn9 nn9Var3 = nn9Var;
                                switch (b4) {
                                    case 0:
                                        nn9Var3.Q.t3(false);
                                        ny5Var2.v();
                                        break;
                                    default:
                                        nn9Var3.Q.t3(true);
                                        ny5Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                K.k0 = true;
                K.c0();
                nn9Var.y0 = K;
                break;
            case 8:
                ny5 ny5Var2 = nn9Var.y0;
                if (ny5Var2 != null) {
                    ny5Var2.v();
                    nn9Var.y0 = null;
                }
                dp9 dp9Var2 = nn9Var.Q;
                ls9 ls9Var = dp9Var2.q4;
                if (ls9Var == null && (T2 = dp9Var2.T2()) != null && T2.getModel() != null) {
                    View findFocus = nn9Var.Q.findFocus();
                    if ((findFocus instanceof tm9) && (q = T2.q((tm9) findFocus)) != null) {
                        pagetablecell = q.b;
                    }
                    if (pagetablecell != null) {
                        nn9Var.Q.h2(T2);
                        if (T2.I.add(pagetablecell)) {
                            T2.w.invalidate();
                            T2.v();
                        }
                        ls9Var = T2;
                    }
                }
                if (ls9Var != null && ls9Var.getModel() != null && !ls9Var.I.isEmpty()) {
                    nn9Var.Q.N4(ls9Var);
                    break;
                } else {
                    nn9Var.Q.T1(zs9.t(2, 2));
                    break;
                }
                break;
            case 9:
                ny5 ny5Var3 = nn9Var.y0;
                if (ny5Var3 != null) {
                    ny5Var3.v();
                    nn9Var.y0 = null;
                }
                kl0 S22 = nn9Var.Q.S2();
                if (S22 != null) {
                    TL_iv.PageBlock pageBlock = S22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                j92.o0(nn9Var.getParentActivity(), (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) ? "" : pageblockmath.source, new d75(nn9Var, pageblockmath, (byte) 28), nn9Var.getResourceProvider());
                break;
            case 10:
                nn9Var.v0();
                eb7 eb7Var = nn9Var.P0;
                if (eb7Var != null) {
                    eb7Var.f(true);
                    nn9Var.P0 = null;
                    break;
                }
                break;
            case 11:
                nn9Var.Q.j4 = null;
                nn9Var.q0(90, 0);
                break;
            case 12:
                nn9Var.Q.Z4();
                nn9Var.D0();
                break;
            case 13:
                nn9Var.Q.f4(view);
                break;
            case 14:
                nn9Var.Q.g4();
                break;
            case 15:
                nn9Var.Q.d4();
                break;
            default:
                nn9Var.Q.h4();
                break;
        }
    }
}
