// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zya implements fca {
    public final /* synthetic */ a1b a;

    public zya(a1b a1bVar) {
        this.a = a1bVar;
    }

    @Override // fca
    public final boolean X0(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        a1b a1bVar = this.a;
        e eVar = a1bVar.k1;
        if (eVar != null) {
            boolean p0 = a1bVar.p0();
            if (a1b.Z(i, p0) != null) {
                if (p0) {
                    if (fh2.w(5, eVar.getMessagesController().O0(Long.valueOf(a1bVar.W0.id)))) {
                        profileTab = a1bVar.W0.main_tab;
                        if (profileTab != null || (i != a1b.a0(profileTab) && a1bVar.I1 != i)) {
                            d76 K = d76.K(eVar, view);
                            K.Z(d7c.Z(cn.M(24.0f), d7c.u0(d7c.X5, a1bVar.u1)));
                            K.b(R.drawable.tabs_reorder, uo6.M0(2131746186, null), new zd4(this, p0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (a1bVar.c1 == eVar.getUserConfig().e() && (userFull = a1bVar.X0) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    d76 K2 = d76.K(eVar, view);
                    K2.Z(d7c.Z(cn.M(24.0f), d7c.u0(d7c.X5, a1bVar.u1)));
                    K2.b(R.drawable.tabs_reorder, uo6.M0(2131746186, null), new zd4(this, p0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // fca
    public final void a(float f) {
        a1b a1bVar = this.a;
        t7 t7Var = a1bVar.e0;
        wza[] wzaVarArr = a1bVar.b0;
        if (f != 1.0f || wzaVarArr[1].getVisibility() == 0) {
            if (a1bVar.a1) {
                wzaVarArr[0].setTranslationX((-f) * r4.getMeasuredWidth());
                wzaVarArr[1].setTranslationX(wzaVarArr[0].getMeasuredWidth() - (wzaVarArr[0].getMeasuredWidth() * f));
            } else {
                wzaVarArr[0].setTranslationX(r4.getMeasuredWidth() * f);
                wzaVarArr[1].setTranslationX((wzaVarArr[0].getMeasuredWidth() * f) - wzaVarArr[0].getMeasuredWidth());
            }
            a1bVar.Z0(a1bVar.getTabProgress());
            float V = a1bVar.V(f);
            a1bVar.g0 = V;
            a1bVar.i0.setVisibility((V == 0.0f || !a1bVar.q() || a1bVar.n0()) ? 4 : 0);
            if (t7Var == null || a1bVar.q()) {
                a1bVar.f0 = a1bVar.W(f);
                a1bVar.Q1();
            } else {
                a1bVar.setSearchItemVisibility(a1bVar.y0() ? 8 : 4);
                a1bVar.f0 = 0.0f;
            }
            a1bVar.L1(false);
            if (f == 1.0f) {
                wza wzaVar = wzaVarArr[0];
                wzaVarArr[0] = wzaVarArr[1];
                wzaVarArr[1] = wzaVar;
                wzaVar.setVisibility(8);
                if (t7Var != null && a1bVar.o0 == 2) {
                    a1bVar.setSearchItemVisibility(a1bVar.y0() ? 8 : 4);
                }
                a1bVar.o0 = (byte) 0;
                a1bVar.v1();
            }
        }
    }

    @Override // fca
    public final void d(int i, boolean z) {
        a1b a1bVar = this.a;
        a1bVar.R0 = true;
        wza[] wzaVarArr = a1bVar.b0;
        if (wzaVarArr[0].y == i) {
            return;
        }
        gya gyaVar = a1bVar.P;
        if (gyaVar != null && i == 8) {
            gyaVar.b.h(1.0f, 0);
        }
        wza wzaVar = wzaVarArr[1];
        wzaVar.y = i;
        wzaVar.setVisibility(0);
        a1bVar.j0();
        a1bVar.D1(true);
        a1bVar.a1 = z;
        a1bVar.Y0();
        a1bVar.m(!a1bVar.v0(i));
        a1bVar.L1(true);
    }

    @Override // fca
    public final void e() {
        int a;
        a1b a1bVar = this.a;
        a1bVar.R0 = true;
        a1bVar.w();
        wza[] wzaVarArr = a1bVar.b0;
        int i = wzaVarArr[0].y;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 3) {
                    a = cn.M(100.0f);
                } else if (i != 4) {
                    a = i != 5 ? cn.M(58.0f) : cn.M(60.0f);
                }
            }
            a = cn.M(56.0f);
        } else {
            a = e1b.a(1);
        }
        wza wzaVar = wzaVarArr[0];
        int i2 = wzaVar.y;
        iya iyaVar = wzaVar.s;
        if ((i2 == 0 ? (iyaVar.K0() / a1bVar.f1[0]) * a : iyaVar.K0() * a) < wzaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            wzaVarArr[0].h.E0(0);
            return;
        }
        c97 c97Var = wzaVarArr[0].x;
        c97Var.b = 1;
        c97Var.d(0, 0, false, false);
    }
}
