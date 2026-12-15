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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wp0 extends FrameLayout {
    public final ayb a;
    public final mf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final gd6 h;

    public wp0(Activity activity, ayb aybVar) {
        super(activity);
        this.a = aybVar;
        LinearLayout k = zu2.k(activity, 0);
        k.setPadding(bm.M(16.0f), bm.M(5.0f), bm.M(8.0f), bm.M(5.0f));
        t9f.b(k, 0.025f, 1.4f);
        addView(k, j3f.e(-1, -1, sv7.D1));
        int i = eyb.xi;
        Drawable V = eyb.V(eyb.p1(0.1f, eyb.u0(i, aybVar)), 0, 0);
        czb K = gzb.K(0.1f, i);
        setBackground(V);
        gzb.j(this, V, null, K, aybVar);
        LinearLayout k2 = zu2.k(activity, 1);
        k.addView(k2, j3f.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        k2.addView(linearLayout, j3f.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = eyb.A6;
        gzb.X(textView, i2, aybVar);
        textView.setTypeface(bm.o());
        linearLayout.addView(textView, j3f.p(-2, -2, 0.0f, 16));
        sv7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        gzb.X(textView2, i, aybVar);
        t9f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(bm.M(6.33f), 0, bm.M(6.33f), 0);
        ShapeDrawable Y = eyb.Y(bm.M(9.0f), eyb.p1(0.1f, eyb.u0(i, aybVar)));
        czb K2 = gzb.K(0.1f, i);
        textView2.setBackground(Y);
        gzb.j(textView2, Y, K2, null, aybVar);
        textView2.setText(ii6.M0(2131753142, null));
        linearLayout.addView(textView2, j3f.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        gzb.X(textView3, i2, aybVar);
        textView3.setTypeface(bm.o());
        k2.addView(textView3, j3f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        sv7.i(textView3);
        gd6 gd6Var = new gd6(activity, null);
        this.h = gd6Var;
        gd6Var.setTextSize(1, 13.0f);
        gzb.G(gd6Var, eyb.Rc, aybVar);
        gzb.X(gd6Var, i2, aybVar);
        k2.addView(gd6Var, j3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        sv7.i(gd6Var);
        mf0 mf0Var = new mf0(activity);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(4.0f));
        mf0Var.setVisibility(8);
        k.addView(mf0Var, j3f.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(eyb.c0(5, eyb.p1(0.2f, eyb.u0(eyb.Q5, aybVar)), -1));
        t9f.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        gzb.s(imageView, eyb.Oe, aybVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new f20((byte) 1));
        imageView.setVisibility(8);
        k.addView(imageView, j3f.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final gw1 gw1Var, final bb7 bb7Var, xz xzVar, xz xzVar2) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (bb7Var == null) {
            return;
        }
        String str = bb7Var.S0;
        TextView textView = this.d;
        CharSequence m = ry3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = bb7Var.v;
        gd6 gd6Var = this.h;
        CharSequence m2 = ry3.m(charSequence, gd6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = bb7Var.T0;
        TLRPC.MessageMedia messageMedia = bb7Var.a1;
        ImageView imageView = this.c;
        mf0 mf0Var = this.b;
        if (messageMedia != null) {
            mf0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = bb7Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize x = xf4.x(document.thumbs, 48, false, null, false);
                tt5 b = tt5.b(bb7Var.a1.document);
                tt5 c = tt5.c(x, bb7Var.a1.document);
                z = true;
                mf0Var.h(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = xf4.x(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize x3 = xf4.x(bb7Var.a1.photo.sizes, 48, true, x2, false);
                    z = true;
                    mf0Var.h(0, 0L, tt5.i(x2, bb7Var.a1.photo), tt5.i(x3, bb7Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = bb7Var.V0;
            if (photo2 == null) {
                mf0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131744818, null));
                int i = eyb.xi;
                ayb aybVar = this.a;
                spannableStringBuilder.setSpan(new fs4(i, aybVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = bm.q.x - bm.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - bm.M(32.0f)) - bm.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131744818, null));
                    spannableStringBuilder.setSpan(new fs4(i, aybVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                gd6Var.setText(m2);
                gd6Var.setOnLinkPressListener(new fd6() { // from class: vp0
                    @Override // fd6
                    public final void a(ClickableSpan clickableSpan) {
                        bb7 bb7Var2 = bb7Var;
                        gw1 gw1Var2 = gw1Var;
                        gw1Var2.V9(bb7Var2, false, false);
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
                setOnClickListener(new wg((Object) this, (Object) gw1Var, (Object) bb7Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new k1(xzVar2, (byte) 18));
            }
            TLRPC.PhotoSize x4 = xf4.x(photo2.sizes, 48, true, null, true);
            mf0Var.h(0, 0L, tt5.i(x4, bb7Var.V0), tt5.i(xf4.x(bb7Var.V0.sizes, 48, true, x4, false), bb7Var.V0), null, "48_48", "48_48", null);
            mf0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ii6.M0(2131744818, null));
        int i2 = eyb.xi;
        ayb aybVar2 = this.a;
        spannableStringBuilder2.setSpan(new fs4(i2, aybVar2), 0, spannableStringBuilder2.length(), 33);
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
        gd6Var.setText(m2);
        gd6Var.setOnLinkPressListener(new fd6() { // from class: vp0
            @Override // fd6
            public final void a(ClickableSpan clickableSpan) {
                bb7 bb7Var2 = bb7Var;
                gw1 gw1Var2 = gw1Var;
                gw1Var2.V9(bb7Var2, false, false);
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
        setOnClickListener(new wg((Object) this, (Object) gw1Var, (Object) bb7Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new k1(xzVar2, (byte) 18));
    }
}
