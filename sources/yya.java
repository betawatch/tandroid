// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yya extends voc {
    public final /* synthetic */ p0b W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yya(p0b p0bVar, Context context) {
        super(context, null);
        this.W = p0bVar;
    }

    @Override // voc
    public final void E(View view, float f) {
        View view2;
        u05 u05Var;
        u05 u05Var2;
        aza azaVar;
        aza azaVar2;
        aza azaVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        p0b p0bVar = this.W;
        view.setTranslationX(((-i) * 2.0f * p0bVar.s0) + f);
        view.setPivotX(i <= 0.0f ? view.getMeasuredWidth() : 0.0f);
        view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
        view.setScaleX(1.0f - Math.abs(0.25f * i));
        view.setRotationY(i * 10.0f);
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() > 0) {
                view2 = frameLayout.getChildAt(0);
                u05Var = p0bVar.T1;
                if (u05Var != null && view2 == u05Var.P1 && (azaVar3 = u05Var.V1) != null) {
                    azaVar3.invalidate();
                }
                if (view2 == p0bVar.P1 && (azaVar2 = p0bVar.V1) != null) {
                    azaVar2.invalidate();
                }
                u05Var2 = p0bVar.U1;
                if (u05Var2 == null && view2 == u05Var2.P1 && (azaVar = u05Var2.V1) != null) {
                    azaVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        u05Var = p0bVar.T1;
        if (u05Var != null) {
            azaVar3.invalidate();
        }
        if (view2 == p0bVar.P1) {
            azaVar2.invalidate();
        }
        u05Var2 = p0bVar.U1;
        if (u05Var2 == null) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    @Override // voc
    public final void F() {
        super.F();
        int i = this.b;
        p0b p0bVar = this.W;
        if (i != p0bVar.w1(false)) {
            ol.d3(new q88((byte) 19, (Object) this, this.b > p0bVar.w1(false)));
        }
    }

    @Override // voc
    public final boolean c(MotionEvent motionEvent) {
        rza rzaVar = this.W.S2;
        return rzaVar == null || rzaVar.c(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        p0b p0bVar = this.W;
        canvas.clipRect(p0bVar.s0, -getHeight(), getWidth() - p0bVar.s0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // voc
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.s0 << 1));
    }
}
