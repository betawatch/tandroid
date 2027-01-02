// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.ui.Components.AnimatedArrowDrawable;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wv extends View implements Drawable.Callback, ete {
    public final ik5 a;
    public final hy b;
    public gx c;
    public int d;
    public int e;
    public final AnimatedArrowDrawable f;
    public ejc h;

    public wv(Activity activity, ik5 ik5Var, hy hyVar) {
        super(activity);
        this.a = ik5Var;
        this.b = hyVar;
        this.f = new AnimatedArrowDrawable(eve.v0(null, eve.s6, false), true);
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidate();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.h == null) {
            return;
        }
        canvas.save();
        ik5 ik5Var = this.a;
        ik5Var.getClass();
        canvas.translate(pm.M(18.0f), ((getMeasuredHeight() - pm.M(13.0f)) - 1) / 2);
        this.f.draw(canvas);
        canvas.restore();
        if (this.c != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            l.s(ik5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        float measuredHeight = getMeasuredHeight() - 1;
        canvas.drawLine(0.0f, measuredHeight, getMeasuredWidth(), measuredHeight, l.w1);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence g;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        gx gxVar = this.c;
        if (gxVar != null && (g = l.g(this.a, this.b, gxVar)) != null) {
            spannableStringBuilder.append(g).append((CharSequence) ", ");
        }
        spannableStringBuilder.append((CharSequence) md6.M0(2131754864, null)).append((CharSequence) ", ");
        ejc ejcVar = this.h;
        spannableStringBuilder.append((CharSequence) md6.M0((ejcVar == null || !ejcVar.open) ? 2131754865 : 2131754861, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        wv wvVar;
        int size = View.MeasureSpec.getSize(i);
        int M = pm.M(39.0f);
        this.d = pm.M(50.0f);
        this.e = pm.M(11.0f) + 1;
        ejc ejcVar = this.h;
        if (ejcVar != null) {
            qrc qrcVar = ejcVar.title;
            ik5 ik5Var = this.a;
            int i3 = qm8.i(ik5Var, 54.0f, size);
            ejc ejcVar2 = this.h;
            hy hyVar = this.b;
            wvVar = this;
            gx n = l.n(ik5Var, wvVar, null, qrcVar, i3, 0, ejcVar2, (hyVar == null || !hyVar.K) ? Layout.Alignment.ALIGN_NORMAL : pya.a(), 0, this.b);
            wvVar.c = n;
            if (n != null) {
                M = Math.max(M, wvVar.c.d.getHeight() + pm.M(21.0f));
                int M2 = ((pm.M(21.0f) + wvVar.c.d.getHeight()) - wvVar.c.d.getHeight()) / 2;
                wvVar.e = M2;
                gx gxVar = wvVar.c;
                gxVar.s = wvVar.d;
                gxVar.w = M2;
            }
        } else {
            wvVar = this;
        }
        wvVar.setMeasuredDimension(size, M + 1);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return l.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(ejc ejcVar) {
        this.h = ejcVar;
        float f = ejcVar.open ? 0.0f : 1.0f;
        AnimatedArrowDrawable animatedArrowDrawable = this.f;
        animatedArrowDrawable.setAnimationProgress(f);
        animatedArrowDrawable.setCallback(this);
        requestLayout();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
