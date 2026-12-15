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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class yt9 extends bt9 {
    public final fu9 Z;
    public final fu9[] a0;
    public int b0;
    public LinearGradient c0;
    public final Matrix d0;
    public final Paint e0;

    public yt9(gu9 gu9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(gu9Var, rect, i);
        this.d0 = new Matrix();
        this.e0 = new Paint(1);
        fu9 fu9Var = new fu9(gu9Var, spannableStringBuilder, this.c);
        this.Z = fu9Var;
        this.a0 = new fu9[]{fu9Var};
    }

    @Override // bt9
    public final int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + rect.bottom;
    }

    @Override // bt9
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override // bt9
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override // bt9
    public final twb[] M() {
        return this.a0;
    }

    @Override // bt9
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override // bt9
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override // bt9
    public final void X(Canvas canvas) {
        fu9 fu9Var = this.Z;
        int i = fu9Var.f;
        gu9 gu9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, gu9Var.C, J(), uv7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            fu9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        fu9Var.d(canvas, fu9Var.T);
        if (gu9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            bn.drawAnimatedEmojis(canvas, fu9Var.b, fu9Var.F, 0.0f, fu9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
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
        canvas.drawRect(0.0f, 0.0f, gu9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // bt9
    public final void Y(Canvas canvas, int i, float f) {
        fu9 fu9Var = this.Z;
        int i2 = fu9Var.f;
        gu9 gu9Var = this.a;
        int i3 = gu9Var.C;
        TextPaint textPaint = gu9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i3, J(), uv7.d4, 31);
        int j0 = j0();
        if (j0 != 0) {
            fu9Var.c = (this.b.left + j0) - i2;
        }
        canvas.save();
        canvas.translate(j0 - i2, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        textPaint.linkColor = gyb.u0(gu9Var.D() ? gyb.Sc : gyb.Rc, gu9Var.D);
        jp7.b(canvas, fu9Var.b, i, f, new se8((Object) this, (Object) this.Y, (byte) 25));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate(((System.currentTimeMillis() % 2000) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, gu9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // bt9
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        fu9 fu9Var = this.Z;
        if (j0 == 0) {
            return fu9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = fu9Var.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override // bt9, hp7
    public final Layout a() {
        return this.Z.b;
    }

    @Override // bt9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            fu9 fu9Var = this.Z;
            fu9Var.c = (i + j0) - fu9Var.f;
        }
    }

    public final int j0() {
        gu9 gu9Var = this.a;
        if (!gu9Var.H()) {
            return 0;
        }
        int M = (gu9Var.C + gu9Var.T) - bm.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.Z.r();
    }

    public final void k0() {
        gu9 gu9Var = this.a;
        int u0 = gyb.u0(gu9Var.D() ? gyb.Qc : gyb.Pc, gu9Var.D);
        if (this.c0 == null || this.b0 != u0) {
            this.b0 = u0;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{gyb.p1(0.7f, u0), gyb.p1(0.25f, u0), gyb.p1(0.7f, u0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
            this.c0 = linearGradient;
            Paint paint = this.e0;
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // bt9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        bt9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override // bt9
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override // bt9
    public final boolean v(CharacterStyle characterStyle, int i, ts9 ts9Var) {
        if (!this.Z.o(characterStyle, ts9Var)) {
            return false;
        }
        Rect rect = this.b;
        ts9Var.e = (j0() + rect.left) - r0.f;
        ts9Var.f = i + rect.top;
        return true;
    }
}
