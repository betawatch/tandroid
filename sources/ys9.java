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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ys9 extends bs9 {
    public final et9 c0;
    public final et9[] d0;
    public int e0;
    public LinearGradient f0;
    public final Matrix g0;
    public final Paint h0;

    public ys9(ft9 ft9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(ft9Var, rect, i);
        this.g0 = new Matrix();
        this.h0 = new Paint(1);
        et9 et9Var = new et9(ft9Var, spannableStringBuilder, this.c);
        this.c0 = et9Var;
        this.d0 = new et9[]{et9Var};
    }

    @Override // bs9
    public final int J() {
        Rect rect = this.b;
        return this.c0.b.getHeight() + rect.top + rect.bottom;
    }

    @Override // bs9
    public final int K() {
        Rect rect = this.b;
        return this.c0.q() + rect.left + rect.right;
    }

    @Override // bs9
    public final int L() {
        Rect rect = this.b;
        return this.c0.r() + rect.left + rect.right;
    }

    @Override // bs9
    public final mhe[] M() {
        return this.d0;
    }

    @Override // bs9
    public final void U() {
        this.c0.k(this.b0);
    }

    @Override // bs9
    public final void W() {
        this.c0.h(this.b0);
    }

    @Override // bs9
    public final void X(Canvas canvas) {
        et9 et9Var = this.c0;
        int i = et9Var.f;
        ft9 ft9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, ft9Var.C, J(), yv7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            et9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        et9Var.d(canvas, et9Var.W);
        if (ft9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            nn.drawAnimatedEmojis(canvas, et9Var.b, et9Var.I, 0.0f, et9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        if (j0 != 0) {
            canvas.restore();
        }
        k0();
        Matrix matrix = this.g0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.f0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, ft9Var.C, J(), this.h0);
        canvas.restore();
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // bs9
    public final void Y(Canvas canvas, int i, float f) {
        et9 et9Var = this.c0;
        int i2 = et9Var.f;
        ft9 ft9Var = this.a;
        int i3 = ft9Var.C;
        TextPaint textPaint = ft9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i3, J(), yv7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            et9Var.c = (this.b.left + j0) - i2;
        }
        canvas.save();
        canvas.translate(j0 - i2, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        textPaint.linkColor = aje.u0(ft9Var.D() ? aje.Sc : aje.Rc, ft9Var.D);
        hp7.b(canvas, et9Var.b, i, f, new ed8((Object) this, (Object) this.b0, (byte) 28));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.g0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.f0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, ft9Var.C, J(), this.h0);
        canvas.restore();
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // bs9
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        et9 et9Var = this.c0;
        if (j0 == 0) {
            return et9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = et9Var.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override // bs9, fp7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // bs9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            et9 et9Var = this.c0;
            et9Var.c = (i + j0) - et9Var.f;
        }
    }

    public final int j0() {
        ft9 ft9Var = this.a;
        if (!ft9Var.H()) {
            return 0;
        }
        int M = (ft9Var.C + ft9Var.T) - nm.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.c0.r();
    }

    public final void k0() {
        ft9 ft9Var = this.a;
        int u0 = aje.u0(ft9Var.D() ? aje.Qc : aje.Pc, ft9Var.D);
        if (this.f0 == null || this.e0 != u0) {
            this.e0 = u0;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{aje.q1(0.7f, u0), aje.q1(0.25f, u0), aje.q1(0.7f, u0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
            this.f0 = linearGradient;
            Paint paint = this.h0;
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // bs9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        bs9.m(spannableStringBuilder, this.c0, this.d0);
    }

    @Override // bs9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override // bs9
    public final boolean v(CharacterStyle characterStyle, int i, tr9 tr9Var) {
        if (!this.c0.o(characterStyle, tr9Var)) {
            return false;
        }
        Rect rect = this.b;
        tr9Var.e = (j0() + rect.left) - r0.f;
        tr9Var.f = i + rect.top;
        return true;
    }
}
