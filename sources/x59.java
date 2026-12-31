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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x59 extends FrameLayout {
    public final nd0 a;
    public final ImageReceiver b;
    public final ysa c;
    public final xg2 d;
    public final ImageView e;
    public final wue f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public x59(wue wueVar, Context context, boolean z) {
        super(context);
        this.a = new nd0((wue) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = wueVar;
        setWillNotDraw(false);
        int i = z ? 42 : 16;
        ysa ysaVar = new ysa(context);
        this.c = ysaVar;
        ysaVar.setLines(2);
        ysaVar.setEllipsize(TextUtils.TruncateAt.END);
        bwe.X(ysaVar, ave.t6, wueVar);
        ysaVar.setTextSize(1, 14.0f);
        boolean z2 = rf6.a0;
        addView(ysaVar, g2i.d(-1, -2.0f, 7, z2 ? i : 64.0f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.list_reorder);
            bwe.s(imageView, ave.Di, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            addView(imageView, g2i.e(50, 50, (rf6.a0 ? 3 : 5) | ws7.w1));
        } else {
            this.e = null;
        }
        xg2 xg2Var = new xg2(21, wueVar, getContext());
        this.d = xg2Var;
        xg2Var.b(-1, ave.X5, ave.e7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(3);
        addView(xg2Var, g2i.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(b69 b69Var, String str, boolean z) {
        tcd tcdVar;
        TLRPC.Photo photo;
        long j;
        String str2;
        tq5 tq5Var;
        String str3 = str;
        this.h = b69Var != null ? b69Var.g : false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) b69Var.b);
        spannableStringBuilder.setSpan(new xef(pm.o()), 0, spannableStringBuilder.length(), 33);
        int i = ave.A6;
        wue wueVar = this.f;
        spannableStringBuilder.setSpan(new nq4(i, wueVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            spannableStringBuilder.setSpan(new nq4(ave.i6, wueVar), 0, Math.min(str3.length() <= 0 ? 1 : str3.length(), spannableStringBuilder.length()), 33);
        }
        z77 z77Var = b69Var.e;
        ysa ysaVar = this.c;
        if (z77Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = b69Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = b69Var.e.v;
            }
            CharSequence m = wx3.m(new SpannableStringBuilder(charSequence), ysaVar.getPaint().getFontMetricsInt(), false, null, 0);
            fac facVar = b69Var.e.k;
            if (facVar != null) {
                z77.Q5(m, facVar.entities, ysaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (b69Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = pm.q.x - pm.M(80.0f);
            int a = b69Var.a() - 1;
            int i2 = s0.d;
            SpannableString spannableString = new SpannableString("+");
            s0 s0Var = new s0(a);
            int M2 = (int) (s0Var.c.c + pm.M(10.0f));
            this.n[0] = M2;
            spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, ysaVar.getPaint(), (M * 1.5f) - r13[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        ysaVar.setText(spannableStringBuilder);
        int i3 = zhf.w0;
        mfc r1 = z77.r1(b69Var.e);
        ImageReceiver imageReceiver = this.b;
        if (r1 != null) {
            TLRPC.Photo photo2 = r1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y = le4.y(photo2.sizes, pm.M(36.0f), true, null, true);
                tq5 f = tq5.f(y, r1.photo);
                z77 z77Var2 = b69Var.e;
                imageReceiver.a0(f, "36_36", z77Var2.I1, y != null ? y.size : 0L, null, z77Var2, 0);
                imageReceiver.o0(pm.M(4.0f));
            } else if (r1.document != null && (z77.Z4(b69Var.e.k) || b69Var.e.G4())) {
                TLRPC.PhotoSize y2 = le4.y(r1.document.thumbs, pm.M(36.0f), true, null, true);
                TLRPC.Document document = r1.document;
                if (y2 == null) {
                    tq5 c = tq5.c(document);
                    j = r1.document.size;
                    tq5Var = c;
                    str2 = "g";
                } else {
                    tq5 f2 = tq5.f(y2, document);
                    j = y2.size;
                    str2 = "36_36";
                    tq5Var = f2;
                }
                long j2 = j;
                z77 z77Var3 = b69Var.e;
                imageReceiver.a0(tq5Var, str2, z77Var3.I1, j2, null, z77Var3, 0);
                imageReceiver.o0(pm.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (r1 == null || (tcdVar = r1.webpage) == null || (photo = tcdVar.photo) == null) {
            s8d f3 = zhf.h(i3).f();
            nd0 nd0Var = this.a;
            nd0Var.p(f3);
            imageReceiver.S(zhf.h(i3).f(), nd0Var, null);
            imageReceiver.o0(pm.M(36.0f));
        } else {
            TLRPC.PhotoSize y3 = le4.y(photo.sizes, pm.M(36.0f), true, null, true);
            imageReceiver.a0(tq5.f(y3, r1.webpage.photo), "36_36", b69Var.e.I1, y3 != null ? y3.size : 0L, null, r1.webpage, 0);
            imageReceiver.o0(pm.M(4.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = rf6.a0 ? getMeasuredWidth() - pm.M(51.0f) : pm.M(15.0f);
        float M = pm.M(7.0f);
        float M2 = pm.M(36.0f);
        float M3 = pm.M(36.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(measuredWidth, M, M2, M3);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.r) {
            Paint V0 = ave.V0(this.f);
            if (V0 == null) {
                V0 = ave.h0;
            }
            canvas.drawRect(pm.M(rf6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - pm.M(rf6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }

    public void setReorder(boolean z) {
        this.e.animate().alpha((!z || this.h) ? 0.0f : 1.0f).start();
    }
}
