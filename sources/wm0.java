// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import android.util.Pair;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class wm0 extends ReplacementSpan {
    public final Drawable a;
    public final Drawable b;
    public boolean c;
    public boolean d;
    public final gn e;
    public final TextPaint f;
    public final int h;

    public wm0(yc2 yc2Var, TextPaint textPaint, int i) {
        this.f = textPaint;
        gn gnVar = new gn(false, false, true);
        this.e = gnVar;
        gnVar.n(0.3f, 250L, q53.h);
        gnVar.setCallback(yc2Var);
        gnVar.w(gl.M(11.5f));
        gnVar.x(gl.o());
        gnVar.t("", true, true);
        gnVar.b = 17;
        Drawable mutate = yc2Var.getContext().getDrawable(R.drawable.mini_boost_profile_badge).mutate();
        this.a = mutate;
        Drawable mutate2 = yc2Var.getContext().getDrawable(R.drawable.mini_boost_profile_badge2).mutate();
        this.b = mutate2;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
        this.h = i;
        gnVar.t(i > 1 ? String.valueOf(i) : "", false, true);
    }

    public static Pair a(yc2 yc2Var, TextPaint textPaint, int i) {
        SpannableString spannableString = new SpannableString("d");
        wm0 wm0Var = new wm0(yc2Var, textPaint, i);
        spannableString.setSpan(wm0Var, 0, 1, 33);
        return new Pair(spannableString, wm0Var);
    }

    public final int b() {
        return (int) (this.e.e() + gl.M((this.d ? 8 : 0) + 16));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = this.f;
        int color = textPaint.getColor();
        gn gnVar = this.e;
        TextPaint textPaint2 = gnVar.a;
        TextPaint textPaint3 = gnVar.a;
        int color2 = textPaint2.getColor();
        Drawable drawable = this.b;
        Drawable drawable2 = this.a;
        if (color != color2) {
            gnVar.u(textPaint.getColor());
            int color3 = textPaint3.getColor();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable2.setColorFilter(new PorterDuffColorFilter(color3, mode));
            drawable.setColorFilter(new PorterDuffColorFilter(textPaint3.getColor(), mode));
        }
        canvas.save();
        canvas.translate(f + ((!this.d || this.c) ? 0 : gl.M(8.0f)), -gl.M(0.2f));
        if (this.h == 1) {
            canvas.translate(gl.M(1.5f), 0.0f);
            drawable2.draw(canvas);
        } else {
            drawable.draw(canvas);
        }
        canvas.translate(gl.M(16.0f), 0.0f);
        Rect rect = gl.Q;
        rect.set(0, 0, (int) gnVar.c(), (int) gnVar.e);
        gnVar.setBounds(rect);
        gnVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return b();
    }
}
