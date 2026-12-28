// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zy8 extends qm {
    public final /* synthetic */ ProfileActivity Z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.Z0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.o7;
        this.Z0.V1();
    }

    @Override // hua
    public final void setTextColor(int i) {
        int q1;
        ProfileActivity profileActivity = this.Z0;
        profileActivity.V5 = i;
        int f = ro2.f(profileActivity.R5, i, aje.u0(aje.s6, profileActivity.D0));
        super.setTextColor(f);
        t09 t09Var = profileActivity.U6;
        if (t09Var == null || t09Var.c == (q1 = aje.q1(1.4f, aje.a(-0.02f, 0.15f, f)))) {
            return;
        }
        t09Var.c = q1;
        t09Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.Z0;
        profileActivity.B2();
        o3b o3bVar = profileActivity.W;
        if (o3bVar != null) {
            o3bVar.setTranslationX(f - profileActivity.B2());
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.Z0;
        if (profileActivity.W != null) {
            nm.M(3.0f);
            profileActivity.W.getVisibilityFactor();
        }
        o3b o3bVar = profileActivity.W;
        if (o3bVar != null) {
            o3bVar.setTranslationY(f - nm.M(7.0f));
        }
    }
}
