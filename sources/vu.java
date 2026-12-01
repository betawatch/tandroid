// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vu extends View implements drb, cw {
    public final yl5 a;
    public final cx b;
    public aw c;
    public TL_iv.pageBlockKicker d;
    public int e;
    public int f;

    public vu(Activity activity, yl5 yl5Var, cx cxVar) {
        super(activity);
        this.a = yl5Var;
        this.b = cxVar;
    }

    @Override // cw
    public int getBoundLeft() {
        aw awVar = this.c;
        if (awVar == null) {
            return -1;
        }
        return yo8.h(this.a, 18.0f, awVar.m() + awVar.s);
    }

    @Override // cw
    public int getBoundRight() {
        aw awVar = this.c;
        if (awVar == null) {
            return -1;
        }
        return yo8.C(this.a, 18.0f, awVar.n() + awVar.s);
    }

    @Override // cw
    public int getLastLineBoundRight() {
        aw awVar = this.c;
        if (awVar == null) {
            return -1;
        }
        return yo8.C(this.a, 18.0f, awVar.o() + awVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return yo8.a(this);
    }

    @Override // drb
    public final void k(ArrayList arrayList) {
        aw awVar = this.c;
        if (awVar != null) {
            arrayList.add(awVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d == null || this.c == null) {
            return;
        }
        canvas.save();
        canvas.translate(this.e, this.f);
        o.s(this.a, canvas, this, 0);
        this.c.d(canvas, this);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        aw awVar = this.c;
        if (awVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754856, o.g(this.a, this.b, awVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        vu vuVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        yl5 yl5Var = this.a;
        yl5Var.getClass();
        this.e = gl.M(18.0f);
        TL_iv.pageBlockKicker pageblockkicker = this.d;
        if (pageblockkicker != null) {
            if (pageblockkicker.first) {
                this.f = gl.M(16.0f);
                i3 = gl.M(8.0f);
            } else {
                this.f = gl.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.d.text;
            yl5 yl5Var2 = this.a;
            int h = yo8.h(yl5Var2, 36.0f, size);
            int i4 = this.f;
            TL_iv.pageBlockKicker pageblockkicker2 = this.d;
            cx cxVar = this.b;
            vuVar = this;
            aw n = o.n(yl5Var2, vuVar, null, richText, h, i4, pageblockkicker2, (cxVar == null || !cxVar.H) ? Layout.Alignment.ALIGN_NORMAL : m5b.a(), 0, this.b);
            vuVar.c = n;
            if (n != null) {
                yl5Var.getClass();
                i3 += vuVar.c.d.getHeight() + gl.M(16.0f);
                aw awVar = vuVar.c;
                awVar.s = vuVar.e;
                awVar.w = vuVar.f;
            }
        } else {
            vuVar = this;
            i3 = 1;
        }
        vuVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockKicker pageblockkicker) {
        this.d = pageblockkicker;
        requestLayout();
    }
}
