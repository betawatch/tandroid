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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class y9b {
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
    public qnb n;
    public qnb o;
    public boolean p;
    public boolean q;
    public View r;
    public Runnable s;
    public int x;
    public boolean f = true;
    public final mn h = new mn(0, 350, r53.h);
    public final v51 i = new v51((View) null);
    public final hg0 j = brb.Y(553648127, 0, 0);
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
            do2 do2Var = new do2(R.drawable.filled_widget_music, 0);
            do2Var.c(hm.L(16.0f));
            do2Var.H = 1.0f;
            float f = -hm.L(1.0f);
            float L = hm.L(1.0f);
            do2Var.r = f;
            do2Var.s = L;
            ((SpannableStringBuilder) y[0]).setSpan(do2Var, 0, 1, 33);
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
                o = hm.o();
                f2 = 14.0f;
            }
            this.n = new qnb(charSequence, f2, o);
        }
        if (this.o == null || this.m) {
            String str = this.l;
            this.o = new qnb(str != null ? str : "", 14.0f, null);
        }
        float d = this.h.d(this.f);
        Paint paint = this.t;
        paint.setColor(TLObject.FLAG_30);
        int min = (int) Math.min(f, Math.max(this.n.c, this.o.c) + hm.U1(d, hm.L(20.0f), hm.L(18.0f)));
        this.x = min;
        int U1 = hm.U1(d, hm.L(42.0f), hm.L(22.0f));
        float f3 = min;
        RectF rectF = this.w;
        rectF.set(0.0f, 0.0f, f3, U1);
        canvas.save();
        float a = this.i.a(0.02f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float U12 = hm.U1(d, hm.L(5.0f), hm.L(11.0f));
        canvas.drawRoundRect(rectF, U12, U12, paint);
        canvas.save();
        this.v.rewind();
        this.v.addRoundRect(rectF, U12, U12, Path.Direction.CW);
        canvas.clipPath(this.v);
        hg0 hg0Var = this.j;
        hg0Var.setBounds(0, 0, min, U1);
        hg0Var.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.clipRect(0, 0, hm.L(3.0f), hm.L(42.0f));
        RectF rectF2 = hm.P;
        rectF2.set(0.0f, 0.0f, hm.L(10.0f), hm.L(42.0f));
        Paint paint2 = this.u;
        paint2.setColor(-1);
        float f4 = 1.0f - d;
        paint2.setAlpha((int) (255.0f * f4));
        canvas.drawRoundRect(rectF2, hm.L(5.0f), hm.L(5.0f), paint2);
        canvas.restore();
        int L = min - hm.L(20.0f);
        if (f3 < f) {
            L = (int) Math.min(hm.L(12.0f) + L, f - hm.L(20.0f));
        }
        qnb qnbVar = this.n;
        float f5 = L;
        qnbVar.p = f5;
        qnbVar.c(hm.U1(d, hm.L(10.0f), hm.L(7.0f)), hm.U1(d, hm.L(12.0f), hm.L(11.0f)), 1.0f, -1, canvas);
        qnb qnbVar2 = this.o;
        qnbVar2.p = f5;
        qnbVar2.c(hm.L(10.0f), hm.L(30.0f), f4, -1, canvas);
        canvas.restore();
    }

    public final int b() {
        return hm.L(this.f ? 22.0f : 42.0f);
    }

    public final void c() {
        if (this.p || this.q || this.b == null || this.c == null || this.r == null) {
            return;
        }
        this.q = true;
        ye7.t1(this.a).P1().f0(this.c.intValue(), this.b.longValue(), new kk9(this, (byte) 14));
    }

    public final void e(float f, float f2, boolean z) {
        this.i.c(z);
        int[] iArr = z ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : new int[0];
        hg0 hg0Var = this.j;
        hg0Var.setState(iArr);
        if (z) {
            hg0Var.setHotspot(f, f2);
        }
    }
}
