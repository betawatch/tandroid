// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.HashSet;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public class wo7 extends zy0 implements xsb {
    public qec O1;
    public final ViewGroup P1;
    public final Paint Q1;
    public float R1;

    public wo7(Context context, ViewGroup viewGroup, atb atbVar) {
        super(context, null, true, false, atbVar);
        this.Q1 = new Paint();
        this.q1 = 0.1f;
        this.P1 = viewGroup;
        ub9 ub9Var = this.j1;
        int i = this.s0;
        ub9Var.setPadding(i, 0, i, 0);
        updateColors();
        this.O1.O(false);
    }

    @Override // zy0
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(ub9Var, getContext(), this.a, 0, true, new ew4((Object) this, (byte) 22), this.H0);
        this.O1 = qecVar;
        return qecVar;
    }

    @Override // zy0
    public void J0(float f) {
        this.R1 = f;
        if (this.E != null) {
            this.E.setTranslationY(Math.max((this.b.getY() + f) + this.r0, this.E.getHeight() + (gl.M(56.0f) + gl.m)) - this.E.getBottom());
        }
    }

    @Override // yx0
    public final void T(Canvas canvas) {
        float width;
        float f;
        px0 px0Var = this.c;
        float height = px0Var.getHeight();
        float max = Math.max(height - gl.n, this.b.getY() + this.R1 + this.r0);
        if (max >= height) {
            return;
        }
        if (this.b.getWidth() < px0Var.getWidth()) {
            f = this.b.getX() + this.s0;
            width = (this.b.getX() + this.b.getWidth()) - this.s0;
        } else {
            width = px0Var.getWidth();
            f = 0.0f;
        }
        canvas.drawRect(f, max, width, height, this.Q1);
    }

    public int T0() {
        return etb.v0(etb.a7, this.H0);
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.a7));
    }

    @Override // yx0, android.app.Dialog
    public void show() {
        if (getWindow() != null) {
            gl.T(getWindow());
        }
        super.show();
        int T0 = T0();
        t0(T0);
        gl.j3(this, gl.B(T0) > 0.721f);
        if (getWindow() != null) {
            getWindow().getDecorView().requestApplyInsets();
        }
    }

    @Override // yx0
    public final void t0(int i) {
        super.t0(i);
        gl.p3(this, 0, false, null);
    }

    @Override // xsb
    public final void updateColors() {
        int T0 = T0();
        this.Q1.setColor(T0);
        o0(T0);
        H(T0);
        ViewGroup viewGroup = this.P1;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }
}
