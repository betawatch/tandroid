// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class vk2 extends View {
    public final CheckBoxBase a;
    public Drawable b;
    public int c;

    public vk2(int i, bqd bqdVar, Context context) {
        super(context);
        this.a = new CheckBoxBase(i, bqdVar, this);
    }

    public final void a(boolean z, boolean z2) {
        this.a.f(-1, z, z2);
    }

    public final void b(int i, int i2, int i3) {
        this.a.h(i, i2, i3);
    }

    public CheckBoxBase getCheckBoxBase() {
        return this.a;
    }

    public boolean getDrawUnchecked() {
        return this.a.z;
    }

    public float getProgress() {
        return this.a.getProgress();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.l = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.l = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.b == null) {
            this.a.a(canvas);
            return;
        }
        int measuredWidth = getMeasuredWidth() >> 1;
        int measuredHeight = getMeasuredHeight() >> 1;
        Drawable drawable = this.b;
        drawable.setBounds(wr1.z(2, measuredWidth, drawable), wr1.y(2, measuredHeight, this.b), wr1.w(2, measuredWidth, this.b), wr1.j(2, measuredHeight, this.b));
        this.b.draw(canvas);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(1.2f));
        paint.setColor(fqd.v0(null, fqd.O6, false));
        canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth - an.M(1.5f), paint);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.a.q);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.e(0, 0, i3 - i, i4 - i2);
    }

    public void setCirclePaintProvider(f45 f45Var) {
        CheckBoxBase checkBoxBase = this.a;
        if (checkBoxBase.I == f45Var) {
            return;
        }
        checkBoxBase.I = f45Var;
        checkBoxBase.b();
    }

    public void setDrawBackgroundAsArc(int i) {
        this.a.d(i);
    }

    public void setDrawUnchecked(boolean z) {
        this.a.k(z);
    }

    public void setDuration(long j) {
        this.a.J = j;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        CheckBoxBase checkBoxBase = this.a;
        if (checkBoxBase.k != z) {
            checkBoxBase.k = z;
            checkBoxBase.b();
        }
        super.setEnabled(z);
    }

    public void setForbidden(boolean z) {
        CheckBoxBase checkBoxBase = this.a;
        if (checkBoxBase.n == z) {
            return;
        }
        checkBoxBase.n = z;
        checkBoxBase.b();
    }

    public void setIcon(int i) {
        if (i != this.c) {
            this.c = i;
            if (i == 0) {
                this.b = null;
                return;
            }
            Drawable mutate = getContext().getDrawable(i).mutate();
            this.b = mutate;
            hrd.x(this, mutate, fqd.O6, null, PorterDuff.Mode.MULTIPLY);
        }
    }

    public void setNum(int i) {
        String str;
        CheckBoxBase checkBoxBase = this.a;
        if (i >= 0) {
            checkBoxBase.getClass();
            str = String.valueOf(i + 1);
        } else {
            str = checkBoxBase.p != null ? checkBoxBase.E : null;
        }
        String str2 = checkBoxBase.E;
        if (str2 == null) {
            if (str == null) {
                return;
            }
        } else if (str2.equals(str)) {
            return;
        }
        checkBoxBase.E = str;
        checkBoxBase.b();
    }

    public void setProgressDelegate(wk2 wk2Var) {
        this.a.F = wk2Var;
    }
}
