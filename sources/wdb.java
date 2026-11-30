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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class wdb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ jeb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wdb(jeb jebVar, Activity activity) {
        super(activity);
        this.d = jebVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || !canvas.isHardwareAccelerated() || gl.m0) {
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
        tl0 tl0Var = this.d.s0;
        if (tl0Var != null) {
            tl0Var.g(this, this.c);
        }
        canvas.drawRenderNode(this.c);
    }

    @Override // android.view.View
    public final void invalidate() {
        ValueAnimator valueAnimator = this.d.F;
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
            int M = i6 - gl.M(120.0f);
            int M2 = gl.M(40.0f);
            Rect rect = this.a;
            rect.set(0, M, M2, i6);
            int M3 = i5 - gl.M(40.0f);
            int M4 = i6 - gl.M(120.0f);
            Rect rect2 = this.b;
            rect2.set(M3, M4, i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        jeb jebVar = this.d;
        ta8 ta8Var = jebVar.G1;
        if (ta8Var != null) {
            float measuredWidth = ta8Var.getMeasuredWidth();
            float measuredHeight = jebVar.G1.getMeasuredHeight();
            i89 i89Var = ta8Var.e;
            i89Var.a = 0.0f;
            i89Var.b = 0.0f;
            i89Var.c = measuredWidth;
            i89Var.d = measuredHeight;
        }
        ra8 ra8Var = jebVar.F1;
        if (ra8Var != null) {
            float measuredWidth2 = ra8Var.getMeasuredWidth();
            float measuredHeight2 = jebVar.F1.getMeasuredHeight();
            cpa cpaVar = ra8Var.d;
            cpaVar.a = measuredWidth2;
            cpaVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        feb febVar = this.d.w2;
        if (febVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        febVar.h(motionEvent);
        return true;
    }
}
