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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class wcb {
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
    public nqb n;
    public nqb o;
    public boolean p;
    public boolean q;
    public View r;
    public Runnable s;
    public int x;
    public boolean f = true;
    public final tm h = new tm(0, 350, j63.h);
    public final t51 i = new t51((View) null);
    public final eg0 j = xtb.Y(553648127, 0, 0);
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
            mo2 mo2Var = new mo2(R.drawable.filled_widget_music, 0);
            mo2Var.c(ol.M(16.0f));
            mo2Var.H = 1.0f;
            float f = -ol.M(1.0f);
            float M = ol.M(1.0f);
            mo2Var.r = f;
            mo2Var.s = M;
            ((SpannableStringBuilder) y[0]).setSpan(mo2Var, 0, 1, 33);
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
                o = ol.o();
                f2 = 14.0f;
            }
            this.n = new nqb(charSequence, f2, o);
        }
        if (this.o == null || this.m) {
            String str = this.l;
            this.o = new nqb(str != null ? str : "", 14.0f, null);
        }
        float d = this.h.d(this.f);
        Paint paint = this.t;
        paint.setColor(TLObject.FLAG_30);
        int min = (int) Math.min(f, Math.max(this.n.c, this.o.c) + ol.V1(d, ol.M(20.0f), ol.M(18.0f)));
        this.x = min;
        int V1 = ol.V1(d, ol.M(42.0f), ol.M(22.0f));
        float f3 = min;
        RectF rectF = this.w;
        rectF.set(0.0f, 0.0f, f3, V1);
        canvas.save();
        float a = this.i.a(0.02f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float V12 = ol.V1(d, ol.M(5.0f), ol.M(11.0f));
        canvas.drawRoundRect(rectF, V12, V12, paint);
        canvas.save();
        this.v.rewind();
        this.v.addRoundRect(rectF, V12, V12, Path.Direction.CW);
        canvas.clipPath(this.v);
        eg0 eg0Var = this.j;
        eg0Var.setBounds(0, 0, min, V1);
        eg0Var.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.clipRect(0, 0, ol.M(3.0f), ol.M(42.0f));
        RectF rectF2 = ol.P;
        rectF2.set(0.0f, 0.0f, ol.M(10.0f), ol.M(42.0f));
        Paint paint2 = this.u;
        paint2.setColor(-1);
        float f4 = 1.0f - d;
        paint2.setAlpha((int) (255.0f * f4));
        canvas.drawRoundRect(rectF2, ol.M(5.0f), ol.M(5.0f), paint2);
        canvas.restore();
        int M = min - ol.M(20.0f);
        if (f3 < f) {
            M = (int) Math.min(ol.M(12.0f) + M, f - ol.M(20.0f));
        }
        nqb nqbVar = this.n;
        float f5 = M;
        nqbVar.p = f5;
        nqbVar.c(ol.V1(d, ol.M(10.0f), ol.M(7.0f)), ol.V1(d, ol.M(12.0f), ol.M(11.0f)), 1.0f, -1, canvas);
        nqb nqbVar2 = this.o;
        nqbVar2.p = f5;
        nqbVar2.c(ol.M(10.0f), ol.M(30.0f), f4, -1, canvas);
        canvas.restore();
    }

    public final int b() {
        return ol.M(this.f ? 22.0f : 42.0f);
    }

    public final void c() {
        if (this.p || this.q || this.b == null || this.c == null || this.r == null) {
            return;
        }
        this.q = true;
        zg7.s1(this.a).O1().f0(this.c.intValue(), this.b.longValue(), new bn9(this, (byte) 14));
    }

    public final void e(float f, float f2, boolean z) {
        this.i.c(z);
        int[] iArr = z ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : new int[0];
        eg0 eg0Var = this.j;
        eg0Var.setState(iArr);
        if (z) {
            eg0Var.setHotspot(f, f2);
        }
    }
}
