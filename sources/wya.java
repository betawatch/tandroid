// default package

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.opengl.Matrix;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Map;
import j$.util.Map$Entry$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class wya extends FrameLayout {
    public final mya[] E;
    public final fm F;
    public final nya G;
    public final LinearLayout H;
    public final hn I;
    public final hn J;
    public final w69 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public g05[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public kj5 U;
    public final int[] V;
    public final int[] W;
    public final atb a;
    public int a0;
    public final vya b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final rt[] d;
    public String d0;
    public final rt e;
    public ArrayList e0;
    public final sya f;
    public qhc f0;
    public ohc g0;
    public final qya h;
    public Runnable h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public Runnable l0;
    public w69 m0;
    public final uya[] n;
    public SpannableStringBuilder n0;
    public final sua r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final mya[] y;

    public wya(Context context, atb atbVar) {
        super(context);
        rt[] rtVarArr;
        int i = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{etb.p1(0.08f, -1), etb.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = atbVar;
        vya vyaVar = new vya();
        this.b = vyaVar;
        Drawable e = m00.e(context, R.drawable.filled_forge);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        vyaVar.g = e;
        setBackground(vyaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, vxe.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.outline_question_mark);
        imageView.setBackground(new kza(gl.M(24.0f), etb.p1(0.08f, -1)));
        frameLayout.addView(imageView, vxe.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new lya(this, (byte) 0));
        g4f.a(imageView);
        ImageView k = nf4.k(context, R.drawable.msg_close);
        k.setBackground(new kza(gl.M(24.0f), etb.p1(0.08f, -1)));
        frameLayout.addView(k, vxe.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        byte b = 1;
        k.setOnClickListener(new lya(this, b));
        g4f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(ue6.M0(2131749696, null));
        addView(textView, vxe.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, vxe.e(-1, -1, or7.D1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, vxe.e(-1, -1, or7.D1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, vxe.e(-1, -1, or7.D1));
        sua suaVar = new sua(context);
        this.r = suaVar;
        suaVar.setGravity(17);
        suaVar.setTextSize(1, 13.0f);
        suaVar.setTextColor(-1);
        frameLayout2.addView(suaVar, vxe.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        byte b2 = 2;
        layoutTransition.setDuration(2, 320L);
        byte b3 = 3;
        layoutTransition.setDuration(3, 320L);
        layoutTransition.setDuration(0, 320L);
        layoutTransition.setDuration(1, 320L);
        layoutTransition.setDuration(4, 320L);
        q53 q53Var = q53.h;
        layoutTransition.setInterpolator(2, q53Var);
        layoutTransition.setInterpolator(3, q53Var);
        layoutTransition.setInterpolator(0, q53Var);
        layoutTransition.setInterpolator(1, q53Var);
        layoutTransition.setInterpolator(4, q53Var);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        LayoutTransition layoutTransition2 = new LayoutTransition();
        layoutTransition2.setDuration(2, 320L);
        layoutTransition2.setDuration(3, 320L);
        layoutTransition2.setDuration(0, 320L);
        layoutTransition2.setDuration(1, 320L);
        layoutTransition2.setDuration(4, 320L);
        layoutTransition2.setInterpolator(2, q53Var);
        layoutTransition2.setInterpolator(3, q53Var);
        layoutTransition2.setInterpolator(0, q53Var);
        layoutTransition2.setInterpolator(1, q53Var);
        layoutTransition2.setInterpolator(4, q53Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new mya[4];
        this.E = new mya[4];
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout linearLayout3 = this.w;
            mya[] myaVarArr = this.y;
            mya myaVar = new mya(context);
            myaVarArr[i2] = myaVar;
            linearLayout3.addView(myaVar, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i2].setOnClickListener(new lya(this, b2));
        }
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout4 = this.w;
            mya[] myaVarArr2 = this.E;
            mya myaVar2 = new mya(context);
            myaVarArr2[i3] = myaVar2;
            linearLayout4.addView(myaVar2, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i3].setOnClickListener(new lya(this, b3));
        }
        this.n = new uya[4];
        this.d = new rt[6];
        int i4 = 0;
        while (true) {
            rtVarArr = this.d;
            if (i4 >= i) {
                break;
            }
            byte b4 = i4 == 5 ? b : (byte) 0;
            rt rtVar = new rt(context, (byte) 28);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new kza(gl.M(24.0f), etb.p1(0.08f, -1)));
            rtVar.addView(frameLayout5, vxe.d(-1, -1.0f, or7.D1, 2.0f, 2.0f, 2.0f, 2.0f));
            ne0 ne0Var = new ne0(context);
            ne0Var.setImageResource(R.drawable.large_forge);
            ne0Var.setAlpha(b4 != 0 ? 1.0f : 0.45f);
            int i5 = b4 != 0 ? 42 : 64;
            frameLayout5.addView(ne0Var, vxe.e(i5, i5, 17));
            if (b4 != 0) {
                ne0Var.setTranslationX(gl.M(-4.0f));
                rya ryaVar = new rya(context);
                rtVar.c = ryaVar;
                ryaVar.e = gl.M(37.0f);
                ryaVar.a.setStrokeWidth(gl.O(4.66f));
                frameLayout5.addView(ryaVar, vxe.e(90, 90, 17));
                hn hnVar = new hn(context, false, false, false);
                rtVar.b = hnVar;
                hnVar.getDrawable().r(false, true);
                hnVar.setTypeface(gl.o());
                hnVar.setTextColor(-1);
                hnVar.setTextSize(gl.M(14.0f));
                hnVar.setGravity(17);
                hnVar.setText("0%");
                frameLayout5.addView(hnVar, vxe.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            rtVarArr[i4] = rtVar;
            i4++;
            i = 6;
            b = 1;
        }
        this.e = rtVarArr[5];
        sya syaVar = new sya(context);
        this.f = syaVar;
        syaVar.setVisibility(8);
        syaVar.setAlpha(0.0f);
        addView(syaVar, vxe.d(or7.W4, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        qya qyaVar = new qya(context, this.d);
        this.h = qyaVar;
        addView(qyaVar, vxe.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        fm fmVar = new fm(context);
        this.F = fmVar;
        fmVar.setTextSize(1, 12.0f);
        fmVar.setTypeface(gl.o());
        fmVar.setText(gl.F2(ue6.M0(2131749692, null), false, gl.M(1.0f), gl.M(1.0f)));
        fmVar.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
        fmVar.setGravity(17);
        fmVar.setTextColor(-1);
        fmVar.setAlpha(this.e0 != null ? 1.0f : 0.25f);
        fmVar.setBackground(new kza(gl.M(14.0f), etb.p1(0.08f, -1)));
        g4f.b(fmVar, 0.02f, 1.2f);
        this.R.addView(fmVar, vxe.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        fmVar.setOnClickListener(new f29(this, atbVar, (byte) 21));
        this.R.addView(this.w, vxe.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, vxe.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        nya nyaVar = new nya();
        this.G = nyaVar;
        linearLayout5.setBackground(nyaVar);
        nyaVar.a(etb.p1(0.08f, -1), etb.p1(0.08f, -1));
        g4f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, vxe.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new lya(this, (byte) 4));
        hn hnVar2 = new hn(context, false, false, false);
        this.I = hnVar2;
        hnVar2.setTypeface(gl.o());
        hnVar2.setGravity(17);
        hnVar2.setTextColor(etb.p1(0.75f, -1));
        hnVar2.setText(ue6.M0(2131749735, null));
        hnVar2.setTextSize(gl.M(14.0f));
        linearLayout5.addView(hnVar2, vxe.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        hn hnVar3 = new hn(context, false, false, false);
        this.J = hnVar3;
        hnVar3.getDrawable().r(true, false);
        hnVar3.setGravity(17);
        hnVar3.setTextColor(etb.p1(0.75f, -1));
        hnVar3.setText(gl.T2(ue6.a0(null, null, 2131749704, "0%")));
        hnVar3.setTextSize(gl.M(12.0f));
        linearLayout5.addView(hnVar3, vxe.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        w69 w69Var = new w69(context);
        this.K = w69Var;
        w69Var.setAutoRepeat(true);
        w69Var.f(R.raw.gift_crafting, 30, 30, null);
        linearLayout6.addView(w69Var, vxe.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(gl.o());
        textView2.setGravity(17);
        textView2.setText(ue6.M0(2131749712, null));
        linearLayout6.addView(textView2, vxe.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, vxe.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(etb.p1(0.5f, -1));
        textView3.setTypeface(gl.o());
        textView3.setGravity(17);
        TextView l = zo8.l(this.S, textView3, vxe.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(gl.o());
        l.setGravity(17);
        l.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
        l.setBackground(new kza(gl.M(14.0f), etb.p1(0.08f, -1)));
        TextView l2 = zo8.l(this.S, l, vxe.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(etb.p1(0.5f, -1));
        nm9.p(l2, 17, null, 2131749713);
        TextView l3 = zo8.l(this.S, l2, vxe.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(ue6.M0(2131749726, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(gl.o());
        l3.setGravity(17);
        TextView l4 = zo8.l(this.T, l3, vxe.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, vxe.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, vxe.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        d(true);
    }

    public final void a(int i, long j, TLRPC.Document document, String str) {
        uya[] uyaVarArr;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.i0 = false;
        this.k0 = false;
        int i2 = 0;
        while (true) {
            uyaVarArr = this.n;
            if (i2 >= uyaVarArr.length) {
                break;
            }
            uya uyaVar = uyaVarArr[i2];
            if (uyaVar != null) {
                gl.C2(uyaVar);
            }
            i2++;
        }
        qya qyaVar = this.h;
        View[] viewArr = qyaVar.a;
        pya pyaVar = qyaVar.I;
        if (pyaVar != null) {
            pyaVar.e = true;
            pyaVar.l = false;
            pyaVar.a.I = null;
            qyaVar.I = null;
        }
        ValueAnimator valueAnimator = qyaVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            qyaVar.H = null;
        }
        qyaVar.G = -1;
        qyaVar.F = 0.0f;
        qyaVar.w.clear();
        qyaVar.x.clear();
        qyaVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            qyaVar.E[i3] = 0.0f;
        }
        qyaVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            qyaVar.addView(viewArr[i4], vxe.e(or7.s1, or7.s1, 17));
        }
        Matrix.setIdentityM(qyaVar.c, 0);
        qyaVar.e = 0.0f;
        qyaVar.d = 0.0f;
        qyaVar.f = true;
        uya uyaVar2 = new uya(getContext());
        uyaVarArr[0] = uyaVar2;
        addView(uyaVar2, vxe.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        uya uyaVar3 = new uya(getContext());
        uyaVarArr[1] = uyaVar3;
        addView(uyaVar3, vxe.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        uya uyaVar4 = new uya(getContext());
        uyaVarArr[2] = uyaVar4;
        addView(uyaVar4, vxe.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        uya uyaVar5 = new uya(getContext());
        uyaVarArr[3] = uyaVar5;
        addView(uyaVar5, vxe.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < uyaVarArr.length; i5++) {
            g4f.a(uyaVarArr[i5]);
            uyaVarArr[i5].setClickable(true);
            uyaVarArr[i5].setOnClickListener(new lya(this, (byte) 5));
        }
        d(false);
        this.i0 = false;
        FrameLayout frameLayout = this.R;
        frameLayout.animate().cancel();
        frameLayout.setAlpha(1.0f);
        LinearLayout linearLayout = this.H;
        linearLayout.animate().cancel();
        linearLayout.setAlpha(1.0f);
        FrameLayout frameLayout2 = this.S;
        frameLayout2.animate().cancel();
        frameLayout2.setAlpha(0.0f);
        FrameLayout frameLayout3 = this.T;
        frameLayout3.animate().cancel();
        frameLayout3.setAlpha(0.0f);
        FrameLayout frameLayout4 = this.Q;
        frameLayout4.animate().cancel();
        frameLayout4.setAlpha(1.0f);
        this.F.setAlpha(this.s ? 0.0f : this.e0 != null ? 1.0f : 0.25f);
        sya syaVar = this.f;
        syaVar.setVisibility(8);
        syaVar.setAlpha(0.0f);
        String M0 = ue6.M0(2131749735, null);
        hn hnVar = this.I;
        hnVar.setText(M0);
        hnVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        cy4.c(i).j(j, new gn1(this, j, j, (byte) 2));
    }

    public final void b(mya myaVar) {
        if (myaVar.d != null) {
            c(myaVar, gl.T2(ue6.G(Math.round(myaVar.f * 100.0f), "GiftCraftBackdropChance", myaVar.d.name)));
        } else if (myaVar.e != null) {
            c(myaVar, gl.T2(ue6.G(Math.round(myaVar.f * 100.0f), "GiftCraftSymbolChance", myaVar.e.name)));
        }
    }

    public final void c(mya myaVar, SpannableStringBuilder spannableStringBuilder) {
        kj5 kj5Var = this.U;
        if (kj5Var != null) {
            kj5Var.f(true);
            this.U = null;
        }
        if (this.i0 || this.k0) {
            return;
        }
        View view = myaVar.getParent() instanceof View ? (View) myaVar.getParent() : null;
        float x = myaVar.getX() + (view != null ? view.getX() : 0.0f);
        float y = myaVar.getY() + (view != null ? view.getY() : 0.0f);
        kj5 kj5Var2 = new kj5(getContext(), 3);
        this.U = kj5Var2;
        kj5Var2.q(true);
        this.U.u(spannableStringBuilder);
        kj5 kj5Var3 = this.U;
        kj5Var3.h = kj5.a(kj5Var3.getText(), this.U.getTextPaint());
        kj5 kj5Var4 = this.U;
        kj5Var4.L = Layout.Alignment.ALIGN_CENTER;
        kj5Var4.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        addView(this.U, vxe.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.U.setTranslationY(y - gl.M(100.0f));
        this.U.p(0.0f, ((myaVar.getWidth() / 2.0f) + x) - gl.M(2.0f));
        this.U.w();
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x04aa, code lost:
    
        if (r3 != null) goto L179;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(boolean z) {
        int i;
        uya[] uyaVarArr;
        HashMap hashMap;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        int i2;
        HashMap hashMap2;
        boolean z2;
        mya[] myaVarArr;
        TL_stars.starGiftAttributePattern stargiftattributepattern;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.StarGift starGift;
        int i3;
        int giftsSelectedCount = getGiftsSelectedCount();
        float giftsSuccessChance = getGiftsSuccessChance() / 10.0f;
        rt rtVar = this.e;
        hn hnVar = (hn) rtVar.b;
        boolean z4 = true;
        if (hnVar != null) {
            hnVar.c(Math.round(giftsSuccessChance) + "%", z, true);
            rya ryaVar = (rya) rtVar.c;
            float f = giftsSuccessChance / 100.0f;
            ryaVar.d = f;
            if (!z) {
                ryaVar.b.e(true, f);
            }
            ryaVar.invalidate();
        }
        hn hnVar2 = this.J;
        int i4 = 0;
        if (giftsSelectedCount <= 0) {
            if (this.n0 == null) {
                this.n0 = new SpannableStringBuilder("+");
                zn2 zn2Var = new zn2(R.drawable.filled_add_album, 0);
                zn2Var.I = 0.65f;
                zn2Var.J = 0.65f;
                SpannableStringBuilder spannableStringBuilder = this.n0;
                spannableStringBuilder.setSpan(zn2Var, 0, spannableStringBuilder.length(), 33);
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ue6.M0(2131749734, null));
            gl.J2(spannableStringBuilder2, this.n0, "+");
            hnVar2.setText(spannableStringBuilder2);
        } else {
            hnVar2.setText(gl.T2(ue6.a0(null, null, 2131749704, bc.J0(getGiftsSuccessChance()))));
        }
        int i5 = (giftsSelectedCount == 0 ? 0 : giftsSelectedCount < 4 ? 1 : 2) << 1;
        int[] iArr = this.W;
        int i6 = i5 + 1;
        this.G.a(iArr[i5], iArr[i6]);
        int[] iArr2 = this.V;
        this.b.a(iArr2[i5], iArr2[i6]);
        this.f.a(iArr[i6], iArr[i5]);
        if (this.c0 != null) {
            TL_stars.StarGift firstGift = getFirstGift();
            sua suaVar = this.r;
            if (firstGift != null) {
                SpannableString spannableString = new SpannableString("x");
                i = 3;
                spannableString.setSpan(new gm(this.c0, suaVar.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
                suaVar.setText(TextUtils.concat(gl.T2(ue6.M0(2131749700, null)), "\n", spannableString, " ", gl.T2(ue6.a0(null, null, 2131749699, this.d0, ue6.E(firstGift.num, ',')))));
            } else {
                i = 3;
                SpannableString spannableString2 = new SpannableString("x");
                spannableString2.setSpan(new gm(this.c0, suaVar.getPaint().getFontMetricsInt()), 0, spannableString2.length(), 33);
                suaVar.setText(TextUtils.concat(gl.T2(ue6.M0(2131749698, null)), "\n", spannableString2, " ", gl.T2(ue6.a0(null, null, 2131749697, this.d0))));
            }
        } else {
            i = 3;
        }
        int[][] iArr3 = fg7.s1(this.a0).W3;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            uyaVarArr = this.n;
            if (i7 >= uyaVarArr.length) {
                break;
            }
            uya uyaVar = uyaVarArr[i7];
            if (uyaVar != null) {
                TL_stars.StarGift starGift2 = uyaVar.h;
                if ((starGift2 != null ? starGift2 : null) != null) {
                    i8++;
                    if (starGift2 == null) {
                        starGift2 = null;
                    }
                    TL_stars.starGiftAttributePattern stargiftattributepattern2 = (TL_stars.starGiftAttributePattern) j2b.i(starGift2.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) j2b.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    hashMap3.put(Integer.valueOf(stargiftattributebackdrop2.backdrop_id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap3, Integer.valueOf(stargiftattributebackdrop2.backdrop_id), 0)).intValue() + 1));
                    hashMap4.put(Long.valueOf(stargiftattributepattern2.document.id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap4, Long.valueOf(stargiftattributepattern2.document.id), 0)).intValue() + 1));
                }
            }
            i7++;
        }
        boolean isEmpty = hashMap3.isEmpty();
        mya[] myaVarArr2 = this.y;
        if (isEmpty) {
            mya myaVar = myaVarArr2[0];
            myaVar.a(null);
            myaVar.c(true, 0.0f);
            arrayList.add(myaVar);
            for (int i9 = 1; i9 < 4; i9++) {
                myaVarArr2[i9].setVisibility(8);
            }
            hashMap = hashMap4;
        } else {
            ArrayList arrayList2 = new ArrayList(hashMap3.entrySet());
            Collections.sort(arrayList2, Map$Entry$-CC.comparingByValue());
            int size = arrayList2.size();
            int i10 = 0;
            int i11 = 0;
            while (i10 < size) {
                Object obj = arrayList2.get(i10);
                i10++;
                Map.Entry entry = (Map.Entry) obj;
                int intValue = ((Integer) entry.getKey()).intValue();
                int intValue2 = ((Integer) entry.getValue()).intValue();
                int i12 = i4;
                boolean z5 = z4;
                while (true) {
                    if (i12 >= uyaVarArr.length) {
                        stargiftattributebackdrop = null;
                        break;
                    }
                    uya uyaVar2 = uyaVarArr[i12];
                    if (uyaVar2 != null) {
                        TL_stars.StarGift starGift3 = uyaVar2.h;
                        if ((starGift3 != null ? starGift3 : null) != null) {
                            if (starGift3 == null) {
                                starGift3 = null;
                            }
                            stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) j2b.i(starGift3.attributes, TL_stars.starGiftAttributeBackdrop.class);
                            if (stargiftattributebackdrop.backdrop_id == intValue) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    i12++;
                }
                if (stargiftattributebackdrop != null) {
                    mya myaVar2 = myaVarArr2[i11];
                    myaVar2.a(stargiftattributebackdrop);
                    i2 = size;
                    int[] iArr4 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    int i13 = intValue2 - 1;
                    hashMap2 = hashMap4;
                    myaVar2.c(z5, iArr4[Utilities.j(i13, iArr4.length - 1, 0)] / 1000.0f);
                    arrayList.add(myaVar2);
                    i11++;
                } else {
                    i2 = size;
                    hashMap2 = hashMap4;
                }
                hashMap4 = hashMap2;
                size = i2;
                i4 = 0;
                z4 = true;
            }
            hashMap = hashMap4;
            for (int i14 = i11; i14 < 4; i14++) {
                myaVarArr2[i14].setVisibility(8);
            }
        }
        boolean isEmpty2 = hashMap.isEmpty();
        mya[] myaVarArr3 = this.E;
        if (isEmpty2) {
            mya myaVar3 = myaVarArr3[0];
            myaVar3.b(null);
            myaVar3.c(true, 0.0f);
            arrayList.add(myaVar3);
            for (int i15 = 1; i15 < 4; i15++) {
                myaVarArr3[i15].setVisibility(8);
            }
            z2 = true;
        } else {
            ArrayList arrayList3 = new ArrayList(hashMap.entrySet());
            Collections.sort(arrayList3, Map$Entry$-CC.comparingByValue());
            int size2 = arrayList3.size();
            int i16 = 0;
            int i17 = 0;
            while (i17 < size2) {
                Object obj2 = arrayList3.get(i17);
                i17++;
                Map.Entry entry2 = (Map.Entry) obj2;
                long longValue = ((Long) entry2.getKey()).longValue();
                int intValue3 = ((Integer) entry2.getValue()).intValue();
                int i18 = 0;
                while (true) {
                    if (i18 >= uyaVarArr.length) {
                        myaVarArr = myaVarArr3;
                        stargiftattributepattern = null;
                        break;
                    }
                    uya uyaVar3 = uyaVarArr[i18];
                    if (uyaVar3 != null) {
                        TL_stars.StarGift starGift4 = uyaVar3.h;
                        if ((starGift4 != null ? starGift4 : null) != null) {
                            if (starGift4 == null) {
                                starGift4 = null;
                            }
                            TL_stars.starGiftAttributePattern stargiftattributepattern3 = (TL_stars.starGiftAttributePattern) j2b.i(starGift4.attributes, TL_stars.starGiftAttributePattern.class);
                            if (stargiftattributepattern3 != null) {
                                myaVarArr = myaVarArr3;
                                if (stargiftattributepattern3.document.id == longValue) {
                                    stargiftattributepattern = stargiftattributepattern3;
                                    break;
                                } else {
                                    i18++;
                                    myaVarArr3 = myaVarArr;
                                }
                            }
                        }
                    }
                    myaVarArr = myaVarArr3;
                    i18++;
                    myaVarArr3 = myaVarArr;
                }
                if (stargiftattributepattern != null) {
                    int i19 = i16 + 1;
                    mya myaVar4 = myaVarArr[i16];
                    myaVar4.b(stargiftattributepattern);
                    int[] iArr5 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    myaVar4.c(true, iArr5[Utilities.j(intValue3 - 1, iArr5.length - 1, 0)] / 1000.0f);
                    arrayList.add(myaVar4);
                    i16 = i19;
                }
                myaVarArr3 = myaVarArr;
            }
            mya[] myaVarArr4 = myaVarArr3;
            z2 = true;
            while (i16 < 4) {
                myaVarArr4[i16].setVisibility(8);
                i16++;
            }
        }
        this.s = arrayList.size() > 5 ? z2 : false;
        int i20 = 0;
        while (true) {
            int size3 = arrayList.size();
            linearLayout = this.x;
            if (i20 >= size3) {
                break;
            }
            mya myaVar5 = (mya) arrayList.get(i20);
            if (!this.s || i20 < arrayList.size() / 2.0f) {
                linearLayout = this.w;
            }
            if (myaVar5.getParent() != linearLayout) {
                ViewParent parent = myaVar5.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                    boolean z6 = layoutTransition != null ? z2 : false;
                    i3 = i;
                    if (z6) {
                        layoutTransition.disableTransitionType(i3);
                    }
                    viewGroup.removeView(myaVar5);
                    if (z6) {
                        layoutTransition.enableTransitionType(i3);
                    }
                    myaVar5.animate().cancel();
                    myaVar5.clearAnimation();
                    myaVar5.setTranslationX(0.0f);
                    myaVar5.setTranslationY(0.0f);
                    myaVar5.setTranslationZ(0.0f);
                    myaVar5.setAlpha(0.0f);
                    myaVar5.setScaleX(1.0f);
                    myaVar5.setScaleY(1.0f);
                    myaVar5.setRotation(0.0f);
                    myaVar5.setRotationX(0.0f);
                    myaVar5.setRotationY(0.0f);
                } else {
                    i3 = i;
                }
                linearLayout.addView(myaVar5, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            } else {
                i3 = i;
            }
            myaVar5.setVisibility(0);
            i20++;
            i = i3;
        }
        linearLayout.animate().alpha(this.s ? 1.0f : 0.0f);
        this.F.animate().alpha(this.s ? 0.0f : this.e0 != null ? 1.0f : 0.25f);
        boolean z7 = z2;
        for (int i21 = 0; i21 < uyaVarArr.length; i21++) {
            uya uyaVar4 = uyaVarArr[i21];
            if (uyaVar4 != null) {
                TL_stars.StarGift starGift5 = uyaVar4.h;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null) {
                    int i22 = R.drawable.msg_close;
                    if (z7) {
                        int i23 = i21 + 1;
                        while (true) {
                            if (i23 >= uyaVarArr.length) {
                                break;
                            }
                            uya uyaVar5 = uyaVarArr[i23];
                            if (uyaVar5 != null) {
                                starGift = uyaVar5.h;
                                if ((starGift != null ? starGift : null) != null) {
                                }
                            }
                            i23++;
                        }
                        starGift = null;
                        uya uyaVar6 = uyaVarArr[i21];
                        boolean z8 = (starGift == null || TextUtils.isEmpty(starGift.gift_address)) ? false : z2;
                        ImageView imageView = uyaVar6.f;
                        imageView.setScaleX(0.8f);
                        imageView.setScaleY(0.8f);
                        uyaVar6.n = z8;
                        if (z8) {
                            i22 = R.drawable.mini_replace2;
                        }
                        imageView.setImageResource(i22);
                        z3 = false;
                    } else {
                        ImageView imageView2 = uyaVar4.f;
                        imageView2.setScaleX(0.8f);
                        imageView2.setScaleY(0.8f);
                        z3 = false;
                        uyaVar4.n = false;
                        imageView2.setImageResource(R.drawable.msg_close);
                    }
                    z7 = z3;
                }
            }
        }
    }

    public TL_stars.StarGift getFirstGift() {
        int i = 0;
        while (true) {
            uya[] uyaVarArr = this.n;
            if (i >= uyaVarArr.length) {
                return null;
            }
            uya uyaVar = uyaVarArr[i];
            if (uyaVar != null) {
                TL_stars.StarGift starGift = uyaVar.h;
                if ((starGift != null ? starGift : null) != null) {
                    if (starGift != null) {
                        return starGift;
                    }
                    return null;
                }
            }
            i++;
        }
    }

    public int getGiftsSelectedCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            uya[] uyaVarArr = this.n;
            if (i >= uyaVarArr.length) {
                return i2;
            }
            uya uyaVar = uyaVarArr[i];
            if (uyaVar != null) {
                TL_stars.StarGift starGift = uyaVar.h;
                if (starGift == null) {
                    starGift = null;
                }
                if (starGift != null) {
                    i2++;
                }
            }
            i++;
        }
    }

    public int getGiftsSuccessChance() {
        int i = 0;
        int i2 = 0;
        while (true) {
            uya[] uyaVarArr = this.n;
            if (i >= uyaVarArr.length) {
                return i2;
            }
            uya uyaVar = uyaVarArr[i];
            if (uyaVar != null) {
                TL_stars.StarGift starGift = uyaVar.h;
                if ((starGift != null ? starGift : null) != null) {
                    if (starGift == null) {
                        starGift = null;
                    }
                    i2 += starGift.craft_chance_permille;
                }
            }
            i++;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setOnAddGift(ohc ohcVar) {
        this.g0 = ohcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(qhc qhcVar) {
        this.f0 = qhcVar;
    }
}
