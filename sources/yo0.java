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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class yo0 extends FrameLayout {
    public final atb a;
    public final ne0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final t96 h;

    public yo0(Activity activity, atb atbVar) {
        super(activity);
        this.a = atbVar;
        LinearLayout l = nf4.l(activity, 0);
        l.setPadding(gl.M(16.0f), gl.M(5.0f), gl.M(8.0f), gl.M(5.0f));
        g4f.b(l, 0.025f, 1.4f);
        addView(l, vxe.e(-1, -1, or7.D1));
        int i = etb.Fi;
        Drawable Y = etb.Y(etb.p1(0.1f, etb.v0(i, atbVar)), 0, 0);
        ytb K = cub.K(0.1f, i);
        setBackground(Y);
        cub.j(this, Y, null, K, atbVar);
        LinearLayout l2 = nf4.l(activity, 1);
        l.addView(l2, vxe.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        l2.addView(linearLayout, vxe.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = etb.G6;
        cub.X(textView, i2, atbVar);
        textView.setTypeface(gl.o());
        linearLayout.addView(textView, vxe.p(-2, -2, 0.0f, 16));
        or7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        cub.X(textView2, i, atbVar);
        g4f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(gl.M(6.33f), 0, gl.M(6.33f), 0);
        ShapeDrawable b0 = etb.b0(gl.M(9.0f), etb.p1(0.1f, etb.v0(i, atbVar)));
        ytb K2 = cub.K(0.1f, i);
        textView2.setBackground(b0);
        cub.j(textView2, b0, K2, null, atbVar);
        textView2.setText(ue6.M0(2131753140, null));
        linearLayout.addView(textView2, vxe.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        cub.X(textView3, i2, atbVar);
        textView3.setTypeface(gl.o());
        l2.addView(textView3, vxe.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        or7.i(textView3);
        t96 t96Var = new t96(activity, null);
        this.h = t96Var;
        t96Var.setTextSize(1, 13.0f);
        cub.G(t96Var, etb.Xc, atbVar);
        cub.X(t96Var, i2, atbVar);
        l2.addView(t96Var, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        or7.i(t96Var);
        ne0 ne0Var = new ne0(activity);
        this.b = ne0Var;
        ne0Var.setRoundRadius(gl.M(4.0f));
        ne0Var.setVisibility(8);
        l.addView(ne0Var, vxe.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(etb.f0(5, etb.p1(0.2f, etb.v0(etb.W5, atbVar)), -1));
        g4f.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        cub.s(imageView, etb.Ue, atbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new i10((byte) 1));
        imageView.setVisibility(8);
        l.addView(imageView, vxe.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final ov1 ov1Var, final z77 z77Var, yy yyVar, yy yyVar2) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (z77Var == null) {
            return;
        }
        String str = z77Var.S0;
        TextView textView = this.d;
        CharSequence m = yw3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = z77Var.v;
        t96 t96Var = this.h;
        CharSequence m2 = yw3.m(charSequence, t96Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = z77Var.T0;
        TLRPC.MessageMedia messageMedia = z77Var.a1;
        ImageView imageView = this.c;
        ne0 ne0Var = this.b;
        if (messageMedia != null) {
            ne0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = z77Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize x = ud4.x(document.thumbs, 48, false, null, false);
                iq5 b = iq5.b(z77Var.a1.document);
                iq5 c = iq5.c(x, z77Var.a1.document);
                z = true;
                ne0Var.i(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = ud4.x(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize x3 = ud4.x(z77Var.a1.photo.sizes, 48, true, x2, false);
                    z = true;
                    ne0Var.i(0, 0L, iq5.i(x2, z77Var.a1.photo), iq5.i(x3, z77Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = z77Var.V0;
            if (photo2 == null) {
                ne0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131744902, null));
                int i = etb.Fi;
                atb atbVar = this.a;
                spannableStringBuilder.setSpan(new gq4(i, atbVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = gl.q.x - gl.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - gl.M(32.0f)) - gl.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131744902, null));
                    spannableStringBuilder.setSpan(new gq4(i, atbVar), 0, spannableStringBuilder.length(), 33);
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
                        z77 z77Var2 = z77Var;
                        ov1 ov1Var2 = ov1Var;
                        ov1Var2.Y9(z77Var2, false, false);
                        if (clickableSpan instanceof URLSpan) {
                            String url = ((URLSpan) clickableSpan).getURL();
                            if (url != null) {
                                url = url.trim();
                            }
                            if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                                ov1Var2.sa(url, true);
                                return;
                            }
                        }
                        clickableSpan.onClick(yo0.this.h);
                    }
                });
                textView2.setOnClickListener(new k1(yyVar, (byte) 16));
                setOnClickListener(new bg((Object) this, (Object) ov1Var, (Object) z77Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new k1(yyVar2, (byte) 17));
            }
            TLRPC.PhotoSize x4 = ud4.x(photo2.sizes, 48, true, null, true);
            ne0Var.i(0, 0L, iq5.i(x4, z77Var.V0), iq5.i(ud4.x(z77Var.V0.sizes, 48, true, x4, false), z77Var.V0), null, "48_48", "48_48", null);
            ne0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ue6.M0(2131744902, null));
        int i2 = etb.Fi;
        atb atbVar2 = this.a;
        spannableStringBuilder2.setSpan(new gq4(i2, atbVar2), 0, spannableStringBuilder2.length(), 33);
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
                z77 z77Var2 = z77Var;
                ov1 ov1Var2 = ov1Var;
                ov1Var2.Y9(z77Var2, false, false);
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    if (url != null) {
                        url = url.trim();
                    }
                    if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                        ov1Var2.sa(url, true);
                        return;
                    }
                }
                clickableSpan.onClick(yo0.this.h);
            }
        });
        textView22.setOnClickListener(new k1(yyVar, (byte) 16));
        setOnClickListener(new bg((Object) this, (Object) ov1Var, (Object) z77Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new k1(yyVar2, (byte) 17));
    }
}
