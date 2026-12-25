// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class y69 extends tp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y69(ProfileActivity profileActivity, byte b) {
        super("headerShadow", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = profileActivity;
                super("avatarAnimationProgress", (byte) 0);
                break;
            default:
                this.c = profileActivity;
                break;
        }
    }

    @Override // tp
    public final void c(Object obj, float f) {
        ia5 ia5Var;
        a aVar;
        a aVar2;
        c4b c4bVar;
        int u0;
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                profileActivity.e1 = f;
                break;
            default:
                boolean z = ((profileActivity.i6 > 0.0f ? 1 : (profileActivity.i6 == 0.0f ? 0 : -1)) > 0) != ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0);
                profileActivity.i6 = f;
                ia5Var = ((e) profileActivity).glassEngine;
                ia5Var.g();
                if (z) {
                    profileActivity.U1();
                }
                profileActivity.p4();
                profileActivity.q4();
                v69 v69Var = profileActivity.r;
                if (v69Var != null && !profileActivity.t2) {
                    Object tag = v69Var.getTag();
                    v69Var.setTextColor(mr2.f(f, tag instanceof Integer ? profileActivity.N1(d7c.u0(((Integer) tag).intValue(), profileActivity.D0), Boolean.valueOf(profileActivity.N0[0])) : profileActivity.N1(d7c.u0(d7c.v8, profileActivity.D0), Boolean.TRUE), d7c.u0(d7c.yj, profileActivity.D0)));
                }
                profileActivity.s4();
                w69 w69Var = profileActivity.y0;
                if (w69Var != null) {
                    w69Var.setActionBarActionMode(f);
                }
                wa9 wa9Var = profileActivity.z0;
                if (wa9Var != null) {
                    wa9Var.setActionBarActionMode(f);
                }
                profileActivity.g1.invalidate();
                int u02 = profileActivity.B6 != null ? -1 : d7c.u0(d7c.ei, profileActivity.D0);
                int i = d7c.xj;
                int u03 = d7c.u0(i, profileActivity.D0);
                int U0 = cn.U0(f, 1.0f, u02, u03);
                profileActivity.f.setTextColor(U0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.B6 != null) {
                        U0 = -1;
                    }
                    drawable.setColorFilter(U0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.O != null) {
                    profileActivity.O.b(cn.U0(f, 1.0f, d7c.u0(d7c.b8, profileActivity.D0), u03));
                }
                int u04 = profileActivity.B6 != null ? -1 : d7c.u0(d7c.p8, profileActivity.D0);
                int u05 = d7c.u0(d7c.s8, profileActivity.D0);
                aVar = ((e) profileActivity).actionBar;
                aVar.M(cn.U0(f, 1.0f, u04, u05), false);
                sp7 sp7Var = profileActivity.B6;
                int u06 = sp7Var != null ? 1090519039 : sp7Var != null ? 553648127 : d7c.u0(d7c.Z7, profileActivity.D0);
                int u07 = d7c.u0(d7c.t8, profileActivity.D0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.L(cn.U0(f, 1.0f, u06, u07), false);
                profileActivity.g1.invalidate();
                if (profileActivity.y != null) {
                    sp7 sp7Var2 = profileActivity.B6;
                    if (sp7Var2 != null) {
                        int g = sp7Var2.g();
                        boolean o = profileActivity.B6.o(d7c.I.o());
                        sp7 sp7Var3 = profileActivity.B6;
                        u0 = d7c.a(0.1f, d7c.I.o() ? -0.1f : -0.08f, mr2.f(0.4f, g, o ? sp7Var3.k() : sp7Var3.i()));
                    } else {
                        u0 = d7c.u0(d7c.ii, profileActivity.D0);
                    }
                    profileActivity.y.setColorFilter(cn.U0(f, 1.0f, u0, d7c.u0(i, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.setColorFilter(cn.U0(f, 1.0f, profileActivity.B6 == null ? d7c.u0(d7c.ji, profileActivity.D0) : -1, d7c.u0(d7c.X5, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.H != null) {
                    profileActivity.H.setColorFilter(cn.U0(f, 1.0f, d7c.u0(d7c.ii, profileActivity.D0), d7c.u0(i, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.j4();
                j89 j89Var = profileActivity.s0;
                int i2 = j89.r;
                ProfileActivity profileActivity2 = j89Var.n;
                if (profileActivity2.P0) {
                    c4bVar = profileActivity2.T0;
                } else if (profileActivity2.R0) {
                    c4bVar = profileActivity2.V0;
                } else {
                    c4bVar = profileActivity2.X0;
                    if (c4bVar == null) {
                        c4bVar = null;
                    }
                }
                if (c4bVar != null) {
                    if (profileActivity.Q0 || profileActivity.R0 || profileActivity.P0) {
                        profileActivity.l3(0, profileActivity.Q1(), true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(profileActivity.e1);
            default:
                return Float.valueOf(profileActivity.i6);
        }
    }
}
