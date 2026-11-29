// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yja implements tx9 {
    public final /* synthetic */ zla a;

    public yja(zla zlaVar) {
        this.a = zlaVar;
    }

    @Override // tx9
    public final boolean V0(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        zla zlaVar = this.a;
        e eVar = zlaVar.y1;
        if (eVar != null) {
            boolean m0 = zlaVar.m0();
            if (zla.Y(i, m0) != null) {
                if (m0) {
                    if (de2.w(5, eVar.getMessagesController().N0(Long.valueOf(zlaVar.g1.id)))) {
                        profileTab = zlaVar.g1.main_tab;
                        if (profileTab != null || (i != zla.Z(profileTab) && zlaVar.V1 != i)) {
                            bw5 I = bw5.I(eVar, view);
                            I.X(brb.b0(hm.L(24.0f), brb.w0(null, brb.d6, false)));
                            I.b(R.drawable.tabs_reorder, nd6.M0(2131746317, null), new w74(this, m0, i, (byte) 4), false);
                            I.a0();
                            return true;
                        }
                    }
                } else if (zlaVar.m1 == eVar.getUserConfig().e() && (userFull = zlaVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    bw5 I2 = bw5.I(eVar, view);
                    I2.X(brb.b0(hm.L(24.0f), brb.w0(null, brb.d6, false)));
                    I2.b(R.drawable.tabs_reorder, nd6.M0(2131746317, null), new w74(this, m0, i, (byte) 4), false);
                    I2.a0();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // tx9
    public final void a(float f) {
        zla zlaVar = this.a;
        r7 r7Var = zlaVar.q0;
        uka[] ukaVarArr = zlaVar.n0;
        if (f != 1.0f || ukaVarArr[1].getVisibility() == 0) {
            if (zlaVar.k1) {
                ukaVarArr[0].setTranslationX((-f) * r4.getMeasuredWidth());
                ukaVarArr[1].setTranslationX(ukaVarArr[0].getMeasuredWidth() - (ukaVarArr[0].getMeasuredWidth() * f));
            } else {
                ukaVarArr[0].setTranslationX(r4.getMeasuredWidth() * f);
                ukaVarArr[1].setTranslationX((ukaVarArr[0].getMeasuredWidth() * f) - ukaVarArr[0].getMeasuredWidth());
            }
            zlaVar.T0(zlaVar.getTabProgress());
            float U = zlaVar.U(f);
            zlaVar.s0 = U;
            zlaVar.u0.setVisibility((U == 0.0f || !zlaVar.q() || zlaVar.k0()) ? 4 : 0);
            if (r7Var == null || zlaVar.q()) {
                zlaVar.r0 = zlaVar.V(f);
                zlaVar.L1();
            } else {
                zlaVar.setSearchItemVisibility(zlaVar.s0() ? 8 : 4);
                zlaVar.r0 = 0.0f;
            }
            zlaVar.G1(false);
            if (f == 1.0f) {
                uka ukaVar = ukaVarArr[0];
                ukaVarArr[0] = ukaVarArr[1];
                ukaVarArr[1] = ukaVar;
                ukaVar.setVisibility(8);
                if (r7Var != null && zlaVar.A0 == 2) {
                    zlaVar.setSearchItemVisibility(zlaVar.s0() ? 8 : 4);
                }
                zlaVar.A0 = (byte) 0;
                zlaVar.q1();
            }
        }
    }

    @Override // tx9
    public final void c(int i, boolean z) {
        zla zlaVar = this.a;
        uka[] ukaVarArr = zlaVar.n0;
        if (ukaVarArr[0].F == i) {
            return;
        }
        aja ajaVar = zlaVar.c0;
        if (ajaVar != null && i == 8) {
            ajaVar.b.g(1.0f, 0);
        }
        uka ukaVar = ukaVarArr[1];
        ukaVar.F = i;
        ukaVar.setVisibility(0);
        zlaVar.g0();
        zlaVar.z1(true);
        zlaVar.k1 = z;
        zlaVar.S0();
        zlaVar.j(!zlaVar.p0(i));
        zlaVar.G1(true);
    }

    @Override // tx9
    public final void e() {
        int a;
        uka[] ukaVarArr = this.a.n0;
        int i = ukaVarArr[0].F;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 3) {
                    a = hm.L(100.0f);
                } else if (i != 4) {
                    a = i != 5 ? hm.L(58.0f) : hm.L(60.0f);
                }
            }
            a = hm.L(56.0f);
        } else {
            a = ema.a(1);
        }
        uka ukaVar = ukaVarArr[0];
        int i2 = ukaVar.F;
        cja cjaVar = ukaVar.x;
        if ((i2 == 0 ? (cjaVar.K0() / r6.p1[0]) * a : cjaVar.K0() * a) < ukaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            ukaVarArr[0].h.A0(0);
            return;
        }
        ey6 ey6Var = ukaVarArr[0].E;
        ey6Var.b = 1;
        ey6Var.m(0, 0, false, false);
    }
}
