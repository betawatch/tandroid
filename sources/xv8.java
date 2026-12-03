// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class xv8 extends fo {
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

    @Override // fo
    public final void c(Object obj, float f) {
        f25 f25Var;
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
                f25Var = ((e) profileActivity).glassEngine;
                f25Var.g();
                if (z) {
                    profileActivity.H1();
                }
                profileActivity.S3();
                profileActivity.T3();
                tv8 tv8Var = profileActivity.r;
                if (tv8Var != null && !profileActivity.q2) {
                    Object tag = tv8Var.getTag();
                    tv8Var.setTextColor(mo2.f(f, tag instanceof Integer ? profileActivity.A1(wtb.v0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0])) : profileActivity.A1(wtb.v0(wtb.B8, profileActivity.A0), Boolean.TRUE), wtb.v0(wtb.Gj, profileActivity.A0)));
                }
                profileActivity.V3();
                uv8 uv8Var = profileActivity.v0;
                if (uv8Var != null) {
                    uv8Var.setActionBarActionMode(f);
                }
                rz8 rz8Var = profileActivity.w0;
                if (rz8Var != null) {
                    rz8Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int v02 = profileActivity.n6 != null ? -1 : wtb.v0(wtb.mi, profileActivity.A0);
                int i = wtb.Fj;
                int v03 = wtb.v0(i, profileActivity.A0);
                int S0 = pl.S0(f, 1.0f, v02, v03);
                profileActivity.f.setTextColor(S0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.n6 != null) {
                        S0 = -1;
                    }
                    drawable.setColorFilter(S0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(pl.S0(f, 1.0f, wtb.v0(wtb.h8, profileActivity.A0), v03));
                }
                int v04 = profileActivity.n6 != null ? -1 : wtb.v0(wtb.v8, profileActivity.A0);
                int v05 = wtb.v0(wtb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(pl.S0(f, 1.0f, v04, v05), false);
                qg7 qg7Var = profileActivity.n6;
                int v06 = qg7Var != null ? 1090519039 : qg7Var != null ? 553648127 : wtb.v0(wtb.f8, profileActivity.A0);
                int v07 = wtb.v0(wtb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(pl.S0(f, 1.0f, v06, v07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    qg7 qg7Var2 = profileActivity.n6;
                    if (qg7Var2 != null) {
                        int g = qg7Var2.g();
                        boolean o = profileActivity.n6.o(wtb.I.o());
                        qg7 qg7Var3 = profileActivity.n6;
                        v0 = wtb.a(0.1f, wtb.I.o() ? -0.1f : -0.08f, mo2.f(0.4f, g, o ? qg7Var3.k() : qg7Var3.i()));
                    } else {
                        v0 = wtb.v0(wtb.qi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(pl.S0(f, 1.0f, v0, wtb.v0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    profileActivity.I.setColorFilter(pl.S0(f, 1.0f, profileActivity.n6 == null ? wtb.v0(wtb.ri, profileActivity.A0) : -1, wtb.v0(wtb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(pl.S0(f, 1.0f, wtb.v0(wtb.qi, profileActivity.A0), wtb.v0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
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
