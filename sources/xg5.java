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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xg5 extends zy0 {
    public final /* synthetic */ byte O1 = 2;
    public final LinearLayout P1;
    public oec Q1;

    public xg5(Activity activity, ysb ysbVar, iq9 iq9Var) {
        super(activity, null, false, false, ysbVar);
        G();
        this.q1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i = ctb.Fi;
        paint.setColor(ctb.v0(i, ysbVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setPadding(gl.M(6.0f) + this.s0, 0, gl.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        u69 u69Var = new u69(getContext());
        u69Var.setScaleType(ImageView.ScaleType.CENTER);
        u69Var.setImageResource(R.drawable.large_ads_info);
        u69Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable K = ctb.K(gl.M(80.0f), ctb.v0(i, ysbVar));
        wtb M = aub.M(i);
        u69Var.setBackground(K);
        aub.j(u69Var, K, M, null, ysbVar);
        frameLayout.addView(u69Var, uxe.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(ve6.M0(2131745545, null));
        textView.setTypeface(gl.o());
        int i2 = ctb.G6;
        aub.X(textView, i2, ysbVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, uxe.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(ve6.M0(2131745546, null));
        aub.X(textView2, i2, ysbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, uxe.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new aw8(this, activity, R.drawable.menu_privacy, ve6.M0(2131745553, null), (CharSequence) ve6.M0(2131745554, null)), uxe.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = bgc.h(this.a).p();
        linearLayout.addView(new aw8(this, activity, R.drawable.menu_feature_noads, ve6.M0(2131745550, null), (CharSequence) gl.E2(gl.O2(ve6.M0(p ? 2131745551 : 2131745552, null), -1, 0, new zu6((Object) this, p, (Object) iq9Var, (byte) 21), null), true)), uxe.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        aub.h(ctb.d7, ysbVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(gl.M(24.0f), gl.M(20.0f), gl.M(24.0f), gl.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(ve6.M0(2131745547, null));
        textView3.setTypeface(gl.o());
        aub.X(textView3, i2, ysbVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, uxe.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder H2 = gl.H2(gl.T2(ve6.M0(2131745548, null)), gl.E2(gl.O2(ve6.M0(2131745549, null), -1, 0, new ba9(this, (byte) 28), null), true), "%1$s");
        t96 t96Var = new t96(activity, null);
        t96Var.setText(H2);
        aub.X(t96Var, i2, ysbVar);
        aub.G(t96Var, ctb.Xc, ysbVar);
        t96Var.setTextSize(1, 14.0f);
        t96Var.setGravity(1);
        t96Var.setLineSpacing(gl.M(2.0f), 1.0f);
        linearLayout.addView(t96Var, uxe.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        aub.X(textView4, ctb.Ji, ysbVar);
        textView4.setTypeface(gl.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(ve6.M0(2131745544, null));
        rf0 e = usb.e(ctb.v0(i, ysbVar), 24.0f);
        wtb M2 = aub.M(i);
        wtb e2 = aub.e(i);
        textView4.setBackground(e);
        aub.j(textView4, e, M2, e2, ysbVar);
        textView4.setOnClickListener(new gs8(this, (byte) 14));
        linearLayout.addView(textView4, uxe.t(-1, 48, 0, 14, 22, 14, 14));
        this.Q1.O(false);
    }

    public static zv8 T0(Activity activity, TLObject tLObject, int i) {
        zv8 zv8Var = new zv8(activity);
        zv8Var.setRoundRadius(i / 2);
        bc0 bc0Var = new bc0((ysb) null);
        bc0Var.k(tLObject);
        zv8Var.setImageDrawable(bc0Var);
        zv8Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return zv8Var;
    }

    public static xg5 U0(Context context, e eVar, ysb ysbVar, y0 y0Var) {
        xg5 xg5Var = new xg5(context, ysbVar, y0Var);
        if (eVar == null) {
            xg5Var.show();
            return xg5Var;
        }
        if (eVar.getParentActivity() != null) {
            eVar.showDialog(xg5Var);
        }
        return xg5Var;
    }

    public static void V0(ov1 ov1Var, ysb ysbVar, Context context) {
        U0(context, ov1Var, ysbVar, null);
    }

    @Override // zy0
    public final sb9 B0(tb9 tb9Var) {
        switch (this.O1) {
            case 0:
                oec oecVar = new oec(this.j1, getContext(), this.a, 0, true, new fw4((Object) this, (byte) 10), this.H0);
                this.Q1 = oecVar;
                oecVar.r = false;
                return oecVar;
            case 1:
                oec oecVar2 = new oec(tb9Var, getContext(), this.a, 0, true, new bn8(this, (byte) 11), this.H0);
                this.Q1 = oecVar2;
                return oecVar2;
            case 2:
                oec oecVar3 = new oec(tb9Var, getContext(), this.a, 0, true, new bn8(this, (byte) 16), this.H0);
                this.Q1 = oecVar3;
                return oecVar3;
            default:
                p84 p84Var = new p84(tb9Var, getContext(), this.a, 0, true, new o92(this, (byte) 28), this.H0, (byte) 0);
                this.Q1 = p84Var;
                return p84Var;
        }
    }

    @Override // zy0
    public final CharSequence E0() {
        switch (this.O1) {
            case 0:
                return "";
            case 1:
                return ve6.M0(2131754939, null);
            case 2:
                return ve6.M0(2131754939, null);
            default:
                return ve6.M0(2131750817, null);
        }
    }

    public xg5(Context context) {
        super(context, null, false, false, null);
        this.q1 = 0.1f;
        G();
        tb9 tb9Var = this.j1;
        int i = this.s0;
        tb9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        s3b s3bVar = new s3b(context, 70, 0);
        frameLayout.addView(s3bVar, uxe.c(-1.0f, -1));
        hv4 hv4Var = new hv4(context, 1, 2);
        xu4 xu4Var = hv4Var.b;
        xu4Var.z = ctb.Wk;
        xu4Var.A = ctb.Xk;
        xu4Var.b();
        hv4Var.setStarParticlesView(s3bVar);
        frameLayout.addView(hv4Var, uxe.d(nr7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        hv4Var.setPaused(false);
        linearLayout.addView(frameLayout, uxe.c(150.0f, -1));
        TextView textView = new TextView(context);
        et2.s(textView, 1, 20.0f);
        int i2 = ctb.j5;
        aub.X(textView, i2, this.H0);
        mm9.p(textView, 17, null, 2131750817);
        TextView m = yo8.m(linearLayout, textView, uxe.t(-2, -2, 1, 0, 2, 0, 0), context);
        m.setTextSize(1, 14.0f);
        aub.X(m, i2, this.H0);
        mm9.p(m, 17, null, 2131750816);
        linearLayout.addView(m, uxe.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        o51 o51Var = new o51(this.H0, context, true);
        o51Var.i(ve6.M0(2131750826, null), false, true);
        o51Var.setOnClickListener(new ri3(this, (byte) 9));
        frameLayout2.addView(o51Var, uxe.d(-1, 48.0f, nr7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.s0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        aub.h(ctb.h5, null, frameLayout2);
        this.b.addView(frameLayout2, uxe.e(-1, -2, 87));
        ((p84) this.Q1).O(false);
    }

    public xg5(Activity activity, ysb ysbVar, TLRPC.User user, TLObject tLObject, le2 le2Var) {
        super(activity, null, false, false, 1, ysbVar);
        G();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        zv8 T0 = T0(activity, user, gl.M(60.0f));
        zv8 T02 = T0(activity, tLObject, gl.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.msg_arrow_avatar);
        aub.s(imageView, ctb.z6, ysbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(T0, uxe.o(60, 60));
        linearLayout2.addView(imageView, uxe.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(T02, uxe.o(60, 60));
        frameLayout.addView(linearLayout2, uxe.e(-2, -2, 17));
        linearLayout.addView(frameLayout, uxe.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setText(ve6.M0(2131749115, null));
        textView.setTextSize(1, 20.0f);
        int i = ctb.G6;
        aub.X(textView, i, ysbVar);
        linearLayout.addView(textView, uxe.t(-1, -2, 17, 20, 0, 20, 6));
        String t = bh3.t(user);
        String t2 = bh3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        mm9.q(null, null, 2131749116, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        aub.X(textView2, i, ysbVar);
        textView2.setLineSpacing(gl.M(2.66f), 1.0f);
        linearLayout.addView(textView2, uxe.t(-1, -2, 17, 24, 0, 24, 29));
        o51 o51Var = new o51(ysbVar, activity, true);
        o51Var.f();
        o51Var.i(ve6.a0(null, null, 2131749114, t2), false, true);
        o51Var.setOnClickListener(new pf3(this, le2Var, (byte) 26));
        linearLayout.addView(o51Var, uxe.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        o51 o51Var2 = new o51(ysbVar, activity, true);
        o51Var2.f();
        o51Var2.e();
        o51Var2.i(ve6.a0(null, null, 2131749117, t), false, true);
        o51Var2.setOnClickListener(new td5(this, (byte) 7));
        linearLayout.addView(o51Var2, uxe.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        tb9 tb9Var = this.j1;
        int i2 = this.s0;
        tb9Var.setPadding(i2, 0, i2, 0);
        this.Q1.O(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xg5(Context context, ysb ysbVar, y0 y0Var) {
        super(context, null, false, false, ysbVar);
        ysb ysbVar2;
        final byte b = 1;
        G();
        this.q1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        final byte b2 = 0;
        linearLayout.setPadding(gl.M(6.0f) + this.s0, 0, gl.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new e76(context, context), uxe.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_close_white);
        aub.s(imageView, ctb.m6, null, PorterDuff.Mode.SRC_IN);
        int i = ctb.i6;
        imageView.setBackground(ctb.f0(ctb.v0(i, ysbVar), 1, -1));
        imageView.setContentDescription(ve6.M0(2131751998, null));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: kj9
            public final /* synthetic */ xg5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                xg5 xg5Var = this.b;
                switch (b3) {
                    case 0:
                        xg5Var.dismiss();
                        break;
                    default:
                        xg5Var.dismiss();
                        y01.u(xg5Var.getContext(), ve6.M0(2131746337, null));
                        break;
                }
            }
        });
        frameLayout.addView(imageView, uxe.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (y0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
            imageView2.setContentDescription(ve6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            aub.s(imageView2, ctb.r5, null, PorterDuff.Mode.SRC_ATOP);
            rf0 f0 = ctb.f0(ctb.w0(null, i, false), 1, -1);
            wtb M = aub.M(i);
            imageView2.setBackground(f0);
            aub.j(imageView2, f0, null, M, null);
            ysbVar2 = ysbVar;
            imageView2.setOnClickListener(new bg((Object) this, (Object) y0Var, (Object) ysbVar, (Object) imageView2, (byte) 16));
            frameLayout.addView(imageView2, uxe.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            ysbVar2 = ysbVar;
        }
        linearLayout.addView(frameLayout, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, nr7.q1));
        TextView textView = new TextView(context);
        textView.setText(ve6.M0(2131754335, null));
        textView.setTypeface(gl.o());
        aub.X(textView, ctb.G6, ysbVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, uxe.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = ve6.M0(2131754337, null);
        int i2 = ctb.q6;
        linearLayout.addView(new aw8(this, context, R.drawable.ads_info_lock, ve6.M0(2131754336, null), gl.O2(M0, i2, 0, new Runnable(this) { // from class: lj9
            public final /* synthetic */ xg5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                xg5 xg5Var = this.b;
                switch (b3) {
                    case 0:
                        xg5Var.dismiss();
                        y01.u(xg5Var.getContext(), ve6.M0(2131746502, null));
                        break;
                    default:
                        xg5Var.dismiss();
                        y01.u(xg5Var.getContext(), ve6.M0(2131746337, null));
                        break;
                }
            }
        }, null)), uxe.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new aw8(this, context, R.drawable.ads_info_target, ve6.M0(2131754338, null), ve6.M0(2131754339, null)), uxe.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new aw8(this, context, R.drawable.ads_info_rocket, ve6.M0(2131754340, null), gl.O2(ve6.M0(2131754341, null), i2, 0, new Runnable(this) { // from class: lj9
            public final /* synthetic */ xg5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                xg5 xg5Var = this.b;
                switch (b3) {
                    case 0:
                        xg5Var.dismiss();
                        y01.u(xg5Var.getContext(), ve6.M0(2131746502, null));
                        break;
                    default:
                        xg5Var.dismiss();
                        y01.u(xg5Var.getContext(), ve6.M0(2131746337, null));
                        break;
                }
            }
        }, null)), uxe.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        mj9 mj9Var = new mj9(context, ysbVar2, fArr);
        o51 i3 = nsb.i(24, ysbVar2, context, true);
        i3.i(ve6.M0(2131754342, null), false, true);
        i3.setOnClickListener(new View.OnClickListener(this) { // from class: kj9
            public final /* synthetic */ xg5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                xg5 xg5Var = this.b;
                switch (b3) {
                    case 0:
                        xg5Var.dismiss();
                        break;
                    default:
                        xg5Var.dismiss();
                        y01.u(xg5Var.getContext(), ve6.M0(2131746337, null));
                        break;
                }
            }
        });
        mj9Var.addView(i3, uxe.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i4 = this.s0;
        mj9Var.setPadding(i4, 0, i4, 0);
        this.b.addView(mj9Var, uxe.e(-1, 84, 87));
        tb9 tb9Var = this.j1;
        tb9Var.setPadding(tb9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), gl.M(76.0f));
        this.j1.setClipToPadding(false);
        pa8 pa8Var = new pa8((Object) this, (Object) fArr, (Object) mj9Var, (byte) 24);
        this.j1.j(new vt7(pa8Var, (byte) 15));
        this.j1.addOnLayoutChangeListener(new dl1(pa8Var, (byte) 6));
        this.Q1.O(false);
    }
}
