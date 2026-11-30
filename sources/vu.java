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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vu extends View implements pob, dw {
    public final wj5 a;
    public final dx b;
    public bw c;
    public int d;
    public int e;
    public TL_iv.PageBlock f;

    public vu(Activity activity, wj5 wj5Var, dx dxVar) {
        super(activity);
        this.a = wj5Var;
        this.b = dxVar;
    }

    @Override // dw
    public int getBoundLeft() {
        bw bwVar = this.c;
        if (bwVar == null) {
            return -1;
        }
        return km8.h(this.a, 18.0f, bwVar.k() + this.d);
    }

    @Override // dw
    public int getBoundRight() {
        bw bwVar = this.c;
        if (bwVar == null) {
            return -1;
        }
        return km8.C(this.a, 18.0f, bwVar.l() + this.d);
    }

    @Override // dw
    public int getLastLineBoundRight() {
        bw bwVar = this.c;
        if (bwVar == null) {
            return -1;
        }
        return km8.C(this.a, 18.0f, bwVar.m() + this.d);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return km8.a(this);
    }

    @Override // pob
    public final void k(ArrayList arrayList) {
        bw bwVar = this.c;
        if (bwVar != null) {
            arrayList.add(bwVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bw bwVar = this.c;
        if (bwVar != null) {
            bwVar.i(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bw bwVar = this.c;
        if (bwVar != null) {
            bwVar.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f == null || this.c == null) {
            return;
        }
        canvas.save();
        canvas.translate(this.d, this.e);
        o.s(this.a, canvas, this, 0);
        this.c.d(canvas, this);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        bw bwVar = this.c;
        if (bwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754858, o.g(this.a, this.b, bwVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        vu vuVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        wj5 wj5Var = this.a;
        wj5Var.getClass();
        this.d = gl.M(18.0f);
        wj5Var.getClass();
        this.e = gl.M(8.0f);
        TL_iv.PageBlock pageBlock = this.f;
        if (pageBlock != null) {
            TL_iv.RichText richText = pageBlock.text;
            wj5 wj5Var2 = this.a;
            int h = km8.h(wj5Var2, 36.0f, size);
            TL_iv.PageBlock pageBlock2 = this.f;
            dx dxVar = this.b;
            vuVar = this;
            bw n = o.n(wj5Var2, vuVar, null, richText, h, 0, pageBlock2, (dxVar == null || !dxVar.H) ? Layout.Alignment.ALIGN_NORMAL : c3b.a(), 0, this.b);
            vuVar.c = n;
            if (n != null) {
                wj5Var.getClass();
                i3 = vuVar.c.d.getHeight() + gl.M(16.0f);
                bw bwVar = vuVar.c;
                bwVar.s = vuVar.d;
                bwVar.w = vuVar.e;
            } else {
                i3 = 0;
            }
        } else {
            vuVar = this;
            i3 = 1;
        }
        vuVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.PageBlock pageBlock) {
        this.f = pageBlock;
        requestLayout();
    }
}
