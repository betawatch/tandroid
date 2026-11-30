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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class y67 extends View implements hqb {
    public final gn a;
    public final kqb b;
    public final u67 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public y67(Context context, int i, String str, int i2, String str2, kqb kqbVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = kqbVar;
        int i3 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.v0(i3, kqbVar), 2, -1);
        jrb M = nrb.M(i3);
        setBackground(f0);
        nrb.j(this, f0, null, M, kqbVar);
        gn gnVar = new gn(true, true, true);
        this.a = gnVar;
        gnVar.n(0.35f, 300L, t43.h);
        gnVar.w(gl.M(16.0f));
        gnVar.u(pqb.v0(pqb.E8, kqbVar));
        gnVar.setCallback(this);
        gnVar.q(!sc6.a0);
        if (sc6.a0) {
            gnVar.b = 5;
        }
        float M2 = gl.M(77.0f);
        TextPaint textPaint = gnVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + M2);
        this.n = max;
        gnVar.N = max;
        u67 u67Var = new u67((byte) 0);
        j49 j49Var = new j49(i, gl.M(24.0f), gl.M(24.0f));
        u67Var.c = j49Var;
        j49Var.M(this);
        j49Var.E(true);
        j49Var.h = true;
        j49Var.F(0);
        j49 j49Var2 = new j49(i2, gl.M(24.0f), gl.M(24.0f));
        u67Var.d = j49Var2;
        j49Var2.M(this);
        j49Var2.E(true);
        j49Var2.h = true;
        j49Var2.F(0);
        u67Var.e = j49Var;
        this.c = u67Var;
        nrb.x(this, u67Var, pqb.F8, kqbVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        if (this.d || z != this.e) {
            this.e = z;
            String str = z ? this.f : this.h;
            boolean z3 = z2 && !sc6.a0;
            gn gnVar = this.a;
            gnVar.t(str, z3, true);
            u67 u67Var = this.c;
            j49 j49Var = (j49) u67Var.d;
            j49 j49Var2 = (j49) u67Var.c;
            u67Var.b = z;
            if (z2) {
                u67Var.e = z ? j49Var2 : j49Var;
                j49Var2.H(0);
                j49Var.H(0);
                ((j49) u67Var.e).start();
            } else {
                if (z) {
                    j49Var = j49Var2;
                }
                u67Var.e = j49Var;
                j49Var.H(j49Var.e[0] - 1);
            }
            this.d = false;
            setContentDescription(gnVar.i);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.E8));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = sc6.a0;
        gn gnVar = this.a;
        u67 u67Var = this.c;
        if (z) {
            u67Var.setBounds(getMeasuredWidth() - gl.M(41.0f), km8.D(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - gl.M(17.0f), (gl.M(24.0f) + getMeasuredHeight()) / 2);
            gnVar.setBounds(0, 0, getMeasuredWidth() - gl.M(59.0f), getMeasuredHeight());
        } else {
            u67Var.setBounds(gl.M(17.0f), km8.D(24.0f, getMeasuredHeight(), 2), gl.M(41.0f), (gl.M(24.0f) + getMeasuredHeight()) / 2);
            gnVar.setBounds(gl.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        gnVar.draw(canvas);
        u67Var.draw(canvas);
    }

    public boolean getState() {
        return this.e;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int i3 = this.n;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(mode == 1073741824 ? Math.max(View.MeasureSpec.getSize(i), i3) : Math.min(View.MeasureSpec.getSize(i), i3), mode), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getVisibility() != 0 || getAlpha() < 0.5f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // hqb
    public final void updateColors() {
        try {
            gn gnVar = this.a;
            if (gnVar != null) {
                gnVar.u(pqb.v0(pqb.E8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
