// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xv8 extends eo {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv8(ProfileActivity profileActivity, byte b) {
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

    @Override // eo
    public final void b(Object obj, float f) {
        e25 e25Var;
        a aVar;
        a aVar2;
        ira iraVar;
        int v0;
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                profileActivity.b1 = f;
                break;
            default:
                boolean z = ((profileActivity.W5 > 0.0f ? 1 : (profileActivity.W5 == 0.0f ? 0 : -1)) > 0) != ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0);
                profileActivity.W5 = f;
                e25Var = ((e) profileActivity).glassEngine;
                e25Var.g();
                if (z) {
                    profileActivity.H1();
                }
                profileActivity.S3();
                profileActivity.T3();
                tv8 tv8Var = profileActivity.r;
                if (tv8Var != null && !profileActivity.q2) {
                    Object tag = tv8Var.getTag();
                    tv8Var.setTextColor(lo2.f(f, tag instanceof Integer ? profileActivity.A1(xtb.v0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0])) : profileActivity.A1(xtb.v0(xtb.B8, profileActivity.A0), Boolean.TRUE), xtb.v0(xtb.Gj, profileActivity.A0)));
                }
                profileActivity.V3();
                uv8 uv8Var = profileActivity.v0;
                if (uv8Var != null) {
                    uv8Var.setActionBarActionMode(f);
                }
                qz8 qz8Var = profileActivity.w0;
                if (qz8Var != null) {
                    qz8Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int v02 = profileActivity.n6 != null ? -1 : xtb.v0(xtb.mi, profileActivity.A0);
                int i = xtb.Fj;
                int v03 = xtb.v0(i, profileActivity.A0);
                int S0 = ol.S0(f, 1.0f, v02, v03);
                profileActivity.f.setTextColor(S0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.n6 != null) {
                        S0 = -1;
                    }
                    drawable.setColorFilter(S0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(ol.S0(f, 1.0f, xtb.v0(xtb.h8, profileActivity.A0), v03));
                }
                int v04 = profileActivity.n6 != null ? -1 : xtb.v0(xtb.v8, profileActivity.A0);
                int v05 = xtb.v0(xtb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(ol.S0(f, 1.0f, v04, v05), false);
                pg7 pg7Var = profileActivity.n6;
                int v06 = pg7Var != null ? 1090519039 : pg7Var != null ? 553648127 : xtb.v0(xtb.f8, profileActivity.A0);
                int v07 = xtb.v0(xtb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(ol.S0(f, 1.0f, v06, v07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    pg7 pg7Var2 = profileActivity.n6;
                    if (pg7Var2 != null) {
                        int g = pg7Var2.g();
                        boolean o = profileActivity.n6.o(xtb.I.o());
                        pg7 pg7Var3 = profileActivity.n6;
                        v0 = xtb.a(0.1f, xtb.I.o() ? -0.1f : -0.08f, lo2.f(0.4f, g, o ? pg7Var3.k() : pg7Var3.i()));
                    } else {
                        v0 = xtb.v0(xtb.qi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(ol.S0(f, 1.0f, v0, xtb.v0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    profileActivity.I.setColorFilter(ol.S0(f, 1.0f, profileActivity.n6 == null ? xtb.v0(xtb.ri, profileActivity.A0) : -1, xtb.v0(xtb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(ol.S0(f, 1.0f, xtb.v0(xtb.qi, profileActivity.A0), xtb.v0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.M3();
                ix8 ix8Var = profileActivity.p0;
                int i2 = ix8.r;
                ProfileActivity profileActivity2 = ix8Var.n;
                if (profileActivity2.M0) {
                    iraVar = profileActivity2.Q0;
                } else if (profileActivity2.O0) {
                    iraVar = profileActivity2.S0;
                } else {
                    iraVar = profileActivity2.U0;
                    if (iraVar == null) {
                        iraVar = null;
                    }
                }
                if (iraVar != null) {
                    if (profileActivity.N0 || profileActivity.O0 || profileActivity.M0) {
                        profileActivity.P2(0, profileActivity.D1(), true);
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
                return Float.valueOf(profileActivity.b1);
            default:
                return Float.valueOf(profileActivity.W5);
        }
    }
}
