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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yw extends View implements god, ay {
    public final xu5 a;
    public final bz b;
    public yx c;
    public int d;
    public int e;
    public TL_iv.pageBlockParagraph f;

    public yw(Activity activity, xu5 xu5Var, bz bzVar) {
        super(activity);
        this.a = xu5Var;
        this.b = bzVar;
    }

    @Override // god
    public final void g(ArrayList arrayList) {
        yx yxVar = this.c;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
    }

    @Override // ay
    public int getBoundLeft() {
        yx yxVar = this.c;
        if (yxVar == null) {
            return -1;
        }
        return g09.i(this.a, 18.0f, yxVar.m() + yxVar.s);
    }

    @Override // ay
    public int getBoundRight() {
        yx yxVar = this.c;
        if (yxVar == null) {
            return -1;
        }
        return g09.D(this.a, 18.0f, yxVar.n() + yxVar.s);
    }

    @Override // ay
    public int getLastLineBoundRight() {
        yx yxVar = this.c;
        if (yxVar == null) {
            return -1;
        }
        return g09.D(this.a, 18.0f, yxVar.o() + yxVar.s);
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return g09.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f == null) {
            return;
        }
        yx yxVar = this.c;
        xu5 xu5Var = this.a;
        if (yxVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(xu5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, xu5Var, this.f, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        yx yxVar = this.c;
        if (yxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, yxVar));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        Layout.Alignment a;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockParagraph pageblockparagraph = this.f;
        if (pageblockparagraph != null) {
            int i4 = pageblockparagraph.level;
            xu5 xu5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                xu5Var.getClass();
                this.e = an.M(8.0f);
                xu5Var.getClass();
                this.d = an.M(18.0f);
            } else {
                this.e = 0;
                xu5Var.getClass();
                this.d = an.M((this.f.level * 14) + 18);
            }
            if (this.f.text instanceof TL_iv.textMath) {
                a = Layout.Alignment.ALIGN_CENTER;
            } else {
                bz bzVar = this.b;
                a = (bzVar == null || !bzVar.K) ? Layout.Alignment.ALIGN_NORMAL : yib.a();
            }
            Layout.Alignment alignment = a;
            TL_iv.RichText richText = this.f.text;
            xu5 xu5Var2 = this.a;
            yx n = o.n(xu5Var2, this, null, richText, g09.i(xu5Var2, 18.0f, size) - this.d, this.e, this.f, alignment, 0, this.b);
            this.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                i3 = this.f.level > 0 ? g09.D(xu5Var, 8.0f, height) : g09.D(xu5Var, 16.0f, height);
                yx yxVar = this.c;
                yxVar.s = this.d;
                yxVar.w = this.e;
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
