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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wp0 extends FrameLayout {
    public final cyb a;
    public final mf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final id6 h;

    public wp0(Activity activity, cyb cybVar) {
        super(activity);
        this.a = cybVar;
        LinearLayout k = zu2.k(activity, 0);
        k.setPadding(bm.M(16.0f), bm.M(5.0f), bm.M(8.0f), bm.M(5.0f));
        v9f.b(k, 0.025f, 1.4f);
        addView(k, l3f.e(-1, -1, uv7.D1));
        int i = gyb.xi;
        Drawable V = gyb.V(gyb.p1(0.1f, gyb.u0(i, cybVar)), 0, 0);
        ezb K = izb.K(0.1f, i);
        setBackground(V);
        izb.j(this, V, null, K, cybVar);
        LinearLayout k2 = zu2.k(activity, 1);
        k.addView(k2, l3f.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        k2.addView(linearLayout, l3f.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = gyb.A6;
        izb.X(textView, i2, cybVar);
        textView.setTypeface(bm.o());
        linearLayout.addView(textView, l3f.p(-2, -2, 0.0f, 16));
        uv7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        izb.X(textView2, i, cybVar);
        v9f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(bm.M(6.33f), 0, bm.M(6.33f), 0);
        ShapeDrawable Y = gyb.Y(bm.M(9.0f), gyb.p1(0.1f, gyb.u0(i, cybVar)));
        ezb K2 = izb.K(0.1f, i);
        textView2.setBackground(Y);
        izb.j(textView2, Y, K2, null, cybVar);
        textView2.setText(ki6.M0(2131753142, null));
        linearLayout.addView(textView2, l3f.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        izb.X(textView3, i2, cybVar);
        textView3.setTypeface(bm.o());
        k2.addView(textView3, l3f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        uv7.i(textView3);
        id6 id6Var = new id6(activity, null);
        this.h = id6Var;
        id6Var.setTextSize(1, 13.0f);
        izb.G(id6Var, gyb.Rc, cybVar);
        izb.X(id6Var, i2, cybVar);
        k2.addView(id6Var, l3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        uv7.i(id6Var);
        mf0 mf0Var = new mf0(activity);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(4.0f));
        mf0Var.setVisibility(8);
        k.addView(mf0Var, l3f.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(gyb.c0(5, gyb.p1(0.2f, gyb.u0(gyb.Q5, cybVar)), -1));
        v9f.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        izb.s(imageView, gyb.Oe, cybVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new f20((byte) 1));
        imageView.setVisibility(8);
        k.addView(imageView, l3f.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final gw1 gw1Var, final db7 db7Var, xz xzVar, xz xzVar2) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (db7Var == null) {
            return;
        }
        String str = db7Var.S0;
        TextView textView = this.d;
        CharSequence m = ry3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = db7Var.v;
        id6 id6Var = this.h;
        CharSequence m2 = ry3.m(charSequence, id6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = db7Var.T0;
        TLRPC.MessageMedia messageMedia = db7Var.a1;
        ImageView imageView = this.c;
        mf0 mf0Var = this.b;
        if (messageMedia != null) {
            mf0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = db7Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize x = xf4.x(document.thumbs, 48, false, null, false);
                vt5 b = vt5.b(db7Var.a1.document);
                vt5 c = vt5.c(x, db7Var.a1.document);
                z = true;
                mf0Var.h(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = xf4.x(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize x3 = xf4.x(db7Var.a1.photo.sizes, 48, true, x2, false);
                    z = true;
                    mf0Var.h(0, 0L, vt5.i(x2, db7Var.a1.photo), vt5.i(x3, db7Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = db7Var.V0;
            if (photo2 == null) {
                mf0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131744818, null));
                int i = gyb.xi;
                cyb cybVar = this.a;
                spannableStringBuilder.setSpan(new fs4(i, cybVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = bm.q.x - bm.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - bm.M(32.0f)) - bm.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131744818, null));
                    spannableStringBuilder.setSpan(new fs4(i, cybVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                id6Var.setText(m2);
                id6Var.setOnLinkPressListener(new hd6() { // from class: vp0
                    @Override // hd6
                    public final void a(ClickableSpan clickableSpan) {
                        db7 db7Var2 = db7Var;
                        gw1 gw1Var2 = gw1Var;
                        gw1Var2.V9(db7Var2, false, false);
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
                setOnClickListener(new wg((Object) this, (Object) gw1Var, (Object) db7Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new k1(xzVar2, (byte) 18));
            }
            TLRPC.PhotoSize x4 = xf4.x(photo2.sizes, 48, true, null, true);
            mf0Var.h(0, 0L, vt5.i(x4, db7Var.V0), vt5.i(xf4.x(db7Var.V0.sizes, 48, true, x4, false), db7Var.V0), null, "48_48", "48_48", null);
            mf0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.M0(2131744818, null));
        int i2 = gyb.xi;
        cyb cybVar2 = this.a;
        spannableStringBuilder2.setSpan(new fs4(i2, cybVar2), 0, spannableStringBuilder2.length(), 33);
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
        id6Var.setText(m2);
        id6Var.setOnLinkPressListener(new hd6() { // from class: vp0
            @Override // hd6
            public final void a(ClickableSpan clickableSpan) {
                db7 db7Var2 = db7Var;
                gw1 gw1Var2 = gw1Var;
                gw1Var2.V9(db7Var2, false, false);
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
        setOnClickListener(new wg((Object) this, (Object) gw1Var, (Object) db7Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new k1(xzVar2, (byte) 18));
    }
}
