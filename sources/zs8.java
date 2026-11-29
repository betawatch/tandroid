// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zs8 extends km {
    public final /* synthetic */ ProfileActivity V0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.V0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.e7;
        this.V0.J1();
    }

    @Override // yoa
    public final void setTextColor(int i) {
        int p1;
        ProfileActivity profileActivity = this.V0;
        profileActivity.P5 = i;
        int f = co2.f(profileActivity.L5, i, brb.v0(brb.y6, profileActivity.A0));
        super.setTextColor(f);
        vu8 vu8Var = profileActivity.K6;
        if (vu8Var == null || vu8Var.c == (p1 = brb.p1(1.4f, brb.a(-0.02f, 0.15f, f)))) {
            return;
        }
        vu8Var.c = p1;
        vu8Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.e7;
        ProfileActivity profileActivity = this.V0;
        profileActivity.m2();
        eya eyaVar = profileActivity.T;
        if (eyaVar != null) {
            eyaVar.setTranslationX(f - profileActivity.m2());
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.e7;
        ProfileActivity profileActivity = this.V0;
        if (profileActivity.T != null) {
            hm.L(3.0f);
            profileActivity.T.getVisibilityFactor();
        }
        eya eyaVar = profileActivity.T;
        if (eyaVar != null) {
            eyaVar.setTranslationY(f - hm.L(5.0f));
        }
    }
}
