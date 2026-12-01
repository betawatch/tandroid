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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yo0 extends FrameLayout {
    public final ysb a;
    public final ne0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final t96 h;

    public yo0(Activity activity, ysb ysbVar) {
        super(activity);
        this.a = ysbVar;
        LinearLayout l = of4.l(activity, 0);
        l.setPadding(gl.M(16.0f), gl.M(5.0f), gl.M(8.0f), gl.M(5.0f));
        f4f.b(l, 0.025f, 1.4f);
        addView(l, uxe.e(-1, -1, nr7.D1));
        int i = ctb.Fi;
        Drawable Y = ctb.Y(ctb.p1(0.1f, ctb.v0(i, ysbVar)), 0, 0);
        wtb K = aub.K(0.1f, i);
        setBackground(Y);
        aub.j(this, Y, null, K, ysbVar);
        LinearLayout l2 = of4.l(activity, 1);
        l.addView(l2, uxe.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        l2.addView(linearLayout, uxe.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = ctb.G6;
        aub.X(textView, i2, ysbVar);
        textView.setTypeface(gl.o());
        linearLayout.addView(textView, uxe.p(-2, -2, 0.0f, 16));
        nr7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        aub.X(textView2, i, ysbVar);
        f4f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(gl.M(6.33f), 0, gl.M(6.33f), 0);
        ShapeDrawable b0 = ctb.b0(gl.M(9.0f), ctb.p1(0.1f, ctb.v0(i, ysbVar)));
        wtb K2 = aub.K(0.1f, i);
        textView2.setBackground(b0);
        aub.j(textView2, b0, K2, null, ysbVar);
        textView2.setText(ve6.M0(2131753140, null));
        linearLayout.addView(textView2, uxe.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        aub.X(textView3, i2, ysbVar);
        textView3.setTypeface(gl.o());
        l2.addView(textView3, uxe.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        nr7.i(textView3);
        t96 t96Var = new t96(activity, null);
        this.h = t96Var;
        t96Var.setTextSize(1, 13.0f);
        aub.G(t96Var, ctb.Xc, ysbVar);
        aub.X(t96Var, i2, ysbVar);
        l2.addView(t96Var, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        nr7.i(t96Var);
        ne0 ne0Var = new ne0(activity);
        this.b = ne0Var;
        ne0Var.setRoundRadius(gl.M(4.0f));
        ne0Var.setVisibility(8);
        l.addView(ne0Var, uxe.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(ctb.f0(5, ctb.p1(0.2f, ctb.v0(ctb.W5, ysbVar)), -1));
        f4f.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        aub.s(imageView, ctb.Ue, ysbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new i10((byte) 1));
        imageView.setVisibility(8);
        l.addView(imageView, uxe.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final ov1 ov1Var, final a87 a87Var, yy yyVar, yy yyVar2) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (a87Var == null) {
            return;
        }
        String str = a87Var.S0;
        TextView textView = this.d;
        CharSequence m = zw3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = a87Var.v;
        t96 t96Var = this.h;
        CharSequence m2 = zw3.m(charSequence, t96Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = a87Var.T0;
        TLRPC.MessageMedia messageMedia = a87Var.a1;
        ImageView imageView = this.c;
        ne0 ne0Var = this.b;
        if (messageMedia != null) {
            ne0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = a87Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize x = vd4.x(document.thumbs, 48, false, null, false);
                jq5 b = jq5.b(a87Var.a1.document);
                jq5 c = jq5.c(x, a87Var.a1.document);
                z = true;
                ne0Var.i(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = vd4.x(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize x3 = vd4.x(a87Var.a1.photo.sizes, 48, true, x2, false);
                    z = true;
                    ne0Var.i(0, 0L, jq5.i(x2, a87Var.a1.photo), jq5.i(x3, a87Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = a87Var.V0;
            if (photo2 == null) {
                ne0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ve6.M0(2131744907, null));
                int i = ctb.Fi;
                ysb ysbVar = this.a;
                spannableStringBuilder.setSpan(new hq4(i, ysbVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = gl.q.x - gl.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - gl.M(32.0f)) - gl.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(ve6.M0(2131744907, null));
                    spannableStringBuilder.setSpan(new hq4(i, ysbVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                t96Var.setText(m2);
                t96Var.setOnLinkPressListener(new s96() { // from class: xo0
                    @Override // s96
                    public final void a(ClickableSpan clickableSpan) {
                        a87 a87Var2 = a87Var;
                        ov1 ov1Var2 = ov1Var;
                        ov1Var2.X9(a87Var2, false, false);
                        if (clickableSpan instanceof URLSpan) {
                            String url = ((URLSpan) clickableSpan).getURL();
                            if (url != null) {
                                url = url.trim();
                            }
                            if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                                ov1Var2.ra(url, true);
                                return;
                            }
                        }
                        clickableSpan.onClick(yo0.this.h);
                    }
                });
                textView2.setOnClickListener(new k1(yyVar, (byte) 16));
                setOnClickListener(new bg((Object) this, (Object) ov1Var, (Object) a87Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new k1(yyVar2, (byte) 17));
            }
            TLRPC.PhotoSize x4 = vd4.x(photo2.sizes, 48, true, null, true);
            ne0Var.i(0, 0L, jq5.i(x4, a87Var.V0), jq5.i(vd4.x(a87Var.V0.sizes, 48, true, x4, false), a87Var.V0), null, "48_48", "48_48", null);
            ne0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ve6.M0(2131744907, null));
        int i2 = ctb.Fi;
        ysb ysbVar2 = this.a;
        spannableStringBuilder2.setSpan(new hq4(i2, ysbVar2), 0, spannableStringBuilder2.length(), 33);
        spannableStringBuilder2.append((CharSequence) " \u2009");
        spannableStringBuilder2.append(m);
        measureText = textView.getPaint().measureText(spannableStringBuilder2.toString());
        float M2 = gl.q.x - gl.M(44.660004f);
        TextView textView22 = this.f;
        measureText2 = ((M2 - textView22.getPaint().measureText(textView22.getText().toString())) - gl.M(32.0f)) - gl.M(!z2 ? 58.0f : 0.0f);
        TextView textView32 = this.e;
        if (measureText <= measureText2) {
        }
        textView.setText(spannableStringBuilder2);
        t96Var.setText(m2);
        t96Var.setOnLinkPressListener(new s96() { // from class: xo0
            @Override // s96
            public final void a(ClickableSpan clickableSpan) {
                a87 a87Var2 = a87Var;
                ov1 ov1Var2 = ov1Var;
                ov1Var2.X9(a87Var2, false, false);
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    if (url != null) {
                        url = url.trim();
                    }
                    if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                        ov1Var2.ra(url, true);
                        return;
                    }
                }
                clickableSpan.onClick(yo0.this.h);
            }
        });
        textView22.setOnClickListener(new k1(yyVar, (byte) 16));
        setOnClickListener(new bg((Object) this, (Object) ov1Var, (Object) a87Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new k1(yyVar2, (byte) 17));
    }
}
