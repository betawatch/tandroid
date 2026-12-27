// default package

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class vr6 extends TextView implements ypd {
    public final f3a a;
    public final un6 b;
    public int c;
    public final /* synthetic */ vu6 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vr6(vu6 vu6Var, Context context) {
        super(context);
        this.d = vu6Var;
        int i = fqd.C6;
        f3a d0 = fqd.d0(fqd.q1(0.1f, fqd.v0(null, i, false)), 7, -1);
        this.a = d0;
        un6 un6Var = new un6();
        this.b = un6Var;
        grd grdVar = hrd.a;
        this.c = fqd.q1(0.1f, fqd.v0(null, i, false));
        d0.setCallback(this);
        un6Var.D = true;
        un6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.C6));
        hashSet.add(Integer.valueOf(fqd.we));
    }

    public boolean b() {
        return true;
    }

    public final void c() {
        CharSequence text;
        Layout layout = getLayout();
        if (layout == null || (text = layout.getText()) == null) {
            return;
        }
        dj6 dj6Var = new dj6(true);
        float M = an.M(3.0f);
        float M2 = an.M(6.0f);
        dj6Var.q = M;
        dj6Var.r = M2;
        int length = text.length();
        dj6Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, dj6Var);
        RectF rectF = an.P;
        rectF.set(dj6Var.s, dj6Var.u, dj6Var.t, dj6Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        un6 un6Var = this.b;
        un6Var.m(dj6Var);
        un6Var.k(4.0f);
        int themedColor = this.d.getThemedColor(fqd.we);
        un6Var.h(fqd.q1(0.85f, themedColor), fqd.q1(2.0f, themedColor), fqd.q1(3.5f, themedColor), fqd.q1(6.0f, themedColor));
        un6Var.l();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float paddingTop;
        canvas.save();
        if ((getGravity() & 16) == 0 || getLayout() == null) {
            paddingTop = getPaddingTop();
        } else {
            paddingTop = ((((getHeight() - getPaddingTop()) - getPaddingBottom()) - getLayout().getHeight()) / 2.0f) + getPaddingTop();
        }
        canvas.translate(getPaddingLeft(), paddingTop);
        this.a.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        boolean a = a();
        un6 un6Var = this.b;
        if (a || un6Var.d()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), paddingTop);
            un6Var.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean b = b();
        f3a f3aVar = this.a;
        if (b && motionEvent.getAction() == 0) {
            f3aVar.setHotspot(motionEvent.getX(), motionEvent.getY());
            f3aVar.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            f3aVar.setState(new int[0]);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        c();
    }

    @Override // ypd
    public final void updateColors() {
        try {
            int q1 = fqd.q1(0.1f, fqd.v0(null, fqd.C6, false));
            f3a f3aVar = this.a;
            if (f3aVar != null && q1 != this.c) {
                fqd.G1(f3aVar, q1, true);
            }
            this.c = q1;
            un6 un6Var = this.b;
            if (un6Var != null) {
                int themedColor = this.d.getThemedColor(fqd.we);
                un6Var.h(fqd.q1(0.85f, themedColor), fqd.q1(2.0f, themedColor), fqd.q1(3.5f, themedColor), fqd.q1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
