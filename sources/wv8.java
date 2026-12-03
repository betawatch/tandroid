// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wv8 extends eo {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv8(ProfileActivity profileActivity, byte b) {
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
        d25 d25Var;
        a aVar;
        a aVar2;
        hra hraVar;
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
                d25Var = ((e) profileActivity).glassEngine;
                d25Var.g();
                if (z) {
                    profileActivity.H1();
                }
                profileActivity.S3();
                profileActivity.T3();
                sv8 sv8Var = profileActivity.r;
                if (sv8Var != null && !profileActivity.q2) {
                    Object tag = sv8Var.getTag();
                    sv8Var.setTextColor(lo2.f(f, tag instanceof Integer ? profileActivity.A1(wtb.v0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0])) : profileActivity.A1(wtb.v0(wtb.B8, profileActivity.A0), Boolean.TRUE), wtb.v0(wtb.Gj, profileActivity.A0)));
                }
                profileActivity.V3();
                tv8 tv8Var = profileActivity.v0;
                if (tv8Var != null) {
                    tv8Var.setActionBarActionMode(f);
                }
                pz8 pz8Var = profileActivity.w0;
                if (pz8Var != null) {
                    pz8Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int v02 = profileActivity.n6 != null ? -1 : wtb.v0(wtb.mi, profileActivity.A0);
                int i = wtb.Fj;
                int v03 = wtb.v0(i, profileActivity.A0);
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
                    profileActivity.L.b(ol.S0(f, 1.0f, wtb.v0(wtb.h8, profileActivity.A0), v03));
                }
                int v04 = profileActivity.n6 != null ? -1 : wtb.v0(wtb.v8, profileActivity.A0);
                int v05 = wtb.v0(wtb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(ol.S0(f, 1.0f, v04, v05), false);
                og7 og7Var = profileActivity.n6;
                int v06 = og7Var != null ? 1090519039 : og7Var != null ? 553648127 : wtb.v0(wtb.f8, profileActivity.A0);
                int v07 = wtb.v0(wtb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(ol.S0(f, 1.0f, v06, v07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    og7 og7Var2 = profileActivity.n6;
                    if (og7Var2 != null) {
                        int g = og7Var2.g();
                        boolean o = profileActivity.n6.o(wtb.I.o());
                        og7 og7Var3 = profileActivity.n6;
                        v0 = wtb.a(0.1f, wtb.I.o() ? -0.1f : -0.08f, lo2.f(0.4f, g, o ? og7Var3.k() : og7Var3.i()));
                    } else {
                        v0 = wtb.v0(wtb.qi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(ol.S0(f, 1.0f, v0, wtb.v0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    profileActivity.I.setColorFilter(ol.S0(f, 1.0f, profileActivity.n6 == null ? wtb.v0(wtb.ri, profileActivity.A0) : -1, wtb.v0(wtb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(ol.S0(f, 1.0f, wtb.v0(wtb.qi, profileActivity.A0), wtb.v0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.M3();
                hx8 hx8Var = profileActivity.p0;
                int i2 = hx8.r;
                ProfileActivity profileActivity2 = hx8Var.n;
                if (profileActivity2.M0) {
                    hraVar = profileActivity2.Q0;
                } else if (profileActivity2.O0) {
                    hraVar = profileActivity2.S0;
                } else {
                    hraVar = profileActivity2.U0;
                    if (hraVar == null) {
                        hraVar = null;
                    }
                }
                if (hraVar != null) {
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
