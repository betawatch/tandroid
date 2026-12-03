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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class vv extends View implements yrb, pw {
    public final sm5 a;
    public final px b;
    public nw c;
    public final int d;
    public int e;
    public TL_iv.pageBlockRelatedArticles f;

    public vv(Activity activity, sm5 sm5Var, px pxVar) {
        super(activity);
        this.d = ol.M(18.0f);
        this.a = sm5Var;
        this.b = pxVar;
    }

    @Override // pw
    public int getBoundLeft() {
        nw nwVar = this.c;
        if (nwVar == null) {
            return -1;
        }
        return op8.h(this.a, 18.0f, nwVar.m() + nwVar.s);
    }

    @Override // pw
    public int getBoundRight() {
        nw nwVar = this.c;
        if (nwVar == null) {
            return -1;
        }
        return op8.C(this.a, 18.0f, nwVar.n() + nwVar.s);
    }

    @Override // pw
    public int getLastLineBoundRight() {
        nw nwVar = this.c;
        if (nwVar == null) {
            return -1;
        }
        return op8.C(this.a, 18.0f, nwVar.o() + nwVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return op8.a(this);
    }

    @Override // yrb
    public final void k(ArrayList arrayList) {
        nw nwVar = this.c;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.h(this);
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
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        nw nwVar = this.c;
        if (nwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754852, o.g(this.a, this.b, nwVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        vv vvVar;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockRelatedArticles pageblockrelatedarticles = this.f;
        if (pageblockrelatedarticles != null) {
            vvVar = this;
            nw n = o.n(this.a, vvVar, null, pageblockrelatedarticles.title, size - ol.M(52.0f), 0, this.f, Layout.Alignment.ALIGN_NORMAL, 1, this.b);
            vvVar.c = n;
            if (n != null) {
                vvVar.e = ((ol.M(32.0f) - vvVar.c.d.getHeight()) / 2) + ol.M(6.0f);
            }
        } else {
            vvVar = this;
        }
        if (vvVar.c == null) {
            vvVar.setMeasuredDimension(size, 1);
            return;
        }
        vvVar.setMeasuredDimension(size, ol.M(38.0f));
        nw nwVar = vvVar.c;
        nwVar.s = vvVar.d;
        nwVar.w = vvVar.e;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockRelatedArticles pageblockrelatedarticles) {
        this.f = pageblockrelatedarticles;
        requestLayout();
    }
}
