// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wab extends p3d {
    public final /* synthetic */ pcb c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wab(pcb pcbVar, Context context) {
        super(context, null);
        this.c0 = pcbVar;
    }

    @Override // p3d
    public final void F(View view, float f) {
        View view2;
        i75 i75Var;
        i75 i75Var2;
        yab yabVar;
        yab yabVar2;
        yab yabVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        pcb pcbVar = this.c0;
        view.setTranslationX(((-i) * 2.0f * pcbVar.v0) + f);
        view.setPivotX(i <= 0.0f ? view.getMeasuredWidth() : 0.0f);
        view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
        view.setScaleX(1.0f - Math.abs(0.25f * i));
        view.setRotationY(i * 10.0f);
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() > 0) {
                view2 = frameLayout.getChildAt(0);
                i75Var = pcbVar.W1;
                if (i75Var != null && view2 == i75Var.S1 && (yabVar3 = i75Var.Y1) != null) {
                    yabVar3.invalidate();
                }
                if (view2 == pcbVar.S1 && (yabVar2 = pcbVar.Y1) != null) {
                    yabVar2.invalidate();
                }
                i75Var2 = pcbVar.X1;
                if (i75Var2 == null && view2 == i75Var2.S1 && (yabVar = i75Var2.Y1) != null) {
                    yabVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        i75Var = pcbVar.W1;
        if (i75Var != null) {
            yabVar3.invalidate();
        }
        if (view2 == pcbVar.S1) {
            yabVar2.invalidate();
        }
        i75Var2 = pcbVar.X1;
        if (i75Var2 == null) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    @Override // p3d
    public final void G() {
        super.G();
        int i = this.b;
        pcb pcbVar = this.c0;
        if (i != pcbVar.z1(false)) {
            cm.f3(new lb8((byte) 16, (Object) this, this.b > pcbVar.z1(false)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        pcb pcbVar = this.c0;
        canvas.clipRect(pcbVar.v0, -getHeight(), getWidth() - pcbVar.v0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // p3d
    public final boolean f(MotionEvent motionEvent) {
        rbb rbbVar = this.c0.a3;
        return rbbVar == null || rbbVar.c(0);
    }

    @Override // p3d
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.c0.v0 << 1));
    }
}
