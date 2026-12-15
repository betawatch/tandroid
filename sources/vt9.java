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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vt9 extends ys9 {
    public final bu9 Z;
    public final bu9[] a0;
    public int b0;
    public LinearGradient c0;
    public final Matrix d0;
    public final Paint e0;

    public vt9(cu9 cu9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(cu9Var, rect, i);
        this.d0 = new Matrix();
        this.e0 = new Paint(1);
        bu9 bu9Var = new bu9(cu9Var, spannableStringBuilder, this.c);
        this.Z = bu9Var;
        this.a0 = new bu9[]{bu9Var};
    }

    @Override // ys9
    public final int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + rect.bottom;
    }

    @Override // ys9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // ys9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // ys9
    public final pwb[] M() {
        return this.a0;
    }

    @Override // ys9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // ys9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // ys9
    public final void X(Canvas canvas) {
        bu9 bu9Var = this.Z;
        int i = bu9Var.f;
        cu9 cu9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, cu9Var.C, J(), rv7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            bu9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        bu9Var.d(canvas, bu9Var.T);
        if (cu9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            bn.drawAnimatedEmojis(canvas, bu9Var.b, bu9Var.F, 0.0f, bu9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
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
        canvas.drawRect(0.0f, 0.0f, cu9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // ys9
    public final void Y(Canvas canvas, int i, float f) {
        bu9 bu9Var = this.Z;
        int i2 = bu9Var.f;
        cu9 cu9Var = this.a;
        int i3 = cu9Var.C;
        TextPaint textPaint = cu9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i3, J(), rv7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            bu9Var.c = (this.b.left + j0) - i2;
        }
        canvas.save();
        canvas.translate(j0 - i2, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        textPaint.linkColor = cyb.u0(cu9Var.D() ? cyb.Sc : cyb.Rc, cu9Var.D);
        gp7.b(canvas, bu9Var.b, i, f, new pe8((Object) this, (Object) this.Y, (byte) 25));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, cu9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // ys9
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        bu9 bu9Var = this.Z;
        if (j0 == 0) {
            return bu9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = bu9Var.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override // ys9, ep7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // ys9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            bu9 bu9Var = this.Z;
            bu9Var.c = (i + j0) - bu9Var.f;
        }
    }

    public final int j0() {
        cu9 cu9Var = this.a;
        if (!cu9Var.H()) {
            return 0;
        }
        int M = (cu9Var.C + cu9Var.T) - bm.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.Z.r();
    }

    public final void k0() {
        cu9 cu9Var = this.a;
        int u0 = cyb.u0(cu9Var.D() ? cyb.Qc : cyb.Pc, cu9Var.D);
        if (this.c0 == null || this.b0 != u0) {
            this.b0 = u0;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{cyb.p1(0.7f, u0), cyb.p1(0.25f, u0), cyb.p1(0.7f, u0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
            this.c0 = linearGradient;
            Paint paint = this.e0;
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // ys9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        ys9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // ys9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override // ys9
    public final boolean v(CharacterStyle characterStyle, int i, qs9 qs9Var) {
        if (!this.Z.o(characterStyle, qs9Var)) {
            return false;
        }
        Rect rect = this.b;
        qs9Var.e = (j0() + rect.left) - r0.f;
        qs9Var.f = i + rect.top;
        return true;
    }
}
