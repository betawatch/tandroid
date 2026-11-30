// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yt8 extends kl {
    public final /* synthetic */ ProfileActivity V0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.V0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.Z6;
        this.V0.H1();
    }

    @Override // xpa
    public final void setTextColor(int i) {
        int p1;
        ProfileActivity profileActivity = this.V0;
        profileActivity.K5 = i;
        int f = fn2.f(profileActivity.G5, i, xrb.v0(xrb.y6, profileActivity.A0));
        super.setTextColor(f);
        vv8 vv8Var = profileActivity.F6;
        if (vv8Var == null || vv8Var.c == (p1 = xrb.p1(1.4f, xrb.a(-0.02f, 0.15f, f)))) {
            return;
        }
        vv8Var.c = p1;
        vv8Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.V0;
        profileActivity.k2();
        eza ezaVar = profileActivity.T;
        if (ezaVar != null) {
            ezaVar.setTranslationX(f - profileActivity.k2());
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.V0;
        if (profileActivity.T != null) {
            hl.M(3.0f);
            profileActivity.T.getVisibilityFactor();
        }
        eza ezaVar = profileActivity.T;
        if (ezaVar != null) {
            ezaVar.setTranslationY(f - hl.M(5.0f));
        }
    }
}
