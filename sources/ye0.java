// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spannable;
import android.text.style.ReplacementSpan;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ye0 extends ReplacementSpan {
    public final Paint a;
    public final ImageReceiver b;
    public final je0 c;
    public float d;
    public final int e;
    public View f;
    public boolean h;
    public final ke n;
    public float r;
    public int s;
    public boolean w;

    public ye0(float f, int i, View view) {
        this.h = true;
        this.n = new ke(this, (byte) 2);
        this.s = q28.d4;
        this.w = true;
        this.e = i;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.b = imageReceiver;
        imageReceiver.N0 = true;
        this.c = new je0((bqd) null);
        imageReceiver.p0(an.M(f));
        this.d = f;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setShadowLayer(an.M(1.0f), 0.0f, an.M(0.66f), 855638016);
        d(view);
    }

    public static void a(CharSequence charSequence, cnd cndVar) {
        if (charSequence == null || !(charSequence instanceof Spannable)) {
            return;
        }
        Spannable spannable = (Spannable) charSequence;
        for (ye0 ye0Var : (ye0[]) spannable.getSpans(0, spannable.length(), ye0.class)) {
            ye0Var.d(cndVar);
        }
    }

    public final void b(TLRPC.Chat chat) {
        je0 je0Var = this.c;
        je0Var.p(chat);
        this.b.T(chat, je0Var, null);
    }

    public final void c(long j) {
        int i = this.e;
        if (j >= 0) {
            e(wp7.w1(i).b2(Long.valueOf(j)));
        } else {
            b(wp7.w1(i).O0(Long.valueOf(-j)));
        }
    }

    public final void d(View view) {
        View view2 = this.f;
        if (view2 != view) {
            ke keVar = this.n;
            ImageReceiver imageReceiver = this.b;
            if (view2 != null) {
                view2.removeOnAttachStateChangeListener(keVar);
                if (this.f.isAttachedToWindow() && !view.isAttachedToWindow()) {
                    imageReceiver.J();
                }
            }
            View view3 = this.f;
            if ((view3 == null || !view3.isAttachedToWindow()) && view != null && view.isAttachedToWindow()) {
                imageReceiver.H();
            }
            this.f = view;
            imageReceiver.o0(view);
            if (view != null) {
                view.addOnAttachStateChangeListener(keVar);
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
                paint2.setShadowLayer(an.M(1.0f), 0.0f, an.M(0.66f), fqd.q1(this.s / 255.0f, 855638016));
            }
            canvas.drawCircle((an.M(this.d) / 2.0f) + 0.0f + f, ((i3 + i5) / 2.0f) + this.r, an.M(this.d) / 2.0f, paint2);
        }
        float f2 = 0.0f + f;
        float M = (((i3 + i5) / 2.0f) + this.r) - (an.M(this.d) / 2.0f);
        float M2 = an.M(this.d);
        float M3 = an.M(this.d);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(f2, M, M2, M3);
        imageReceiver.setAlpha(this.w ? paint.getAlpha() / 255.0f : 1.0f);
        imageReceiver.g(canvas);
    }

    public final void e(TLRPC.User user) {
        je0 je0Var = this.c;
        je0Var.q(user);
        this.b.T(user, je0Var, null);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return an.M(this.d);
    }

    public ye0(int i, View view) {
        this(18.0f, i, view);
    }
}
