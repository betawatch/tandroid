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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wp0 extends FrameLayout {
    public final rxb a;
    public final mf0 b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final dd6 h;

    public wp0(Activity activity, rxb rxbVar) {
        super(activity);
        this.a = rxbVar;
        LinearLayout k = zu2.k(activity, 0);
        k.setPadding(bm.M(16.0f), bm.M(5.0f), bm.M(8.0f), bm.M(5.0f));
        h9f.b(k, 0.025f, 1.4f);
        addView(k, x2f.e(-1, -1, ov7.D1));
        int i = vxb.xi;
        Drawable V = vxb.V(vxb.p1(0.1f, vxb.u0(i, rxbVar)), 0, 0);
        tyb K = xyb.K(0.1f, i);
        setBackground(V);
        xyb.j(this, V, null, K, rxbVar);
        LinearLayout k2 = zu2.k(activity, 1);
        k.addView(k2, x2f.p(-1, -2, 1.0f, 3));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        k2.addView(linearLayout, x2f.q(-1, -2, 0.0f, 51, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i2 = vxb.A6;
        xyb.X(textView, i2, rxbVar);
        textView.setTypeface(bm.o());
        linearLayout.addView(textView, x2f.p(-2, -2, 0.0f, 16));
        ov7.i(textView);
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(1, 11.0f);
        xyb.X(textView2, i, rxbVar);
        h9f.b(textView2, 0.1f, 1.5f);
        textView2.setPadding(bm.M(6.33f), 0, bm.M(6.33f), 0);
        ShapeDrawable Y = vxb.Y(bm.M(9.0f), vxb.p1(0.1f, vxb.u0(i, rxbVar)));
        tyb K2 = xyb.K(0.1f, i);
        textView2.setBackground(Y);
        xyb.j(textView2, Y, K2, null, rxbVar);
        textView2.setText(fi6.M0(2131753142, null));
        linearLayout.addView(textView2, x2f.q(-2, 17, 0.0f, 19, 5, 1, 0, 0));
        TextView textView3 = new TextView(activity);
        this.e = textView3;
        textView3.setVisibility(8);
        textView3.setTextSize(1, 14.0f);
        xyb.X(textView3, i2, rxbVar);
        textView3.setTypeface(bm.o());
        k2.addView(textView3, x2f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        ov7.i(textView3);
        dd6 dd6Var = new dd6(activity, null);
        this.h = dd6Var;
        dd6Var.setTextSize(1, 13.0f);
        xyb.G(dd6Var, vxb.Rc, rxbVar);
        xyb.X(dd6Var, i2, rxbVar);
        k2.addView(dd6Var, x2f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        ov7.i(dd6Var);
        mf0 mf0Var = new mf0(activity);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(4.0f));
        mf0Var.setVisibility(8);
        k.addView(mf0Var, x2f.t(48, 48, 53, 10, 0, 2, 2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setBackground(vxb.c0(5, vxb.p1(0.2f, vxb.u0(vxb.Q5, rxbVar)), -1));
        h9f.a(imageView);
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        xyb.s(imageView, vxb.Oe, rxbVar, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new f20((byte) 1));
        imageView.setVisibility(8);
        k.addView(imageView, x2f.t(32, 32, 53, 10, 3, 0, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final gw1 gw1Var, final xa7 xa7Var, xz xzVar, xz xzVar2) {
        boolean z;
        boolean z2;
        float measureText;
        float measureText2;
        if (xa7Var == null) {
            return;
        }
        String str = xa7Var.S0;
        TextView textView = this.d;
        CharSequence m = oy3.m(str, textView.getPaint().getFontMetricsInt(), false, null, 0);
        CharSequence charSequence = xa7Var.v;
        dd6 dd6Var = this.h;
        CharSequence m2 = oy3.m(charSequence, dd6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String str2 = xa7Var.T0;
        TLRPC.MessageMedia messageMedia = xa7Var.a1;
        ImageView imageView = this.c;
        mf0 mf0Var = this.b;
        if (messageMedia != null) {
            mf0Var.setVisibility(0);
            imageView.setVisibility(8);
            TLRPC.MessageMedia messageMedia2 = xa7Var.a1;
            TLRPC.Document document = messageMedia2.document;
            if (document != null) {
                TLRPC.PhotoSize x = uf4.x(document.thumbs, 48, false, null, false);
                qt5 b = qt5.b(xa7Var.a1.document);
                qt5 c = qt5.c(x, xa7Var.a1.document);
                z = true;
                mf0Var.h(0, 0L, b, c, null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia2.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = uf4.x(photo.sizes, 48, true, null, true);
                    TLRPC.PhotoSize x3 = uf4.x(xa7Var.a1.photo.sizes, 48, true, x2, false);
                    z = true;
                    mf0Var.h(0, 0L, qt5.i(x2, xa7Var.a1.photo), qt5.i(x3, xa7Var.a1.photo), null, "48_48", "48_48", null);
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
            TLRPC.Photo photo2 = xa7Var.V0;
            if (photo2 == null) {
                mf0Var.setVisibility(8);
                imageView.setVisibility(0);
                z2 = false;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi6.M0(2131744818, null));
                int i = vxb.xi;
                rxb rxbVar = this.a;
                spannableStringBuilder.setSpan(new cs4(i, rxbVar), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " \u2009");
                spannableStringBuilder.append(m);
                measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
                float M = bm.q.x - bm.M(44.660004f);
                TextView textView2 = this.f;
                measureText2 = ((M - textView2.getPaint().measureText(textView2.getText().toString())) - bm.M(32.0f)) - bm.M(!z2 ? 58.0f : 0.0f);
                TextView textView3 = this.e;
                if (measureText <= measureText2) {
                    spannableStringBuilder = new SpannableStringBuilder(fi6.M0(2131744818, null));
                    spannableStringBuilder.setSpan(new cs4(i, rxbVar), 0, spannableStringBuilder.length(), 33);
                    textView3.setVisibility(0);
                    textView3.setText(m);
                } else {
                    textView3.setVisibility(8);
                }
                textView.setText(spannableStringBuilder);
                dd6Var.setText(m2);
                dd6Var.setOnLinkPressListener(new cd6() { // from class: vp0
                    @Override // cd6
                    public final void a(ClickableSpan clickableSpan) {
                        xa7 xa7Var2 = xa7Var;
                        gw1 gw1Var2 = gw1Var;
                        gw1Var2.V9(xa7Var2, false, false);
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
                setOnClickListener(new wg((Object) this, (Object) gw1Var, (Object) xa7Var, (Object) str2, (byte) 4));
                imageView.setOnClickListener(new k1(xzVar2, (byte) 18));
            }
            TLRPC.PhotoSize x4 = uf4.x(photo2.sizes, 48, true, null, true);
            mf0Var.h(0, 0L, qt5.i(x4, xa7Var.V0), qt5.i(uf4.x(xa7Var.V0.sizes, 48, true, x4, false), xa7Var.V0), null, "48_48", "48_48", null);
            mf0Var.setVisibility(0);
            imageView.setVisibility(8);
        }
        z2 = z;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fi6.M0(2131744818, null));
        int i2 = vxb.xi;
        rxb rxbVar2 = this.a;
        spannableStringBuilder2.setSpan(new cs4(i2, rxbVar2), 0, spannableStringBuilder2.length(), 33);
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
        dd6Var.setText(m2);
        dd6Var.setOnLinkPressListener(new cd6() { // from class: vp0
            @Override // cd6
            public final void a(ClickableSpan clickableSpan) {
                xa7 xa7Var2 = xa7Var;
                gw1 gw1Var2 = gw1Var;
                gw1Var2.V9(xa7Var2, false, false);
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
        setOnClickListener(new wg((Object) this, (Object) gw1Var, (Object) xa7Var, (Object) str2, (byte) 4));
        imageView.setOnClickListener(new k1(xzVar2, (byte) 18));
    }
}
