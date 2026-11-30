// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yv8 extends iy8 {
    public final Drawable R;
    public final Drawable S;
    public final mob T;
    public mob U;
    public final Paint V;
    private final Path W;
    public float a0;
    public final DecimalFormat b0;

    public yv8(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.V = paint;
        Path path = new Path();
        this.W = path;
        this.b0 = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
        this.R = b00.e(context, R.drawable.profile_balance_gram);
        this.S = b00.e(context, R.drawable.profile_balance_gram_color);
        this.T = new mob(xd6.M0(2131744804, null).concat(":"), 11.0f, null);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(hl.O(1.16f));
        path.moveTo(0.0f, -hl.O(3.33f));
        path.lineTo(hl.O(3.16f), 0.0f);
        path.lineTo(0.0f, hl.O(3.33f));
        setBalance(0L);
    }

    @Override // iy8
    public final void b(Canvas canvas, float f) {
        float height = getHeight() / 2.0f;
        canvas.translate(0.0f, (-hl.M(20.0f)) * this.a0);
        float f2 = f * 0.85f;
        this.T.c(0.0f, height, f2, this.F, canvas);
        canvas.translate(this.T.j() + hl.M(4.0f), 0.0f);
        Drawable drawable = (this.G || this.H >= 0.8f) ? this.S : this.R;
        int M = hl.M(13.0f);
        int i = ((int) height) - (M / 2);
        drawable.setBounds(0, i, M, i + M);
        drawable.setAlpha((int) (255.0f * f));
        drawable.draw(canvas);
        canvas.translate(hl.M(2.0f) + M, 0.0f);
        this.U.c(0.0f, height, f, this.F, canvas);
        canvas.translate(hl.O(4.8f) + this.U.j(), height);
        int p1 = xrb.p1(f2, this.F);
        Paint paint = this.V;
        paint.setColor(p1);
        canvas.drawPath(this.W, paint);
    }

    @Override // iy8
    public final float c(float f) {
        mob mobVar = this.T;
        mobVar.p = -1.0f;
        this.U.p = -1.0f;
        float max = Math.max(0.0f, f - hl.M(43.0f));
        mobVar.p = Math.max(0.0f, max - this.U.j());
        this.U.p = Math.max(0.0f, max - mobVar.j());
        return this.U.j() + mobVar.j() + hl.M(27.0f);
    }

    public void setBalance(long j) {
        String format = this.b0.format(new BigDecimal(c.t(j, false)));
        this.U = new mob(format, 11.0f, hl.o());
        setContentDescription(xd6.M0(2131744804, null) + ": " + format);
        invalidate();
    }

    public void setEjectProgress(float f) {
        if (this.a0 == f) {
            return;
        }
        this.a0 = f;
        invalidate();
    }
}
