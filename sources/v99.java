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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class v99 extends FrameLayout {
    public final ad0 a;
    public final ImageReceiver b;
    public final hza c;
    public final yi2 d;
    public final ImageView e;
    public final rxb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public v99(rxb rxbVar, Context context, boolean z) {
        super(context);
        this.a = new ad0((rxb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = rxbVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        hza hzaVar = new hza(context);
        this.c = hzaVar;
        hzaVar.setLines(2);
        hzaVar.setEllipsize(TextUtils.TruncateAt.END);
        xyb.X(hzaVar, vxb.t6, rxbVar);
        hzaVar.setTextSize(1, 14.0f);
        boolean z2 = fi6.a0;
        addView(hzaVar, x2f.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            xyb.s(imageView, vxb.Di, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, x2f.e(50, 50, (fi6.a0 ? 3 : 5) | ov7.w1));
        } else {
            this.e = null;
        }
        yi2 yi2Var = new yi2(21, rxbVar, getContext());
        this.d = yi2Var;
        yi2Var.b(-1, vxb.X5, vxb.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(3);
        addView(yi2Var, x2f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(z99 z99Var, String str, boolean z) {
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        qt5 qt5Var;
        String str3 = str;
        this.h = z99Var != null ? z99Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) z99Var.b);
        spannableStringBuilder.setSpan(new whc(bm.o()), 0, spannableStringBuilder.length(), 33);
        int i = vxb.A6;
        rxb rxbVar = this.f;
        spannableStringBuilder.setSpan(new cs4(i, rxbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new cs4(vxb.i6, rxbVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        xa7 xa7Var = z99Var.e;
        hza hzaVar = this.c;
        if (xa7Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = z99Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = z99Var.e.v;
            }
            CharSequence m = oy3.m(new SpannableStringBuilder(charSequence), hzaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = z99Var.e.k;
            if (message != null) {
                xa7.E5(m, message.entities, hzaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (z99Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = bm.q.x - bm.M(80.0f);
            int a = z99Var.a() - 1;
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(a);
            int M2 = (int) (t0Var.c.c + bm.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, hzaVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        hzaVar.setText(spannableStringBuilder);
        int i3 = wkc.t0;
        TLRPC.MessageMedia n1 = xa7.n1(z99Var.e);
        ImageReceiver imageReceiver = this.b;
        if (n1 != null) {
            TLRPC.Photo photo2 = n1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = uf4.x(photo2.sizes, bm.M(36.0f), true, null, true);
                qt5 f = qt5.f(x, n1.photo);
                xa7 xa7Var2 = z99Var.e;
                imageReceiver.c0(f, "36_36", xa7Var2.I1, x != null ? x.size : 0L, null, xa7Var2, 0);
                imageReceiver.q0(bm.M(4.0f));
            } else if (n1.document != null && (xa7.N4(z99Var.e.k) || z99Var.e.u4())) {
                TLRPC.PhotoSize x2 = uf4.x(n1.document.thumbs, bm.M(36.0f), true, null, true);
                TLRPC.Document document = n1.document;
                if (x2 == null) {
                    qt5 b = qt5.b(document);
                    j = n1.document.size;
                    qt5Var = b;
                    str2 = "g";
                } else {
                    qt5 f2 = qt5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    qt5Var = f2;
                }
                long j2 = j;
                xa7 xa7Var3 = z99Var.e;
                imageReceiver.c0(qt5Var, str2, xa7Var3.I1, j2, null, xa7Var3, 0);
                imageReceiver.q0(bm.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (n1 == null || (webPage = n1.webpage) == null || (photo = webPage.photo) == null) {
            TLRPC.User f3 = wkc.h(i3).f();
            ad0 ad0Var = this.a;
            ad0Var.q(f3);
            imageReceiver.U(wkc.h(i3).f(), ad0Var, null);
            imageReceiver.q0(bm.M(36.0f));
        } else {
            TLRPC.PhotoSize x3 = uf4.x(photo.sizes, bm.M(36.0f), true, null, true);
            imageReceiver.c0(qt5.f(x3, n1.webpage.photo), "36_36", z99Var.e.I1, x3 != null ? x3.size : 0L, null, n1.webpage, 0);
            imageReceiver.q0(bm.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = fi6.a0 ? getMeasuredWidth() - bm.M(51.0f) : bm.M(15.0f);
        float M = bm.M(7.0f);
        float M2 = bm.M(36.0f);
        float M3 = bm.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint T0 = vxb.T0(this.f);
            if (T0 == null) {
                T0 = vxb.h0;
            }
            canvas.drawRect(bm.M(fi6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - bm.M(fi6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), T0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }

    public void setReorder(boolean z) {
        this.e.animate().alpha((!z || this.h) ? 0.0f : 1.0f).start();
    }
}
