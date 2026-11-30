// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class xab {
    public static CharSequence[] y;
    public int a;
    public Long b;
    public Integer c;
    public Integer d;
    public boolean e;
    public TLRPC.Document g;
    public SpannableStringBuilder k;
    public String l;
    public boolean m;
    public mob n;
    public mob o;
    public boolean p;
    public boolean q;
    public View r;
    public Runnable s;
    public int x;
    public boolean f = true;
    public final mm h = new mm(0, 350, v43.h);
    public final w41 i = new w41((View) null);
    public final hf0 j = xrb.Y(553648127, 0, 0);
    public final Paint t = new Paint(1);
    public final Paint u = new Paint(1);
    private final Path v = new Path();
    public final RectF w = new RectF();

    public static CharSequence d() {
        CharSequence[] charSequenceArr = y;
        if (charSequenceArr == null) {
            charSequenceArr = new CharSequence[2];
            y = charSequenceArr;
        }
        if (charSequenceArr[0] == null) {
            charSequenceArr[0] = new SpannableStringBuilder("u");
            gn2 gn2Var = new gn2(R.drawable.filled_widget_music, 0);
            gn2Var.c(hl.M(16.0f));
            gn2Var.H = 1.0f;
            float f = -hl.M(1.0f);
            float M = hl.M(1.0f);
            gn2Var.r = f;
            gn2Var.s = M;
            ((SpannableStringBuilder) y[0]).setSpan(gn2Var, 0, 1, 33);
        }
        return y[0];
    }

    public final void a(Canvas canvas, float f) {
        Typeface o;
        float f2;
        if (this.n == null) {
            CharSequence charSequence = this.k;
            if (charSequence == null) {
                charSequence = "";
            }
            if (this.g != null) {
                o = null;
                f2 = 12.0f;
            } else {
                o = hl.o();
                f2 = 14.0f;
            }
            this.n = new mob(charSequence, f2, o);
        }
        if (this.o == null || this.m) {
            String str = this.l;
            this.o = new mob(str != null ? str : "", 14.0f, null);
        }
        float d = this.h.d(this.f);
        Paint paint = this.t;
        paint.setColor(TLObject.FLAG_30);
        int min = (int) Math.min(f, Math.max(this.n.c, this.o.c) + hl.V1(d, hl.M(20.0f), hl.M(18.0f)));
        this.x = min;
        int V1 = hl.V1(d, hl.M(42.0f), hl.M(22.0f));
        float f3 = min;
        RectF rectF = this.w;
        rectF.set(0.0f, 0.0f, f3, V1);
        canvas.save();
        float a = this.i.a(0.02f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float V12 = hl.V1(d, hl.M(5.0f), hl.M(11.0f));
        canvas.drawRoundRect(rectF, V12, V12, paint);
        canvas.save();
        this.v.rewind();
        this.v.addRoundRect(rectF, V12, V12, Path.Direction.CW);
        canvas.clipPath(this.v);
        hf0 hf0Var = this.j;
        hf0Var.setBounds(0, 0, min, V1);
        hf0Var.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.clipRect(0, 0, hl.M(3.0f), hl.M(42.0f));
        RectF rectF2 = hl.P;
        rectF2.set(0.0f, 0.0f, hl.M(10.0f), hl.M(42.0f));
        Paint paint2 = this.u;
        paint2.setColor(-1);
        float f4 = 1.0f - d;
        paint2.setAlpha((int) (255.0f * f4));
        canvas.drawRoundRect(rectF2, hl.M(5.0f), hl.M(5.0f), paint2);
        canvas.restore();
        int M = min - hl.M(20.0f);
        if (f3 < f) {
            M = (int) Math.min(hl.M(12.0f) + M, f - hl.M(20.0f));
        }
        mob mobVar = this.n;
        float f5 = M;
        mobVar.p = f5;
        mobVar.c(hl.V1(d, hl.M(10.0f), hl.M(7.0f)), hl.V1(d, hl.M(12.0f), hl.M(11.0f)), 1.0f, -1, canvas);
        mob mobVar2 = this.o;
        mobVar2.p = f5;
        mobVar2.c(hl.M(10.0f), hl.M(30.0f), f4, -1, canvas);
        canvas.restore();
    }

    public final int b() {
        return hl.M(this.f ? 22.0f : 42.0f);
    }

    public final void c() {
        if (this.p || this.q || this.b == null || this.c == null || this.r == null) {
            return;
        }
        this.q = true;
        ef7.s1(this.a).O1().f0(this.c.intValue(), this.b.longValue(), new hl9(this, (byte) 14));
    }

    public final void e(float f, float f2, boolean z) {
        this.i.c(z);
        int[] iArr = z ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : new int[0];
        hf0 hf0Var = this.j;
        hf0Var.setState(iArr);
        if (z) {
            hf0Var.setHotspot(f, f2);
        }
    }
}
