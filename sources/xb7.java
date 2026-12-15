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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xb7 extends View implements oxb {
    public final io a;
    public final rxb b;
    public final tb7 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public xb7(Context context, int i, String str, int i2, String str2, rxb rxbVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = rxbVar;
        int i3 = vxb.c6;
        tv9 c0 = vxb.c0(vxb.u0(i3, rxbVar), 2, -1);
        tyb M = xyb.M(i3);
        setBackground(c0);
        xyb.j(this, c0, null, M, rxbVar);
        io ioVar = new io(true, true, true);
        this.a = ioVar;
        ioVar.n(0.35f, 300L, f73.h);
        ioVar.w(bm.M(16.0f));
        ioVar.u(vxb.u0(vxb.y8, rxbVar));
        ioVar.setCallback(this);
        ioVar.q(!fi6.a0);
        if (fi6.a0) {
            ioVar.b = 5;
        }
        float M2 = bm.M(77.0f);
        TextPaint textPaint = ioVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + M2);
        this.n = max;
        ioVar.N = max;
        tb7 tb7Var = new tb7((byte) 0);
        ab9 ab9Var = new ab9(i, bm.M(24.0f), bm.M(24.0f));
        tb7Var.c = ab9Var;
        ab9Var.N(this);
        ab9Var.F(true);
        ab9Var.h = true;
        ab9Var.G(0);
        ab9 ab9Var2 = new ab9(i2, bm.M(24.0f), bm.M(24.0f));
        tb7Var.d = ab9Var2;
        ab9Var2.N(this);
        ab9Var2.F(true);
        ab9Var2.h = true;
        ab9Var2.G(0);
        tb7Var.e = ab9Var;
        this.c = tb7Var;
        xyb.x(this, tb7Var, vxb.z8, rxbVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        if (this.d || z != this.e) {
            this.e = z;
            String str = z ? this.f : this.h;
            boolean z3 = z2 && !fi6.a0;
            io ioVar = this.a;
            ioVar.t(str, z3, true);
            tb7 tb7Var = this.c;
            ab9 ab9Var = (ab9) tb7Var.d;
            ab9 ab9Var2 = (ab9) tb7Var.c;
            tb7Var.b = z;
            if (z2) {
                tb7Var.e = z ? ab9Var2 : ab9Var;
                ab9Var2.I(0);
                ab9Var.I(0);
                ((ab9) tb7Var.e).start();
            } else {
                if (z) {
                    ab9Var = ab9Var2;
                }
                tb7Var.e = ab9Var;
                ab9Var.I(ab9Var.e[0] - 1);
            }
            this.d = false;
            setContentDescription(ioVar.i);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.y8));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = fi6.a0;
        io ioVar = this.a;
        tb7 tb7Var = this.c;
        if (z) {
            tb7Var.setBounds(getMeasuredWidth() - bm.M(41.0f), zs8.E(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - bm.M(17.0f), (bm.M(24.0f) + getMeasuredHeight()) / 2);
            ioVar.setBounds(0, 0, getMeasuredWidth() - bm.M(59.0f), getMeasuredHeight());
        } else {
            tb7Var.setBounds(bm.M(17.0f), zs8.E(24.0f, getMeasuredHeight(), 2), bm.M(41.0f), (bm.M(24.0f) + getMeasuredHeight()) / 2);
            ioVar.setBounds(bm.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        ioVar.draw(canvas);
        tb7Var.draw(canvas);
    }

    public boolean getState() {
        return this.e;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int i3 = this.n;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(mode == 1073741824 ? Math.max(View.MeasureSpec.getSize(i), i3) : Math.min(View.MeasureSpec.getSize(i), i3), mode), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getVisibility() != 0 || getAlpha() < 0.5f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // oxb
    public final void updateColors() {
        try {
            io ioVar = this.a;
            if (ioVar != null) {
                ioVar.u(vxb.u0(vxb.y8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
