// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vp0 extends FrameLayout {
    public final iwb a;
    public final lf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final ic6 h;

    public vp0(Activity activity, iwb iwbVar) {
        super(activity);
        this.a = iwbVar;
        LinearLayout l = lu2.l(activity, 0);
        l.setPadding(bm.M(16.0f), bm.M(5.0f), bm.M(8.0f), bm.M(5.0f));
        w7f.b(l, 0.025f, 1.4f);
        addView(l, k1f.e(-1, -1, dv7.D1));
        int i = nwb.Di;
        Drawable Y = nwb.Y(nwb.r1(0.1f, nwb.w0(i, iwbVar)), 0, 0);
        hxb K = lxb.K(0.1f, i);
        setBackground(Y);
        lxb.j(this, Y, null, K, iwbVar);
        LinearLayout l2 = lu2.l(activity, 1);
        l.addView(l2, k1f.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        l2.addView(linearLayout, k1f.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = nwb.G6;
        lxb.X(textView, i2, iwbVar);
        textView.setTypeface(bm.o());
        linearLayout.addView(textView, k1f.p(-2, -2, 0.0f, 16));
        dv7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        lxb.X(textView2, i, iwbVar);
        w7f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(bm.M(6.33f), 0, bm.M(6.33f), 0);
        ShapeDrawable b0 = nwb.b0(bm.M(9.0f), nwb.r1(0.1f, nwb.w0(i, iwbVar)));
        hxb K2 = lxb.K(0.1f, i);
        textView2.setBackground(b0);
        lxb.j(textView2, b0, K2, null, iwbVar);
        textView2.setText(kh6.M0(2131753141, null));
        linearLayout.addView(textView2, k1f.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        lxb.X(textView3, i2, iwbVar);
        textView3.setTypeface(bm.o());
        l2.addView(textView3, k1f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        dv7.i(textView3);
        ic6 ic6Var = new ic6(activity, null);
        this.h = ic6Var;
        ic6Var.setTextSize(1, 13.0f);
        lxb.G(ic6Var, nwb.Xc, iwbVar);
        lxb.X(ic6Var, i2, iwbVar);
        l2.addView(ic6Var, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        dv7.i(ic6Var);
        lf0 lf0Var = new lf0(activity);
        this.b = lf0Var;
        lf0Var.setRoundRadius(bm.M(4.0f));
        lf0Var.setVisibility(8);
        l.addView(lf0Var, k1f.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(nwb.f0(5, nwb.r1(0.2f, nwb.w0(nwb.W5, iwbVar)), -1));
        w7f.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        lxb.s(imageView, nwb.Ue, iwbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new g20((byte) 1));
        imageView.setVisibility(8);
        l.addView(imageView, k1f.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final kw1 kw1Var, final pa7 pa7Var, xz xzVar, xz xzVar2) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (pa7Var == null) {
            return;
        }
        String str = pa7Var.S0;
        TextView textView = this.d;
        CharSequence m = dy3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = pa7Var.v;
        ic6 ic6Var = this.h;
        CharSequence m2 = dy3.m(charSequence, ic6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = pa7Var.T0;
        TLRPC.MessageMedia messageMedia = pa7Var.a1;
        ImageView imageView = this.c;
        lf0 lf0Var = this.b;
        if (messageMedia != null) {
            lf0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = pa7Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize x = hf4.x(document.thumbs, 48, false, null, false);
                ws5 b = ws5.b(pa7Var.a1.document);
                ws5 c = ws5.c(x, pa7Var.a1.document);
                z = true;
                lf0Var.i(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = hf4.x(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize x3 = hf4.x(pa7Var.a1.photo.sizes, 48, true, x2, false);
                    z = true;
                    lf0Var.i(0, 0L, ws5.i(x2, pa7Var.a1.photo), ws5.i(x3, pa7Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = pa7Var.V0;
            if (photo2 == null) {
                lf0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131744848, null));
                int i = nwb.Di;
                iwb iwbVar = this.a;
                spannableStringBuilder.setSpan(new rr4(i, iwbVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = bm.q.x - bm.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - bm.M(32.0f)) - bm.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131744848, null));
                    spannableStringBuilder.setSpan(new rr4(i, iwbVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                ic6Var.setText(m2);
                ic6Var.setOnLinkPressListener(new hc6() { // from class: up0
                    @Override // hc6
                    public final void a(ClickableSpan clickableSpan) {
                        pa7 pa7Var2 = pa7Var;
                        kw1 kw1Var2 = kw1Var;
                        kw1Var2.Y9(pa7Var2, false, false);
                        if (clickableSpan instanceof URLSpan) {
                            String url = ((URLSpan) clickableSpan).getURL();
                            if (url != null) {
                                url = url.trim();
                            }
                            if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                                kw1Var2.sa(url, true);
                                return;
                            }
                        }
                        clickableSpan.onClick(vp0.this.h);
                    }
                });
                textView2.setOnClickListener(new k1(xzVar, (byte) 17));
                setOnClickListener(new wg((Object) this, (Object) kw1Var, (Object) pa7Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new k1(xzVar2, (byte) 18));
            }
            TLRPC.PhotoSize x4 = hf4.x(photo2.sizes, 48, true, null, true);
            lf0Var.i(0, 0L, ws5.i(x4, pa7Var.V0), ws5.i(hf4.x(pa7Var.V0.sizes, 48, true, x4, false), pa7Var.V0), null, "48_48", "48_48", null);
            lf0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(kh6.M0(2131744848, null));
        int i2 = nwb.Di;
        iwb iwbVar2 = this.a;
        spannableStringBuilder2.setSpan(new rr4(i2, iwbVar2), 0, spannableStringBuilder2.length(), 33);
        spannableStringBuilder2.append((CharSequence) " \u2009");
        spannableStringBuilder2.append(m);
        measureText = textView.getPaint().measureText(spannableStringBuilder2.toString());
        float M2 = bm.q.x - bm.M(44.660004f);
        TextView textView22 = this.f;
        measureText2 = ((M2 - textView22.getPaint().measureText(textView22.getText().toString())) - bm.M(32.0f)) - bm.M(!z2 ? 58.0f : 0.0f);
        TextView textView32 = this.e;
        if (measureText <= measureText2) {
        }
        textView.setText(spannableStringBuilder2);
        ic6Var.setText(m2);
        ic6Var.setOnLinkPressListener(new hc6() { // from class: up0
            @Override // hc6
            public final void a(ClickableSpan clickableSpan) {
                pa7 pa7Var2 = pa7Var;
                kw1 kw1Var2 = kw1Var;
                kw1Var2.Y9(pa7Var2, false, false);
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    if (url != null) {
                        url = url.trim();
                    }
                    if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                        kw1Var2.sa(url, true);
                        return;
                    }
                }
                clickableSpan.onClick(vp0.this.h);
            }
        });
        textView22.setOnClickListener(new k1(xzVar, (byte) 17));
        setOnClickListener(new wg((Object) this, (Object) kw1Var, (Object) pa7Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new k1(xzVar2, (byte) 18));
    }
}
