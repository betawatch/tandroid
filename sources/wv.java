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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class wv extends View implements yrb, qw {
    public final tm5 a;
    public final qx b;
    public ow c;
    public final int d;
    public int e;
    public TL_iv.pageBlockRelatedArticles f;

    public wv(Activity activity, tm5 tm5Var, qx qxVar) {
        super(activity);
        this.d = pl.M(18.0f);
        this.a = tm5Var;
        this.b = qxVar;
    }

    @Override // qw
    public int getBoundLeft() {
        ow owVar = this.c;
        if (owVar == null) {
            return -1;
        }
        return op8.h(this.a, 18.0f, owVar.m() + owVar.s);
    }

    @Override // qw
    public int getBoundRight() {
        ow owVar = this.c;
        if (owVar == null) {
            return -1;
        }
        return op8.C(this.a, 18.0f, owVar.n() + owVar.s);
    }

    @Override // qw
    public int getLastLineBoundRight() {
        ow owVar = this.c;
        if (owVar == null) {
            return -1;
        }
        return op8.C(this.a, 18.0f, owVar.o() + owVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return op8.a(this);
    }

    @Override // yrb
    public final void k(ArrayList arrayList) {
        ow owVar = this.c;
        if (owVar != null) {
            arrayList.add(owVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.h(this);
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
        ow owVar = this.c;
        if (owVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754852, o.g(this.a, this.b, owVar)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        wv wvVar;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockRelatedArticles pageblockrelatedarticles = this.f;
        if (pageblockrelatedarticles != null) {
            wvVar = this;
            ow n = o.n(this.a, wvVar, null, pageblockrelatedarticles.title, size - pl.M(52.0f), 0, this.f, Layout.Alignment.ALIGN_NORMAL, 1, this.b);
            wvVar.c = n;
            if (n != null) {
                wvVar.e = ((pl.M(32.0f) - wvVar.c.d.getHeight()) / 2) + pl.M(6.0f);
            }
        } else {
            wvVar = this;
        }
        if (wvVar.c == null) {
            wvVar.setMeasuredDimension(size, 1);
            return;
        }
        wvVar.setMeasuredDimension(size, pl.M(38.0f));
        ow owVar = wvVar.c;
        owVar.s = wvVar.d;
        owVar.w = wvVar.e;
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
