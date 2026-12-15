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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wp0 extends FrameLayout {
    public final yxb a;
    public final mf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final fd6 h;

    public wp0(Activity activity, yxb yxbVar) {
        super(activity);
        this.a = yxbVar;
        LinearLayout k = zu2.k(activity, 0);
        k.setPadding(bm.M(16.0f), bm.M(5.0f), bm.M(8.0f), bm.M(5.0f));
        r9f.b(k, 0.025f, 1.4f);
        addView(k, h3f.e(-1, -1, rv7.D1));
        int i = cyb.xi;
        Drawable V = cyb.V(cyb.p1(0.1f, cyb.u0(i, yxbVar)), 0, 0);
        azb K = ezb.K(0.1f, i);
        setBackground(V);
        ezb.j(this, V, null, K, yxbVar);
        LinearLayout k2 = zu2.k(activity, 1);
        k.addView(k2, h3f.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        k2.addView(linearLayout, h3f.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = cyb.A6;
        ezb.X(textView, i2, yxbVar);
        textView.setTypeface(bm.o());
        linearLayout.addView(textView, h3f.p(-2, -2, 0.0f, 16));
        rv7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        ezb.X(textView2, i, yxbVar);
        r9f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(bm.M(6.33f), 0, bm.M(6.33f), 0);
        ShapeDrawable Y = cyb.Y(bm.M(9.0f), cyb.p1(0.1f, cyb.u0(i, yxbVar)));
        azb K2 = ezb.K(0.1f, i);
        textView2.setBackground(Y);
        ezb.j(textView2, Y, K2, null, yxbVar);
        textView2.setText(hi6.M0(2131753142, null));
        linearLayout.addView(textView2, h3f.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        ezb.X(textView3, i2, yxbVar);
        textView3.setTypeface(bm.o());
        k2.addView(textView3, h3f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        rv7.i(textView3);
        fd6 fd6Var = new fd6(activity, null);
        this.h = fd6Var;
        fd6Var.setTextSize(1, 13.0f);
        ezb.G(fd6Var, cyb.Rc, yxbVar);
        ezb.X(fd6Var, i2, yxbVar);
        k2.addView(fd6Var, h3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        rv7.i(fd6Var);
        mf0 mf0Var = new mf0(activity);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(4.0f));
        mf0Var.setVisibility(8);
        k.addView(mf0Var, h3f.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(cyb.c0(5, cyb.p1(0.2f, cyb.u0(cyb.Q5, yxbVar)), -1));
        r9f.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ezb.s(imageView, cyb.Oe, yxbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new f20((byte) 1));
        imageView.setVisibility(8);
        k.addView(imageView, h3f.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final gw1 gw1Var, final ab7 ab7Var, xz xzVar, xz xzVar2) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (ab7Var == null) {
            return;
        }
        String str = ab7Var.S0;
        TextView textView = this.d;
        CharSequence m = qy3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = ab7Var.v;
        fd6 fd6Var = this.h;
        CharSequence m2 = qy3.m(charSequence, fd6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = ab7Var.T0;
        TLRPC.MessageMedia messageMedia = ab7Var.a1;
        ImageView imageView = this.c;
        mf0 mf0Var = this.b;
        if (messageMedia != null) {
            mf0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = ab7Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize x = wf4.x(document.thumbs, 48, false, null, false);
                st5 b = st5.b(ab7Var.a1.document);
                st5 c = st5.c(x, ab7Var.a1.document);
                z = true;
                mf0Var.h(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = wf4.x(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize x3 = wf4.x(ab7Var.a1.photo.sizes, 48, true, x2, false);
                    z = true;
                    mf0Var.h(0, 0L, st5.i(x2, ab7Var.a1.photo), st5.i(x3, ab7Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = ab7Var.V0;
            if (photo2 == null) {
                mf0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hi6.M0(2131744818, null));
                int i = cyb.xi;
                yxb yxbVar = this.a;
                spannableStringBuilder.setSpan(new es4(i, yxbVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = bm.q.x - bm.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - bm.M(32.0f)) - bm.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(hi6.M0(2131744818, null));
                    spannableStringBuilder.setSpan(new es4(i, yxbVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                fd6Var.setText(m2);
                fd6Var.setOnLinkPressListener(new ed6() { // from class: vp0
                    @Override // ed6
                    public final void a(ClickableSpan clickableSpan) {
                        ab7 ab7Var2 = ab7Var;
                        gw1 gw1Var2 = gw1Var;
                        gw1Var2.V9(ab7Var2, false, false);
                        if (clickableSpan instanceof URLSpan) {
                            String url = ((URLSpan) clickableSpan).getURL();
                            if (url != null) {
                                url = url.trim();
                            }
                            if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                                gw1Var2.pa(url, true);
                                return;
                            }
                        }
                        clickableSpan.onClick(wp0.this.h);
                    }
                });
                textView2.setOnClickListener(new k1(xzVar, (byte) 17));
                setOnClickListener(new wg((Object) this, (Object) gw1Var, (Object) ab7Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new k1(xzVar2, (byte) 18));
            }
            TLRPC.PhotoSize x4 = wf4.x(photo2.sizes, 48, true, null, true);
            mf0Var.h(0, 0L, st5.i(x4, ab7Var.V0), st5.i(wf4.x(ab7Var.V0.sizes, 48, true, x4, false), ab7Var.V0), null, "48_48", "48_48", null);
            mf0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(hi6.M0(2131744818, null));
        int i2 = cyb.xi;
        yxb yxbVar2 = this.a;
        spannableStringBuilder2.setSpan(new es4(i2, yxbVar2), 0, spannableStringBuilder2.length(), 33);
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
        fd6Var.setText(m2);
        fd6Var.setOnLinkPressListener(new ed6() { // from class: vp0
            @Override // ed6
            public final void a(ClickableSpan clickableSpan) {
                ab7 ab7Var2 = ab7Var;
                gw1 gw1Var2 = gw1Var;
                gw1Var2.V9(ab7Var2, false, false);
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    if (url != null) {
                        url = url.trim();
                    }
                    if (url != null && (url.startsWith("$") || url.startsWith("#"))) {
                        gw1Var2.pa(url, true);
                        return;
                    }
                }
                clickableSpan.onClick(wp0.this.h);
            }
        });
        textView22.setOnClickListener(new k1(xzVar, (byte) 17));
        setOnClickListener(new wg((Object) this, (Object) gw1Var, (Object) ab7Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new k1(xzVar2, (byte) 18));
    }
}
