// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class zz1 extends View {
    public cd9 E;
    public final float[] F;
    public boolean G;
    public long H;
    public final Paint I;
    public long J;
    public final /* synthetic */ ChatActivityEnterView K;
    public float a;
    public boolean b;
    public boolean c;
    public final cd9 d;
    public boolean e;
    public boolean f;
    public long h;
    public boolean n;
    public long r;
    public float s;
    public float w;
    public float x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.K = chatActivityEnterView;
        this.h = -1L;
        this.F = new float[3];
        this.H = -1L;
        this.I = new Paint(1);
        cd9 cd9Var = new cd9(R.raw.chat_audio_record_delete_2, bm.M(28.0f), bm.M(28.0f), false, null);
        this.d = cd9Var;
        cd9Var.n0 = true;
        f();
    }

    public static float a(long j) {
        return (((float) Math.cos(((j % 1300) / 1300.0f) * 3.141592653589793d * 2.0d)) * 0.5f) + 0.5f;
    }

    public final void b() {
        this.c = true;
        this.J = SystemClock.uptimeMillis();
        cd9 cd9Var = this.d;
        cd9Var.P(true, 0.0f);
        if (this.b) {
            cd9Var.start();
        }
    }

    public final void c() {
        ChatActivityEnterView chatActivityEnterView = this.K;
        chatActivityEnterView.l4.setColor(chatActivityEnterView.J0(p0c.Uf));
        this.a = 1.0f;
        System.currentTimeMillis();
        this.H = -1L;
        this.h = -1L;
        this.c = false;
        this.d.stop();
        this.n = false;
        this.y = 0.0f;
        this.x = 0.0f;
        this.w = 0.0f;
        invalidate();
    }

    public final void d(boolean z) {
        if (this.G == z) {
            return;
        }
        this.G = z;
        if (z) {
            g();
        }
        invalidate();
    }

    public final float e() {
        float i = (1.0f - Utilities.i(this.x / 0.8f, 1.0f, 0.0f)) * this.w;
        return m0c.B(i, 2.0f, 3.0f, 12.0f * i * i);
    }

    public final void f() {
        int i = p0c.Uf;
        int i2 = ChatActivityEnterView.V7;
        ChatActivityEnterView chatActivityEnterView = this.K;
        int J0 = chatActivityEnterView.J0(i);
        int J02 = chatActivityEnterView.J0(p0c.De);
        int J03 = chatActivityEnterView.J0(p0c.Pf);
        chatActivityEnterView.l4.setColor(J0);
        cd9 cd9Var = this.d;
        cd9Var.a0 = true;
        cd9Var.M(J03, "Cup Red");
        cd9Var.M(J03, "Box Red");
        cd9Var.M(J03, "Cup Grey");
        cd9Var.M(J03, "Box Grey");
        cd9Var.M(J03, "Box_Grey 2");
        cd9Var.M(J03, "Line 1");
        cd9Var.M(J03, "Line 2");
        cd9Var.M(J03, "Line 3");
        cd9Var.M(J02, "Line 1 Dup");
        cd9Var.M(J02, "Line 2 Dup");
        cd9Var.M(J02, "Line 3 Dup");
        cd9Var.j();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        cd9Var.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final cd9 g() {
        if (this.E == null) {
            cd9 cd9Var = new cd9(R.raw.chat_audio_record_delete_outline, bm.M(28.0f), bm.M(28.0f), false, null);
            this.E = cd9Var;
            cd9Var.F(true);
            this.E.n0 = false;
            int i = p0c.Pf;
            int i2 = ChatActivityEnterView.V7;
            int J0 = this.K.J0(i);
            cd9 cd9Var2 = this.E;
            cd9Var2.a0 = true;
            cd9Var2.M(J0, "Cup Grey");
            this.E.M(J0, "Box_Grey 2");
            this.E.M(J0, "Box Grey");
            this.E.j();
            this.E.N(this);
            this.E.P(true, 0.0f);
        }
        return this.E;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b = true;
        boolean z = this.c;
        cd9 cd9Var = this.d;
        if (z) {
            cd9Var.start();
        }
        cd9Var.N(this);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = false;
        cd9 cd9Var = this.d;
        cd9Var.stop();
        cd9Var.N(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0198, code lost:
    
        if (r9 < 0) goto L33;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        long j;
        char c;
        ChatActivityEnterView chatActivityEnterView = this.K;
        Paint paint = chatActivityEnterView.l4;
        if (this.n) {
            float min = Math.min(1.0f, (SystemClock.uptimeMillis() - this.r) / 240.0f);
            float f3 = this.y;
            int i = ChatActivityEnterView.V7;
            float interpolation = a73.i.getInterpolation(Utilities.i(f3 / 0.6f, 1.0f, 0.0f));
            float U2 = 1.0f - ChatActivityEnterView.U2(0.05f, 0.55f, f3);
            float[] fArr = this.F;
            fArr[0] = U2;
            fArr[1] = bm.V1(1.0f, 0.55f, interpolation);
            fArr[2] = interpolation * 20.0f;
            float measuredWidth = getMeasuredWidth() / 2.0f;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            cd9 g = g();
            float f4 = this.x;
            g.P(true, (f4 > 0.0f ? (Math.min(1.0f, f4) * 14.0f) + 30.0f : this.w * 8.0f) / 52.0f);
            g.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            canvas.save();
            float f5 = fArr[1];
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            canvas.rotate(fArr[2], measuredWidth, measuredHeight);
            canvas.rotate(e(), measuredWidth, bm.M(12.0f) + measuredHeight);
            float min2 = Math.min(1.0f, 1.8f * min);
            float U22 = 1.0f - ChatActivityEnterView.U2(0.25f, 0.85f, min);
            float interpolation2 = a73.g.getInterpolation(min);
            if (U22 > 0.0f) {
                c = 0;
                paint.setColor(fp2.f(min2, chatActivityEnterView.J0(p0c.Uf), chatActivityEnterView.J0(p0c.Pf)));
                paint.setAlpha((int) (U22 * 255.0f * fArr[0]));
                canvas.drawCircle(measuredWidth, (bm.M(2.0f) * interpolation2) + measuredHeight, bm.V1(this.s, bm.M(1.5f), interpolation2), paint);
            } else {
                c = 0;
            }
            float U23 = ChatActivityEnterView.U2(0.05f, 0.6f, min) * fArr[c];
            if (U23 > 0.0f && g.q()) {
                float i2 = Utilities.i(min, 1.0f, 0.0f) - 1.0f;
                float V1 = bm.V1(0.45f, 1.0f, o40.y(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
                canvas.save();
                canvas.scale(V1, V1, measuredWidth, measuredHeight + bm.M(2.0f));
                g.setAlpha((int) (U23 * 255.0f));
                g.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            if (min < 1.0f || !g.q()) {
                invalidate();
                return;
            }
            return;
        }
        if (this.G) {
            cd9 g2 = g();
            g2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            g2.setAlpha(xw7.d4);
            g2.draw(canvas);
            return;
        }
        if (!this.f) {
            long uptimeMillis = SystemClock.uptimeMillis();
            boolean z = this.e;
            if (!z) {
                j = this.H;
            }
            this.H = uptimeMillis;
            j = uptimeMillis;
            this.a = (z || this.c) ? 1.0f : a(uptimeMillis - j);
        }
        if (this.c) {
            f = 1.0f;
            f2 = Math.min(1.0f, (SystemClock.uptimeMillis() - this.J) / 160.0f);
        } else {
            f = 1.0f;
            f2 = 0.0f;
        }
        boolean z2 = this.c;
        cd9 cd9Var = this.d;
        if (z2) {
            cd9Var.setAlpha((int) (f2 * 255.0f));
            cd9Var.draw(canvas);
            if (f2 < f) {
                invalidate();
            }
        }
        if (!this.c || f2 < f || !cd9Var.q()) {
            boolean z3 = this.c;
            float f6 = z3 ? 1.0f : this.a;
            float f7 = (z3 && cd9Var.q()) ? 1.0f - f2 : 1.0f;
            if (f7 <= 0.0f) {
                if (this.f) {
                    return;
                }
                invalidate();
                return;
            }
            canvas.save();
            float V12 = bm.V1(0.4f, 1.0f, f7);
            canvas.scale(V12, V12, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
            float measuredWidth2 = getMeasuredWidth() / 2.0f;
            float measuredHeight2 = getMeasuredHeight() / 2.0f;
            float V13 = bm.V1(0.85f, 1.0f, f6) * bm.M(5.0f);
            if (this.c) {
                paint.setColor(fp2.f(Math.min(1.0f, f2 * 2.5f), chatActivityEnterView.J0(p0c.Uf), chatActivityEnterView.J0(p0c.Pf)));
            }
            int color = paint.getColor();
            Paint paint2 = this.I;
            paint2.setColor(color);
            paint2.setAlpha((int) (40.8f * f6 * f7));
            canvas.drawCircle(measuredWidth2, measuredHeight2, bm.V1(1.35f, 1.75f, f6) * V13, paint2);
            paint.setAlpha((int) (bm.V1(0.6f, 1.0f, f6) * 255.0f * f7));
            canvas.drawCircle(measuredWidth2, measuredHeight2, V13, paint);
            canvas.restore();
        }
        if (this.f) {
            return;
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.d.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
    }
}
