// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yy implements v21 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yy(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // v21
    public final boolean a() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            default:
                return true;
            case 6:
                return false;
        }
    }

    @Override // v21
    public final void b(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                oa1 oa1Var = (oa1) obj;
                oa1Var.R = Math.max(0.0f, (f - oa1Var.S) - oa1Var.Q);
                oa1Var.b0();
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.k0 = Math.max(0.0f, (f - contactsActivity.l0) - contactsActivity.j0);
                contactsActivity.d0();
                break;
            case 9:
                xl3 xl3Var = (xl3) obj;
                UndoView undoView = xl3Var.z0[0];
                if (undoView == null || undoView.getVisibility() != 0) {
                    xl3Var.w1 = Math.max(0.0f, (f - xl3Var.m4) - xl3Var.p4);
                    xl3Var.u5();
                    break;
                }
                break;
        }
    }

    @Override // v21
    public final void c(z31 z31Var) {
        zc8 zc8Var;
        switch (this.a) {
            case 14:
                if (z31Var.a == 2 && (zc8Var = ((kc8) this.b).y.q1) != null) {
                    dkb dkbVar = ((ujb) zc8Var).d;
                    dkbVar.Y0 = false;
                    dkbVar.U();
                    break;
                }
                break;
        }
    }

    @Override // v21
    public final boolean d() {
        switch (this.a) {
            case 17:
                if (((ProfileActivity) this.b).y5 != null) {
                }
                break;
        }
        return true;
    }

    @Override // v21
    public final int e(int i) {
        int i2;
        int i3;
        uu5 uu5Var;
        wj8 wj8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 0;
            case 1:
                return ((z20) obj).e.t1.getHeight();
            case 2:
                uw0 uw0Var = (uw0) obj;
                if (!(uw0Var.getParent() instanceof v32)) {
                    return 0;
                }
                v32 v32Var = (v32) uw0Var.getParent();
                return (int) ((v32Var.getSwipeOffsetY() + v32Var.getOffsetY()) - v32Var.getTopActionBarOffsetY());
            case 3:
                return 0;
            case 4:
                oa1 oa1Var = (oa1) obj;
                i2 = oa1Var.S;
                i3 = oa1Var.Q;
                break;
            case 5:
                return ((dj1) obj).P.getMeasuredHeight();
            case 6:
                gw1 gw1Var = (gw1) obj;
                uy uyVar = gw1Var.w;
                if (i != 1) {
                    return (i != 1313167187 || gw1Var.d1 == null) ? Math.round(gw1Var.U.getInputBubbleHeight() + ul.M(16.0f) + gw1Var.t7(z8c.c) + uyVar.d()) : Math.round(uyVar.d() + ul.M(59.0f));
                }
                return 0;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                i2 = contactsActivity.l0;
                i3 = contactsActivity.j0;
                break;
            case 8:
                return (int) ((h73) ((ku) obj).c).v;
            case 9:
                xl3 xl3Var = (xl3) obj;
                return xl3Var.a3 != 0 ? ul.M(60.0f) + xl3Var.m4 : xl3Var.E2();
            case 10:
                return 0;
            case 11:
                i3 = ((wn6) obj).P;
                i2 = ul.M(64.0f);
                break;
            case 12:
                uu5Var = ((e) ((vq6) obj)).mSystemInsets;
                i3 = uu5Var.d;
                i2 = ul.M(72.0f);
                break;
            case 13:
                rr7 rr7Var = (rr7) obj;
                return ul.M((rr7Var.H0() != 0 ? 60 : 0) + 72) + rr7Var.H;
            case 14:
                if (((kc8) obj).y.X1) {
                    return 0;
                }
                return ul.M(64.0f);
            case 15:
                PhotoViewer photoViewer = ((sj8) obj).e0;
                if (!photoViewer.Q4) {
                    b6 b6Var = photoViewer.j0;
                    if (b6Var != null && b6Var.getVisibility() == 0) {
                        r6 = (int) ((photoViewer.j0.getAlpha() * photoViewer.j0.getHeight()) + 0.0f);
                    }
                    fi5 fi5Var = photoViewer.m1;
                    return (fi5Var == null || !fi5Var.c()) ? r6 : (ul.Q1() || photoViewer.f0.getMeasuredHeight() > photoViewer.f0.getMeasuredWidth()) ? (int) ((photoViewer.m1.getAlpha() * photoViewer.m1.getHeight()) + r6) : r6;
                }
                fi8 fi8Var = photoViewer.V1;
                if (fi8Var != null) {
                    r6 = fi8Var.M.l;
                    if (fi8Var.getVisibility() == 0 && ((wj8Var = photoViewer.d) == null || !wj8Var.z())) {
                        r6 = to9.w(12.0f, photoViewer.V1.getEditTextHeight(), r6);
                    }
                }
                mp0 mp0Var = photoViewer.Q0;
                if (mp0Var == null || mp0Var.getVisibility() != 0) {
                    return r6;
                }
                fi8 fi8Var2 = photoViewer.V1;
                return (fi8Var2 == null || !fi8Var2.M.c()) ? r6 + photoViewer.Q0.getHeight() : r6;
            case 16:
                return ((PremiumPreviewFragment) obj).p0.d;
            case 17:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                int M = profileActivity.y5 == null ? profileActivity.i7 + profileActivity.h7 : ((int) (((ul.M(52.0f) - profileActivity.y5.getTranslationY()) - (((1.0f - profileActivity.z5[1].getAlpha()) * ul.M(72.0f)) * profileActivity.O.d0(9, false))) - (((1.0f - profileActivity.z5[0].getAlpha()) * ul.M(72.0f)) * profileActivity.O.d0(8, true)))) + profileActivity.i7 + profileActivity.h7;
                vw8 vw8Var = profileActivity.O;
                float d0 = (vw8Var == null || vw8Var.b0 == null) ? 0.0f : vw8Var.d0(14, false);
                if (d0 <= 0.0f) {
                    return M;
                }
                mna mnaVar = profileActivity.O.b0;
                View view = profileActivity.fragmentView;
                FrameLayout frameLayout = mnaVar.r;
                if (view != null && frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
                    view.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    r6 = Math.max(0, (int) (frameLayout.getAlpha() * ((view.getHeight() + r5[1]) - r3[1])));
                }
                return ul.W1(Math.min(1.0f, d0), M, Math.max(M, r6));
            case 18:
                return ((cba) obj).r.getPaddingBottom();
            case 19:
                return 0;
            case 20:
                FrameLayout frameLayout2 = ((icb) obj).r1;
                if (frameLayout2 != null) {
                    return frameLayout2.getHeight();
                }
                return 0;
            case 21:
                i3 = ((kjb) obj).d1.getEditTextHeight();
                i2 = ul.M(12.0f);
                break;
            default:
                l7c l7cVar = (l7c) obj;
                gy8 gy8Var = l7cVar.p0;
                if (gy8Var == null || gy8Var.getVisibility() != 0) {
                    return 0;
                }
                return l7cVar.p0.getMeasuredHeight();
        }
        return i2 + i3;
    }

    @Override // v21
    public final boolean f(int i) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            default:
                return false;
            case 3:
                return ((tz) this.b) != null;
            case 14:
                return i == 1 || i == 2 || i == 3;
        }
    }

    @Override // v21
    public final void g(z31 z31Var) {
        rm0 c;
        zc8 zc8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                d31 d31Var = z31Var.e;
                gw1 gw1Var = (gw1) obj;
                lm0 c2 = gw1Var.L.c(d31Var, null, true);
                boolean z = z31Var.l;
                ew1 ew1Var = gw1Var.Da;
                if (z) {
                    c = new rm0(ew1Var);
                    c.e = new un0((byte) 25);
                    c.d(536870911, 536870911);
                    c.c(536870911, 536870911);
                    float O = ul.O(0.66f);
                    float O2 = ul.O(0.66f);
                    c.f = O;
                    c.h = O2;
                    c.b(TLObject.FLAG_29, TLObject.FLAG_29);
                    float M = ul.M(6.0f);
                    float M2 = ul.M(2.0f);
                    c.n = M;
                    c.r = M2;
                } else {
                    c = c2e.c(ew1Var);
                }
                c2.q(c);
                c2.s(ul.M(z31Var.l ? 24.0f : 16.0f));
                d31Var.setCustomBackground(c2);
                break;
            case 9:
                UndoView[] undoViewArr = ((xl3) obj).z0;
                UndoView undoView = undoViewArr[0];
                if (undoView != null && undoView.getVisibility() == 0) {
                    undoViewArr[0].d(2, true);
                    break;
                }
                break;
            case 10:
                d31 d31Var2 = z31Var.e;
                f05 f05Var = (f05) obj;
                lm0 c3 = f05Var.k1.c(d31Var2, null, true);
                c3.q(c2e.c(f05Var.H0));
                c3.s(ul.M(16.0f));
                d31Var2.setCustomBackground(c3);
                break;
            case 14:
                if (z31Var.a == 2 && (zc8Var = ((kc8) obj).y.q1) != null) {
                    dkb dkbVar = ((ujb) zc8Var).d;
                    dkbVar.Y0 = true;
                    dkbVar.U();
                    break;
                }
                break;
        }
    }

    @Override // v21
    public final int h(int i) {
        a aVar;
        int max;
        int max2;
        a aVar2;
        a aVar3;
        a aVar4;
        int i2;
        a aVar5;
        byte b = this.a;
        Object obj = this.b;
        int i3 = 0;
        switch (b) {
            case 0:
                return ((zy) obj).w.T.c;
            case 1:
            case 2:
                return 0;
            case 3:
                if (((tz) obj) == null) {
                    return ul.m;
                }
                return 0;
            case 4:
            case 5:
                return 0;
            case 6:
                int currentActionBarHeight = a.getCurrentActionBarHeight() + ul.m;
                gw1 gw1Var = (gw1) obj;
                aVar = ((e) gw1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) gw1Var).actionBar;
                    int measuredHeight = aVar2.getMeasuredHeight();
                    aVar3 = ((e) gw1Var).actionBar;
                    i3 = aVar3.getTop() + measuredHeight;
                }
                max = Math.max(currentActionBarHeight, i3);
                max2 = (int) Math.max(0.0f, gw1Var.S9);
                break;
            case 7:
            case 8:
                return 0;
            case 9:
                xl3 xl3Var = (xl3) obj;
                aVar4 = ((e) xl3Var).actionBar;
                if (aVar4 != null) {
                    aVar5 = ((e) xl3Var).actionBar;
                    i2 = aVar5.getMeasuredHeight();
                } else {
                    i2 = 0;
                }
                ll3 ll3Var = xl3Var.A0;
                int measuredHeight2 = i2 + ((ll3Var == null || ll3Var.getVisibility() != 0) ? 0 : xl3Var.A0.getMeasuredHeight());
                am3 am3Var = xl3Var.L1;
                int height = measuredHeight2 + (am3Var != null ? am3Var.getHeight() : 0);
                mk3 mk3Var = xl3Var.F0;
                if (mk3Var != null && xl3Var.H0) {
                    i3 = (int) ((1.0f - mk3Var.getCollapsedProgress()) * ul.M(81.0f));
                }
                return ul.M(48.0f) + height + i3;
            case 10:
                return ul.m;
            case 11:
            case 12:
            case 13:
                return 0;
            case 14:
                return ul.M(58.0f);
            case 15:
                return a.getCurrentActionBarHeight() + ul.m + ((int) (((sj8) obj).e0.W1.getAlpha() * r2.W1.getEditTextHeight()));
            case 16:
                return 0;
            case 17:
                max2 = ul.m;
                max = a.getCurrentActionBarHeight();
                break;
            case 18:
                return 0;
            case 19:
                return (int) (((u9b) obj).a + ul.M(58.0f));
            case 20:
            case 21:
            default:
                return 0;
        }
        return max + max2;
    }

    private final void A(float f) {
    }

    private final void B(float f) {
    }

    private final void C(z31 z31Var) {
    }

    private final void D(z31 z31Var) {
    }

    private final void E(z31 z31Var) {
    }

    private final void F(z31 z31Var) {
    }

    private final void G(z31 z31Var) {
    }

    private final void H(z31 z31Var) {
    }

    private final void I(z31 z31Var) {
    }

    private final void J(z31 z31Var) {
    }

    private final void K(z31 z31Var) {
    }

    private final void L(z31 z31Var) {
    }

    private final void M(z31 z31Var) {
    }

    private final void N(z31 z31Var) {
    }

    private final void O(z31 z31Var) {
    }

    private final void P(z31 z31Var) {
    }

    private final void Q(z31 z31Var) {
    }

    private final void R(z31 z31Var) {
    }

    private final void S(z31 z31Var) {
    }

    private final void T(z31 z31Var) {
    }

    private final void U(z31 z31Var) {
    }

    private final void V(z31 z31Var) {
    }

    private final void W(z31 z31Var) {
    }

    private final void X(z31 z31Var) {
    }

    private final void Y(z31 z31Var) {
    }

    private final void Z(z31 z31Var) {
    }

    private final void a0(z31 z31Var) {
    }

    private final void b0(z31 z31Var) {
    }

    private final void c0(z31 z31Var) {
    }

    private final void d0(z31 z31Var) {
    }

    private final void e0(z31 z31Var) {
    }

    private final void f0(z31 z31Var) {
    }

    private final void g0(z31 z31Var) {
    }

    private final void h0(z31 z31Var) {
    }

    private final void i(float f) {
    }

    private final void i0(z31 z31Var) {
    }

    private final void j(float f) {
    }

    private final void j0(z31 z31Var) {
    }

    private final void k(float f) {
    }

    private final void k0(z31 z31Var) {
    }

    private final void l(float f) {
    }

    private final void l0(z31 z31Var) {
    }

    private final void m(float f) {
    }

    private final void m0(z31 z31Var) {
    }

    private final void n(float f) {
    }

    private final void n0(z31 z31Var) {
    }

    private final void o(float f) {
    }

    private final void o0(z31 z31Var) {
    }

    private final void p(float f) {
    }

    private final void p0(z31 z31Var) {
    }

    private final void q(float f) {
    }

    private final void q0(z31 z31Var) {
    }

    private final void r(float f) {
    }

    private final void s(float f) {
    }

    private final void t(float f) {
    }

    private final void u(float f) {
    }

    private final void v(float f) {
    }

    private final void w(float f) {
    }

    private final void x(float f) {
    }

    private final void y(float f) {
    }

    private final void z(float f) {
    }
}
