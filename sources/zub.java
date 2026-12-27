// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.os.Build;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class zub extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ lvb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zub(lvb lvbVar, Activity activity) {
        super(activity);
        this.d = lvbVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || !canvas.isHardwareAccelerated() || an.n0) {
            z = false;
            canvas2 = canvas;
        } else {
            RenderNode renderNode = this.c;
            if (renderNode == null) {
                renderNode = new RenderNode("StoryRecorder.PreviewView");
                this.c = renderNode;
            }
            renderNode.setPosition(0, 0, getWidth(), getHeight());
            canvas2 = this.c.beginRecording();
            z = true;
        }
        super.dispatchDraw(canvas2);
        if (!z || i < 31) {
            return;
        }
        this.c.endRecording();
        po0 po0Var = this.d.v0;
        if (po0Var != null) {
            po0Var.g(this, this.c);
        }
        canvas.drawRenderNode(this.c);
    }

    @Override // android.view.View
    public final void invalidate() {
        ValueAnimator valueAnimator = this.d.I;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT >= 29) {
            int i5 = i3 - i;
            int i6 = i4 - i2;
            int M = i6 - an.M(120.0f);
            int M2 = an.M(40.0f);
            Rect rect = this.a;
            rect.set(0, M, M2, i6);
            int M3 = i5 - an.M(40.0f);
            int M4 = i6 - an.M(120.0f);
            Rect rect2 = this.b;
            rect2.set(M3, M4, i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        lvb lvbVar = this.d;
        kp8 kp8Var = lvbVar.J1;
        if (kp8Var != null) {
            float measuredWidth = kp8Var.getMeasuredWidth();
            float measuredHeight = lvbVar.J1.getMeasuredHeight();
            mn9 mn9Var = kp8Var.e;
            mn9Var.a = 0.0f;
            mn9Var.b = 0.0f;
            mn9Var.c = measuredWidth;
            mn9Var.d = measuredHeight;
        }
        ip8 ip8Var = lvbVar.I1;
        if (ip8Var != null) {
            float measuredWidth2 = ip8Var.getMeasuredWidth();
            float measuredHeight2 = lvbVar.I1.getMeasuredHeight();
            v5b v5bVar = ip8Var.d;
            v5bVar.a = measuredWidth2;
            v5bVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ivb ivbVar = this.d.z2;
        if (ivbVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        ivbVar.h(motionEvent);
        return true;
    }
}
