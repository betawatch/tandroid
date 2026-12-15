// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class wt9 extends zs9 {
    public final cu9 Z;
    public final cu9[] a0;
    public int b0;
    public LinearGradient c0;
    public final Matrix d0;
    public final Paint e0;

    public wt9(du9 du9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(du9Var, rect, i);
        this.d0 = new Matrix();
        this.e0 = new Paint(1);
        cu9 cu9Var = new cu9(du9Var, spannableStringBuilder, this.c);
        this.Z = cu9Var;
        this.a0 = new cu9[]{cu9Var};
    }

    @Override // zs9
    public final int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + rect.bottom;
    }

    @Override // zs9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // zs9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // zs9
    public final rwb[] M() {
        return this.a0;
    }

    @Override // zs9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // zs9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // zs9
    public final void X(Canvas canvas) {
        cu9 cu9Var = this.Z;
        int i = cu9Var.f;
        du9 du9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, du9Var.C, J(), sv7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            cu9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        cu9Var.d(canvas, cu9Var.T);
        if (du9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            bn.drawAnimatedEmojis(canvas, cu9Var.b, cu9Var.F, 0.0f, cu9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        if (j0 != 0) {
            canvas.restore();
        }
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, du9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // zs9
    public final void Y(Canvas canvas, int i, float f) {
        cu9 cu9Var = this.Z;
        int i2 = cu9Var.f;
        du9 du9Var = this.a;
        int i3 = du9Var.C;
        TextPaint textPaint = du9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i3, J(), sv7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            cu9Var.c = (this.b.left + j0) - i2;
        }
        canvas.save();
        canvas.translate(j0 - i2, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        textPaint.linkColor = eyb.u0(du9Var.D() ? eyb.Sc : eyb.Rc, du9Var.D);
        hp7.b(canvas, cu9Var.b, i, f, new qe8((Object) this, (Object) this.Y, (byte) 25));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, du9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // zs9
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        cu9 cu9Var = this.Z;
        if (j0 == 0) {
            return cu9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = cu9Var.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override // zs9, fp7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // zs9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            cu9 cu9Var = this.Z;
            cu9Var.c = (i + j0) - cu9Var.f;
        }
    }

    public final int j0() {
        du9 du9Var = this.a;
        if (!du9Var.H()) {
            return 0;
        }
        int M = (du9Var.C + du9Var.T) - bm.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.Z.r();
    }

    public final void k0() {
        du9 du9Var = this.a;
        int u0 = eyb.u0(du9Var.D() ? eyb.Qc : eyb.Pc, du9Var.D);
        if (this.c0 == null || this.b0 != u0) {
            this.b0 = u0;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{eyb.p1(0.7f, u0), eyb.p1(0.25f, u0), eyb.p1(0.7f, u0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
            this.c0 = linearGradient;
            Paint paint = this.e0;
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // zs9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        zs9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // zs9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override // zs9
    public final boolean v(CharacterStyle characterStyle, int i, rs9 rs9Var) {
        if (!this.Z.o(characterStyle, rs9Var)) {
            return false;
        }
        Rect rect = this.b;
        rs9Var.e = (j0() + rect.left) - r0.f;
        rs9Var.f = i + rect.top;
        return true;
    }
}
