// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class w2b extends vsc {
    public final /* synthetic */ p4b W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2b(p4b p4bVar, Context context) {
        super(context, null);
        this.W = p4bVar;
    }

    @Override // vsc
    public final void F(View view, float f) {
        View view2;
        b35 b35Var;
        b35 b35Var2;
        y2b y2bVar;
        y2b y2bVar2;
        y2b y2bVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        p4b p4bVar = this.W;
        view.setTranslationX(((-i) * 2.0f * p4bVar.s0) + f);
        view.setPivotX(i <= 0.0f ? view.getMeasuredWidth() : 0.0f);
        view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
        view.setScaleX(1.0f - Math.abs(0.25f * i));
        view.setRotationY(i * 10.0f);
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() > 0) {
                view2 = frameLayout.getChildAt(0);
                b35Var = p4bVar.T1;
                if (b35Var != null && view2 == b35Var.P1 && (y2bVar3 = b35Var.V1) != null) {
                    y2bVar3.invalidate();
                }
                if (view2 == p4bVar.P1 && (y2bVar2 = p4bVar.V1) != null) {
                    y2bVar2.invalidate();
                }
                b35Var2 = p4bVar.U1;
                if (b35Var2 == null && view2 == b35Var2.P1 && (y2bVar = b35Var2.V1) != null) {
                    y2bVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        b35Var = p4bVar.T1;
        if (b35Var != null) {
            y2bVar3.invalidate();
        }
        if (view2 == p4bVar.P1) {
            y2bVar2.invalidate();
        }
        b35Var2 = p4bVar.U1;
        if (b35Var2 == null) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    @Override // vsc
    public final void G() {
        super.G();
        int i = this.b;
        p4b p4bVar = this.W;
        if (i != p4bVar.y1(false)) {
            bm.f3(new ec8((byte) 16, (Object) this, this.b > p4bVar.y1(false)));
        }
    }

    @Override // vsc
    public final boolean d(MotionEvent motionEvent) {
        q3b q3bVar = this.W.W2;
        return q3bVar == null || q3bVar.c(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        p4b p4bVar = this.W;
        canvas.clipRect(p4bVar.s0, -getHeight(), getWidth() - p4bVar.s0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // vsc
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.s0 << 1));
    }
}
