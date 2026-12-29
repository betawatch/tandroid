// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zr1 extends v92 {
    public final /* synthetic */ byte E0 = 1;
    public final /* synthetic */ e F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr1(je7 je7Var, Context context) {
        super(context, null, false, null);
        this.F0 = je7Var;
    }

    @Override // v92
    public final boolean a() {
        boolean z;
        switch (this.E0) {
            case 0:
                yv1 yv1Var = (yv1) this.F0;
                if (!yv1Var.yb && !yv1Var.isInPreviewMode()) {
                    z = ((e) yv1Var).inBubbleMode;
                    if (!z && yv1Var.o0 != null && !yv1Var.L3 && ((!yv1Var.u8() || yv1Var.B4) && !faf.B(yv1Var.f))) {
                        return true;
                    }
                }
                return false;
            default:
                return super.a();
        }
    }

    @Override // v92
    public final boolean d() {
        switch (this.E0) {
            case 0:
                yv1 yv1Var = (yv1) this.F0;
                k2d k2dVar = yv1Var.f;
                if (k2dVar != null && k2dVar.linked_community_id != 0) {
                    yv1Var.showDialog(new uq2(yv1Var, yv1Var.f.linked_community_id, null, null));
                    return true;
                }
                bxb bxbVar = yv1Var.e;
                if (bxbVar == null || bxbVar.linked_community_id == 0) {
                    return false;
                }
                yv1Var.showDialog(new uq2(yv1Var, yv1Var.e.linked_community_id, null, null));
                return true;
            default:
                return super.d();
        }
    }

    @Override // v92, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.E0) {
            case 1:
                super.dispatchDraw(canvas);
                je7 je7Var = (je7) this.F0;
                je7Var.a0.g0(je7Var.f0.getAvatarImageView().getX(), je7Var.f0.getAvatarImageView().getY(), je7Var.f0.getAvatarImageView().getWidth(), je7Var.f0.getAvatarImageView().getHeight());
                if (je7Var.c0) {
                    canvas.save();
                    canvas.scale(0.9f, 0.9f, je7Var.a0.q(), je7Var.a0.r());
                    je7Var.a0.g(canvas);
                    canvas.restore();
                }
                if (je7Var.b0) {
                    int q = (int) (je7Var.a0.q() - (yle.R0.getIntrinsicWidth() / 2));
                    int r = (int) (je7Var.a0.r() - (yle.R0.getIntrinsicHeight() / 2));
                    Drawable drawable = yle.R0;
                    drawable.setBounds(q, r, drawable.getIntrinsicWidth() + q, yle.R0.getIntrinsicHeight() + r);
                    yle.R0.draw(canvas);
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // v92
    public final void f() {
        switch (this.E0) {
            case 0:
                yv1 yv1Var = (yv1) this.F0;
                yv1Var.Ma(yv1Var.t8() ? "" : null);
                break;
        }
    }

    @Override // v92
    public final boolean o() {
        switch (this.E0) {
            case 0:
                return ((yv1) this.F0).k4 == 3;
            default:
                return super.o();
        }
    }

    @Override // v92, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.E0) {
            case 1:
                super.onAttachedToWindow();
                ((je7) this.F0).a0.H();
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // v92, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.E0) {
            case 1:
                super.onDetachedFromWindow();
                ((je7) this.F0).a0.J();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr1(yv1 yv1Var, Context context, yv1 yv1Var2, boolean z, ule uleVar) {
        super(context, yv1Var2, z, uleVar);
        this.F0 = yv1Var;
    }
}
