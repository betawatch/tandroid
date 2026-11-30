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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vv extends View implements xpb, dw {
    public bw a;
    public TL_iv.pageBlockTitle b;
    public int c;
    public int d;
    public final al5 e;
    public final dx f;

    public vv(Activity activity, al5 al5Var, dx dxVar) {
        super(activity);
        this.e = al5Var;
        this.f = dxVar;
    }

    @Override // dw
    public int getBoundLeft() {
        bw bwVar = this.a;
        if (bwVar == null) {
            return -1;
        }
        return tn8.h(this.e, 18.0f, bwVar.m() + bwVar.s);
    }

    @Override // dw
    public int getBoundRight() {
        bw bwVar = this.a;
        if (bwVar == null) {
            return -1;
        }
        return tn8.C(this.e, 18.0f, bwVar.n() + bwVar.s);
    }

    @Override // dw
    public int getLastLineBoundRight() {
        bw bwVar = this.a;
        if (bwVar == null) {
            return -1;
        }
        return tn8.C(this.e, 18.0f, bwVar.o() + bwVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return tn8.a(this);
    }

    @Override // xpb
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
            bwVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bw bwVar = this.a;
        if (bwVar != null) {
            bwVar.h(this);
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
        al5 al5Var = this.e;
        al5Var.getClass();
        this.c = hl.M(18.0f);
        TL_iv.pageBlockTitle pageblocktitle = this.b;
        if (pageblocktitle != null) {
            if (pageblocktitle.first) {
                al5Var.getClass();
                i3 = hl.M(8.0f);
                al5Var.getClass();
                this.d = hl.M(16.0f);
            } else {
                al5Var.getClass();
                this.d = hl.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.b.text;
            al5 al5Var2 = this.e;
            int h = tn8.h(al5Var2, 36.0f, size);
            TL_iv.pageBlockTitle pageblocktitle2 = this.b;
            dx dxVar = this.f;
            vvVar = this;
            bw n = o.n(al5Var2, vvVar, null, richText, h, 0, pageblocktitle2, (dxVar == null || !dxVar.H) ? Layout.Alignment.ALIGN_NORMAL : i4b.a(), 0, this.f);
            vvVar.a = n;
            if (n != null) {
                al5Var.getClass();
                i3 += vvVar.a.d.getHeight() + hl.M(16.0f);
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
