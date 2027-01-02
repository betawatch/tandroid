// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spannable;
import android.text.style.ReplacementSpan;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zd0 extends ReplacementSpan {
    public final Paint a;
    public final ImageReceiver b;
    public final md0 c;
    public float d;
    public final int e;
    public View f;
    public boolean h;
    public final ie n;
    public float r;
    public int s;
    public boolean w;

    public zd0(float f, int i, View view) {
        this.h = true;
        this.n = new ie(this, (byte) 2);
        this.s = jq7.d4;
        this.w = true;
        this.e = i;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.b = imageReceiver;
        imageReceiver.N0 = true;
        this.c = new md0((ave) null);
        imageReceiver.o0(pm.M(f));
        this.d = f;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setShadowLayer(pm.M(1.0f), 0.0f, pm.M(0.66f), 855638016);
        d(view);
    }

    public static void a(CharSequence charSequence, ase aseVar) {
        if (charSequence == null || !(charSequence instanceof Spannable)) {
            return;
        }
        Spannable spannable = (Spannable) charSequence;
        for (zd0 zd0Var : (zd0[]) spannable.getSpans(0, spannable.length(), zd0.class)) {
            zd0Var.d(aseVar);
        }
    }

    public final void b(jlb jlbVar) {
        md0 md0Var = this.c;
        md0Var.o(jlbVar);
        this.b.S(jlbVar, md0Var, null);
    }

    public final void c(long j) {
        int i = this.e;
        if (j >= 0) {
            e(rd7.w1(i).b2(Long.valueOf(j)));
        } else {
            b(rd7.w1(i).O0(Long.valueOf(-j)));
        }
    }

    public final void d(View view) {
        View view2 = this.f;
        if (view2 != view) {
            ie ieVar = this.n;
            ImageReceiver imageReceiver = this.b;
            if (view2 != null) {
                view2.removeOnAttachStateChangeListener(ieVar);
                if (this.f.isAttachedToWindow() && !view.isAttachedToWindow()) {
                    imageReceiver.J();
                }
            }
            View view3 = this.f;
            if ((view3 == null || !view3.isAttachedToWindow()) && view != null && view.isAttachedToWindow()) {
                imageReceiver.H();
            }
            this.f = view;
            imageReceiver.n0(view);
            if (view != null) {
                view.addOnAttachStateChangeListener(ieVar);
            }
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        if (this.h) {
            int i6 = this.s;
            int alpha = paint.getAlpha();
            Paint paint2 = this.a;
            if (i6 != alpha) {
                int alpha2 = paint.getAlpha();
                this.s = alpha2;
                paint2.setAlpha(alpha2);
                paint2.setShadowLayer(pm.M(1.0f), 0.0f, pm.M(0.66f), eve.q1(this.s / 255.0f, 855638016));
            }
            canvas.drawCircle((pm.M(this.d) / 2.0f) + 0.0f + f, ((i3 + i5) / 2.0f) + this.r, pm.M(this.d) / 2.0f, paint2);
        }
        float f2 = 0.0f + f;
        float M = (((i3 + i5) / 2.0f) + this.r) - (pm.M(this.d) / 2.0f);
        float M2 = pm.M(this.d);
        float M3 = pm.M(this.d);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(f2, M, M2, M3);
        imageReceiver.setAlpha(this.w ? paint.getAlpha() / 255.0f : 1.0f);
        imageReceiver.g(canvas);
    }

    public final void e(w8d w8dVar) {
        md0 md0Var = this.c;
        md0Var.p(w8dVar);
        this.b.S(w8dVar, md0Var, null);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return pm.M(this.d);
    }

    public zd0(int i, View view) {
        this(18.0f, i, view);
    }
}
