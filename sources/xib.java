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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class xib extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ kjb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xib(kjb kjbVar, Activity activity) {
        super(activity);
        this.d = kjbVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || !canvas.isHardwareAccelerated() || ul.n0) {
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
        wm0 wm0Var = this.d.s0;
        if (wm0Var != null) {
            wm0Var.g(this, this.c);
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
            int M = i6 - ul.M(120.0f);
            int M2 = ul.M(40.0f);
            Rect rect = this.a;
            rect.set(0, M, M2, i6);
            int M3 = i5 - ul.M(40.0f);
            int M4 = i6 - ul.M(120.0f);
            Rect rect2 = this.b;
            rect2.set(M3, M4, i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        kjb kjbVar = this.d;
        jf8 jf8Var = kjbVar.G1;
        if (jf8Var != null) {
            float measuredWidth = jf8Var.getMeasuredWidth();
            float measuredHeight = kjbVar.G1.getMeasuredHeight();
            zc9 zc9Var = jf8Var.e;
            zc9Var.a = 0.0f;
            zc9Var.b = 0.0f;
            zc9Var.c = measuredWidth;
            zc9Var.d = measuredHeight;
        }
        hf8 hf8Var = kjbVar.F1;
        if (hf8Var != null) {
            float measuredWidth2 = hf8Var.getMeasuredWidth();
            float measuredHeight2 = kjbVar.F1.getMeasuredHeight();
            fua fuaVar = hf8Var.d;
            fuaVar.a = measuredWidth2;
            fuaVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        gjb gjbVar = this.d.w2;
        if (gjbVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        gjbVar.h(motionEvent);
        return true;
    }
}
