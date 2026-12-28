// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zw extends View implements bhe, mx {
    public final kp5 a;
    public final my b;
    public kx c;
    public int d;
    public int e;
    public TL_iv.pageBlockSubheader f;

    public zw(Activity activity, kp5 kp5Var, my myVar) {
        super(activity);
        this.a = kp5Var;
        this.b = myVar;
    }

    @Override // mx
    public int getBoundLeft() {
        kx kxVar = this.c;
        if (kxVar == null) {
            return -1;
        }
        return vs8.i(this.a, 18.0f, kxVar.m() + kxVar.s);
    }

    @Override // mx
    public int getBoundRight() {
        kx kxVar = this.c;
        if (kxVar == null) {
            return -1;
        }
        return vs8.D(this.a, 18.0f, kxVar.n() + kxVar.s);
    }

    @Override // mx
    public int getLastLineBoundRight() {
        kx kxVar = this.c;
        if (kxVar == null) {
            return -1;
        }
        return vs8.D(this.a, 18.0f, kxVar.o() + kxVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return vs8.a(this);
    }

    @Override // bhe
    public final void h(ArrayList arrayList) {
        kx kxVar = this.c;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f == null || this.c == null) {
            return;
        }
        canvas.save();
        canvas.translate(this.d, this.e);
        l.s(this.a, canvas, this, 0);
        this.c.d(canvas, this);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        kx kxVar = this.c;
        if (kxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.f(2131754858, l.g(this.a, this.b, kxVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        zw zwVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        kp5 kp5Var = this.a;
        kp5Var.getClass();
        this.d = nm.M(18.0f);
        kp5Var.getClass();
        this.e = nm.M(8.0f);
        TL_iv.pageBlockSubheader pageblocksubheader = this.f;
        if (pageblocksubheader != null) {
            TL_iv.RichText richText = pageblocksubheader.text;
            kp5 kp5Var2 = this.a;
            int i4 = vs8.i(kp5Var2, 36.0f, size);
            TL_iv.pageBlockSubheader pageblocksubheader2 = this.f;
            my myVar = this.b;
            zwVar = this;
            kx n = l.n(kp5Var2, zwVar, null, richText, i4, 0, pageblocksubheader2, (myVar == null || !myVar.K) ? Layout.Alignment.ALIGN_NORMAL : t8b.a(), 0, this.b);
            zwVar.c = n;
            if (n != null) {
                int height = n.d.getHeight() + zwVar.e;
                int i5 = zwVar.e;
                i3 = height + i5;
                kx kxVar = zwVar.c;
                kxVar.s = zwVar.d;
                kxVar.w = i5;
            } else {
                i3 = 0;
            }
        } else {
            zwVar = this;
            i3 = 1;
        }
        zwVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return l.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockSubheader pageblocksubheader) {
        this.f = pageblocksubheader;
        requestLayout();
    }
}
