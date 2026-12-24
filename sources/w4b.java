// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class w4b extends owc {
    public final /* synthetic */ o6b W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4b(o6b o6bVar, Context context) {
        super(context, null);
        this.W = o6bVar;
    }

    @Override // owc
    public final void F(View view, float f) {
        View view2;
        o35 o35Var;
        o35 o35Var2;
        y4b y4bVar;
        y4b y4bVar2;
        y4b y4bVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        o6b o6bVar = this.W;
        view.setTranslationX(((-i) * 2.0f * o6bVar.s0) + f);
        view.setPivotX(i <= 0.0f ? view.getMeasuredWidth() : 0.0f);
        view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
        view.setScaleX(1.0f - Math.abs(0.25f * i));
        view.setRotationY(i * 10.0f);
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() > 0) {
                view2 = frameLayout.getChildAt(0);
                o35Var = o6bVar.T1;
                if (o35Var != null && view2 == o35Var.P1 && (y4bVar3 = o35Var.V1) != null) {
                    y4bVar3.invalidate();
                }
                if (view2 == o6bVar.P1 && (y4bVar2 = o6bVar.V1) != null) {
                    y4bVar2.invalidate();
                }
                o35Var2 = o6bVar.U1;
                if (o35Var2 == null && view2 == o35Var2.P1 && (y4bVar = o35Var2.V1) != null) {
                    y4bVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        o35Var = o6bVar.T1;
        if (o35Var != null) {
            y4bVar3.invalidate();
        }
        if (view2 == o6bVar.P1) {
            y4bVar2.invalidate();
        }
        o35Var2 = o6bVar.U1;
        if (o35Var2 == null) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    @Override // owc
    public final void G() {
        super.G();
        int i = this.b;
        o6b o6bVar = this.W;
        if (i != o6bVar.B1(false)) {
            bm.g3(new n68((byte) 17, (Object) this, this.b > o6bVar.B1(false)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        o6b o6bVar = this.W;
        canvas.clipRect(o6bVar.s0, -getHeight(), getWidth() - o6bVar.s0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // owc
    public final boolean g(MotionEvent motionEvent) {
        q5b q5bVar = this.W.Z2;
        return q5bVar == null || q5bVar.c(0);
    }

    @Override // owc
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.s0 << 1));
    }
}
