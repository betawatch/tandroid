// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class zya extends woc {
    public final /* synthetic */ q0b W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zya(q0b q0bVar, Context context) {
        super(context, null);
        this.W = q0bVar;
    }

    @Override // woc
    public final void E(View view, float f) {
        View view2;
        w05 w05Var;
        w05 w05Var2;
        bza bzaVar;
        bza bzaVar2;
        bza bzaVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        q0b q0bVar = this.W;
        view.setTranslationX(((-i) * 2.0f * q0bVar.s0) + f);
        view.setPivotX(i <= 0.0f ? view.getMeasuredWidth() : 0.0f);
        view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
        view.setScaleX(1.0f - Math.abs(0.25f * i));
        view.setRotationY(i * 10.0f);
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() > 0) {
                view2 = frameLayout.getChildAt(0);
                w05Var = q0bVar.T1;
                if (w05Var != null && view2 == w05Var.P1 && (bzaVar3 = w05Var.V1) != null) {
                    bzaVar3.invalidate();
                }
                if (view2 == q0bVar.P1 && (bzaVar2 = q0bVar.V1) != null) {
                    bzaVar2.invalidate();
                }
                w05Var2 = q0bVar.U1;
                if (w05Var2 == null && view2 == w05Var2.P1 && (bzaVar = w05Var2.V1) != null) {
                    bzaVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        w05Var = q0bVar.T1;
        if (w05Var != null) {
            bzaVar3.invalidate();
        }
        if (view2 == q0bVar.P1) {
            bzaVar2.invalidate();
        }
        w05Var2 = q0bVar.U1;
        if (w05Var2 == null) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    @Override // woc
    public final void F() {
        super.F();
        int i = this.b;
        q0b q0bVar = this.W;
        if (i != q0bVar.w1(false)) {
            pl.e3(new r88((byte) 16, (Object) this, this.b > q0bVar.w1(false)));
        }
    }

    @Override // woc
    public final boolean c(MotionEvent motionEvent) {
        sza szaVar = this.W.S2;
        return szaVar == null || szaVar.c(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        q0b q0bVar = this.W;
        canvas.clipRect(q0bVar.s0, -getHeight(), getWidth() - q0bVar.s0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // woc
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.s0 << 1));
    }
}
