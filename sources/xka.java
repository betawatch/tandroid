// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xka implements sy9 {
    public final /* synthetic */ yma a;

    public xka(yma ymaVar) {
        this.a = ymaVar;
    }

    @Override // sy9
    public final boolean T0(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        yma ymaVar = this.a;
        e eVar = ymaVar.y1;
        if (eVar != null) {
            boolean m0 = ymaVar.m0();
            if (yma.Y(i, m0) != null) {
                if (m0) {
                    if (gd2.w(5, eVar.getMessagesController().M0(Long.valueOf(ymaVar.g1.id)))) {
                        profileTab = ymaVar.g1.main_tab;
                        if (profileTab != null || (i != yma.Z(profileTab) && ymaVar.V1 != i)) {
                            jw5 K = jw5.K(eVar, view);
                            K.Z(xrb.b0(hl.M(24.0f), xrb.w0(null, xrb.d6, false)));
                            K.b(R.drawable.tabs_reorder, xd6.M0(2131746341, null), new e74(this, m0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (ymaVar.m1 == eVar.getUserConfig().e() && (userFull = ymaVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    jw5 K2 = jw5.K(eVar, view);
                    K2.Z(xrb.b0(hl.M(24.0f), xrb.w0(null, xrb.d6, false)));
                    K2.b(R.drawable.tabs_reorder, xd6.M0(2131746341, null), new e74(this, m0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // sy9
    public final void a(float f) {
        yma ymaVar = this.a;
        r7 r7Var = ymaVar.q0;
        tla[] tlaVarArr = ymaVar.n0;
        if (f != 1.0f || tlaVarArr[1].getVisibility() == 0) {
            if (ymaVar.k1) {
                tlaVarArr[0].setTranslationX((-f) * r4.getMeasuredWidth());
                tlaVarArr[1].setTranslationX(tlaVarArr[0].getMeasuredWidth() - (tlaVarArr[0].getMeasuredWidth() * f));
            } else {
                tlaVarArr[0].setTranslationX(r4.getMeasuredWidth() * f);
                tlaVarArr[1].setTranslationX((tlaVarArr[0].getMeasuredWidth() * f) - tlaVarArr[0].getMeasuredWidth());
            }
            ymaVar.T0(ymaVar.getTabProgress());
            float U = ymaVar.U(f);
            ymaVar.s0 = U;
            ymaVar.u0.setVisibility((U == 0.0f || !ymaVar.q() || ymaVar.k0()) ? 4 : 0);
            if (r7Var == null || ymaVar.q()) {
                ymaVar.r0 = ymaVar.V(f);
                ymaVar.L1();
            } else {
                ymaVar.setSearchItemVisibility(ymaVar.s0() ? 8 : 4);
                ymaVar.r0 = 0.0f;
            }
            ymaVar.G1(false);
            if (f == 1.0f) {
                tla tlaVar = tlaVarArr[0];
                tlaVarArr[0] = tlaVarArr[1];
                tlaVarArr[1] = tlaVar;
                tlaVar.setVisibility(8);
                if (r7Var != null && ymaVar.A0 == 2) {
                    ymaVar.setSearchItemVisibility(ymaVar.s0() ? 8 : 4);
                }
                ymaVar.A0 = (byte) 0;
                ymaVar.q1();
            }
        }
    }

    @Override // sy9
    public final void c(int i, boolean z) {
        yma ymaVar = this.a;
        tla[] tlaVarArr = ymaVar.n0;
        if (tlaVarArr[0].F == i) {
            return;
        }
        zja zjaVar = ymaVar.c0;
        if (zjaVar != null && i == 8) {
            zjaVar.b.g(1.0f, 0);
        }
        tla tlaVar = tlaVarArr[1];
        tlaVar.F = i;
        tlaVar.setVisibility(0);
        ymaVar.g0();
        ymaVar.z1(true);
        ymaVar.k1 = z;
        ymaVar.S0();
        ymaVar.j(!ymaVar.p0(i));
        ymaVar.G1(true);
    }

    @Override // sy9
    public final void e() {
        int a;
        tla[] tlaVarArr = this.a.n0;
        int i = tlaVarArr[0].F;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 3) {
                    a = hl.M(100.0f);
                } else if (i != 4) {
                    a = i != 5 ? hl.M(58.0f) : hl.M(60.0f);
                }
            }
            a = hl.M(56.0f);
        } else {
            a = dna.a(1);
        }
        tla tlaVar = tlaVarArr[0];
        int i2 = tlaVar.F;
        bka bkaVar = tlaVar.x;
        if ((i2 == 0 ? (bkaVar.K0() / r6.p1[0]) * a : bkaVar.K0() * a) < tlaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            tlaVarArr[0].h.B0(0);
            return;
        }
        my6 my6Var = tlaVarArr[0].E;
        my6Var.b = 1;
        my6Var.k(0, 0, false, false);
    }
}
