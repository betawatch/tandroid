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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ve5 extends oy0 {
    public final /* synthetic */ byte S1 = 2;
    public final LinearLayout T1;
    public ccc U1;

    public ve5(Activity activity, kqb kqbVar, ep9 ep9Var) {
        super(activity, null, false, false, kqbVar);
        J();
        this.u1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i = pqb.Fi;
        paint.setColor(pqb.v0(i, kqbVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.T1 = linearLayout;
        linearLayout.setPadding(gl.M(6.0f) + this.u0, 0, gl.M(6.0f) + this.u0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        m49 m49Var = new m49(getContext());
        m49Var.setScaleType(ImageView.ScaleType.CENTER);
        m49Var.setImageResource(R.drawable.large_ads_info);
        m49Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable K = pqb.K(gl.M(80.0f), pqb.v0(i, kqbVar));
        jrb M = nrb.M(i);
        m49Var.setBackground(K);
        nrb.j(m49Var, K, M, null, kqbVar);
        frameLayout.addView(m49Var, que.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, que.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(sc6.M0(2131745545, null));
        textView.setTypeface(gl.o());
        int i2 = pqb.G6;
        nrb.X(textView, i2, kqbVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, que.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(sc6.M0(2131745546, null));
        nrb.X(textView2, i2, kqbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, que.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new ot8(this, activity, R.drawable.menu_privacy, sc6.M0(2131745553, null), (CharSequence) sc6.M0(2131745554, null)), que.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = pdc.h(this.a).p();
        linearLayout.addView(new ot8(this, activity, R.drawable.menu_feature_noads, sc6.M0(2131745550, null), (CharSequence) gl.E2(gl.O2(sc6.M0(p ? 2131745551 : 2131745552, null), -1, 0, new zs6((Object) this, p, (Object) ep9Var, (byte) 21), null), true)), que.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        nrb.h(pqb.d7, kqbVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(gl.M(24.0f), gl.M(20.0f), gl.M(24.0f), gl.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(sc6.M0(2131745547, null));
        textView3.setTypeface(gl.o());
        nrb.X(textView3, i2, kqbVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, que.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder H2 = gl.H2(gl.T2(sc6.M0(2131745548, null)), gl.E2(gl.O2(sc6.M0(2131745549, null), -1, 0, new d89(this, (byte) 26), null), true), "%1$s");
        s76 s76Var = new s76(activity, null);
        s76Var.setText(H2);
        nrb.X(s76Var, i2, kqbVar);
        nrb.G(s76Var, pqb.Xc, kqbVar);
        s76Var.setTextSize(1, 14.0f);
        s76Var.setGravity(1);
        s76Var.setLineSpacing(gl.M(2.0f), 1.0f);
        linearLayout.addView(s76Var, que.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        nrb.X(textView4, pqb.Ji, kqbVar);
        textView4.setTypeface(gl.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(sc6.M0(2131745544, null));
        hf0 e = gqb.e(pqb.v0(i, kqbVar), 24.0f);
        jrb M2 = nrb.M(i);
        jrb e2 = nrb.e(i);
        textView4.setBackground(e);
        nrb.j(textView4, e, M2, e2, kqbVar);
        textView4.setOnClickListener(new up8(this, (byte) 14));
        linearLayout.addView(textView4, que.t(-1, 48, 0, 14, 22, 14, 14));
        this.U1.O(false);
    }

    public static nt8 Z0(Activity activity, TLObject tLObject, int i) {
        nt8 nt8Var = new nt8(activity);
        nt8Var.setRoundRadius(i / 2);
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.k(tLObject);
        nt8Var.setImageDrawable(rb0Var);
        nt8Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return nt8Var;
    }

    public static ve5 a1(Context context, e eVar, kqb kqbVar, y0 y0Var) {
        ve5 ve5Var = new ve5(context, kqbVar, y0Var);
        if (eVar == null) {
            ve5Var.show();
            return ve5Var;
        }
        if (eVar.getParentActivity() != null) {
            eVar.showDialog(ve5Var);
        }
        return ve5Var;
    }

    public static void b1(cv1 cv1Var, kqb kqbVar, Context context) {
        a1(context, cv1Var, kqbVar, null);
    }

    @Override // oy0
    public final k99 H0(l99 l99Var) {
        switch (this.S1) {
            case 0:
                ccc cccVar = new ccc(this.n1, getContext(), this.a, 0, true, new vu4((Object) this, (byte) 9), this.J0);
                this.U1 = cccVar;
                cccVar.r = false;
                return cccVar;
            case 1:
                ccc cccVar2 = new ccc(l99Var, getContext(), this.a, 0, true, new jl8(this, (byte) 10), this.J0);
                this.U1 = cccVar2;
                return cccVar2;
            case 2:
                ccc cccVar3 = new ccc(l99Var, getContext(), this.a, 0, true, new jl8(this, (byte) 15), this.J0);
                this.U1 = cccVar3;
                return cccVar3;
            default:
                r74 r74Var = new r74(l99Var, getContext(), this.a, 0, true, new t82(this, (byte) 28), this.J0, (byte) 0);
                this.U1 = r74Var;
                return r74Var;
        }
    }

    @Override // oy0
    public final CharSequence K0() {
        switch (this.S1) {
            case 0:
                return "";
            case 1:
                return sc6.M0(2131754939, null);
            case 2:
                return sc6.M0(2131754939, null);
            default:
                return sc6.M0(2131750817, null);
        }
    }

    public ve5(Context context) {
        super(context, null, false, false, null);
        this.u1 = 0.1f;
        J();
        l99 l99Var = this.n1;
        int i = this.u0;
        l99Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i1b i1bVar = new i1b(context, 70, 0);
        frameLayout.addView(i1bVar, que.c(-1.0f, -1));
        fu4 fu4Var = new fu4(context, 1, 2);
        vt4 vt4Var = fu4Var.b;
        vt4Var.z = pqb.Wk;
        vt4Var.A = pqb.Xk;
        vt4Var.b();
        fu4Var.setStarParticlesView(i1bVar);
        frameLayout.addView(fu4Var, que.d(ep7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        fu4Var.setPaused(false);
        linearLayout.addView(frameLayout, que.c(150.0f, -1));
        TextView textView = new TextView(context);
        ks2.t(textView, 1, 20.0f);
        int i2 = pqb.j5;
        nrb.X(textView, i2, this.J0);
        ck9.q(textView, 17, null, 2131750817);
        TextView m = km8.m(linearLayout, textView, que.t(-2, -2, 1, 0, 2, 0, 0), context);
        m.setTextSize(1, 14.0f);
        nrb.X(m, i2, this.J0);
        ck9.q(m, 17, null, 2131750816);
        linearLayout.addView(m, que.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        d51 d51Var = new d51(this.J0, context, true);
        d51Var.i(sc6.M0(2131750826, null), false, true);
        d51Var.setOnClickListener(new vh3(this, (byte) 9));
        frameLayout2.addView(d51Var, que.d(-1, 48.0f, ep7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.u0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        nrb.h(pqb.h5, null, frameLayout2);
        this.b.addView(frameLayout2, que.e(-1, -2, 87));
        ((r74) this.U1).O(false);
    }

    public ve5(Activity activity, kqb kqbVar, TLRPC.User user, TLObject tLObject, qd2 qd2Var) {
        super(activity, null, false, false, 1, kqbVar);
        J();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        nt8 Z0 = Z0(activity, user, gl.M(60.0f));
        nt8 Z02 = Z0(activity, tLObject, gl.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.msg_arrow_avatar);
        nrb.s(imageView, pqb.z6, kqbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(Z0, que.o(60, 60));
        linearLayout2.addView(imageView, que.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(Z02, que.o(60, 60));
        frameLayout.addView(linearLayout2, que.e(-2, -2, 17));
        linearLayout.addView(frameLayout, que.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setText(sc6.M0(2131749115, null));
        textView.setTextSize(1, 20.0f);
        int i = pqb.G6;
        nrb.X(textView, i, kqbVar);
        linearLayout.addView(textView, que.t(-1, -2, 17, 20, 0, 20, 6));
        String t = fg3.t(user);
        String t2 = fg3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        ck9.r(null, null, 2131749116, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        nrb.X(textView2, i, kqbVar);
        textView2.setLineSpacing(gl.M(2.66f), 1.0f);
        linearLayout.addView(textView2, que.t(-1, -2, 17, 24, 0, 24, 29));
        d51 d51Var = new d51(kqbVar, activity, true);
        d51Var.f();
        d51Var.i(sc6.a0(null, null, 2131749114, t2), false, true);
        d51Var.setOnClickListener(new se3(this, qd2Var, (byte) 26));
        linearLayout.addView(d51Var, que.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        d51 d51Var2 = new d51(kqbVar, activity, true);
        d51Var2.f();
        d51Var2.e();
        d51Var2.i(sc6.a0(null, null, 2131749117, t), false, true);
        d51Var2.setOnClickListener(new qb5(this, (byte) 7));
        linearLayout.addView(d51Var2, que.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        l99 l99Var = this.n1;
        int i2 = this.u0;
        l99Var.setPadding(i2, 0, i2, 0);
        this.U1.O(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve5(Context context, kqb kqbVar, y0 y0Var) {
        super(context, null, false, false, kqbVar);
        kqb kqbVar2;
        final byte b = 1;
        J();
        this.u1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        final byte b2 = 0;
        linearLayout.setPadding(gl.M(6.0f) + this.u0, 0, gl.M(6.0f) + this.u0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new d56(context, context), que.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_close_white);
        nrb.s(imageView, pqb.m6, null, PorterDuff.Mode.SRC_IN);
        int i = pqb.i6;
        imageView.setBackground(pqb.f0(pqb.v0(i, kqbVar), 1, -1));
        imageView.setContentDescription(sc6.M0(2131751998, null));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: zg9
            public final /* synthetic */ ve5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ve5 ve5Var = this.b;
                switch (b3) {
                    case 0:
                        ve5Var.dismiss();
                        break;
                    default:
                        ve5Var.dismiss();
                        n01.u(ve5Var.getContext(), sc6.M0(2131746337, null));
                        break;
                }
            }
        });
        frameLayout.addView(imageView, que.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (y0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
            imageView2.setContentDescription(sc6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            nrb.s(imageView2, pqb.r5, null, PorterDuff.Mode.SRC_ATOP);
            hf0 f0 = pqb.f0(pqb.w0(null, i, false), 1, -1);
            jrb M = nrb.M(i);
            imageView2.setBackground(f0);
            nrb.j(imageView2, f0, null, M, null);
            kqbVar2 = kqbVar;
            imageView2.setOnClickListener(new bg((Object) this, (Object) y0Var, (Object) kqbVar, (Object) imageView2, (byte) 16));
            frameLayout.addView(imageView2, que.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            kqbVar2 = kqbVar;
        }
        linearLayout.addView(frameLayout, que.k(0.0f, 0.0f, 0.0f, 0.0f, -1, ep7.q1));
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(2131754335, null));
        textView.setTypeface(gl.o());
        nrb.X(textView, pqb.G6, kqbVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, que.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = sc6.M0(2131754337, null);
        int i2 = pqb.q6;
        linearLayout.addView(new ot8(this, context, R.drawable.ads_info_lock, sc6.M0(2131754336, null), gl.O2(M0, i2, 0, new Runnable(this) { // from class: ah9
            public final /* synthetic */ ve5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                ve5 ve5Var = this.b;
                switch (b3) {
                    case 0:
                        ve5Var.dismiss();
                        n01.u(ve5Var.getContext(), sc6.M0(2131746502, null));
                        break;
                    default:
                        ve5Var.dismiss();
                        n01.u(ve5Var.getContext(), sc6.M0(2131746337, null));
                        break;
                }
            }
        }, null)), que.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new ot8(this, context, R.drawable.ads_info_target, sc6.M0(2131754338, null), sc6.M0(2131754339, null)), que.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new ot8(this, context, R.drawable.ads_info_rocket, sc6.M0(2131754340, null), gl.O2(sc6.M0(2131754341, null), i2, 0, new Runnable(this) { // from class: ah9
            public final /* synthetic */ ve5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                ve5 ve5Var = this.b;
                switch (b3) {
                    case 0:
                        ve5Var.dismiss();
                        n01.u(ve5Var.getContext(), sc6.M0(2131746502, null));
                        break;
                    default:
                        ve5Var.dismiss();
                        n01.u(ve5Var.getContext(), sc6.M0(2131746337, null));
                        break;
                }
            }
        }, null)), que.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        bh9 bh9Var = new bh9(context, kqbVar2, fArr);
        d51 i3 = mqb.i(24, kqbVar2, context, true);
        i3.i(sc6.M0(2131754342, null), false, true);
        i3.setOnClickListener(new View.OnClickListener(this) { // from class: zg9
            public final /* synthetic */ ve5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ve5 ve5Var = this.b;
                switch (b3) {
                    case 0:
                        ve5Var.dismiss();
                        break;
                    default:
                        ve5Var.dismiss();
                        n01.u(ve5Var.getContext(), sc6.M0(2131746337, null));
                        break;
                }
            }
        });
        bh9Var.addView(i3, que.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i4 = this.u0;
        bh9Var.setPadding(i4, 0, i4, 0);
        this.b.addView(bh9Var, que.e(-1, 84, 87));
        l99 l99Var = this.n1;
        l99Var.setPadding(l99Var.getPaddingLeft(), this.n1.getPaddingTop(), this.n1.getPaddingRight(), gl.M(76.0f));
        this.n1.setClipToPadding(false);
        a88 a88Var = new a88((Object) this, (Object) fArr, (Object) bh9Var, (byte) 25);
        this.n1.j(new cb8(a88Var, (byte) 14));
        this.n1.addOnLayoutChangeListener(new rk1(a88Var, (byte) 5));
        this.U1.O(false);
    }
}
