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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class yv extends View implements pyb, ax {
    public final up5 a;
    public final ay b;
    public yw c;
    public int d;
    public int e;
    public TL_iv.pageBlockParagraph f;

    public yv(Activity activity, up5 up5Var, ay ayVar) {
        super(activity);
        this.a = up5Var;
        this.b = ayVar;
    }

    @Override // ax
    public int getBoundLeft() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        return vu8.i(this.a, 18.0f, ywVar.m() + ywVar.s);
    }

    @Override // ax
    public int getBoundRight() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        return vu8.D(this.a, 18.0f, ywVar.n() + ywVar.s);
    }

    @Override // ax
    public int getLastLineBoundRight() {
        yw ywVar = this.c;
        if (ywVar == null) {
            return -1;
        }
        return vu8.D(this.a, 18.0f, ywVar.o() + ywVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return vu8.a(this);
    }

    @Override // pyb
    public final void j(ArrayList arrayList) {
        yw ywVar = this.c;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f == null) {
            return;
        }
        yw ywVar = this.c;
        up5 up5Var = this.a;
        if (ywVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(up5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, up5Var, this.f, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        yw ywVar = this.c;
        if (ywVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, ywVar));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        Layout.Alignment a;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockParagraph pageblockparagraph = this.f;
        if (pageblockparagraph != null) {
            int i4 = pageblockparagraph.level;
            up5 up5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                up5Var.getClass();
                this.e = bm.M(8.0f);
                up5Var.getClass();
                this.d = bm.M(18.0f);
            } else {
                this.e = 0;
                up5Var.getClass();
                this.d = bm.M((this.f.level * 14) + 18);
            }
            if (this.f.text instanceof TL_iv.textMath) {
                a = Layout.Alignment.ALIGN_CENTER;
            } else {
                ay ayVar = this.b;
                a = (ayVar == null || !ayVar.H) ? Layout.Alignment.ALIGN_NORMAL : gcb.a();
            }
            Layout.Alignment alignment = a;
            TL_iv.RichText richText = this.f.text;
            up5 up5Var2 = this.a;
            yw n = o.n(up5Var2, this, null, richText, vu8.i(up5Var2, 18.0f, size) - this.d, this.e, this.f, alignment, 0, this.b);
            this.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                i3 = this.f.level > 0 ? vu8.D(up5Var, 8.0f, height) : vu8.D(up5Var, 16.0f, height);
                yw ywVar = this.c;
                ywVar.s = this.d;
                ywVar.w = this.e;
            }
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockParagraph pageblockparagraph) {
        this.f = pageblockparagraph;
        requestLayout();
    }
}
