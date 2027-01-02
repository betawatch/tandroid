// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yq1 extends x72 {
    public final /* synthetic */ byte E0 = 0;
    public final /* synthetic */ e F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq1(o77 o77Var, Context context) {
        super(context, null, false, null);
        this.F0 = o77Var;
    }

    @Override // x72
    public final boolean a() {
        boolean z;
        switch (this.E0) {
            case 0:
                ku1 ku1Var = (ku1) this.F0;
                if (!ku1Var.yb && !ku1Var.isInPreviewMode()) {
                    z = ((e) ku1Var).inBubbleMode;
                    if (!z && ku1Var.o0 != null && !ku1Var.L3 && ((!ku1Var.u8() || ku1Var.B4) && !hif.B(ku1Var.f))) {
                        return true;
                    }
                }
                return false;
            default:
                return super.a();
        }
    }

    @Override // x72
    public final boolean d() {
        switch (this.E0) {
            case 0:
                ku1 ku1Var = (ku1) this.F0;
                w8d w8dVar = ku1Var.f;
                if (w8dVar != null && w8dVar.linked_community_id != 0) {
                    ku1Var.showDialog(new jo2(ku1Var, ku1Var.f.linked_community_id, null, null));
                    return true;
                }
                jlb jlbVar = ku1Var.e;
                if (jlbVar == null || jlbVar.linked_community_id == 0) {
                    return false;
                }
                ku1Var.showDialog(new jo2(ku1Var, ku1Var.e.linked_community_id, null, null));
                return true;
            default:
                return super.d();
        }
    }

    @Override // x72, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.E0) {
            case 1:
                super.dispatchDraw(canvas);
                o77 o77Var = (o77) this.F0;
                o77Var.a0.g0(o77Var.f0.getAvatarImageView().getX(), o77Var.f0.getAvatarImageView().getY(), o77Var.f0.getAvatarImageView().getWidth(), o77Var.f0.getAvatarImageView().getHeight());
                if (o77Var.c0) {
                    canvas.save();
                    canvas.scale(0.9f, 0.9f, o77Var.a0.q(), o77Var.a0.r());
                    o77Var.a0.g(canvas);
                    canvas.restore();
                }
                if (o77Var.b0) {
                    int q = (int) (o77Var.a0.q() - (eve.R0.getIntrinsicWidth() / 2));
                    int r = (int) (o77Var.a0.r() - (eve.R0.getIntrinsicHeight() / 2));
                    Drawable drawable = eve.R0;
                    drawable.setBounds(q, r, drawable.getIntrinsicWidth() + q, eve.R0.getIntrinsicHeight() + r);
                    eve.R0.draw(canvas);
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // x72
    public final void f() {
        switch (this.E0) {
            case 0:
                ku1 ku1Var = (ku1) this.F0;
                ku1Var.Ma(ku1Var.t8() ? "" : null);
                break;
        }
    }

    @Override // x72
    public final boolean o() {
        switch (this.E0) {
            case 0:
                return ((ku1) this.F0).k4 == 3;
            default:
                return super.o();
        }
    }

    @Override // x72, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.E0) {
            case 1:
                super.onAttachedToWindow();
                ((o77) this.F0).a0.H();
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // x72, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.E0) {
            case 1:
                super.onDetachedFromWindow();
                ((o77) this.F0).a0.J();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq1(ku1 ku1Var, Context context, ku1 ku1Var2, boolean z, ave aveVar) {
        super(context, ku1Var2, z, aveVar);
        this.F0 = ku1Var;
    }
}
