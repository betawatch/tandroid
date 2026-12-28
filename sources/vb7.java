// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vb7 extends View implements tie {
    public final uo a;
    public final wie b;
    public final rb7 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public vb7(Context context, int i, String str, int i2, String str2, wie wieVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = wieVar;
        int i3 = aje.c6;
        wu9 d0 = aje.d0(aje.u0(i3, wieVar), 2, -1);
        yje M = cke.M(i3);
        setBackground(d0);
        cke.j(this, d0, null, M, wieVar);
        uo uoVar = new uo(true, true, true);
        this.a = uoVar;
        uoVar.n(0.35f, 300L, h63.h);
        uoVar.w(nm.M(16.0f));
        uoVar.u(aje.u0(aje.y8, wieVar));
        uoVar.setCallback(this);
        uoVar.q(!ki6.a0);
        if (ki6.a0) {
            uoVar.b = 5;
        }
        float M2 = nm.M(77.0f);
        TextPaint textPaint = uoVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + M2);
        this.n = max;
        uoVar.N = max;
        rb7 rb7Var = new rb7((byte) 0);
        pa9 pa9Var = new pa9(i, nm.M(24.0f), nm.M(24.0f));
        rb7Var.c = pa9Var;
        pa9Var.N(this);
        pa9Var.F(true);
        pa9Var.h = true;
        pa9Var.G(0);
        pa9 pa9Var2 = new pa9(i2, nm.M(24.0f), nm.M(24.0f));
        rb7Var.d = pa9Var2;
        pa9Var2.N(this);
        pa9Var2.F(true);
        pa9Var2.h = true;
        pa9Var2.G(0);
        rb7Var.e = pa9Var;
        this.c = rb7Var;
        cke.x(this, rb7Var, aje.z8, wieVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        if (this.d || z != this.e) {
            this.e = z;
            String str = z ? this.f : this.h;
            boolean z3 = z2 && !ki6.a0;
            uo uoVar = this.a;
            uoVar.t(str, z3, true);
            rb7 rb7Var = this.c;
            pa9 pa9Var = (pa9) rb7Var.d;
            pa9 pa9Var2 = (pa9) rb7Var.c;
            rb7Var.b = z;
            if (z2) {
                rb7Var.e = z ? pa9Var2 : pa9Var;
                pa9Var2.I(0);
                pa9Var.I(0);
                ((pa9) rb7Var.e).start();
            } else {
                if (z) {
                    pa9Var = pa9Var2;
                }
                rb7Var.e = pa9Var;
                pa9Var.I(pa9Var.e[0] - 1);
            }
            this.d = false;
            setContentDescription(uoVar.i);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.y8));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = ki6.a0;
        uo uoVar = this.a;
        rb7 rb7Var = this.c;
        if (z) {
            rb7Var.setBounds(getMeasuredWidth() - nm.M(41.0f), vs8.E(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - nm.M(17.0f), (nm.M(24.0f) + getMeasuredHeight()) / 2);
            uoVar.setBounds(0, 0, getMeasuredWidth() - nm.M(59.0f), getMeasuredHeight());
        } else {
            rb7Var.setBounds(nm.M(17.0f), vs8.E(24.0f, getMeasuredHeight(), 2), nm.M(41.0f), (nm.M(24.0f) + getMeasuredHeight()) / 2);
            uoVar.setBounds(nm.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        uoVar.draw(canvas);
        rb7Var.draw(canvas);
    }

    public boolean getState() {
        return this.e;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int i3 = this.n;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(mode == 1073741824 ? Math.max(View.MeasureSpec.getSize(i), i3) : Math.min(View.MeasureSpec.getSize(i), i3), mode), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getVisibility() != 0 || getAlpha() < 0.5f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // tie
    public final void updateColors() {
        try {
            uo uoVar = this.a;
            if (uoVar != null) {
                uoVar.u(aje.u0(aje.y8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
