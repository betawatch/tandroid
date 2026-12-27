// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xp5 extends e11 {
    public final /* synthetic */ byte R1 = 0;
    public final LinearLayout S1;
    public kce T1;

    public xp5(Activity activity, bqd bqdVar, wz9 wz9Var) {
        super((Context) activity, (e) null, false, false, bqdVar);
        D();
        this.t1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i = fqd.xi;
        paint.setColor(fqd.u0(i, bqdVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.S1 = linearLayout;
        linearLayout.setPadding(an.M(6.0f) + this.v0, 0, an.M(6.0f) + this.v0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ti9 ti9Var = new ti9(getContext());
        ti9Var.setScaleType(ImageView.ScaleType.CENTER);
        ti9Var.setImageResource(R.drawable.large_ads_info);
        ti9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable I = fqd.I(an.M(80.0f), fqd.u0(i, bqdVar));
        drd M = hrd.M(i);
        ti9Var.setBackground(I);
        hrd.j(ti9Var, I, M, null, bqdVar);
        frameLayout.addView(ti9Var, hyg.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, hyg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(oo6.M0(2131745387, null));
        textView.setTypeface(an.o());
        int i2 = fqd.A6;
        hrd.X(textView, i2, bqdVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, hyg.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(oo6.M0(2131745388, null));
        hrd.X(textView2, i2, bqdVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, hyg.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new l69(this, activity, R.drawable.menu_privacy, oo6.M0(2131745395, null), (CharSequence) oo6.M0(2131745396, null)), hyg.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = aee.h(this.a).p();
        linearLayout.addView(new l69(this, activity, R.drawable.menu_feature_noads, oo6.M0(2131745392, null), (CharSequence) an.I2(an.S2(oo6.M0(p ? 2131745393 : 2131745394, null), -1, 0, new k47((Object) this, p, (Object) wz9Var, (byte) 23), null), true)), hyg.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        hrd.h(fqd.X6, bqdVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(an.M(24.0f), an.M(20.0f), an.M(24.0f), an.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(oo6.M0(2131745389, null));
        textView3.setTypeface(an.o());
        hrd.X(textView3, i2, bqdVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, hyg.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder L2 = an.L2(an.X2(oo6.M0(2131745390, null)), an.I2(an.S2(oo6.M0(2131745391, null), -1, 0, new bx9(this, (byte) 18), null), true), "%1$s");
        nj6 nj6Var = new nj6(activity, null);
        nj6Var.setText(L2);
        hrd.X(nj6Var, i2, bqdVar);
        hrd.G(nj6Var, fqd.Rc, bqdVar);
        nj6Var.setTextSize(1, 14.0f);
        nj6Var.setGravity(1);
        nj6Var.setLineSpacing(an.M(2.0f), 1.0f);
        linearLayout.addView(nj6Var, hyg.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        hrd.X(textView4, fqd.Bi, bqdVar);
        textView4.setTypeface(an.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(oo6.M0(2131745386, null));
        f3a e = xpd.e(fqd.u0(i, bqdVar), 24.0f);
        drd M2 = hrd.M(i);
        drd e2 = hrd.e(i);
        textView4.setBackground(e);
        hrd.j(textView4, e, M2, e2, bqdVar);
        textView4.setOnClickListener(new py8(this, (byte) 20));
        linearLayout.addView(textView4, hyg.t(-1, 48, 0, 14, 22, 14, 14));
        this.T1.O(false);
    }

    public static n79 U0(Activity activity, TLObject tLObject, int i) {
        n79 n79Var = new n79(activity);
        n79Var.setRoundRadius(i / 2);
        je0 je0Var = new je0((bqd) null);
        je0Var.k(tLObject);
        n79Var.setImageDrawable(je0Var);
        n79Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return n79Var;
    }

    public static xp5 V0(Context context, e eVar, bqd bqdVar, x0 x0Var) {
        xp5 xp5Var = new xp5(context, bqdVar, x0Var);
        if (eVar == null) {
            xp5Var.show();
            return xp5Var;
        }
        if (eVar.getParentActivity() != null) {
            eVar.showDialog(xp5Var);
        }
        return xp5Var;
    }

    public static void W0(qx1 qx1Var, bqd bqdVar, Context context) {
        V0(context, qx1Var, bqdVar, null);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        switch (this.R1) {
            case 0:
                kce kceVar = new kce(this.m1, getContext(), this.a, 0, true, new i35((Object) this, (byte) 10), this.K0);
                this.T1 = kceVar;
                kceVar.r = false;
                return kceVar;
            case 1:
                kce kceVar2 = new kce(pn9Var, getContext(), this.a, 0, true, new hy8(this, (byte) 12), this.K0);
                this.T1 = kceVar2;
                return kceVar2;
            case 2:
                kce kceVar3 = new kce(pn9Var, getContext(), this.a, 0, true, new hy8(this, (byte) 17), this.K0);
                this.T1 = kceVar3;
                return kceVar3;
            default:
                je4 je4Var = new je4(pn9Var, getContext(), this.a, 0, true, new gc2(this, (byte) 28), this.K0, (byte) 0);
                this.T1 = je4Var;
                return je4Var;
        }
    }

    @Override // e11
    public final CharSequence F0() {
        switch (this.R1) {
            case 0:
                return "";
            case 1:
                return oo6.M0(2131754939, null);
            case 2:
                return oo6.M0(2131754939, null);
            default:
                return oo6.M0(2131750783, null);
        }
    }

    public xp5(Context context) {
        super(context, (e) null, false, false, (bqd) null);
        this.t1 = 0.1f;
        D();
        pn9 pn9Var = this.m1;
        int i = this.v0;
        pn9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        dhb dhbVar = new dhb(context, 70, 0);
        frameLayout.addView(dhbVar, hyg.c(-1.0f, -1));
        j25 j25Var = new j25(context, 1, 2);
        z15 z15Var = j25Var.b;
        z15Var.z = fqd.Ok;
        z15Var.A = fqd.Pk;
        z15Var.b();
        j25Var.setStarParticlesView(dhbVar);
        frameLayout.addView(j25Var, hyg.d(q28.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        j25Var.setPaused(false);
        linearLayout.addView(frameLayout, hyg.c(150.0f, -1));
        TextView textView = new TextView(context);
        rw2.t(textView, 1, 20.0f);
        int i2 = fqd.d5;
        hrd.X(textView, i2, this.K0);
        dd9.p(textView, 17, null, 2131750783);
        TextView l = dd9.l(linearLayout, textView, hyg.t(-2, -2, 1, 0, 2, 0, 0), context);
        l.setTextSize(1, 14.0f);
        hrd.X(l, i2, this.K0);
        dd9.p(l, 17, null, 2131750782);
        linearLayout.addView(l, hyg.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        y71 y71Var = new y71(this.K0, context, true);
        y71Var.i(oo6.M0(2131750792, null), false, true);
        y71Var.setOnClickListener(new ok3(this, (byte) 11));
        frameLayout2.addView(y71Var, hyg.d(-1, 48.0f, q28.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.v0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        hrd.h(fqd.b5, null, frameLayout2);
        this.b.addView(frameLayout2, hyg.e(-1, -2, 87));
        ((je4) this.T1).O(false);
    }

    public xp5(Activity activity, bqd bqdVar, TLRPC.User user, TLObject tLObject, lh2 lh2Var) {
        super(activity, null, false, false, 1, bqdVar);
        D();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        n79 U0 = U0(activity, user, an.M(60.0f));
        n79 U02 = U0(activity, tLObject, an.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.msg_arrow_avatar);
        hrd.s(imageView, fqd.t6, bqdVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(U0, hyg.o(60, 60));
        linearLayout2.addView(imageView, hyg.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(U02, hyg.o(60, 60));
        frameLayout.addView(linearLayout2, hyg.e(-2, -2, 17));
        linearLayout.addView(frameLayout, hyg.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        textView.setText(oo6.M0(2131749011, null));
        textView.setTextSize(1, 20.0f);
        int i = fqd.A6;
        hrd.X(textView, i, bqdVar);
        linearLayout.addView(textView, hyg.t(-1, -2, 17, 20, 0, 20, 6));
        String t = cm3.t(user);
        String t2 = cm3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        dd9.q(null, null, 2131749012, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        hrd.X(textView2, i, bqdVar);
        textView2.setLineSpacing(an.M(2.66f), 1.0f);
        linearLayout.addView(textView2, hyg.t(-1, -2, 17, 24, 0, 24, 29));
        y71 y71Var = new y71(bqdVar, activity, true);
        y71Var.f();
        y71Var.i(oo6.a0(null, null, 2131749010, t2), false, true);
        y71Var.setOnClickListener(new pk3(this, lh2Var, (byte) 29));
        linearLayout.addView(y71Var, hyg.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        y71 y71Var2 = new y71(bqdVar, activity, true);
        y71Var2.f();
        y71Var2.e();
        y71Var2.i(oo6.a0(null, null, 2131749013, t), false, true);
        y71Var2.setOnClickListener(new s75(this, (byte) 13));
        linearLayout.addView(y71Var2, hyg.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        pn9 pn9Var = this.m1;
        int i2 = this.v0;
        pn9Var.setPadding(i2, 0, i2, 0);
        this.T1.O(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp5(Context context, bqd bqdVar, x0 x0Var) {
        super(context, (e) null, false, false, bqdVar);
        bqd bqdVar2;
        final byte b = 1;
        D();
        this.t1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        final byte b2 = 0;
        linearLayout.setPadding(an.M(6.0f) + this.v0, 0, an.M(6.0f) + this.v0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new xg6(context, context), hyg.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_close_white);
        hrd.s(imageView, fqd.g6, null, PorterDuff.Mode.SRC_IN);
        int i = fqd.c6;
        imageView.setBackground(fqd.d0(fqd.u0(i, bqdVar), 1, -1));
        imageView.setContentDescription(oo6.M0(2131751964, null));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: yu9
            public final /* synthetic */ xp5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                xp5 xp5Var = this.b;
                switch (b3) {
                    case 0:
                        xp5Var.dismiss();
                        break;
                    default:
                        xp5Var.dismiss();
                        f31.u(xp5Var.getContext(), oo6.M0(2131746182, null));
                        break;
                }
            }
        });
        frameLayout.addView(imageView, hyg.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (x0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
            imageView2.setContentDescription(oo6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            hrd.s(imageView2, fqd.l5, null, PorterDuff.Mode.SRC_ATOP);
            f3a d0 = fqd.d0(fqd.v0(null, i, false), 1, -1);
            drd M = hrd.M(i);
            imageView2.setBackground(d0);
            hrd.j(imageView2, d0, null, M, null);
            bqdVar2 = bqdVar;
            imageView2.setOnClickListener(new wh((Object) this, (Object) x0Var, (Object) bqdVar, (Object) imageView2, (byte) 17));
            frameLayout.addView(imageView2, hyg.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            bqdVar2 = bqdVar;
        }
        linearLayout.addView(frameLayout, hyg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, q28.q1));
        TextView textView = new TextView(context);
        textView.setText(oo6.M0(2131754335, null));
        textView.setTypeface(an.o());
        hrd.X(textView, fqd.A6, bqdVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, hyg.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = oo6.M0(2131754337, null);
        int i2 = fqd.k6;
        linearLayout.addView(new l69(this, context, R.drawable.ads_info_lock, oo6.M0(2131754336, null), an.S2(M0, i2, 0, new Runnable(this) { // from class: zu9
            public final /* synthetic */ xp5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                xp5 xp5Var = this.b;
                switch (b3) {
                    case 0:
                        xp5Var.dismiss();
                        f31.u(xp5Var.getContext(), oo6.M0(2131746347, null));
                        break;
                    default:
                        xp5Var.dismiss();
                        f31.u(xp5Var.getContext(), oo6.M0(2131746182, null));
                        break;
                }
            }
        }, null)), hyg.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new l69(this, context, R.drawable.ads_info_target, oo6.M0(2131754338, null), oo6.M0(2131754339, null)), hyg.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new l69(this, context, R.drawable.ads_info_rocket, oo6.M0(2131754340, null), an.S2(oo6.M0(2131754341, null), i2, 0, new Runnable(this) { // from class: zu9
            public final /* synthetic */ xp5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                xp5 xp5Var = this.b;
                switch (b3) {
                    case 0:
                        xp5Var.dismiss();
                        f31.u(xp5Var.getContext(), oo6.M0(2131746347, null));
                        break;
                    default:
                        xp5Var.dismiss();
                        f31.u(xp5Var.getContext(), oo6.M0(2131746182, null));
                        break;
                }
            }
        }, null)), hyg.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        av9 av9Var = new av9(context, bqdVar2, fArr);
        y71 g = uwb.g(24, bqdVar2, context, true);
        g.i(oo6.M0(2131754342, null), false, true);
        g.setOnClickListener(new View.OnClickListener(this) { // from class: yu9
            public final /* synthetic */ xp5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                xp5 xp5Var = this.b;
                switch (b3) {
                    case 0:
                        xp5Var.dismiss();
                        break;
                    default:
                        xp5Var.dismiss();
                        f31.u(xp5Var.getContext(), oo6.M0(2131746182, null));
                        break;
                }
            }
        });
        av9Var.addView(g, hyg.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i3 = this.v0;
        av9Var.setPadding(i3, 0, i3, 0);
        this.b.addView(av9Var, hyg.e(-1, 84, 87));
        pn9 pn9Var = this.m1;
        pn9Var.setPadding(pn9Var.getPaddingLeft(), this.m1.getPaddingTop(), this.m1.getPaddingRight(), an.M(76.0f));
        this.m1.setClipToPadding(false);
        dg9 dg9Var = new dg9((Object) this, (Object) fArr, (Object) av9Var, (byte) 6);
        this.m1.l(new nj7(dg9Var, (byte) 18));
        this.m1.addOnLayoutChangeListener(new on1(dg9Var, (byte) 8));
        this.T1.O(false);
    }
}
