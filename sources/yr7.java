// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.HashSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public class yr7 extends wz0 implements xxb {
    public tjc O1;
    public final ViewGroup P1;
    public final Paint Q1;
    public float R1;

    public yr7(Context context, ViewGroup viewGroup, ayb aybVar) {
        super(context, null, true, false, aybVar);
        this.Q1 = new Paint();
        this.q1 = 0.1f;
        this.P1 = viewGroup;
        eg9 eg9Var = this.j1;
        int i = this.s0;
        eg9Var.setPadding(i, 0, i, 0);
        updateColors();
        this.O1.O(false);
    }

    @Override // wz0
    public final dg9 B0(eg9 eg9Var) {
        tjc tjcVar = new tjc(eg9Var, getContext(), this.a, 0, true, new hy4((Object) this, (byte) 22), this.H0);
        this.O1 = tjcVar;
        return tjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return null;
    }

    @Override // wz0
    public void J0(float f) {
        this.R1 = f;
        if (this.E != null) {
            this.E.setTranslationY(Math.max((this.b.getY() + f) + this.r0, this.E.getHeight() + (bm.M(56.0f) + bm.m)) - this.E.getBottom());
        }
    }

    @Override // vy0
    public final void T(Canvas canvas) {
        float width;
        float f;
        my0 my0Var = this.c;
        float height = my0Var.getHeight();
        float max = Math.max(height - bm.n, this.b.getY() + this.R1 + this.r0);
        if (max >= height) {
            return;
        }
        if (this.b.getWidth() < my0Var.getWidth()) {
            f = this.b.getX() + this.s0;
            width = (this.b.getX() + this.b.getWidth()) - this.s0;
        } else {
            width = my0Var.getWidth();
            f = 0.0f;
        }
        canvas.drawRect(f, max, width, height, this.Q1);
    }

    public int T0() {
        return eyb.u0(eyb.U6, this.H0);
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.U6));
    }

    @Override // vy0, android.app.Dialog
    public void show() {
        if (getWindow() != null) {
            bm.T(getWindow());
        }
        super.show();
        int T0 = T0();
        t0(T0);
        bm.l3(this, bm.B(T0) > 0.721f);
        if (getWindow() != null) {
            getWindow().getDecorView().requestApplyInsets();
        }
    }

    @Override // vy0
    public final void t0(int i) {
        super.t0(i);
        bm.r3(this, 0, false, null);
    }

    @Override // xxb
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
