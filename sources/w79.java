// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class w79 extends cv8 {
    public final /* synthetic */ ProfileActivity T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w79(ProfileActivity profileActivity, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = profileActivity;
    }

    @Override // cv8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        a aVar;
        a aVar2;
        a aVar3;
        if (f > 0.0f) {
            RectF rectF = cn.P;
            ProfileActivity profileActivity = this.T;
            rectF.set(0.0f, 0.0f, profileActivity.r0.getMeasuredWidth(), cn.M(30.0f) + profileActivity.r0.getMeasuredHeight());
            canvas.saveLayerAlpha(rectF, (int) (255.0f * f), 31);
            profileActivity.c0.draw(canvas);
            canvas.save();
            aVar = ((e) profileActivity).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) profileActivity).actionBar;
            canvas.translate(x, aVar2.getY());
            aVar3 = ((e) profileActivity).actionBar;
            aVar3.draw(canvas);
            canvas.restore();
            yj9 yj9Var = profileActivity.s;
            if (yj9Var != null && yj9Var.getVisibility() == 0 && profileActivity.s.getAlpha() > 0.0f) {
                canvas.save();
                float f6 = (f * 0.5f) + 0.5f;
                canvas.scale(f6, f6, (profileActivity.s.getMeasuredWidth() / 2.0f) + profileActivity.s.getX(), (profileActivity.s.getMeasuredHeight() / 2.0f) + profileActivity.s.getY());
                canvas.translate(profileActivity.s.getX(), profileActivity.s.getY());
                profileActivity.s.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
    }

    @Override // cv8
    public final void f() {
        super.f();
        ProfileActivity profileActivity = this.T;
        profileActivity.fragmentView.invalidate();
        for (int i = 0; i < profileActivity.r0.getChildCount(); i++) {
            profileActivity.r0.getChildAt(i).invalidate();
        }
        yj9 yj9Var = profileActivity.s;
        if (yj9Var != null) {
            yj9Var.invalidate();
        }
    }

    @Override // cv8
    public final boolean j(ViewGroup viewGroup, ImageReceiver imageReceiver) {
        return super.j(viewGroup, imageReceiver) && this.T.a.getScrollState() != 1;
    }
}
