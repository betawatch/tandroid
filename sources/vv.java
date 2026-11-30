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
public final class vv extends View implements pob, dw {
    public bw a;
    public TL_iv.pageBlockTitle b;
    public int c;
    public int d;
    public final wj5 e;
    public final dx f;

    public vv(Activity activity, wj5 wj5Var, dx dxVar) {
        super(activity);
        this.e = wj5Var;
        this.f = dxVar;
    }

    @Override // dw
    public int getBoundLeft() {
        bw bwVar = this.a;
        if (bwVar == null) {
            return -1;
        }
        return km8.h(this.e, 18.0f, bwVar.k() + bwVar.s);
    }

    @Override // dw
    public int getBoundRight() {
        bw bwVar = this.a;
        if (bwVar == null) {
            return -1;
        }
        return km8.C(this.e, 18.0f, bwVar.l() + bwVar.s);
    }

    @Override // dw
    public int getLastLineBoundRight() {
        bw bwVar = this.a;
        if (bwVar == null) {
            return -1;
        }
        return km8.C(this.e, 18.0f, bwVar.m() + bwVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return km8.a(this);
    }

    @Override // pob
    public final void k(ArrayList arrayList) {
        bw bwVar = this.a;
        if (bwVar != null) {
            arrayList.add(bwVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bw bwVar = this.a;
        if (bwVar != null) {
            bwVar.i(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bw bwVar = this.a;
        if (bwVar != null) {
            bwVar.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.b == null || this.a == null) {
            return;
        }
        canvas.save();
        canvas.translate(this.c, this.d);
        o.s(this.e, canvas, this, 0);
        this.a.d(canvas, this);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        bw bwVar = this.a;
        if (bwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754848, o.g(this.e, this.f, bwVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        vv vvVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        wj5 wj5Var = this.e;
        wj5Var.getClass();
        this.c = gl.M(18.0f);
        TL_iv.pageBlockTitle pageblocktitle = this.b;
        if (pageblocktitle != null) {
            if (pageblocktitle.first) {
                wj5Var.getClass();
                i3 = gl.M(8.0f);
                wj5Var.getClass();
                this.d = gl.M(16.0f);
            } else {
                wj5Var.getClass();
                this.d = gl.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.b.text;
            wj5 wj5Var2 = this.e;
            int h = km8.h(wj5Var2, 36.0f, size);
            TL_iv.pageBlockTitle pageblocktitle2 = this.b;
            dx dxVar = this.f;
            vvVar = this;
            bw n = o.n(wj5Var2, vvVar, null, richText, h, 0, pageblocktitle2, (dxVar == null || !dxVar.H) ? Layout.Alignment.ALIGN_NORMAL : c3b.a(), 0, this.f);
            vvVar.a = n;
            if (n != null) {
                wj5Var.getClass();
                i3 += vvVar.a.d.getHeight() + gl.M(16.0f);
                bw bwVar = vvVar.a;
                bwVar.s = vvVar.c;
                bwVar.w = vvVar.d;
            }
        } else {
            vvVar = this;
            i3 = 1;
        }
        vvVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return o.i(this.e, this.f, motionEvent, this, this.a, this.c, this.d) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockTitle pageblocktitle) {
        this.b = pageblocktitle;
        requestLayout();
    }
}
