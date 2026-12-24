// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class v79 extends tp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v79(ProfileActivity profileActivity, byte b) {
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
        ka5 ka5Var;
        a aVar;
        a aVar2;
        c5b c5bVar;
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
                ka5Var = ((e) profileActivity).glassEngine;
                ka5Var.g();
                if (z) {
                    profileActivity.U1();
                }
                profileActivity.p4();
                profileActivity.q4();
                s79 s79Var = profileActivity.r;
                if (s79Var != null && !profileActivity.t2) {
                    Object tag = s79Var.getTag();
                    s79Var.setTextColor(or2.f(f, tag instanceof Integer ? profileActivity.N1(l8c.u0(((Integer) tag).intValue(), profileActivity.D0), Boolean.valueOf(profileActivity.N0[0])) : profileActivity.N1(l8c.u0(l8c.v8, profileActivity.D0), Boolean.TRUE), l8c.u0(l8c.yj, profileActivity.D0)));
                }
                profileActivity.s4();
                t79 t79Var = profileActivity.y0;
                if (t79Var != null) {
                    t79Var.setActionBarActionMode(f);
                }
                vb9 vb9Var = profileActivity.z0;
                if (vb9Var != null) {
                    vb9Var.setActionBarActionMode(f);
                }
                profileActivity.g1.invalidate();
                int u02 = profileActivity.B6 != null ? -1 : l8c.u0(l8c.ei, profileActivity.D0);
                int i = l8c.xj;
                int u03 = l8c.u0(i, profileActivity.D0);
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
                    profileActivity.O.b(cn.U0(f, 1.0f, l8c.u0(l8c.b8, profileActivity.D0), u03));
                }
                int u04 = profileActivity.B6 != null ? -1 : l8c.u0(l8c.p8, profileActivity.D0);
                int u05 = l8c.u0(l8c.s8, profileActivity.D0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(cn.U0(f, 1.0f, u04, u05), false);
                fq7 fq7Var = profileActivity.B6;
                int u06 = fq7Var != null ? 1090519039 : fq7Var != null ? 553648127 : l8c.u0(l8c.Z7, profileActivity.D0);
                int u07 = l8c.u0(l8c.t8, profileActivity.D0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(cn.U0(f, 1.0f, u06, u07), false);
                profileActivity.g1.invalidate();
                if (profileActivity.y != null) {
                    fq7 fq7Var2 = profileActivity.B6;
                    if (fq7Var2 != null) {
                        int g = fq7Var2.g();
                        boolean o = profileActivity.B6.o(l8c.I.o());
                        fq7 fq7Var3 = profileActivity.B6;
                        u0 = l8c.a(0.1f, l8c.I.o() ? -0.1f : -0.08f, or2.f(0.4f, g, o ? fq7Var3.k() : fq7Var3.i()));
                    } else {
                        u0 = l8c.u0(l8c.ii, profileActivity.D0);
                    }
                    profileActivity.y.setColorFilter(cn.U0(f, 1.0f, u0, l8c.u0(i, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.setColorFilter(cn.U0(f, 1.0f, profileActivity.B6 == null ? l8c.u0(l8c.ji, profileActivity.D0) : -1, l8c.u0(l8c.X5, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.H != null) {
                    profileActivity.H.setColorFilter(cn.U0(f, 1.0f, l8c.u0(l8c.ii, profileActivity.D0), l8c.u0(i, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.j4();
                i99 i99Var = profileActivity.s0;
                int i2 = i99.r;
                ProfileActivity profileActivity2 = i99Var.n;
                if (profileActivity2.P0) {
                    c5bVar = profileActivity2.T0;
                } else if (profileActivity2.R0) {
                    c5bVar = profileActivity2.V0;
                } else {
                    c5bVar = profileActivity2.X0;
                    if (c5bVar == null) {
                        c5bVar = null;
                    }
                }
                if (c5bVar != null) {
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
