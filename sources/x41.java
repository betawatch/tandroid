// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x41 extends FrameLayout {
    public float H;
    public final int a;
    public final md0 b;
    public final vf0 c;
    public final LinearLayout d;
    public final xo e;
    public final xo f;
    public final pi2 h;
    public final ImageView n;
    public boolean r;
    public long s;
    public long w;
    public int x;
    public String y;

    public x41(ku1 ku1Var, ave aveVar, Activity activity) {
        super(activity);
        this.a = ku1Var.getCurrentAccount();
        this.r = false;
        vf0 vf0Var = new vf0(activity);
        this.c = vf0Var;
        w8d b2 = ku1Var.getMessagesController().b2(Long.valueOf(this.w));
        md0 md0Var = new md0((ave) null);
        this.b = md0Var;
        md0Var.p(b2);
        vf0Var.setRoundRadius(pm.M(16.0f));
        vf0Var.h(b2, md0Var);
        addView(vf0Var, f2i.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        xo xoVar = new xo(activity, false, false, false);
        this.e = xoVar;
        xoVar.n = false;
        xoVar.getDrawable().r(true, false);
        xoVar.setTypeface(pm.o());
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setText(hif.r(b2));
        fwe.U(xoVar, eve.A6, aveVar);
        xoVar.setEllipsizeByGradient(true);
        linearLayout.addView(xoVar, f2i.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        xo xoVar2 = new xo(activity, false, false, false);
        this.f = xoVar2;
        xoVar2.n = false;
        xoVar2.getDrawable().r(true, false);
        xoVar2.setTextSize(pm.M(13.0f));
        xoVar2.setText(md6.M0(2131753654, null));
        fwe.U(xoVar2, eve.Re, aveVar);
        xoVar2.setEllipsizeByGradient(true);
        linearLayout.addView(xoVar2, f2i.o(-1, 17));
        addView(linearLayout, f2i.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        pi2 pi2Var = new pi2(activity);
        this.h = pi2Var;
        pi2Var.getDrawable().r(true, true);
        pi2Var.b(0.75f, 350L, q33.h);
        pi2Var.setScaleProperty(0.6f);
        pi2Var.setTypeface(pm.o());
        int M = pm.M(14.0f);
        int i = eve.xi;
        int u0 = eve.u0(i, aveVar);
        int s = eve.s(eve.u0(i, aveVar), eve.q1(0.12f, -1));
        km9 h0 = eve.h0(M, M, M, M, u0, s, s);
        bwe M2 = fwe.M(i);
        pi2Var.setBackground(h0);
        fwe.j(pi2Var, h0, M2, null, aveVar);
        pi2Var.setTextSize(pm.M(14.0f));
        pi2Var.setGravity(5);
        fwe.U(pi2Var, eve.Bi, aveVar);
        pi2Var.setPadding(pm.M(13.0f), 0, pm.M(13.0f), 0);
        pi2Var.setOnClickListener(new j1(this, (byte) 27));
        pi2Var.setOnWidthUpdatedListener(new w41(this, (byte) 0));
        pi2Var.setText(md6.M0(this.r ? 2131753655 : 2131753652, null));
        addView(pi2Var, f2i.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_mini_customize);
        int i2 = eve.c6;
        km9 L = eve.L(eve.u0(i2, aveVar), 0, 0);
        bwe M3 = fwe.M(i2);
        imageView.setBackground(L);
        fwe.j(imageView, L, null, M3, aveVar);
        fwe.s(imageView, eve.Oe, aveVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new b0(this, ku1Var, aveVar, (byte) 11));
        addView(imageView, f2i.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
    }

    public final void a(int i, long j, long j2, String str) {
        this.s = j;
        this.w = j2;
        this.y = str;
        this.x = i;
        this.r = (i & 1) != 0;
        w8d b2 = rd7.w1(this.a).b2(Long.valueOf(j2));
        md0 md0Var = this.b;
        md0Var.p(b2);
        this.c.h(b2, md0Var);
        this.e.setText(hif.r(b2));
        this.f.setText(md6.M0(this.r ? 2131753653 : 2131753654, null));
        this.h.setText(md6.M0(this.r ? 2131753655 : 2131753652, null));
    }

    public final void b() {
        float f = this.H;
        float c = this.h.getDrawable().c() + f + r1.getPaddingLeft() + r1.getPaddingRight() + pm.M(12.0f);
        this.e.setRightPadding(c);
        this.f.setRightPadding(c);
    }

    public void setLeftMargin(float f) {
        this.H = f;
        this.c.setTranslationX(f);
        this.d.setTranslationX(f);
        b();
    }
}
