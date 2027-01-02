// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w32 extends t02 implements fq7 {
    public eoa A0;
    public float B0;
    public float C0;
    public final e61 D0;
    public boolean E0;
    public final SpannableString F0;
    public final SpannableString G0;
    public String H0;
    public boolean I0;
    public boolean J0;
    public int K0;
    public DecimalFormat L0;
    public final int M;
    public final int[] M0;
    public final w8d N;
    public boolean N0;
    public final FrameLayout O;
    public float O0;
    public final k2g P;
    public boolean P0;
    public final t7 Q;
    public boolean Q0;
    public final t7 R;
    public boolean R0;
    public final ShapeDrawable S;
    public float S0;
    public final q47 T;
    public float T0;
    public jm2 U;
    public float U0;
    public String V;
    public float V0;
    public byte[] W;
    public float W0;
    public float X0;
    public boolean Y0;
    public boolean Z0;
    public boolean a0;
    public boolean a1;
    public boolean b0;
    public boolean b1;
    public boolean c0;
    public uu c1;
    public Activity d0;
    public TL_wallet.walletTransaction d1;
    public int e0;
    public m0g e1;
    public final t1 f0;
    public n3g f1;
    public final LinearLayout g0;
    public boolean g1;
    public final FrameLayout h0;
    public bf h1;
    public final TextView i0;
    public boolean i1;
    public final a3g j0;
    public DecimalFormat j1;
    public final EditTextBoldCursor k0;
    public boolean k1;
    public final xo l0;
    public boolean l1;
    public final TextView m0;
    public float m1;
    public final x76 n0;
    public float n1;
    public final TextView o0;
    public float o1;
    public final TextView p0;
    public int p1;
    public final SpannableString q0;
    public float q1;
    public boolean r0;
    public boolean s0;
    public float t0;
    public ValueAnimator u0;
    public long v0;
    public boolean w0;
    public sh4 x0;
    public final FrameLayout y0;
    public final FrameLayout z0;

    public w32(f12 f12Var, Context context, int i, w8d w8dVar, ave aveVar) {
        super(f12Var, aveVar, context);
        this.v0 = -1L;
        this.B0 = 1.0f;
        this.C0 = 1.0f;
        final byte b = 1;
        this.I0 = true;
        this.K0 = 6;
        this.M0 = new int[2];
        this.p1 = -1;
        this.M = i;
        this.N = w8dVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, f2i.e(-1, -1, 55));
        t7 a = this.d.j2.y().a(31, R.drawable.ic_ab_other);
        this.Q = a;
        a.setContentDescription(md6.M0(2131754834, null));
        a.e(2, R.drawable.msg_addbot, md6.M0(2131742481, null));
        a.e(3, R.drawable.menu_comments, md6.M0(2131742550, null));
        a.setVisibility(8);
        t7 t7Var = new t7(context, null, 0, eve.u0(eve.A6, this.c), false, aveVar);
        this.R = t7Var;
        t7Var.setIcon(R.drawable.ic_ab_other);
        t7Var.setContentDescription(md6.M0(2131754834, null));
        int i2 = eve.c6;
        km9 d0 = eve.d0(eve.u0(i2, this.c), 1, -1);
        bwe M = fwe.M(i2);
        t7Var.setBackground(d0);
        fwe.j(t7Var, d0, null, M, aveVar);
        t7Var.setOnClickListener(new ag((Object) this, (Object) aveVar, i, (byte) 5));
        k2g k2gVar = new k2g(aveVar, context, new nx1(this, w8dVar, (byte) 18), new nx1(this, aveVar, (byte) 17));
        this.P = k2gVar;
        k2gVar.a(w8dVar, this.V);
        addView(k2gVar, f2i.d(-2, 64.0f, 49, 6.0f, 0.0f, 6.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        final byte b2 = 0;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout.addView(frameLayout2, f2i.e(-1, -1, 55));
        t1 t1Var = new t1((byte) 6, context, false);
        this.f0 = t1Var;
        t1Var.setOrientation(1);
        t1Var.setClipChildren(false);
        t1Var.setClipToPadding(false);
        t1Var.setOnClickListener(new View.OnClickListener(this) { // from class: n32
            public final /* synthetic */ w32 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                w32 w32Var = this.b;
                switch (b3) {
                    case 0:
                        w32Var.r0();
                        break;
                    case 1:
                        w32Var.r0();
                        break;
                    case 2:
                        w32Var.r0();
                        break;
                    case 3:
                        w32Var.w0();
                        break;
                    case 4:
                        w32Var.r0();
                        break;
                    case 5:
                        w32Var.o0();
                        break;
                    default:
                        w32Var.s0();
                        break;
                }
            }
        });
        frameLayout2.addView(t1Var, f2i.e(-1, -2, 17));
        a3g a3gVar = new a3g(0, aveVar, context);
        this.j0 = a3gVar;
        a3gVar.setOnClickListener(new View.OnClickListener(this) { // from class: n32
            public final /* synthetic */ w32 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                w32 w32Var = this.b;
                switch (b3) {
                    case 0:
                        w32Var.r0();
                        break;
                    case 1:
                        w32Var.r0();
                        break;
                    case 2:
                        w32Var.r0();
                        break;
                    case 3:
                        w32Var.w0();
                        break;
                    case 4:
                        w32Var.r0();
                        break;
                    case 5:
                        w32Var.o0();
                        break;
                    default:
                        w32Var.s0();
                        break;
                }
            }
        });
        t1Var.addView(a3gVar, f2i.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = a3gVar.getEditText();
        this.k0 = editText;
        editText.setFilters(new InputFilter[]{new o32(this, (byte) 0)});
        editText.setImeOptions(33554438);
        final byte b3 = 2;
        editText.setOnTouchListener(new d7(this, (byte) 2));
        editText.setOnClickListener(new View.OnClickListener(this) { // from class: n32
            public final /* synthetic */ w32 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                w32 w32Var = this.b;
                switch (b32) {
                    case 0:
                        w32Var.r0();
                        break;
                    case 1:
                        w32Var.r0();
                        break;
                    case 2:
                        w32Var.r0();
                        break;
                    case 3:
                        w32Var.w0();
                        break;
                    case 4:
                        w32Var.r0();
                        break;
                    case 5:
                        w32Var.o0();
                        break;
                    default:
                        w32Var.s0();
                        break;
                }
            }
        });
        editText.setOnEditorActionListener(new u6(this, (byte) 7));
        editText.addTextChangedListener(new u(this, (byte) 12));
        SpannableString spannableString = new SpannableString("⇅");
        this.F0 = spannableString;
        jm2 jm2Var = new jm2(R.drawable.wallet_currency_exchange, 0);
        jm2Var.x = 0.72f;
        spannableString.setSpan(jm2Var, 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("G");
        this.G0 = spannableString2;
        jm2 jm2Var2 = new jm2(R.drawable.wallet_gram_small, 0);
        jm2Var2.d = false;
        spannableString2.setSpan(jm2Var2, 0, spannableString2.length(), 33);
        xo xoVar = new xo(context, false, true, true, true, true);
        this.l0 = xoVar;
        xoVar.c.m(0.35f, 320L, 3.5f, q33.h);
        xoVar.setScaleProperty(0.35f);
        xoVar.setText(h0(c.F(i), 0L));
        int i3 = eve.X5;
        int i4 = eve.t6;
        bwe p = fwe.p(i3, i4);
        fwe.m(xoVar, p.a, p.b, 4, 0.0f, aveVar);
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setTypeface(pm.r1("fonts/gram.ttf"));
        xoVar.setGravity(17);
        xoVar.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        xoVar.setAllowCancel(true);
        ShapeDrawable Z = eve.Z(pm.M(14.0f), eve.q1(0.08f, eve.u0(i4, this.c)));
        this.S = Z;
        xoVar.setSizeableBackground(Z);
        t1Var.addView(xoVar, f2i.t(-2, 28, 49, 0, 8, 0, 0));
        bai.a(xoVar);
        final byte b4 = 3;
        xoVar.setOnClickListener(new View.OnClickListener(this) { // from class: n32
            public final /* synthetic */ w32 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                w32 w32Var = this.b;
                switch (b32) {
                    case 0:
                        w32Var.r0();
                        break;
                    case 1:
                        w32Var.r0();
                        break;
                    case 2:
                        w32Var.r0();
                        break;
                    case 3:
                        w32Var.w0();
                        break;
                    case 4:
                        w32Var.r0();
                        break;
                    case 5:
                        w32Var.o0();
                        break;
                    default:
                        w32Var.s0();
                        break;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.h0 = frameLayout3;
        t1Var.addView(frameLayout3, f2i.r(-2, -2, 49));
        LinearLayout linearLayout = new LinearLayout(context);
        this.g0 = linearLayout;
        linearLayout.setOrientation(1);
        frameLayout3.addView(linearLayout, f2i.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.i0 = textView;
        textView.setTextSize(1, 14.0f);
        fwe.X(textView, i4, aveVar);
        textView.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        s98.o(textView, 17, null, 2131742268);
        frameLayout3.addView(textView, f2i.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        bai.a(textView);
        final byte b5 = 4;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: n32
            public final /* synthetic */ w32 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                w32 w32Var = this.b;
                switch (b32) {
                    case 0:
                        w32Var.r0();
                        break;
                    case 1:
                        w32Var.r0();
                        break;
                    case 2:
                        w32Var.r0();
                        break;
                    case 3:
                        w32Var.w0();
                        break;
                    case 4:
                        w32Var.r0();
                        break;
                    case 5:
                        w32Var.o0();
                        break;
                    default:
                        w32Var.s0();
                        break;
                }
            }
        });
        linearLayout.setVisibility(4);
        linearLayout.setAlpha(0.0f);
        linearLayout.setScaleX(0.8f);
        linearLayout.setScaleY(0.8f);
        textView.setVisibility(0);
        textView.setAlpha(1.0f);
        textView.setScaleX(1.0f);
        textView.setScaleY(1.0f);
        this.i1 = false;
        TextView textView2 = new TextView(context);
        this.m0 = textView2;
        q47 q47Var = new q47(0, true, false, null);
        this.T = q47Var;
        q47Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = q47Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, pm.O(0.5f)));
        int i5 = eve.Tl;
        paint.setColor(eve.u0(i5, this.c));
        q47Var.w = Integer.valueOf(eve.u0(i5, this.c));
        textView2.setPadding(pm.M(15.0f), pm.M(7.0f), pm.M(19.0f), pm.M(8.0f));
        textView2.setBackground(q47Var);
        textView2.setTextSize(1, 14.0f);
        fwe.X(textView2, i4, aveVar);
        textView2.setTypeface(pm.o());
        textView2.setVisibility(8);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setMaxLines(4);
        linearLayout.addView(textView2, f2i.t(-2, -2, 49, 32, 12, 32, 0));
        final byte b6 = 5;
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: n32
            public final /* synthetic */ w32 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b6;
                w32 w32Var = this.b;
                switch (b32) {
                    case 0:
                        w32Var.r0();
                        break;
                    case 1:
                        w32Var.r0();
                        break;
                    case 2:
                        w32Var.r0();
                        break;
                    case 3:
                        w32Var.w0();
                        break;
                    case 4:
                        w32Var.r0();
                        break;
                    case 5:
                        w32Var.o0();
                        break;
                    default:
                        w32Var.s0();
                        break;
                }
            }
        });
        bai.b(textView2, 0.02f, 1.2f);
        x76 x76Var = new x76(context, aveVar);
        this.n0 = x76Var;
        fwe.X(x76Var, eve.k7, aveVar);
        fwe.G(x76Var, eve.xi, aveVar);
        x76Var.setTextSize(1, 14.0f);
        x76Var.setGravity(17);
        x76Var.setTypeface(pm.o());
        x76Var.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        u0(false);
        linearLayout.addView(x76Var, f2i.t(-2, -2, 49, 0, 10, 0, 0));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.y0 = frameLayout4;
        frameLayout4.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(12.0f));
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.z0 = frameLayout5;
        frameLayout4.setClipChildren(false);
        frameLayout4.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        frameLayout5.setClipToPadding(false);
        frameLayout4.addView(frameLayout5, f2i.c(-1.0f, -1));
        TextView textView3 = new TextView(context);
        this.o0 = textView3;
        fwe.X(textView3, i4, aveVar);
        textView3.setTextSize(1, 14.0f);
        textView3.setGravity(17);
        frameLayout5.addView(textView3, f2i.e(-1, 20, 55));
        TextView textView4 = new TextView(context);
        this.p0 = textView4;
        fwe.X(textView4, i4, aveVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        textView4.setPadding(0, pm.M(4.0f), 0, pm.M(4.0f));
        textView4.setVisibility(8);
        frameLayout5.addView(textView4, f2i.d(-1, -2.0f, 55, 0.0f, 24.0f, 0.0f, 0.0f));
        SpannableString spannableString3 = new SpannableString(md6.M0(2131748415, null));
        this.q0 = spannableString3;
        spannableString3.setSpan(new hc6(pm.M(80.0f), textView4), 0, spannableString3.length(), 33);
        e61 g = dja.g(24, aveVar, context, true);
        this.D0 = g;
        g.setText(md6.M0(2131742343, null));
        g.setEnabled(false);
        final byte b7 = 6;
        g.setOnClickListener(new View.OnClickListener(this) { // from class: n32
            public final /* synthetic */ w32 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b7;
                w32 w32Var = this.b;
                switch (b32) {
                    case 0:
                        w32Var.r0();
                        break;
                    case 1:
                        w32Var.r0();
                        break;
                    case 2:
                        w32Var.r0();
                        break;
                    case 3:
                        w32Var.w0();
                        break;
                    case 4:
                        w32Var.r0();
                        break;
                    case 5:
                        w32Var.o0();
                        break;
                    default:
                        w32Var.s0();
                        break;
                }
            }
        });
        frameLayout5.addView(g, f2i.e(-1, 48, 87));
        frameLayout.addView(frameLayout4, f2i.d(-1, 92.0f, 87, 0.0f, 0.0f, 0.0f, 70.0f));
        D0(false, false);
        jq7.f(i).b(this, jq7.i4);
        y0();
        this.a0 = true;
        c.F(i).p0(w8dVar, new s32(this, (byte) 1));
    }

    public static int g0(BigDecimal bigDecimal) {
        if (bigDecimal.signum() <= 0) {
            return 9;
        }
        BigDecimal movePointLeft = bigDecimal.movePointLeft(9);
        int i = 0;
        for (BigDecimal movePointLeft2 = BigDecimal.ONE.movePointLeft(1); movePointLeft2.compareTo(movePointLeft) >= 0; movePointLeft2 = movePointLeft2.movePointLeft(1)) {
            i++;
        }
        return i;
    }

    private float getBottomYOnScreen() {
        return j0(this.y0);
    }

    private char getCurrencyDecimalSeparator() {
        upb selectedCurrencyRate = getSelectedCurrencyRate();
        if (selectedCurrencyRate == null || TextUtils.isEmpty(selectedCurrencyRate.decimalSeparator)) {
            return '.';
        }
        return selectedCurrencyRate.decimalSeparator.charAt(0);
    }

    private int getCurrencyFractionDigits() {
        upb selectedCurrencyRate = getSelectedCurrencyRate();
        return selectedCurrencyRate != null ? selectedCurrencyRate.exp : TextUtils.equals(c.F(this.M).h.g(), "USD") ? 2 : 0;
    }

    private BigDecimal getCurrencyPerGram() {
        c F = c.F(this.M);
        F.h.f();
        double h = F.h.h();
        double d = rd7.w1(this.M).r4.k.i;
        return (h <= 0.0d || d <= 0.0d || Double.isNaN(h) || Double.isInfinite(h) || Double.isNaN(d) || Double.isInfinite(d)) ? BigDecimal.ZERO : BigDecimal.valueOf(h).multiply(BigDecimal.valueOf(d));
    }

    private long getGramNanoAmount() {
        BigDecimal p0 = p0(this.k0.getText().toString());
        if (this.J0) {
            BigDecimal currencyPerGram = getCurrencyPerGram();
            if (currencyPerGram.signum() <= 0) {
                return 0L;
            }
            p0 = p0.divide(currencyPerGram, 9, RoundingMode.DOWN).setScale(2, RoundingMode.HALF_UP);
        }
        BigInteger bigInteger = p0.movePointRight(9).toBigInteger();
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            return Long.MAX_VALUE;
        }
        return bigInteger.longValue();
    }

    private String getGramsText() {
        long gramNanoAmount = getGramNanoAmount();
        DecimalFormat decimalFormat = this.j1;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.j1 = decimalFormat;
        }
        return gramNanoAmount > 0 ? decimalFormat.format(BigDecimal.valueOf(gramNanoAmount, 9)) : "";
    }

    private upb getSelectedCurrencyRate() {
        y33 y33Var = c.F(this.M).h;
        iqd f = y33Var.f();
        if (f == null) {
            return null;
        }
        ArrayList<upb> arrayList = f.rates;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            upb upbVar = arrayList.get(i);
            i++;
            upb upbVar2 = upbVar;
            if (upbVar2 != null && TextUtils.equals(upbVar2.currency, y33Var.g())) {
                return upbVar2;
            }
        }
        return null;
    }

    public static String i0(long j) {
        BigDecimal scale = BigDecimal.valueOf(j).movePointLeft(9).setScale(2, RoundingMode.HALF_UP);
        return (scale.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : scale.stripTrailingZeros()).toPlainString();
    }

    public static BigDecimal p0(String str) {
        if (TextUtils.isEmpty(str)) {
            return BigDecimal.ZERO;
        }
        try {
            BigDecimal bigDecimal = new BigDecimal(str.replace(',', '.'));
            return bigDecimal.signum() < 0 ? BigDecimal.ZERO : bigDecimal;
        } catch (NumberFormatException unused) {
            return BigDecimal.ZERO;
        }
    }

    private void setFeeVisibilityProgress(float f) {
        this.t0 = f;
        TextView textView = this.p0;
        textView.setAlpha(f);
        textView.setVisibility(f > 0.0f ? 0 : 8);
        requestLayout();
    }

    public static void t0(SpannableStringBuilder spannableStringBuilder, int i, int i2, char c) {
        int i3 = i + 1;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i2) {
                return;
            }
            if (spannableStringBuilder.charAt(i3) == c && Character.isDigit(spannableStringBuilder.charAt(i3 - 1)) && Character.isDigit(spannableStringBuilder.charAt(i4))) {
                int i5 = i4;
                while (i5 < i2 && Character.isDigit(spannableStringBuilder.charAt(i5))) {
                    i5++;
                }
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), i4, i5, 33);
                return;
            }
            i3 = i4;
        }
    }

    public final void A0() {
        float f;
        View view = this.f0;
        if (view.getHeight() > 0) {
            if (this.y0.getHeight() > 0) {
                float j0 = j0(this.O);
                k2g k2gVar = this.P;
                if (k2gVar.getVisibility() == 0) {
                    f = Math.max(j0, (k2gVar.getScaleY() * (k2gVar.getContentBottom() - k2gVar.getPivotY())) + k2gVar.getPivotY() + j0(k2gVar));
                } else {
                    f = j0;
                }
                float max = Math.max(0.0f, Math.min(Math.min(Math.min((j0 + r2.getHeight()) - ((FrameLayout.LayoutParams) r1.getLayoutParams()).bottomMargin, k0(this.o0)), k0(this.p0)), k0(this.D0)) - f);
                float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(pm.M(12.0f), max / 4.0f) * 2.0f)) / view.getHeight());
                view.setPivotX(view.getWidth() / 2.0f);
                view.setPivotY(view.getHeight() / 2.0f);
                view.setScaleX(min);
                view.setScaleY(min);
                view.setTranslationY(((max / 2.0f) + f) - ((view.getHeight() / 2.0f) + (j0(view) - view.getTranslationY())));
            }
        }
    }

    public final void B0() {
        float max = Math.max(this.C0, Math.max(0.0f, Math.min(1.0f, this.B0)));
        this.C0 = max;
        float f = 1.0f - max;
        float f2 = this.B0;
        boolean z = this.A0 == null && f2 == 1.0f;
        a3g a3gVar = this.j0;
        a3gVar.e(f2, max, z);
        a3gVar.setTranslationY((1.0f - this.B0) * (((this.f0.getHeight() / 2.0f) - a3gVar.getTop()) - (a3gVar.getHeight() / 2.0f)));
        float f3 = this.C0;
        xo xoVar = this.l0;
        xoVar.setAlpha(f3);
        xoVar.setTranslationY(pm.M(16.0f) * f);
        float f4 = this.C0;
        FrameLayout frameLayout = this.h0;
        frameLayout.setAlpha(f4);
        frameLayout.setTranslationY(pm.M(16.0f) * f);
        float f5 = this.C0;
        FrameLayout frameLayout2 = this.z0;
        frameLayout2.setAlpha(f5);
        frameLayout2.setTranslationY(pm.M(24.0f) * f);
    }

    @Override // t02
    public final void C() {
        d0();
        Activity activity = this.d0;
        if (activity != null) {
            try {
                activity.setRequestedOrientation(this.e0);
            } catch (Exception e) {
                xc4.g(e, true);
            }
            this.d0 = null;
        }
        f12 f12Var = this.d;
        f12Var.j2.setDrawGlassTitle(true);
        this.Z0 = false;
        this.a1 = false;
        uu uuVar = this.c1;
        if (uuVar != null) {
            removeCallbacks(uuVar);
            this.c1 = null;
        }
        bf bfVar = this.h1;
        if (bfVar != null) {
            bfVar.dismiss();
        }
        this.Q.setVisibility(8);
        EditTextBoldCursor editTextBoldCursor = this.k0;
        f12Var.j(editTextBoldCursor);
        editTextBoldCursor.clearFocus();
    }

    public final void C0() {
        c0();
        if (!this.P0 || this.f0.getHeight() <= 0) {
            return;
        }
        FrameLayout frameLayout = this.y0;
        if (frameLayout.getHeight() > 0) {
            boolean z = this.Q0;
            float f = this.O0;
            if (!z) {
                f = 1.0f - f;
            }
            float f2 = this.W0;
            float A = vd4.A(this.X0, f2, f, f2);
            float f3 = this.U0;
            float A2 = vd4.A(this.V0, f3, f, f3);
            frameLayout.setTranslationY(A - (getBottomYOnScreen() - frameLayout.getTranslationY()));
            k2g k2gVar = this.P;
            k2gVar.setTranslationY(A2 - (j0(k2gVar) - k2gVar.getTranslationY()));
            A0();
        }
    }

    public final void D0(boolean z, boolean z2) {
        float f;
        float f2;
        if (z2 && this.E0 == z) {
            return;
        }
        this.E0 = z;
        e61 e61Var = this.D0;
        e61Var.animate().cancel();
        TextView textView = this.o0;
        textView.animate().cancel();
        TextView textView2 = this.p0;
        textView2.animate().cancel();
        float f3 = 0.0f;
        if (z) {
            f2 = 1.0f;
            f = 1.0f;
        } else {
            f = 0.8f;
            f2 = 0.0f;
            f3 = pm.M(60.0f);
        }
        if (z2) {
            e61Var.setVisibility(0);
            ViewPropertyAnimator duration = e61Var.animate().alpha(f2).scaleX(f).scaleY(f).setDuration(320L);
            q33 q33Var = q33.h;
            duration.setInterpolator(q33Var).withEndAction(new p32(this, (byte) 1)).start();
            textView.animate().translationY(f3).setDuration(320L).setInterpolator(q33Var).start();
            textView2.animate().translationY(f3).setDuration(320L).setInterpolator(q33Var).start();
            return;
        }
        e61Var.setVisibility(z ? 0 : 4);
        e61Var.setAlpha(f2);
        e61Var.setScaleX(f);
        e61Var.setScaleY(f);
        textView.setTranslationY(f3);
        textView2.setTranslationY(f3);
    }

    @Override // t02
    public final void F(float f, float f2) {
        this.O0 = f;
        C0();
        this.m1 = getBottomYOnScreen();
        this.n1 = j0(this.P);
        this.o1 = this.O.getTranslationY() + r1.getTop();
        this.l1 = true;
    }

    @Override // t02
    public final void G() {
        if (this.P0) {
            boolean z = this.Q0;
            float f = this.O0;
            if (!z) {
                f = 1.0f - f;
            }
            boolean z2 = f < 0.999f && this.l1;
            this.k1 = z2;
            if (z2) {
                post(new p32(this, (byte) 6));
            }
            this.P0 = false;
            c0();
            float bottomYOnScreen = getBottomYOnScreen();
            FrameLayout frameLayout = this.y0;
            frameLayout.setTranslationY(this.X0 - (bottomYOnScreen - frameLayout.getTranslationY()));
            k2g k2gVar = this.P;
            k2gVar.setTranslationY(this.V0 - (j0(k2gVar) - k2gVar.getTranslationY()));
            this.Y0 = true;
            requestLayout();
        }
    }

    @Override // t02
    public final void H(boolean z) {
        this.P0 = true;
        this.Y0 = false;
        this.Q0 = z;
        this.O0 = z ? 0.0f : 1.0f;
        this.l1 = false;
        boolean z2 = this.k1;
        FrameLayout frameLayout = this.O;
        k2g k2gVar = this.P;
        if (z2) {
            this.k1 = false;
            this.W0 = this.m1;
            this.U0 = this.n1;
            this.q1 = this.o1 - frameLayout.getTop();
        } else {
            this.W0 = this.R0 ? this.S0 : getBottomYOnScreen();
            this.U0 = this.R0 ? this.T0 : j0(k2gVar);
            this.q1 = this.p1 >= 0 ? r5 - frameLayout.getTop() : 0.0f;
        }
        this.X0 = getBottomYOnScreen() - this.y0.getTranslationY();
        this.V0 = j0(k2gVar) - k2gVar.getTranslationY();
        C0();
    }

    @Override // t02
    public final void I(int i) {
        if (i == 2) {
            szf.Y0(this.M, this.c, getContext());
        } else if (i == 3) {
            o0();
        }
    }

    @Override // t02
    public final void L() {
        d0();
        v0();
    }

    @Override // t02
    public final void M(int i, int i2) {
        int i3;
        f12 f12Var = this.d;
        boolean z = f12Var.B2.J() > pm.M(20.0f);
        this.N0 = z;
        this.n = z;
        int M = z ? 0 : pm.M(70.0f);
        int round = Math.round(pm.M(32.0f) * this.t0) + pm.M(92.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y0.getLayoutParams();
        layoutParams.height = round;
        layoutParams.bottomMargin = M;
        if (this.N0) {
            i3 = pm.M(56.0f);
            f12Var.M = false;
        } else if (f12Var.l()) {
            i3 = (int) (i2 / 3.5f);
            f12Var.M = true;
        } else {
            i3 = (i2 / 5) << 1;
            f12Var.M = true;
        }
        int d = b50.d(1.0f, i3, 0) + f12Var.W.c;
        FrameLayout frameLayout = this.O;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        if (layoutParams2.topMargin != d) {
            layoutParams2.topMargin = d;
            frameLayout.setLayoutParams(layoutParams2);
        }
        int g = tm6.g(4.0f, d - f12Var.W.c, 0);
        k2g k2gVar = this.P;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) k2gVar.getLayoutParams();
        int max = Math.max(0, this.N0 ? pm.M(4.0f) + a.getCurrentActionBarHeight() : g - pm.M(4.0f));
        if (layoutParams3.topMargin != max) {
            layoutParams3.topMargin = max;
            k2gVar.setLayoutParams(layoutParams3);
        }
        z0();
    }

    @Override // t02
    public final void T(t02 t02Var) {
        Activity X;
        d0();
        Activity activity = this.d0;
        f12 f12Var = this.d;
        if (activity == null && !f12Var.m() && Math.min(f12Var.j0, f12Var.k0) < pm.M(700.0f) && (X = pm.X(getContext())) != null) {
            try {
                this.e0 = X.getRequestedOrientation();
                X.setRequestedOrientation(1);
                this.d0 = X;
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        this.Z0 = false;
        this.b1 = false;
        EditTextBoldCursor editTextBoldCursor = this.k0;
        editTextBoldCursor.setFocusableInTouchMode(true);
        editTextBoldCursor.setShowSoftInputOnFocus(true);
        this.a1 = false;
        this.P0 = false;
        this.k1 = false;
        this.l1 = false;
        this.Y0 = false;
        this.f0.setTranslationY(0.0f);
        this.y0.setTranslationY(0.0f);
        k2g k2gVar = this.P;
        k2gVar.setTranslationY(0.0f);
        k2gVar.setAlpha(1.0f);
        this.R0 = false;
        f12Var.j2.setTitle(md6.M0(2131742339, null));
        f12Var.j2.setDrawGlassTitle(false);
        this.Q.setVisibility(0);
        editTextBoldCursor.clearFocus();
        n0();
        a3g a3gVar = this.j0;
        float f = a3gVar.getDiamondView().f == null ? 1.0f : 0.0f;
        this.C0 = f;
        this.B0 = f;
        B0();
        if (this.B0 < 1.0f) {
            a3gVar.getDiamondView().l(new p32(this, (byte) 5));
        }
    }

    @Override // t02
    public final void U() {
        this.Z0 = true;
        post(new p32(this, (byte) 0));
    }

    @Override // t02
    public final boolean Y() {
        return !this.b1;
    }

    public final void c0() {
        float f;
        boolean z = this.Q0;
        float f2 = this.O0;
        if (!z) {
            f2 = 1.0f - f2;
        }
        if (this.P0) {
            f = (1.0f - f2) * this.q1;
        } else {
            f = 0.0f;
        }
        FrameLayout frameLayout = this.O;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            this.d.q1(this, 0);
        }
    }

    public final void d0() {
        this.j0.getDiamondView().l(null);
        eoa eoaVar = this.A0;
        if (eoaVar != null) {
            eoaVar.d();
        }
        this.B0 = 1.0f;
        B0();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.i4) {
            boolean z = this.w0;
            x0();
            if (z != this.w0) {
                n0();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        x32 x32Var = this.d.l2;
        A0();
        if (this.A0 != null || this.B0 < 1.0f) {
            B0();
        }
        super.dispatchDraw(canvas);
        q0();
    }

    public final String e0(long j, BigDecimal bigDecimal) {
        BigDecimal movePointLeft = BigDecimal.valueOf(j).multiply(bigDecimal).movePointLeft(9);
        int max = Math.max(0, Math.min(getCurrencyFractionDigits(), 20));
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        BigDecimal scale = movePointLeft.setScale(max, roundingMode);
        if (scale.signum() == 0 && movePointLeft.signum() != 0) {
            scale = movePointLeft.setScale(Math.min(20, Math.max(max, movePointLeft.scale())), roundingMode);
        }
        int g0 = g0(bigDecimal);
        if (scale.scale() > g0) {
            scale = scale.setScale(g0, RoundingMode.DOWN);
        }
        BigDecimal multiply = BigDecimal.valueOf(Long.MAX_VALUE, 9).multiply(bigDecimal);
        if (scale.compareTo(multiply) > 0) {
            scale = multiply.setScale(scale.scale(), RoundingMode.DOWN);
        }
        return (scale.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : scale.stripTrailingZeros()).toPlainString();
    }

    @Override // t02
    public int getButtonsHideOffset() {
        return pm.M(62.0f);
    }

    @Override // t02
    public int getCurrentItemTop() {
        FrameLayout frameLayout = this.O;
        int top = frameLayout.getTop() + ((int) frameLayout.getTranslationY());
        if (top <= 0) {
            top = getListTopPadding();
        }
        return pm.M(13.0f) + Math.max(0, top - (pm.M(12.0f) + this.d.W.c));
    }

    @Override // t02
    public int getCustomBackground() {
        return eve.u0(eve.X5, this.c);
    }

    @Override // t02
    public int getFirstOffset() {
        return pm.M(5.0f) + getListTopPadding();
    }

    @Override // t02
    public int getImeMode() {
        return 1;
    }

    @Override // t02
    public int getListTopPadding() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.O.getLayoutParams();
        if (layoutParams == null) {
            return 0;
        }
        return layoutParams.topMargin;
    }

    public byte[] getPublicKey() {
        if (this.W == null) {
            return null;
        }
        int i = 0;
        while (true) {
            byte[] bArr = this.W;
            if (i >= bArr.length) {
                return null;
            }
            if (bArr[i] != 0) {
                return bArr;
            }
            i++;
        }
    }

    public final SpannableStringBuilder h0(c cVar, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("≈ ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(cVar.s(j, false));
        t0(spannableStringBuilder, length, spannableStringBuilder.length(), getCurrencyDecimalSeparator());
        return spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.F0);
    }

    @Override // t02
    public final void i() {
        try {
            t7 t7Var = this.R;
            ave aveVar = this.c;
            if (t7Var != null) {
                t7Var.setIconColor(eve.u0(eve.A6, aveVar));
            }
            ShapeDrawable shapeDrawable = this.S;
            if (shapeDrawable != null) {
                eve.B1(eve.q1(0.08f, eve.u0(eve.t6, aveVar)), shapeDrawable);
                xo xoVar = this.l0;
                if (xoVar != null) {
                    xoVar.invalidate();
                }
            }
            q47 q47Var = this.T;
            if (q47Var != null) {
                int u0 = eve.u0(eve.Tl, aveVar);
                q47Var.c.setColor(u0);
                q47Var.w = Integer.valueOf(u0);
                TextView textView = this.m0;
                if (textView != null) {
                    textView.invalidate();
                }
            }
            jm2 jm2Var = this.U;
            if (jm2Var != null) {
                jm2Var.y = eve.u0(eve.xi, aveVar);
                x76 x76Var = this.n0;
                if (x76Var != null) {
                    x76Var.invalidate();
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // t02
    public final void j(ArrayList arrayList) {
        arrayList.add(this.O);
        arrayList.add(this.P);
    }

    public final float j0(View view) {
        float f = 0.0f;
        while (view.getParent() instanceof View) {
            View view2 = (View) view.getParent();
            f += view.getY() - view2.getScrollY();
            view = view2;
        }
        view.getLocationOnScreen(this.M0);
        return (f + r1[1]) - this.d.H1;
    }

    public final float k0(View view) {
        if (view.getVisibility() != 0 || view.getAlpha() <= 0.0f) {
            return Float.POSITIVE_INFINITY;
        }
        return ((1.0f - view.getScaleY()) * view.getPivotY()) + (j0(view) - this.z0.getTranslationY());
    }

    public final /* synthetic */ CharSequence l0(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        StringBuilder sb = new StringBuilder();
        sb.append(spanned.subSequence(0, i3).toString());
        sb.append((Object) charSequence.subSequence(i, i2));
        sb.append((Object) spanned.subSequence(i4, spanned.length()));
        String sb2 = sb.toString();
        int i5 = 9;
        BigDecimal valueOf = BigDecimal.valueOf(Long.MAX_VALUE, 9);
        if (this.J0) {
            BigDecimal currencyPerGram = getCurrencyPerGram();
            valueOf = valueOf.multiply(currencyPerGram);
            i5 = g0(currencyPerGram);
        }
        int max = Math.max(sb2.indexOf(46), sb2.indexOf(44));
        if (max >= 0 && (sb2.length() - max) - 1 > i5) {
            return spanned.subSequence(i3, i4);
        }
        if (p0(sb2).compareTo(valueOf) > 0) {
            return spanned.subSequence(i3, i4);
        }
        if (i == i2) {
            return null;
        }
        boolean z = false;
        for (int i6 = 0; i6 < sb2.length(); i6++) {
            char charAt = sb2.charAt(i6);
            if (charAt == '.' || charAt == ',') {
                if (z) {
                    return spanned.subSequence(i3, i4);
                }
                z = true;
            }
        }
        if (i3 == 0 && (sb2.startsWith(".") || sb2.startsWith(","))) {
            return "0" + ((Object) charSequence.subSequence(i, i2));
        }
        if (sb2.startsWith("00")) {
            return spanned.subSequence(i3, i4);
        }
        return null;
    }

    public final /* synthetic */ void m0(ValueAnimator valueAnimator) {
        setFeeVisibilityProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void n0() {
        if (this.c0 || TextUtils.isEmpty(this.V)) {
            return;
        }
        sh4 sh4Var = this.x0;
        if (sh4Var != null) {
            sh4Var.run();
            this.x0 = null;
        }
        this.v0 = -1L;
        y0();
        c F = c.F(this.M);
        if (this.w0) {
            this.x0 = F.n(this.V, Math.max(100000000L, getGramNanoAmount()), this.H0, this.I0 ? getPublicKey() : null, new s32(this, (byte) 0));
        }
    }

    public final void o0() {
        if (this.c0 || this.b1 || this.c1 != null || this.h1 != null) {
            return;
        }
        r0();
        uu uuVar = new uu((Object) this, SystemClock.uptimeMillis() + 1500, (byte) 7);
        this.c1 = uuVar;
        post(uuVar);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.Y0) {
            this.Y0 = false;
            this.f0.setTranslationY(0.0f);
            this.y0.setTranslationY(0.0f);
            this.P.setTranslationY(0.0f);
            q0();
        } else if (this.P0) {
            C0();
        }
        A0();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        if (!z) {
            v0();
        }
        super.onWindowFocusChanged(z);
    }

    public final void q0() {
        if (!this.Z0 || this.P0 || this.Y0 || !isAttachedToWindow() || Math.abs(getTranslationY()) >= 0.5f || this.f0.getHeight() <= 0 || this.y0.getHeight() <= 0) {
            return;
        }
        this.S0 = getBottomYOnScreen();
        this.T0 = j0(this.P);
        this.p1 = this.O.getTop();
        this.R0 = true;
    }

    @Override // t02
    public final int r() {
        return 1;
    }

    public final void r0() {
        if (this.c0 || this.b1) {
            return;
        }
        f12 f12Var = this.d;
        if (f12Var.Q) {
            return;
        }
        if (!this.Z0) {
            this.a1 = true;
            return;
        }
        this.a1 = false;
        EditTextBoldCursor editTextBoldCursor = this.k0;
        editTextBoldCursor.setFocusableInTouchMode(true);
        editTextBoldCursor.setShowSoftInputOnFocus(true);
        f12Var.A0(editTextBoldCursor, true);
        editTextBoldCursor.requestFocus();
        f12Var.v(editTextBoldCursor);
        editTextBoldCursor.postDelayed(new p32(this, (byte) 3), 220L);
    }

    @Override // t02
    public final boolean s() {
        f12 f12Var = this.d;
        if (f12Var.B2.J() <= pm.M(20.0f)) {
            return false;
        }
        this.a1 = false;
        uu uuVar = this.c1;
        if (uuVar != null) {
            removeCallbacks(uuVar);
            this.c1 = null;
        }
        EditTextBoldCursor editTextBoldCursor = this.k0;
        editTextBoldCursor.clearFocus();
        f12Var.j(editTextBoldCursor);
        return true;
    }

    public final void s0() {
        e61 e61Var = this.D0;
        if (!e61Var.h0 || e61Var.U) {
            return;
        }
        c F = c.F(this.M);
        long gramNanoAmount = getGramNanoAmount();
        long C = F.C();
        if (!WalletEngine2.isValidAddress(this.V) || gramNanoAmount <= 0) {
            return;
        }
        long f = rd7.w1(this.M).r4.F0.f();
        if (gramNanoAmount < f) {
            String e0 = this.J0 ? e0(f, getCurrencyPerGram()) : i0(f);
            this.k0.setText(e0);
            this.k0.setSelection(e0.length());
            EditTextBoldCursor editTextBoldCursor = this.k0;
            int i = -this.K0;
            this.K0 = i;
            pm.F3(i, editTextBoldCursor, null);
            return;
        }
        if (gramNanoAmount > C) {
            yx0.H.a();
            x76 x76Var = this.n0;
            int i2 = -this.K0;
            this.K0 = i2;
            pm.F3(i2, x76Var, null);
            return;
        }
        rd7 w1 = rd7.w1(this.M);
        long Q1 = w1.Q1(this.N.id);
        final byte b = 0;
        final byte b2 = 1;
        this.g1 = w1.r4.E0.f && Q1 > 0 && (((double) gramNanoAmount) / 1.0E9d) * w1.r4.k.i < (((double) Q1) / 1000.0d) * w1.r4.K3.i;
        this.D0.setLoading(true);
        this.b1 = true;
        this.a1 = false;
        uu uuVar = this.c1;
        if (uuVar != null) {
            removeCallbacks(uuVar);
            this.c1 = null;
        }
        this.d1 = null;
        F.u0(this.N, this.V, gramNanoAmount, this.H0, this.I0 ? getPublicKey() : null, null, null, new xjf(this) { // from class: t32
            public final /* synthetic */ w32 b;

            {
                this.b = this;
            }

            @Override // xjf
            public final void a(Object obj) {
                byte b3 = b;
                w32 w32Var = this.b;
                switch (b3) {
                    case 0:
                        String str = (String) obj;
                        e61 e61Var2 = w32Var.D0;
                        f12 f12Var = w32Var.d;
                        if (!w32Var.c0 && !f12Var.Q) {
                            if (!c.P(str)) {
                                if (!TextUtils.isEmpty(str)) {
                                    e61Var2.setLoading(false);
                                    w32Var.b1 = false;
                                    d41.Y().g0(str, false);
                                    break;
                                } else {
                                    f12Var.dismiss();
                                    break;
                                }
                            } else {
                                e61Var2.setLoading(false);
                                w32Var.b1 = false;
                                break;
                            }
                        }
                        break;
                    default:
                        w32Var.d1 = (TL_wallet.walletTransaction) obj;
                        break;
                }
            }
        }, new xjf(this) { // from class: t32
            public final /* synthetic */ w32 b;

            {
                this.b = this;
            }

            @Override // xjf
            public final void a(Object obj) {
                byte b3 = b2;
                w32 w32Var = this.b;
                switch (b3) {
                    case 0:
                        String str = (String) obj;
                        e61 e61Var2 = w32Var.D0;
                        f12 f12Var = w32Var.d;
                        if (!w32Var.c0 && !f12Var.Q) {
                            if (!c.P(str)) {
                                if (!TextUtils.isEmpty(str)) {
                                    e61Var2.setLoading(false);
                                    w32Var.b1 = false;
                                    d41.Y().g0(str, false);
                                    break;
                                } else {
                                    f12Var.dismiss();
                                    break;
                                }
                            } else {
                                e61Var2.setLoading(false);
                                w32Var.b1 = false;
                                break;
                            }
                        }
                        break;
                    default:
                        w32Var.d1 = (TL_wallet.walletTransaction) obj;
                        break;
                }
            }
        });
    }

    public void setSendTransitionProgress(float f) {
        this.P.setAlpha(1.0f - f);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void u0(boolean z) {
        x76 x76Var = this.n0;
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) md6.M0(2131742427, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) md6.M0(2131742481, null));
            spannableStringBuilder.append((CharSequence) " >");
            jm2 jm2Var = new jm2(R.drawable.settings_arrow, 0);
            jm2Var.y = eve.u0(eve.xi, this.c);
            float O = pm.O(0.66f);
            jm2Var.r = 0.0f;
            jm2Var.s = O;
            this.U = jm2Var;
            spannableStringBuilder.setSpan(jm2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new a41(this, (byte) 4), length, spannableStringBuilder.length(), 33);
            x76Var.setText(spannableStringBuilder);
        }
        x76Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setDuration(320L).setInterpolator(q33.h).start();
    }

    public final void v0() {
        if (!this.b1 || this.c0) {
            return;
        }
        this.a1 = false;
        EditTextBoldCursor editTextBoldCursor = this.k0;
        editTextBoldCursor.setShowSoftInputOnFocus(false);
        editTextBoldCursor.setFocusable(false);
        editTextBoldCursor.clearFocus();
        setFocusableInTouchMode(true);
        requestFocus();
    }

    @Override // t02
    public final void w() {
        if (this.c0) {
            return;
        }
        this.c0 = true;
        d0();
        m0g m0gVar = this.e1;
        if (m0gVar != null) {
            AnimatorSet animatorSet = m0gVar.m;
            if (!m0gVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    m0gVar.a(false);
                }
            }
            this.e1 = null;
        }
        n3g n3gVar = this.f1;
        if (n3gVar != null) {
            AnimatorSet animatorSet2 = n3gVar.m;
            if (!n3gVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    n3gVar.b();
                }
            }
            this.f1 = null;
        }
        ValueAnimator valueAnimator = this.u0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.u0 = null;
        }
        Activity activity = this.d0;
        if (activity != null) {
            try {
                activity.setRequestedOrientation(this.e0);
            } catch (Exception e) {
                xc4.g(e, true);
            }
            this.d0 = null;
        }
        this.g0.animate().cancel();
        this.i0.animate().cancel();
        this.n0.animate().cancel();
        this.D0.animate().cancel();
        this.o0.animate().cancel();
        this.p0.animate().cancel();
        uu uuVar = this.c1;
        if (uuVar != null) {
            removeCallbacks(uuVar);
            this.c1 = null;
        }
        bf bfVar = this.h1;
        if (bfVar != null) {
            bfVar.dismiss();
        }
        sh4 sh4Var = this.x0;
        if (sh4Var != null) {
            sh4Var.run();
            this.x0 = null;
        }
        jq7.f(this.M).n(this, jq7.i4);
        f12 f12Var = this.d;
        f12Var.j2.y().removeView(this.Q);
        f12Var.j(this.k0);
    }

    public final void w0() {
        BigDecimal currencyPerGram = getCurrencyPerGram();
        if (this.J0 || currencyPerGram.signum() > 0) {
            long gramNanoAmount = getGramNanoAmount();
            this.J0 = !this.J0;
            this.j0.d(c.F(this.M), this.J0);
            String e0 = gramNanoAmount <= 0 ? "" : this.J0 ? e0(gramNanoAmount, currencyPerGram) : i0(gramNanoAmount);
            EditTextBoldCursor editTextBoldCursor = this.k0;
            editTextBoldCursor.setText(e0);
            editTextBoldCursor.setSelection(e0.length());
        }
    }

    public final void x0() {
        SpannableStringBuilder h0;
        z0();
        int i = this.M;
        c F = c.F(i);
        long C = F.C();
        long gramNanoAmount = getGramNanoAmount();
        long f = rd7.w1(i).r4.F0.f();
        EditTextBoldCursor editTextBoldCursor = this.k0;
        if (gramNanoAmount > 0 && gramNanoAmount < f) {
            String e0 = this.J0 ? e0(f, getCurrencyPerGram()) : i0(f);
            editTextBoldCursor.setText(e0);
            editTextBoldCursor.setSelection(e0.length());
            int i2 = -this.K0;
            this.K0 = i2;
            pm.F3(i2, editTextBoldCursor, null);
            return;
        }
        boolean z = false;
        boolean z2 = WalletEngine2.isValidAddress(this.V) && gramNanoAmount <= C;
        u0(!TextUtils.isEmpty(editTextBoldCursor.getText()) && gramNanoAmount > C);
        String gramsText = getGramsText();
        boolean z3 = this.V == null && this.a0;
        e61 e61Var = this.D0;
        e61Var.setLoading(z3);
        e61Var.i(TextUtils.isEmpty(gramsText) ? md6.M0(2131742343, null) : md6.V(null, null, 2131742344, c.z(gramsText)), true, true);
        boolean isEmpty = TextUtils.isEmpty(editTextBoldCursor.getText());
        boolean z4 = !isEmpty;
        if (!isEmpty && z2 && !this.b0) {
            z = true;
        }
        e61Var.setEnabled(z);
        D0(z4, this.Z0);
        y0();
        this.j0.d(c.F(i), this.J0);
        if (this.J0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.G0).append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            if (this.L0 == null) {
                DecimalFormat decimalFormat = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(Locale.US));
                this.L0 = decimalFormat;
                decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
            }
            spannableStringBuilder.append((CharSequence) this.L0.format(BigDecimal.valueOf(gramNanoAmount).movePointLeft(9)));
            t0(spannableStringBuilder, length, spannableStringBuilder.length(), '.');
            spannableStringBuilder.append((CharSequence) " ");
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) md6.M0(2131749175, null));
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
            h0 = spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.F0);
        } else {
            h0 = h0(F, gramNanoAmount);
        }
        this.l0.setText(h0);
    }

    public final void y0() {
        int i = this.M;
        c F = c.F(i);
        this.o0.setText(md6.V(null, null, 2131742530, c.z(c.v(F.C(), true))));
        this.w0 = !F.Q() && F.C() >= rd7.w1(i).r4.F0.f();
        boolean z = this.s0 | (!TextUtils.isEmpty(this.k0.getText()));
        this.s0 = z;
        boolean z2 = this.w0 && z;
        if (this.r0 != z2) {
            this.r0 = z2;
            ValueAnimator valueAnimator = this.u0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.u0 = null;
            }
            float f = z2 ? 1.0f : 0.0f;
            if (this.Z0 && isAttachedToWindow()) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.t0, f);
                this.u0 = ofFloat;
                ofFloat.setDuration(320L);
                this.u0.setInterpolator(q33.h);
                this.u0.addUpdateListener(new ds1(this, (byte) 6));
                this.u0.start();
            } else {
                setFeeVisibilityProgress(f);
            }
        }
        long j = this.v0;
        TextView textView = this.p0;
        if (j >= 0) {
            textView.setText(md6.V(null, null, 2131742415, c.y(j, false)));
        } else {
            textView.setText(md6.V(null, null, 2131742415, this.q0));
        }
    }

    public final void z0() {
        TextView textView;
        LinearLayout linearLayout = this.g0;
        if (linearLayout == null || (textView = this.i0) == null) {
            return;
        }
        final byte b = 1;
        final byte b2 = 0;
        final boolean z = getGramNanoAmount() > 0 || this.m0.getVisibility() == 0 || this.N0;
        if (z != this.i1) {
            this.i1 = z;
            linearLayout.setVisibility(0);
            textView.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.8f).scaleY(z ? 1.0f : 0.8f).withEndAction(new Runnable(this) { // from class: r32
                public final /* synthetic */ w32 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    w32 w32Var = this.b;
                    switch (b3) {
                        case 0:
                            w32Var.g0.setVisibility(z2 ? 0 : 4);
                            break;
                        default:
                            w32Var.i0.setVisibility(z2 ? 4 : 0);
                            break;
                    }
                }
            }).setDuration(320L);
            q33 q33Var = q33.h;
            duration.setInterpolator(q33Var).start();
            textView.animate().alpha(z ? 0.0f : 1.0f).scaleX(!z ? 1.0f : 0.8f).scaleY(z ? 0.8f : 1.0f).withEndAction(new Runnable(this) { // from class: r32
                public final /* synthetic */ w32 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    w32 w32Var = this.b;
                    switch (b3) {
                        case 0:
                            w32Var.g0.setVisibility(z2 ? 0 : 4);
                            break;
                        default:
                            w32Var.i0.setVisibility(z2 ? 4 : 0);
                            break;
                    }
                }
            }).setDuration(320L).setInterpolator(q33Var).start();
        }
    }
}
