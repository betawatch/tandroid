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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vya extends FrameLayout {
    public final lya[] E;
    public final fm F;
    public final mya G;
    public final LinearLayout H;
    public final hn I;
    public final hn J;
    public final u69 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public h05[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public lj5 U;
    public final int[] V;
    public final int[] W;
    public final ysb a;
    public int a0;
    public final uya b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final rt[] d;
    public String d0;
    public final rt e;
    public ArrayList e0;
    public final rya f;
    public nhc f0;
    public lhc g0;
    public final pya h;
    public Runnable h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public Runnable l0;
    public u69 m0;
    public final tya[] n;
    public SpannableStringBuilder n0;
    public final rua r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final lya[] y;

    public vya(Context context, ysb ysbVar) {
        super(context);
        rt[] rtVarArr;
        int i = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{ctb.p1(0.08f, -1), ctb.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = ysbVar;
        uya uyaVar = new uya();
        this.b = uyaVar;
        Drawable e = m00.e(context, R.drawable.filled_forge);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        uyaVar.g = e;
        setBackground(uyaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, uxe.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.outline_question_mark);
        imageView.setBackground(new jza(gl.M(24.0f), ctb.p1(0.08f, -1)));
        frameLayout.addView(imageView, uxe.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new kya(this, (byte) 0));
        f4f.a(imageView);
        ImageView k = of4.k(context, R.drawable.msg_close);
        k.setBackground(new jza(gl.M(24.0f), ctb.p1(0.08f, -1)));
        frameLayout.addView(k, uxe.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        byte b = 1;
        k.setOnClickListener(new kya(this, b));
        f4f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(ve6.M0(2131749696, null));
        addView(textView, uxe.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, uxe.e(-1, -1, nr7.D1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, uxe.e(-1, -1, nr7.D1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, uxe.e(-1, -1, nr7.D1));
        rua ruaVar = new rua(context);
        this.r = ruaVar;
        ruaVar.setGravity(17);
        ruaVar.setTextSize(1, 13.0f);
        ruaVar.setTextColor(-1);
        frameLayout2.addView(ruaVar, uxe.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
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
        this.y = new lya[4];
        this.E = new lya[4];
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout linearLayout3 = this.w;
            lya[] lyaVarArr = this.y;
            lya lyaVar = new lya(context);
            lyaVarArr[i2] = lyaVar;
            linearLayout3.addView(lyaVar, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i2].setOnClickListener(new kya(this, b2));
        }
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout4 = this.w;
            lya[] lyaVarArr2 = this.E;
            lya lyaVar2 = new lya(context);
            lyaVarArr2[i3] = lyaVar2;
            linearLayout4.addView(lyaVar2, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i3].setOnClickListener(new kya(this, b3));
        }
        this.n = new tya[4];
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
            frameLayout5.setBackground(new jza(gl.M(24.0f), ctb.p1(0.08f, -1)));
            rtVar.addView(frameLayout5, uxe.d(-1, -1.0f, nr7.D1, 2.0f, 2.0f, 2.0f, 2.0f));
            ne0 ne0Var = new ne0(context);
            ne0Var.setImageResource(R.drawable.large_forge);
            ne0Var.setAlpha(b4 != 0 ? 1.0f : 0.45f);
            int i5 = b4 != 0 ? 42 : 64;
            frameLayout5.addView(ne0Var, uxe.e(i5, i5, 17));
            if (b4 != 0) {
                ne0Var.setTranslationX(gl.M(-4.0f));
                qya qyaVar = new qya(context);
                rtVar.c = qyaVar;
                qyaVar.e = gl.M(37.0f);
                qyaVar.a.setStrokeWidth(gl.O(4.66f));
                frameLayout5.addView(qyaVar, uxe.e(90, 90, 17));
                hn hnVar = new hn(context, false, false, false);
                rtVar.b = hnVar;
                hnVar.getDrawable().r(false, true);
                hnVar.setTypeface(gl.o());
                hnVar.setTextColor(-1);
                hnVar.setTextSize(gl.M(14.0f));
                hnVar.setGravity(17);
                hnVar.setText("0%");
                frameLayout5.addView(hnVar, uxe.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            rtVarArr[i4] = rtVar;
            i4++;
            i = 6;
            b = 1;
        }
        this.e = rtVarArr[5];
        rya ryaVar = new rya(context);
        this.f = ryaVar;
        ryaVar.setVisibility(8);
        ryaVar.setAlpha(0.0f);
        addView(ryaVar, uxe.d(nr7.W4, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        pya pyaVar = new pya(context, this.d);
        this.h = pyaVar;
        addView(pyaVar, uxe.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        fm fmVar = new fm(context);
        this.F = fmVar;
        fmVar.setTextSize(1, 12.0f);
        fmVar.setTypeface(gl.o());
        fmVar.setText(gl.F2(ve6.M0(2131749692, null), false, gl.M(1.0f), gl.M(1.0f)));
        fmVar.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
        fmVar.setGravity(17);
        fmVar.setTextColor(-1);
        fmVar.setAlpha(this.e0 != null ? 1.0f : 0.25f);
        fmVar.setBackground(new jza(gl.M(14.0f), ctb.p1(0.08f, -1)));
        f4f.b(fmVar, 0.02f, 1.2f);
        this.R.addView(fmVar, uxe.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        fmVar.setOnClickListener(new e29(this, ysbVar, (byte) 21));
        this.R.addView(this.w, uxe.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, uxe.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        mya myaVar = new mya();
        this.G = myaVar;
        linearLayout5.setBackground(myaVar);
        myaVar.a(ctb.p1(0.08f, -1), ctb.p1(0.08f, -1));
        f4f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, uxe.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new kya(this, (byte) 4));
        hn hnVar2 = new hn(context, false, false, false);
        this.I = hnVar2;
        hnVar2.setTypeface(gl.o());
        hnVar2.setGravity(17);
        hnVar2.setTextColor(ctb.p1(0.75f, -1));
        hnVar2.setText(ve6.M0(2131749735, null));
        hnVar2.setTextSize(gl.M(14.0f));
        linearLayout5.addView(hnVar2, uxe.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        hn hnVar3 = new hn(context, false, false, false);
        this.J = hnVar3;
        hnVar3.getDrawable().r(true, false);
        hnVar3.setGravity(17);
        hnVar3.setTextColor(ctb.p1(0.75f, -1));
        hnVar3.setText(gl.T2(ve6.a0(null, null, 2131749704, "0%")));
        hnVar3.setTextSize(gl.M(12.0f));
        linearLayout5.addView(hnVar3, uxe.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        u69 u69Var = new u69(context);
        this.K = u69Var;
        u69Var.setAutoRepeat(true);
        u69Var.f(R.raw.gift_crafting, 30, 30, null);
        linearLayout6.addView(u69Var, uxe.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(gl.o());
        textView2.setGravity(17);
        textView2.setText(ve6.M0(2131749712, null));
        linearLayout6.addView(textView2, uxe.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, uxe.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(ctb.p1(0.5f, -1));
        textView3.setTypeface(gl.o());
        textView3.setGravity(17);
        TextView l = yo8.l(this.S, textView3, uxe.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(gl.o());
        l.setGravity(17);
        l.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
        l.setBackground(new jza(gl.M(14.0f), ctb.p1(0.08f, -1)));
        TextView l2 = yo8.l(this.S, l, uxe.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(ctb.p1(0.5f, -1));
        mm9.p(l2, 17, null, 2131749713);
        TextView l3 = yo8.l(this.S, l2, uxe.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(ve6.M0(2131749726, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(gl.o());
        l3.setGravity(17);
        TextView l4 = yo8.l(this.T, l3, uxe.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, uxe.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, uxe.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        d(true);
    }

    public final void a(int i, long j, TLRPC.Document document, String str) {
        tya[] tyaVarArr;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.i0 = false;
        this.k0 = false;
        int i2 = 0;
        while (true) {
            tyaVarArr = this.n;
            if (i2 >= tyaVarArr.length) {
                break;
            }
            tya tyaVar = tyaVarArr[i2];
            if (tyaVar != null) {
                gl.C2(tyaVar);
            }
            i2++;
        }
        pya pyaVar = this.h;
        View[] viewArr = pyaVar.a;
        oya oyaVar = pyaVar.I;
        if (oyaVar != null) {
            oyaVar.e = true;
            oyaVar.l = false;
            oyaVar.a.I = null;
            pyaVar.I = null;
        }
        ValueAnimator valueAnimator = pyaVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            pyaVar.H = null;
        }
        pyaVar.G = -1;
        pyaVar.F = 0.0f;
        pyaVar.w.clear();
        pyaVar.x.clear();
        pyaVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            pyaVar.E[i3] = 0.0f;
        }
        pyaVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            pyaVar.addView(viewArr[i4], uxe.e(nr7.s1, nr7.s1, 17));
        }
        Matrix.setIdentityM(pyaVar.c, 0);
        pyaVar.e = 0.0f;
        pyaVar.d = 0.0f;
        pyaVar.f = true;
        tya tyaVar2 = new tya(getContext());
        tyaVarArr[0] = tyaVar2;
        addView(tyaVar2, uxe.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        tya tyaVar3 = new tya(getContext());
        tyaVarArr[1] = tyaVar3;
        addView(tyaVar3, uxe.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        tya tyaVar4 = new tya(getContext());
        tyaVarArr[2] = tyaVar4;
        addView(tyaVar4, uxe.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        tya tyaVar5 = new tya(getContext());
        tyaVarArr[3] = tyaVar5;
        addView(tyaVar5, uxe.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < tyaVarArr.length; i5++) {
            f4f.a(tyaVarArr[i5]);
            tyaVarArr[i5].setClickable(true);
            tyaVarArr[i5].setOnClickListener(new kya(this, (byte) 5));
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
        rya ryaVar = this.f;
        ryaVar.setVisibility(8);
        ryaVar.setAlpha(0.0f);
        String M0 = ve6.M0(2131749735, null);
        hn hnVar = this.I;
        hnVar.setText(M0);
        hnVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        dy4.c(i).j(j, new gn1(this, j, j, (byte) 2));
    }

    public final void b(lya lyaVar) {
        if (lyaVar.d != null) {
            c(lyaVar, gl.T2(ve6.G(Math.round(lyaVar.f * 100.0f), "GiftCraftBackdropChance", lyaVar.d.name)));
        } else if (lyaVar.e != null) {
            c(lyaVar, gl.T2(ve6.G(Math.round(lyaVar.f * 100.0f), "GiftCraftSymbolChance", lyaVar.e.name)));
        }
    }

    public final void c(lya lyaVar, SpannableStringBuilder spannableStringBuilder) {
        lj5 lj5Var = this.U;
        if (lj5Var != null) {
            lj5Var.f(true);
            this.U = null;
        }
        if (this.i0 || this.k0) {
            return;
        }
        View view = lyaVar.getParent() instanceof View ? (View) lyaVar.getParent() : null;
        float x = lyaVar.getX() + (view != null ? view.getX() : 0.0f);
        float y = lyaVar.getY() + (view != null ? view.getY() : 0.0f);
        lj5 lj5Var2 = new lj5(getContext(), 3);
        this.U = lj5Var2;
        lj5Var2.q(true);
        this.U.u(spannableStringBuilder);
        lj5 lj5Var3 = this.U;
        lj5Var3.h = lj5.a(lj5Var3.getText(), this.U.getTextPaint());
        lj5 lj5Var4 = this.U;
        lj5Var4.L = Layout.Alignment.ALIGN_CENTER;
        lj5Var4.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        addView(this.U, uxe.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.U.setTranslationY(y - gl.M(100.0f));
        this.U.p(0.0f, ((lyaVar.getWidth() / 2.0f) + x) - gl.M(2.0f));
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
        tya[] tyaVarArr;
        HashMap hashMap;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        int i2;
        HashMap hashMap2;
        boolean z2;
        lya[] lyaVarArr;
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
            qya qyaVar = (qya) rtVar.c;
            float f = giftsSuccessChance / 100.0f;
            qyaVar.d = f;
            if (!z) {
                qyaVar.b.e(true, f);
            }
            qyaVar.invalidate();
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
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ve6.M0(2131749734, null));
            gl.J2(spannableStringBuilder2, this.n0, "+");
            hnVar2.setText(spannableStringBuilder2);
        } else {
            hnVar2.setText(gl.T2(ve6.a0(null, null, 2131749704, bc.I0(getGiftsSuccessChance()))));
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
            rua ruaVar = this.r;
            if (firstGift != null) {
                SpannableString spannableString = new SpannableString("x");
                i = 3;
                spannableString.setSpan(new gm(this.c0, ruaVar.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
                ruaVar.setText(TextUtils.concat(gl.T2(ve6.M0(2131749700, null)), "\n", spannableString, " ", gl.T2(ve6.a0(null, null, 2131749699, this.d0, ve6.E(firstGift.num, ',')))));
            } else {
                i = 3;
                SpannableString spannableString2 = new SpannableString("x");
                spannableString2.setSpan(new gm(this.c0, ruaVar.getPaint().getFontMetricsInt()), 0, spannableString2.length(), 33);
                ruaVar.setText(TextUtils.concat(gl.T2(ve6.M0(2131749698, null)), "\n", spannableString2, " ", gl.T2(ve6.a0(null, null, 2131749697, this.d0))));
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
            tyaVarArr = this.n;
            if (i7 >= tyaVarArr.length) {
                break;
            }
            tya tyaVar = tyaVarArr[i7];
            if (tyaVar != null) {
                TL_stars.StarGift starGift2 = tyaVar.h;
                if ((starGift2 != null ? starGift2 : null) != null) {
                    i8++;
                    if (starGift2 == null) {
                        starGift2 = null;
                    }
                    TL_stars.starGiftAttributePattern stargiftattributepattern2 = (TL_stars.starGiftAttributePattern) i2b.i(starGift2.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) i2b.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    hashMap3.put(Integer.valueOf(stargiftattributebackdrop2.backdrop_id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap3, Integer.valueOf(stargiftattributebackdrop2.backdrop_id), 0)).intValue() + 1));
                    hashMap4.put(Long.valueOf(stargiftattributepattern2.document.id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap4, Long.valueOf(stargiftattributepattern2.document.id), 0)).intValue() + 1));
                }
            }
            i7++;
        }
        boolean isEmpty = hashMap3.isEmpty();
        lya[] lyaVarArr2 = this.y;
        if (isEmpty) {
            lya lyaVar = lyaVarArr2[0];
            lyaVar.a(null);
            lyaVar.c(true, 0.0f);
            arrayList.add(lyaVar);
            for (int i9 = 1; i9 < 4; i9++) {
                lyaVarArr2[i9].setVisibility(8);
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
                    if (i12 >= tyaVarArr.length) {
                        stargiftattributebackdrop = null;
                        break;
                    }
                    tya tyaVar2 = tyaVarArr[i12];
                    if (tyaVar2 != null) {
                        TL_stars.StarGift starGift3 = tyaVar2.h;
                        if ((starGift3 != null ? starGift3 : null) != null) {
                            if (starGift3 == null) {
                                starGift3 = null;
                            }
                            stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) i2b.i(starGift3.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
                    lya lyaVar2 = lyaVarArr2[i11];
                    lyaVar2.a(stargiftattributebackdrop);
                    i2 = size;
                    int[] iArr4 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    int i13 = intValue2 - 1;
                    hashMap2 = hashMap4;
                    lyaVar2.c(z5, iArr4[Utilities.j(i13, iArr4.length - 1, 0)] / 1000.0f);
                    arrayList.add(lyaVar2);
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
                lyaVarArr2[i14].setVisibility(8);
            }
        }
        boolean isEmpty2 = hashMap.isEmpty();
        lya[] lyaVarArr3 = this.E;
        if (isEmpty2) {
            lya lyaVar3 = lyaVarArr3[0];
            lyaVar3.b(null);
            lyaVar3.c(true, 0.0f);
            arrayList.add(lyaVar3);
            for (int i15 = 1; i15 < 4; i15++) {
                lyaVarArr3[i15].setVisibility(8);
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
                    if (i18 >= tyaVarArr.length) {
                        lyaVarArr = lyaVarArr3;
                        stargiftattributepattern = null;
                        break;
                    }
                    tya tyaVar3 = tyaVarArr[i18];
                    if (tyaVar3 != null) {
                        TL_stars.StarGift starGift4 = tyaVar3.h;
                        if ((starGift4 != null ? starGift4 : null) != null) {
                            if (starGift4 == null) {
                                starGift4 = null;
                            }
                            TL_stars.starGiftAttributePattern stargiftattributepattern3 = (TL_stars.starGiftAttributePattern) i2b.i(starGift4.attributes, TL_stars.starGiftAttributePattern.class);
                            if (stargiftattributepattern3 != null) {
                                lyaVarArr = lyaVarArr3;
                                if (stargiftattributepattern3.document.id == longValue) {
                                    stargiftattributepattern = stargiftattributepattern3;
                                    break;
                                } else {
                                    i18++;
                                    lyaVarArr3 = lyaVarArr;
                                }
                            }
                        }
                    }
                    lyaVarArr = lyaVarArr3;
                    i18++;
                    lyaVarArr3 = lyaVarArr;
                }
                if (stargiftattributepattern != null) {
                    int i19 = i16 + 1;
                    lya lyaVar4 = lyaVarArr[i16];
                    lyaVar4.b(stargiftattributepattern);
                    int[] iArr5 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    lyaVar4.c(true, iArr5[Utilities.j(intValue3 - 1, iArr5.length - 1, 0)] / 1000.0f);
                    arrayList.add(lyaVar4);
                    i16 = i19;
                }
                lyaVarArr3 = lyaVarArr;
            }
            lya[] lyaVarArr4 = lyaVarArr3;
            z2 = true;
            while (i16 < 4) {
                lyaVarArr4[i16].setVisibility(8);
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
            lya lyaVar5 = (lya) arrayList.get(i20);
            if (!this.s || i20 < arrayList.size() / 2.0f) {
                linearLayout = this.w;
            }
            if (lyaVar5.getParent() != linearLayout) {
                ViewParent parent = lyaVar5.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                    boolean z6 = layoutTransition != null ? z2 : false;
                    i3 = i;
                    if (z6) {
                        layoutTransition.disableTransitionType(i3);
                    }
                    viewGroup.removeView(lyaVar5);
                    if (z6) {
                        layoutTransition.enableTransitionType(i3);
                    }
                    lyaVar5.animate().cancel();
                    lyaVar5.clearAnimation();
                    lyaVar5.setTranslationX(0.0f);
                    lyaVar5.setTranslationY(0.0f);
                    lyaVar5.setTranslationZ(0.0f);
                    lyaVar5.setAlpha(0.0f);
                    lyaVar5.setScaleX(1.0f);
                    lyaVar5.setScaleY(1.0f);
                    lyaVar5.setRotation(0.0f);
                    lyaVar5.setRotationX(0.0f);
                    lyaVar5.setRotationY(0.0f);
                } else {
                    i3 = i;
                }
                linearLayout.addView(lyaVar5, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            } else {
                i3 = i;
            }
            lyaVar5.setVisibility(0);
            i20++;
            i = i3;
        }
        linearLayout.animate().alpha(this.s ? 1.0f : 0.0f);
        this.F.animate().alpha(this.s ? 0.0f : this.e0 != null ? 1.0f : 0.25f);
        boolean z7 = z2;
        for (int i21 = 0; i21 < tyaVarArr.length; i21++) {
            tya tyaVar4 = tyaVarArr[i21];
            if (tyaVar4 != null) {
                TL_stars.StarGift starGift5 = tyaVar4.h;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null) {
                    int i22 = R.drawable.msg_close;
                    if (z7) {
                        int i23 = i21 + 1;
                        while (true) {
                            if (i23 >= tyaVarArr.length) {
                                break;
                            }
                            tya tyaVar5 = tyaVarArr[i23];
                            if (tyaVar5 != null) {
                                starGift = tyaVar5.h;
                                if ((starGift != null ? starGift : null) != null) {
                                }
                            }
                            i23++;
                        }
                        starGift = null;
                        tya tyaVar6 = tyaVarArr[i21];
                        boolean z8 = (starGift == null || TextUtils.isEmpty(starGift.gift_address)) ? false : z2;
                        ImageView imageView = tyaVar6.f;
                        imageView.setScaleX(0.8f);
                        imageView.setScaleY(0.8f);
                        tyaVar6.n = z8;
                        if (z8) {
                            i22 = R.drawable.mini_replace2;
                        }
                        imageView.setImageResource(i22);
                        z3 = false;
                    } else {
                        ImageView imageView2 = tyaVar4.f;
                        imageView2.setScaleX(0.8f);
                        imageView2.setScaleY(0.8f);
                        z3 = false;
                        tyaVar4.n = false;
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
            tya[] tyaVarArr = this.n;
            if (i >= tyaVarArr.length) {
                return null;
            }
            tya tyaVar = tyaVarArr[i];
            if (tyaVar != null) {
                TL_stars.StarGift starGift = tyaVar.h;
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
            tya[] tyaVarArr = this.n;
            if (i >= tyaVarArr.length) {
                return i2;
            }
            tya tyaVar = tyaVarArr[i];
            if (tyaVar != null) {
                TL_stars.StarGift starGift = tyaVar.h;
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
            tya[] tyaVarArr = this.n;
            if (i >= tyaVarArr.length) {
                return i2;
            }
            tya tyaVar = tyaVarArr[i];
            if (tyaVar != null) {
                TL_stars.StarGift starGift = tyaVar.h;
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

    public void setOnAddGift(lhc lhcVar) {
        this.g0 = lhcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(nhc nhcVar) {
        this.f0 = nhcVar;
    }
}
