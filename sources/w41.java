// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class w41 extends FrameLayout {
    public float E;
    public final int a;
    public final pc0 b;
    public final bf0 c;
    public final LinearLayout d;
    public final vn e;
    public final vn f;
    public final uk2 h;
    public final ImageView n;
    public boolean r;
    public long s;
    public long w;
    public int x;
    public String y;

    public w41(cw1 cw1Var, stb stbVar, Activity activity) {
        super(activity);
        this.a = cw1Var.getCurrentAccount();
        this.r = false;
        bf0 bf0Var = new bf0(activity);
        this.c = bf0Var;
        TLRPC.User X1 = cw1Var.getMessagesController().X1(Long.valueOf(this.w));
        pc0 pc0Var = new pc0((stb) null);
        this.b = pc0Var;
        pc0Var.q(X1);
        bf0Var.setRoundRadius(pl.M(16.0f));
        bf0Var.g(X1, pc0Var);
        addView(bf0Var, sye.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        vn vnVar = new vn(activity, false, false, false);
        this.e = vnVar;
        vnVar.n = false;
        vnVar.getDrawable().r(true, false);
        vnVar.setTypeface(pl.o());
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setText(mhc.r(X1));
        uub.U(vnVar, wtb.G6, stbVar);
        vnVar.setEllipsizeByGradient(true);
        linearLayout.addView(vnVar, sye.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        vn vnVar2 = new vn(activity, false, false, false);
        this.f = vnVar2;
        vnVar2.n = false;
        vnVar2.getDrawable().r(true, false);
        vnVar2.setTextSize(pl.M(13.0f));
        vnVar2.setText(qf6.M0(2131753685, null));
        uub.U(vnVar2, wtb.Xe, stbVar);
        vnVar2.setEllipsizeByGradient(true);
        linearLayout.addView(vnVar2, sye.o(-1, 17));
        addView(linearLayout, sye.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        uk2 uk2Var = new uk2(activity);
        this.h = uk2Var;
        uk2Var.getDrawable().r(true, true);
        uk2Var.b(0.75f, 350L, k63.h);
        uk2Var.setScaleProperty(0.6f);
        uk2Var.setTypeface(pl.o());
        int M = pl.M(14.0f);
        int i = wtb.Fi;
        int v0 = wtb.v0(i, stbVar);
        int v = wtb.v(wtb.v0(i, stbVar), wtb.p1(0.12f, -1));
        fg0 i0 = wtb.i0(M, M, M, M, v0, v, v);
        qub M2 = uub.M(i);
        uk2Var.setBackground(i0);
        uub.j(uk2Var, i0, M2, null, stbVar);
        uk2Var.setTextSize(pl.M(14.0f));
        uk2Var.setGravity(5);
        uub.U(uk2Var, wtb.Ji, stbVar);
        uk2Var.setPadding(pl.M(13.0f), 0, pl.M(13.0f), 0);
        uk2Var.setOnClickListener(new k1(this, (byte) 25));
        uk2Var.setOnWidthUpdatedListener(new v41(this, (byte) 0));
        uk2Var.setText(qf6.M0(this.r ? 2131753686 : 2131753683, null));
        addView(uk2Var, sye.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_mini_customize);
        int i2 = wtb.i6;
        fg0 N = wtb.N(wtb.v0(i2, stbVar), 0, 0);
        qub M3 = uub.M(i2);
        imageView.setBackground(N);
        uub.j(imageView, N, null, M3, stbVar);
        uub.s(imageView, wtb.Ue, stbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new c0(this, cw1Var, stbVar, (byte) 11));
        addView(imageView, sye.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
    }

    public final void a(int i, long j, long j2, String str) {
        this.s = j;
        this.w = j2;
        this.y = str;
        this.x = i;
        this.r = (i & 1) != 0;
        TLRPC.User X1 = ah7.s1(this.a).X1(Long.valueOf(j2));
        pc0 pc0Var = this.b;
        pc0Var.q(X1);
        this.c.g(X1, pc0Var);
        this.e.setText(mhc.r(X1));
        this.f.setText(qf6.M0(this.r ? 2131753684 : 2131753685, null));
        this.h.setText(qf6.M0(this.r ? 2131753686 : 2131753683, null));
    }

    public final void b() {
        float f = this.E;
        float c = this.h.getDrawable().c() + f + r1.getPaddingLeft() + r1.getPaddingRight() + pl.M(12.0f);
        this.e.setRightPadding(c);
        this.f.setRightPadding(c);
    }

    public void setLeftMargin(float f) {
        this.E = f;
        this.c.setTranslationX(f);
        this.d.setTranslationX(f);
        b();
    }
}
