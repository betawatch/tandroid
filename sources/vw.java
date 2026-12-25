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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vw extends View implements e5c, dy {
    public final ev5 a;
    public final dz b;
    public ay c;
    public TL_iv.pageBlockKicker d;
    public int e;
    public int f;

    public vw(Activity activity, ev5 ev5Var, dz dzVar) {
        super(activity);
        this.a = ev5Var;
        this.b = dzVar;
    }

    @Override // e5c
    public final void g(ArrayList arrayList) {
        ay ayVar = this.c;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
    }

    @Override // dy
    public int getBoundLeft() {
        ay ayVar = this.c;
        if (ayVar == null) {
            return -1;
        }
        return k09.i(this.a, 18.0f, ayVar.m() + ayVar.s);
    }

    @Override // dy
    public int getBoundRight() {
        ay ayVar = this.c;
        if (ayVar == null) {
            return -1;
        }
        return k09.D(this.a, 18.0f, ayVar.n() + ayVar.s);
    }

    @Override // dy
    public int getLastLineBoundRight() {
        ay ayVar = this.c;
        if (ayVar == null) {
            return -1;
        }
        return k09.D(this.a, 18.0f, ayVar.o() + ayVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return k09.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.h(this);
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
        ay ayVar = this.c;
        if (ayVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754856, o.g(this.a, this.b, ayVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        vw vwVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        ev5 ev5Var = this.a;
        ev5Var.getClass();
        this.e = cn.M(18.0f);
        TL_iv.pageBlockKicker pageblockkicker = this.d;
        if (pageblockkicker != null) {
            if (pageblockkicker.first) {
                this.f = cn.M(16.0f);
                i3 = cn.M(8.0f);
            } else {
                this.f = cn.M(8.0f);
                i3 = 0;
            }
            TL_iv.RichText richText = this.d.text;
            ev5 ev5Var2 = this.a;
            int i4 = k09.i(ev5Var2, 36.0f, size);
            int i5 = this.f;
            TL_iv.pageBlockKicker pageblockkicker2 = this.d;
            dz dzVar = this.b;
            vwVar = this;
            ay n = o.n(ev5Var2, vwVar, null, richText, i4, i5, pageblockkicker2, (dzVar == null || !dzVar.K) ? Layout.Alignment.ALIGN_NORMAL : fjb.a(), 0, this.b);
            vwVar.c = n;
            if (n != null) {
                ev5Var.getClass();
                i3 += vwVar.c.d.getHeight() + cn.M(16.0f);
                ay ayVar = vwVar.c;
                ayVar.s = vwVar.e;
                ayVar.w = vwVar.f;
            }
        } else {
            vwVar = this;
            i3 = 1;
        }
        vwVar.setMeasuredDimension(size, i3);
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
