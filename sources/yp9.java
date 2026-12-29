// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class yp9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qq9 b;

    public /* synthetic */ yp9(qq9 qq9Var, byte b) {
        this.a = b;
        this.b = qq9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ov9 W2;
        rv9 q;
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        ikc ikcVar = null;
        r7 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        ikcVar = null;
        final qq9 qq9Var = this.b;
        switch (b) {
            case 0:
                qq9Var.w0();
                break;
            case 1:
                qq9Var.D0();
                break;
            case 2:
                if (!qq9Var.T.K2()) {
                    qq9Var.finishFragment();
                    break;
                }
                break;
            case 3:
                uq9 uq9Var = qq9Var.T.U3;
                if (uq9Var != null) {
                    uq9Var.k();
                    break;
                }
                break;
            case 4:
                uq9 uq9Var2 = qq9Var.T.U3;
                if (uq9Var2 != null) {
                    uq9Var2.i();
                    break;
                }
                break;
            case 5:
                qq9Var.t0();
                break;
            case 6:
                qq9 qq9Var2 = this.b;
                if (!qq9Var2.F0) {
                    if (qq9Var2.E0 == null) {
                        u54 u54Var = new u54(qq9Var2, true, false, false, qq9Var2.getParentActivity(), true, null, qq9Var2.S, true, qq9Var2.getResourceProvider(), false, false);
                        qq9Var2.E0 = u54Var;
                        u54Var.setVisibility(8);
                        u54 u54Var2 = qq9Var2.E0;
                        u54Var2.z2 = false;
                        u54Var2.setDelegate(new jq9(qq9Var2));
                        int indexOfChild = qq9Var2.S.indexOfChild(qq9Var2.e0);
                        if (indexOfChild < 0) {
                            indexOfChild = qq9Var2.S.getChildCount();
                        }
                        FrameLayout.LayoutParams e = euh.e(-1, qq9Var2.o0(), 87);
                        e.bottomMargin = qq9Var2.X0;
                        qq9Var2.S.addView(qq9Var2.E0, indexOfChild, e);
                    }
                    int o0 = qq9Var2.o0();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qq9Var2.E0.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = euh.e(-1, o0, 87);
                    } else {
                        layoutParams.height = o0;
                    }
                    layoutParams.bottomMargin = qq9Var2.X0;
                    qq9Var2.E0.setLayoutParams(layoutParams);
                    qq9Var2.E0.setVisibility(0);
                    qq9Var2.F0 = true;
                    qq9Var2.H0 = o0 + qq9Var2.X0;
                    wp9 U2 = qq9Var2.T.U2();
                    if (U2 != null) {
                        nm.x1(U2);
                    }
                    qq9Var2.m0();
                    qq9Var2.f0.j(l02.d, true);
                    break;
                } else {
                    qq9Var2.p0(true);
                    wp9 U22 = qq9Var2.T.U2();
                    if (U22 != null) {
                        U22.P();
                        nm.J3(U22);
                        break;
                    }
                }
                break;
            case 7:
                h16 h16Var = qq9Var.B0;
                if (h16Var != null) {
                    h16Var.v();
                    qq9Var.B0 = null;
                }
                final h16 K = h16.K(qq9Var, view);
                K.h0 = true;
                nm0 V2 = qq9Var.T.V2();
                K.i(V2 == null || !V2.b(), R.drawable.field_carret_empty, null, fj6.M0(2131753952, null), new xp9(qq9Var, V2, (byte) 6));
                K.i((V2 == null || !V2.b() || V2.a() || V2.c()) ? false : true, R.drawable.iv_list, null, fj6.M0(2131753958, null), new xp9(qq9Var, V2, (byte) 7));
                K.i(V2 != null && V2.b() && !V2.a() && V2.c(), R.drawable.iv_ordered_list, null, fj6.M0(2131753955, null), new xp9(qq9Var, V2, (byte) 8));
                K.i(V2 != null && V2.b() && V2.a() && !V2.c(), R.drawable.iv_todo, null, fj6.M0(2131753957, null), new xp9(qq9Var, V2, (byte) 9));
                boolean z = V2 != null && (V2.b instanceof TL_iv.pageBlockDetails);
                String M0 = fj6.M0(2131753940, null);
                fs9 fs9Var = qq9Var.T;
                Objects.requireNonNull(fs9Var);
                K.i(z, R.drawable.iv_details, null, M0, new c92(fs9Var, (byte) 1));
                boolean q2 = qq9Var.T.q2();
                boolean t2 = qq9Var.T.t2();
                if (q2 || t2) {
                    K.k();
                    if (q2) {
                        K.b(R.drawable.iv_list_tab, fj6.M0(2131753966, null), new Runnable() { // from class: gq9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                h16 h16Var2 = K;
                                qq9 qq9Var3 = qq9Var;
                                switch (b4) {
                                    case 0:
                                        qq9Var3.T.w3(false);
                                        h16Var2.v();
                                        break;
                                    default:
                                        qq9Var3.T.w3(true);
                                        h16Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                    if (t2) {
                        K.b(R.drawable.iv_list_untab, fj6.M0(2131753951, null), new Runnable() { // from class: gq9
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                h16 h16Var2 = K;
                                qq9 qq9Var3 = qq9Var;
                                switch (b4) {
                                    case 0:
                                        qq9Var3.T.w3(false);
                                        h16Var2.v();
                                        break;
                                    default:
                                        qq9Var3.T.w3(true);
                                        h16Var2.v();
                                        break;
                                }
                            }
                        }, false);
                    }
                }
                K.l0 = true;
                K.c0();
                qq9Var.B0 = K;
                break;
            case 8:
                h16 h16Var2 = qq9Var.B0;
                if (h16Var2 != null) {
                    h16Var2.v();
                    qq9Var.B0 = null;
                }
                fs9 fs9Var2 = qq9Var.T;
                ov9 ov9Var = fs9Var2.t4;
                if (ov9Var == null && (W2 = fs9Var2.W2()) != null && W2.getModel() != null) {
                    View findFocus = qq9Var.T.findFocus();
                    if ((findFocus instanceof wp9) && (q = W2.q((wp9) findFocus)) != null) {
                        ikcVar = q.b;
                    }
                    if (ikcVar != null) {
                        qq9Var.T.k2(W2);
                        if (W2.L.add(ikcVar)) {
                            W2.w.invalidate();
                            W2.v();
                        }
                        ov9Var = W2;
                    }
                }
                if (ov9Var != null && ov9Var.getModel() != null && !ov9Var.L.isEmpty()) {
                    qq9Var.T.Q4(ov9Var);
                    break;
                } else {
                    qq9Var.T.W1(bw9.t(2, 2));
                    break;
                }
                break;
            case 9:
                h16 h16Var3 = qq9Var.B0;
                if (h16Var3 != null) {
                    h16Var3.v();
                    qq9Var.B0 = null;
                }
                nm0 V22 = qq9Var.T.V2();
                if (V22 != null) {
                    TL_iv.PageBlock pageBlock = V22.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                    }
                }
                i92.p0(qq9Var.getParentActivity(), (pageblockmath == null || TextUtils.isEmpty(pageblockmath.source)) ? "" : pageblockmath.source, new yn9(qq9Var, pageblockmath, (byte) 2), qq9Var.getResourceProvider());
                break;
            case 10:
                qq9Var.D0();
                be7 be7Var = qq9Var.S0;
                if (be7Var != null) {
                    be7Var.f(true);
                    qq9Var.S0 = null;
                    break;
                }
                break;
            case 11:
                qq9Var.T.m4 = null;
                qq9Var.y0(90, 0);
                break;
            case 12:
                qq9Var.T.c5();
                qq9Var.L0();
                break;
            case 13:
                qq9Var.T.i4(view);
                break;
            case 14:
                qq9Var.T.j4();
                break;
            case 15:
                qq9Var.T.g4();
                break;
            default:
                qq9Var.T.k4();
                break;
        }
    }
}
