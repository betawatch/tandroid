// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class z2b extends dtc {
    public final /* synthetic */ s4b W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2b(s4b s4bVar, Context context) {
        super(context, null);
        this.W = s4bVar;
    }

    @Override // dtc
    public final void F(View view, float f) {
        View view2;
        d35 d35Var;
        d35 d35Var2;
        b3b b3bVar;
        b3b b3bVar2;
        b3b b3bVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        s4b s4bVar = this.W;
        view.setTranslationX(((-i) * 2.0f * s4bVar.s0) + f);
        view.setPivotX(i <= 0.0f ? view.getMeasuredWidth() : 0.0f);
        view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
        view.setScaleX(1.0f - Math.abs(0.25f * i));
        view.setRotationY(i * 10.0f);
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() > 0) {
                view2 = frameLayout.getChildAt(0);
                d35Var = s4bVar.T1;
                if (d35Var != null && view2 == d35Var.P1 && (b3bVar3 = d35Var.V1) != null) {
                    b3bVar3.invalidate();
                }
                if (view2 == s4bVar.P1 && (b3bVar2 = s4bVar.V1) != null) {
                    b3bVar2.invalidate();
                }
                d35Var2 = s4bVar.U1;
                if (d35Var2 == null && view2 == d35Var2.P1 && (b3bVar = d35Var2.V1) != null) {
                    b3bVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        d35Var = s4bVar.T1;
        if (d35Var != null) {
            b3bVar3.invalidate();
        }
        if (view2 == s4bVar.P1) {
            b3bVar2.invalidate();
        }
        d35Var2 = s4bVar.U1;
        if (d35Var2 == null) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    @Override // dtc
    public final void G() {
        super.G();
        int i = this.b;
        s4b s4bVar = this.W;
        if (i != s4bVar.y1(false)) {
            bm.f3(new hc8((byte) 16, (Object) this, this.b > s4bVar.y1(false)));
        }
    }

    @Override // dtc
    public final boolean d(MotionEvent motionEvent) {
        t3b t3bVar = this.W.W2;
        return t3bVar == null || t3bVar.c(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        s4b s4bVar = this.W;
        canvas.clipRect(s4bVar.s0, -getHeight(), getWidth() - s4bVar.s0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // dtc
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.s0 << 1));
    }
}
