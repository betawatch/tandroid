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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zr9 extends cr9 {
    public final fs9 Z;
    public final fs9[] a0;
    public int b0;
    public LinearGradient c0;
    public final Matrix d0;
    public final Paint e0;

    public zr9(gs9 gs9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(gs9Var, rect, i);
        this.d0 = new Matrix();
        this.e0 = new Paint(1);
        fs9 fs9Var = new fs9(gs9Var, spannableStringBuilder, this.c);
        this.Z = fs9Var;
        this.a0 = new fs9[]{fs9Var};
    }

    @Override // cr9
    public final int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + rect.bottom;
    }

    @Override // cr9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // cr9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // cr9
    public final dub[] M() {
        return this.a0;
    }

    @Override // cr9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // cr9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // cr9
    public final void X(Canvas canvas) {
        fs9 fs9Var = this.Z;
        int i = fs9Var.f;
        gs9 gs9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, gs9Var.C, J(), yt7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            fs9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        fs9Var.d(canvas, fs9Var.T);
        if (gs9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            um.drawAnimatedEmojis(canvas, fs9Var.b, fs9Var.F, 0.0f, fs9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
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
        canvas.drawRect(0.0f, 0.0f, gs9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // cr9
    public final void Y(Canvas canvas, int i, float f) {
        fs9 fs9Var = this.Z;
        int i2 = fs9Var.f;
        gs9 gs9Var = this.a;
        int i3 = gs9Var.C;
        TextPaint textPaint = gs9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i3, J(), yt7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            fs9Var.c = (this.b.left + j0) - i2;
        }
        canvas.save();
        canvas.translate(j0 - i2, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        textPaint.linkColor = svb.w0(gs9Var.D() ? svb.Yc : svb.Xc, gs9Var.D);
        nn7.b(canvas, fs9Var.b, i, f, new bf8((Object) this, (Object) this.Y, (byte) 23));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, gs9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // cr9
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        fs9 fs9Var = this.Z;
        if (j0 == 0) {
            return fs9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = fs9Var.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override // cr9, ln7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // cr9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            fs9 fs9Var = this.Z;
            fs9Var.c = (i + j0) - fs9Var.f;
        }
    }

    public final int j0() {
        gs9 gs9Var = this.a;
        if (!gs9Var.H()) {
            return 0;
        }
        int M = (gs9Var.C + gs9Var.T) - ul.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.Z.r();
    }

    public final void k0() {
        gs9 gs9Var = this.a;
        int w0 = svb.w0(gs9Var.D() ? svb.Wc : svb.Vc, gs9Var.D);
        if (this.c0 == null || this.b0 != w0) {
            this.b0 = w0;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{svb.r1(0.7f, w0), svb.r1(0.25f, w0), svb.r1(0.7f, w0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
            this.c0 = linearGradient;
            Paint paint = this.e0;
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // cr9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        cr9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // cr9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override // cr9
    public final boolean v(CharacterStyle characterStyle, int i, uq9 uq9Var) {
        if (!this.Z.o(characterStyle, uq9Var)) {
            return false;
        }
        Rect rect = this.b;
        uq9Var.e = (j0() + rect.left) - r0.f;
        uq9Var.f = i + rect.top;
        return true;
    }
}
