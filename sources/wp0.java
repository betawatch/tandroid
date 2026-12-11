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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wp0 extends FrameLayout {
    public final ewb a;
    public final lf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final hc6 h;

    public wp0(Activity activity, ewb ewbVar) {
        super(activity);
        this.a = ewbVar;
        LinearLayout l = ku2.l(activity, 0);
        l.setPadding(am.M(16.0f), am.M(5.0f), am.M(8.0f), am.M(5.0f));
        n7f.b(l, 0.025f, 1.4f);
        addView(l, b1f.e(-1, -1, ru7.D1));
        int i = jwb.Di;
        Drawable Y = jwb.Y(jwb.r1(0.1f, jwb.w0(i, ewbVar)), 0, 0);
        dxb K = hxb.K(0.1f, i);
        setBackground(Y);
        hxb.j(this, Y, null, K, ewbVar);
        LinearLayout l2 = ku2.l(activity, 1);
        l.addView(l2, b1f.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        l2.addView(linearLayout, b1f.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = jwb.G6;
        hxb.X(textView, i2, ewbVar);
        textView.setTypeface(am.o());
        linearLayout.addView(textView, b1f.p(-2, -2, 0.0f, 16));
        ru7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        hxb.X(textView2, i, ewbVar);
        n7f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(am.M(6.33f), 0, am.M(6.33f), 0);
        ShapeDrawable b0 = jwb.b0(am.M(9.0f), jwb.r1(0.1f, jwb.w0(i, ewbVar)));
        dxb K2 = hxb.K(0.1f, i);
        textView2.setBackground(b0);
        hxb.j(textView2, b0, K2, null, ewbVar);
        textView2.setText(jh6.M0(2131753142, null));
        linearLayout.addView(textView2, b1f.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        hxb.X(textView3, i2, ewbVar);
        textView3.setTypeface(am.o());
        l2.addView(textView3, b1f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        ru7.i(textView3);
        hc6 hc6Var = new hc6(activity, null);
        this.h = hc6Var;
        hc6Var.setTextSize(1, 13.0f);
        hxb.G(hc6Var, jwb.Xc, ewbVar);
        hxb.X(hc6Var, i2, ewbVar);
        l2.addView(hc6Var, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        ru7.i(hc6Var);
        lf0 lf0Var = new lf0(activity);
        this.b = lf0Var;
        lf0Var.setRoundRadius(am.M(4.0f));
        lf0Var.setVisibility(8);
        l.addView(lf0Var, b1f.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(jwb.f0(5, jwb.r1(0.2f, jwb.w0(jwb.W5, ewbVar)), -1));
        n7f.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        hxb.s(imageView, jwb.Ue, ewbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new f20((byte) 1));
        imageView.setVisibility(8);
        l.addView(imageView, b1f.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final hw1 hw1Var, final ca7 ca7Var, wz wzVar, wz wzVar2) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (ca7Var == null) {
            return;
        }
        String str = ca7Var.S0;
        TextView textView = this.d;
        CharSequence m = ay3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = ca7Var.v;
        hc6 hc6Var = this.h;
        CharSequence m2 = ay3.m(charSequence, hc6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = ca7Var.T0;
        TLRPC.MessageMedia messageMedia = ca7Var.a1;
        ImageView imageView = this.c;
        lf0 lf0Var = this.b;
        if (messageMedia != null) {
            lf0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = ca7Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize x = gf4.x(document.thumbs, 48, false, null, false);
                vs5 b = vs5.b(ca7Var.a1.document);
                vs5 c = vs5.c(x, ca7Var.a1.document);
                z = true;
                lf0Var.i(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = gf4.x(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize x3 = gf4.x(ca7Var.a1.photo.sizes, 48, true, x2, false);
                    z = true;
                    lf0Var.i(0, 0L, vs5.i(x2, ca7Var.a1.photo), vs5.i(x3, ca7Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = ca7Var.V0;
            if (photo2 == null) {
                lf0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131744834, null));
                int i = jwb.Di;
                ewb ewbVar = this.a;
                spannableStringBuilder.setSpan(new pr4(i, ewbVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = am.q.x - am.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - am.M(32.0f)) - am.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131744834, null));
                    spannableStringBuilder.setSpan(new pr4(i, ewbVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                hc6Var.setText(m2);
                hc6Var.setOnLinkPressListener(new gc6() { // from class: vp0
                    @Override // gc6
                    public final void a(ClickableSpan clickableSpan) {
                        ca7 ca7Var2 = ca7Var;
                        hw1 hw1Var2 = hw1Var;
                        hw1Var2.Z9(ca7Var2, false, false);
                        if (clickableSpan instanceof URLSpan) {
                            String url = ((URLSpan) clickableSpan).getURL();
                            if (url != null) {
                                url = url.trim();
                            }
                            if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                                hw1Var2.ta(url, true);
                                return;
                            }
                        }
                        clickableSpan.onClick(wp0.this.h);
                    }
                });
                textView2.setOnClickListener(new k1(wzVar, (byte) 17));
                setOnClickListener(new vg((Object) this, (Object) hw1Var, (Object) ca7Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new k1(wzVar2, (byte) 18));
            }
            TLRPC.PhotoSize x4 = gf4.x(photo2.sizes, 48, true, null, true);
            lf0Var.i(0, 0L, vs5.i(x4, ca7Var.V0), vs5.i(gf4.x(ca7Var.V0.sizes, 48, true, x4, false), ca7Var.V0), null, "48_48", "48_48", null);
            lf0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(jh6.M0(2131744834, null));
        int i2 = jwb.Di;
        ewb ewbVar2 = this.a;
        spannableStringBuilder2.setSpan(new pr4(i2, ewbVar2), 0, spannableStringBuilder2.length(), 33);
        spannableStringBuilder2.append((CharSequence) " \u2009");
        spannableStringBuilder2.append(m);
        measureText = textView.getPaint().measureText(spannableStringBuilder2.toString());
        float M2 = am.q.x - am.M(44.660004f);
        TextView textView22 = this.f;
        measureText2 = ((M2 - textView22.getPaint().measureText(textView22.getText().toString())) - am.M(32.0f)) - am.M(!z2 ? 58.0f : 0.0f);
        TextView textView32 = this.e;
        if (measureText <= measureText2) {
        }
        textView.setText(spannableStringBuilder2);
        hc6Var.setText(m2);
        hc6Var.setOnLinkPressListener(new gc6() { // from class: vp0
            @Override // gc6
            public final void a(ClickableSpan clickableSpan) {
                ca7 ca7Var2 = ca7Var;
                hw1 hw1Var2 = hw1Var;
                hw1Var2.Z9(ca7Var2, false, false);
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    if (url != null) {
                        url = url.trim();
                    }
                    if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                        hw1Var2.ta(url, true);
                        return;
                    }
                }
                clickableSpan.onClick(wp0.this.h);
            }
        });
        textView22.setOnClickListener(new k1(wzVar, (byte) 17));
        setOnClickListener(new vg((Object) this, (Object) hw1Var, (Object) ca7Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new k1(wzVar2, (byte) 18));
    }
}
