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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y79 extends FrameLayout {
    public final uc0 a;
    public final ImageReceiver b;
    public final hxa c;
    public final ii2 d;
    public final ImageView e;
    public final nvb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public y79(nvb nvbVar, Context context, boolean z) {
        super(context);
        this.a = new uc0((nvb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = nvbVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        hxa hxaVar = new hxa(context);
        this.c = hxaVar;
        hxaVar.setLines(2);
        hxaVar.setEllipsize(TextUtils.TruncateAt.END);
        qwb.X(hxaVar, svb.z6, nvbVar);
        hxaVar.setTextSize(1, 14.0f);
        boolean z2 = fg6.a0;
        addView(hxaVar, n0f.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            qwb.s(imageView, svb.Ji, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, n0f.e(50, 50, (fg6.a0 ? 3 : 5) | yt7.w1));
        } else {
            this.e = null;
        }
        ii2 ii2Var = new ii2(21, nvbVar, getContext());
        this.d = ii2Var;
        ii2Var.b(-1, svb.d6, svb.k7);
        ii2Var.setDrawUnchecked(false);
        ii2Var.setDrawBackgroundAsArc(3);
        addView(ii2Var, n0f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(c89 c89Var, String str, boolean z) {
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        sr5 sr5Var;
        String str3 = str;
        this.h = c89Var != null ? c89Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) c89Var.b);
        spannableStringBuilder.setSpan(new vfc(ul.o()), 0, spannableStringBuilder.length(), 33);
        int i = svb.G6;
        nvb nvbVar = this.f;
        spannableStringBuilder.setSpan(new lr4(i, nvbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new lr4(svb.o6, nvbVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        k97 k97Var = c89Var.e;
        hxa hxaVar = this.c;
        if (k97Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = c89Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = c89Var.e.v;
            }
            CharSequence m = yx3.m(new SpannableStringBuilder(charSequence), hxaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = c89Var.e.k;
            if (message != null) {
                k97.C5(m, message.entities, hxaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (c89Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = ul.q.x - ul.M(80.0f);
            int a = c89Var.a() - 1;
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(a);
            int M2 = (int) (t0Var.c.c + ul.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, hxaVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        hxaVar.setText(spannableStringBuilder);
        int i3 = uic.t0;
        TLRPC.MessageMedia n1 = k97.n1(c89Var.e);
        ImageReceiver imageReceiver = this.b;
        if (n1 != null) {
            TLRPC.Photo photo2 = n1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = df4.x(photo2.sizes, ul.M(36.0f), true, null, true);
                sr5 f = sr5.f(x, n1.photo);
                k97 k97Var2 = c89Var.e;
                imageReceiver.c0(f, "36_36", k97Var2.I1, x != null ? x.size : 0L, null, k97Var2, 0);
                imageReceiver.q0(ul.M(4.0f));
            } else if (n1.document != null && (k97.L4(c89Var.e.k) || c89Var.e.t4())) {
                TLRPC.PhotoSize x2 = df4.x(n1.document.thumbs, ul.M(36.0f), true, null, true);
                TLRPC.Document document = n1.document;
                if (x2 == null) {
                    sr5 b = sr5.b(document);
                    j = n1.document.size;
                    sr5Var = b;
                    str2 = "g";
                } else {
                    sr5 f2 = sr5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    sr5Var = f2;
                }
                long j2 = j;
                k97 k97Var3 = c89Var.e;
                imageReceiver.c0(sr5Var, str2, k97Var3.I1, j2, null, k97Var3, 0);
                imageReceiver.q0(ul.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (n1 == null || (webPage = n1.webpage) == null || (photo = webPage.photo) == null) {
            TLRPC.User f3 = uic.h(i3).f();
            uc0 uc0Var = this.a;
            uc0Var.q(f3);
            imageReceiver.U(uic.h(i3).f(), uc0Var, null);
            imageReceiver.q0(ul.M(36.0f));
        } else {
            TLRPC.PhotoSize x3 = df4.x(photo.sizes, ul.M(36.0f), true, null, true);
            imageReceiver.c0(sr5.f(x3, n1.webpage.photo), "36_36", c89Var.e.I1, x3 != null ? x3.size : 0L, null, n1.webpage, 0);
            imageReceiver.q0(ul.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = fg6.a0 ? getMeasuredWidth() - ul.M(51.0f) : ul.M(15.0f);
        float M = ul.M(7.0f);
        float M2 = ul.M(36.0f);
        float M3 = ul.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint V0 = svb.V0("paintDivider", this.f);
            if (V0 == null) {
                V0 = svb.j0;
            }
            canvas.drawRect(ul.M(fg6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - ul.M(fg6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }

    public void setReorder(boolean z) {
        this.e.animate().alpha((!z || this.h) ? 0.0f : 1.0f).start();
    }
}
