// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wg9 extends FrameLayout {
    public final ld0 a;
    public final ImageReceiver b;
    public final h7b c;
    public final ck2 d;
    public final ImageView e;
    public final f6c f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public wg9(f6c f6cVar, Context context, boolean z) {
        super(context);
        this.a = new ld0((f6c) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = f6cVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        h7b h7bVar = new h7b(context);
        this.c = h7bVar;
        h7bVar.setLines(2);
        h7bVar.setEllipsize(TextUtils.TruncateAt.END);
        m7c.X(h7bVar, j6c.t6, f6cVar);
        h7bVar.setTextSize(1, 14.0f);
        boolean z2 = on6.a0;
        addView(h7bVar, zdf.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            m7c.s(imageView, j6c.Di, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, zdf.e(50, 50, (on6.a0 ? 3 : 5) | v18.w1));
        } else {
            this.e = null;
        }
        ck2 ck2Var = new ck2(21, f6cVar, getContext());
        this.d = ck2Var;
        ck2Var.b(-1, j6c.X5, j6c.e7);
        ck2Var.setDrawUnchecked(false);
        ck2Var.setDrawBackgroundAsArc(3);
        addView(ck2Var, zdf.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(ah9 ah9Var, String str, boolean z) {
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        qy5 qy5Var;
        String str3 = str;
        this.h = ah9Var != null ? ah9Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) ah9Var.b);
        spannableStringBuilder.setSpan(new wqc(cm.o()), 0, spannableStringBuilder.length(), 33);
        int i = j6c.A6;
        f6c f6cVar = this.f;
        spannableStringBuilder.setSpan(new bw4(i, f6cVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new bw4(j6c.i6, f6cVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        ug7 ug7Var = ah9Var.e;
        h7b h7bVar = this.c;
        if (ug7Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = ah9Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = ah9Var.e.v;
            }
            CharSequence m = m14.m(new SpannableStringBuilder(charSequence), h7bVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = ah9Var.e.k;
            if (message != null) {
                ug7.H5(m, message.entities, h7bVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (ah9Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = cm.q.x - cm.M(80.0f);
            int a = ah9Var.a() - 1;
            int i2 = s0.d;
            SpannableString spannableString = new SpannableString("+");
            s0 s0Var = new s0(a);
            int M2 = (int) (s0Var.c.c + cm.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, h7bVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        h7bVar.setText(spannableStringBuilder);
        int i3 = ztc.w0;
        TLRPC.MessageMedia n1 = ug7.n1(ah9Var.e);
        ImageReceiver imageReceiver = this.b;
        if (n1 != null) {
            TLRPC.Photo photo2 = n1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = kj4.x(photo2.sizes, cm.M(36.0f), true, null, true);
                qy5 f = qy5.f(x, n1.photo);
                ug7 ug7Var2 = ah9Var.e;
                imageReceiver.b0(f, "36_36", ug7Var2.I1, x != null ? x.size : 0L, null, ug7Var2, 0);
                imageReceiver.p0(cm.M(4.0f));
            } else if (n1.document != null && (ug7.Q4(ah9Var.e.k) || ah9Var.e.x4())) {
                TLRPC.PhotoSize x2 = kj4.x(n1.document.thumbs, cm.M(36.0f), true, null, true);
                TLRPC.Document document = n1.document;
                if (x2 == null) {
                    qy5 b = qy5.b(document);
                    j = n1.document.size;
                    qy5Var = b;
                    str2 = "g";
                } else {
                    qy5 f2 = qy5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    qy5Var = f2;
                }
                long j2 = j;
                ug7 ug7Var3 = ah9Var.e;
                imageReceiver.b0(qy5Var, str2, ug7Var3.I1, j2, null, ug7Var3, 0);
                imageReceiver.p0(cm.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (n1 == null || (webPage = n1.webpage) == null || (photo = webPage.photo) == null) {
            TLRPC.User f3 = ztc.h(i3).f();
            ld0 ld0Var = this.a;
            ld0Var.q(f3);
            imageReceiver.T(ztc.h(i3).f(), ld0Var, null);
            imageReceiver.p0(cm.M(36.0f));
        } else {
            TLRPC.PhotoSize x3 = kj4.x(photo.sizes, cm.M(36.0f), true, null, true);
            imageReceiver.b0(qy5.f(x3, n1.webpage.photo), "36_36", ah9Var.e.I1, x3 != null ? x3.size : 0L, null, n1.webpage, 0);
            imageReceiver.p0(cm.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = on6.a0 ? getMeasuredWidth() - cm.M(51.0f) : cm.M(15.0f);
        float M = cm.M(7.0f);
        float M2 = cm.M(36.0f);
        float M3 = cm.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(measuredWidth, M, M2, M3);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.r) {
            Paint T0 = j6c.T0(this.f);
            if (T0 == null) {
                T0 = j6c.h0;
            }
            canvas.drawRect(cm.M(on6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - cm.M(on6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), T0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }

    public void setReorder(boolean z) {
        this.e.animate().alpha((!z || this.h) ? 0.0f : 1.0f).start();
    }
}
