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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yp0 extends FrameLayout {
    public final ave a;
    public final vf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final x76 h;

    public yp0(Activity activity, ave aveVar) {
        super(activity);
        this.a = aveVar;
        LinearLayout n = vd4.n(activity, 0);
        n.setPadding(pm.M(16.0f), pm.M(5.0f), pm.M(8.0f), pm.M(5.0f));
        bai.b(n, 0.025f, 1.4f);
        addView(n, f2i.e(-1, -1, jq7.D1));
        int i = eve.xi;
        Drawable W = eve.W(eve.q1(0.1f, eve.u0(i, aveVar)), 0, 0);
        bwe K = fwe.K(0.1f, i);
        setBackground(W);
        fwe.j(this, W, null, K, aveVar);
        LinearLayout n2 = vd4.n(activity, 1);
        n.addView(n2, f2i.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        n2.addView(linearLayout, f2i.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = eve.A6;
        fwe.X(textView, i2, aveVar);
        textView.setTypeface(pm.o());
        linearLayout.addView(textView, f2i.p(-2, -2, 0.0f, 16));
        jq7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        fwe.X(textView2, i, aveVar);
        bai.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(pm.M(6.33f), 0, pm.M(6.33f), 0);
        ShapeDrawable Z = eve.Z(pm.M(9.0f), eve.q1(0.1f, eve.u0(i, aveVar)));
        bwe K2 = fwe.K(0.1f, i);
        textView2.setBackground(Z);
        fwe.j(textView2, Z, K2, null, aveVar);
        textView2.setText(md6.M0(2131753110, null));
        linearLayout.addView(textView2, f2i.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        fwe.X(textView3, i2, aveVar);
        textView3.setTypeface(pm.o());
        n2.addView(textView3, f2i.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        jq7.i(textView3);
        x76 x76Var = new x76(activity, null);
        this.h = x76Var;
        x76Var.setTextSize(1, 13.0f);
        fwe.G(x76Var, eve.Rc, aveVar);
        fwe.X(x76Var, i2, aveVar);
        n2.addView(x76Var, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        jq7.i(x76Var);
        vf0 vf0Var = new vf0(activity);
        this.b = vf0Var;
        vf0Var.setRoundRadius(pm.M(4.0f));
        vf0Var.setVisibility(8);
        n.addView(vf0Var, f2i.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(eve.d0(5, eve.q1(0.2f, eve.u0(eve.Q5, aveVar)), -1));
        bai.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        fwe.s(imageView, eve.Oe, aveVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new t20((byte) 1));
        imageView.setVisibility(8);
        n.addView(imageView, f2i.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final ku1 ku1Var, final n57 n57Var, h00 h00Var, hm1 hm1Var) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (n57Var == null) {
            return;
        }
        String str = n57Var.S0;
        TextView textView = this.d;
        CharSequence m = lw3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = n57Var.v;
        x76 x76Var = this.h;
        CharSequence m2 = lw3.m(charSequence, x76Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = n57Var.T0;
        fec fecVar = n57Var.a1;
        ImageView imageView = this.c;
        vf0 vf0Var = this.b;
        if (fecVar != null) {
            vf0Var.setVisibility(0);
            imageView.setVisibility(8);
            fec fecVar2 = n57Var.a1;
            dsb dsbVar = fecVar2.document;
            if (dsbVar != null) {
                qnc y = sc4.y(dsbVar.thumbs, 48, false, null, false);
                vo5 b = vo5.b(n57Var.a1.document);
                vo5 c = vo5.c(y, n57Var.a1.document);
                z = true;
                vf0Var.i(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = fecVar2.photo;
                if (photo != null) {
                    qnc y2 = sc4.y(photo.sizes, 48, true, null, true);
                    qnc y3 = sc4.y(n57Var.a1.photo.sizes, 48, true, y2, false);
                    z = true;
                    vf0Var.i(0, 0L, vo5.h(y2, n57Var.a1.photo), vo5.h(y3, n57Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = n57Var.V0;
            if (photo2 == null) {
                vf0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131744675, null));
                int i = eve.xi;
                ave aveVar = this.a;
                spannableStringBuilder.setSpan(new to4(i, aveVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = pm.q.x - pm.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - pm.M(32.0f)) - pm.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131744675, null));
                    spannableStringBuilder.setSpan(new to4(i, aveVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                x76Var.setText(m2);
                x76Var.setOnLinkPressListener(new w76() { // from class: xp0
                    @Override // w76
                    public final void a(ClickableSpan clickableSpan) {
                        n57 n57Var2 = n57Var;
                        ku1 ku1Var2 = ku1Var;
                        ku1Var2.ja(n57Var2, false, false);
                        if (clickableSpan instanceof URLSpan) {
                            String url = ((URLSpan) clickableSpan).getURL();
                            if (url != null) {
                                url = url.trim();
                            }
                            if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                                ku1Var2.Da(url, true);
                                return;
                            }
                        }
                        clickableSpan.onClick(yp0.this.h);
                    }
                });
                textView2.setOnClickListener(new j1(h00Var, (byte) 18));
                setOnClickListener(new xh((Object) this, (Object) ku1Var, (Object) n57Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new j1(hm1Var, (byte) 19));
            }
            qnc y4 = sc4.y(photo2.sizes, 48, true, null, true);
            vf0Var.i(0, 0L, vo5.h(y4, n57Var.V0), vo5.h(sc4.y(n57Var.V0.sizes, 48, true, y4, false), n57Var.V0), null, "48_48", "48_48", null);
            vf0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(md6.M0(2131744675, null));
        int i2 = eve.xi;
        ave aveVar2 = this.a;
        spannableStringBuilder2.setSpan(new to4(i2, aveVar2), 0, spannableStringBuilder2.length(), 33);
        spannableStringBuilder2.append((CharSequence) " \u2009");
        spannableStringBuilder2.append(m);
        measureText = textView.getPaint().measureText(spannableStringBuilder2.toString());
        float M2 = pm.q.x - pm.M(44.660004f);
        TextView textView22 = this.f;
        measureText2 = ((M2 - textView22.getPaint().measureText(textView22.getText().toString())) - pm.M(32.0f)) - pm.M(!z2 ? 58.0f : 0.0f);
        TextView textView32 = this.e;
        if (measureText <= measureText2) {
        }
        textView.setText(spannableStringBuilder2);
        x76Var.setText(m2);
        x76Var.setOnLinkPressListener(new w76() { // from class: xp0
            @Override // w76
            public final void a(ClickableSpan clickableSpan) {
                n57 n57Var2 = n57Var;
                ku1 ku1Var2 = ku1Var;
                ku1Var2.ja(n57Var2, false, false);
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    if (url != null) {
                        url = url.trim();
                    }
                    if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                        ku1Var2.Da(url, true);
                        return;
                    }
                }
                clickableSpan.onClick(yp0.this.h);
            }
        });
        textView22.setOnClickListener(new j1(h00Var, (byte) 18));
        setOnClickListener(new xh((Object) this, (Object) ku1Var, (Object) n57Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new j1(hm1Var, (byte) 19));
    }
}
