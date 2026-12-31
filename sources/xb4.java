// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ParagraphStyle;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xb4 extends FrameLayout implements vx5 {
    public static final /* synthetic */ int V0 = 0;
    public boolean A0;
    public float B0;
    public float C0;
    public boolean D0;
    public final Rect E0;
    public final sb4[] F0;
    public int G0;
    public final wb4 H;
    public int H0;
    public int I;
    public int I0;
    public String J;
    public int J0;
    public boolean K;
    public int[] K0;
    public final Drawable L;
    public int[] L0;
    public final c6 M;
    public String[] M0;
    public final ec4 N;
    public float N0;
    public final ob4 O;
    public final Paint O0;
    public final ke P;
    public final TextPaint P0;
    public final ArrayList Q;
    public Drawable Q0;
    public final ArrayList R;
    public final kb4 R0;
    public final ArrayList S;
    public boolean S0;
    public tb4 T;
    public boolean T0;
    public z77 U;
    public boolean U0;
    public ArrayList V;
    public ArrayList W;
    public final int a;
    public boolean a0;
    public final wue b;
    public boolean b0;
    public final wf0 c;
    public boolean c0;
    public final cn d;
    public boolean d0;
    public final rb4[] e;
    public int e0;
    public final TextView[] f;
    public boolean f0;
    public int g0;
    public final boolean[] h;
    public float h0;
    public float i0;
    public float j0;
    public int k0;
    public int l0;
    public int m0;
    public final TextView n;
    public int n0;
    public int o0;
    public float p0;
    public ValueAnimator q0;
    public final TextView r;
    public float r0;
    public final TextView s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final on w;
    public float w0;
    public final TextView x;
    public float x0;
    public final wb4 y;
    public float y0;
    public float z0;

    /* JADX WARN: Multi-variable type inference failed */
    public xb4(int i, wue wueVar, Context context) {
        super(context);
        this.e = new rb4[3];
        this.f = new TextView[3];
        this.h = new boolean[3];
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.j0 = 1.0f;
        this.p0 = 1.0f;
        this.E0 = new Rect();
        this.F0 = new sb4[4];
        int i2 = 0;
        this.K0 = new int[0];
        this.L0 = new int[0];
        this.M0 = new String[0];
        final byte b = 1;
        this.O0 = new Paint(1);
        this.P0 = new TextPaint(1);
        this.R0 = new kb4(this, (byte) 0);
        this.a = i;
        this.b = wueVar;
        setWillNotDraw(false);
        wf0 wf0Var = new wf0(context);
        this.c = wf0Var;
        wf0Var.setRoundRadius(pm.M(8.0f));
        addView(wf0Var);
        int i3 = ave.A6;
        TextView textView = new TextView(context);
        z(textView, 15, i3);
        this.n = textView;
        ws7.i(textView);
        textView.setTypeface(pm.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setCompoundDrawablePadding(pm.M(3.0f));
        addView(textView);
        cn cnVar = new cn(pm.M(16.0f), textView);
        this.d = cnVar;
        cnVar.setBounds(0, 0, pm.M(16.0f), pm.M(16.0f));
        int i4 = ave.k9;
        TextView textView2 = new TextView(context);
        z(textView2, 13, i4);
        this.r = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        z(textView3, 13, i4);
        this.s = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(pm.M(3.0f));
        Drawable mutate = context.getDrawable(R.drawable.msg_views).mutate();
        this.L = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(ave.u0(i4, wueVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        wb4 wb4Var = new wb4(i4, wueVar, context);
        this.y = wb4Var;
        wb4Var.setSingleLine(true);
        wb4Var.setEllipsize(truncateAt);
        addView(wb4Var);
        wb4 wb4Var2 = new wb4(ave.s6, wueVar, context);
        this.H = wb4Var2;
        wb4Var2.setMaxLines(2);
        wb4Var2.setEllipsize(truncateAt);
        int i5 = ave.D6;
        wb4Var2.setLinkTextColor(ave.u0(i5, wueVar));
        addView(wb4Var2);
        on onVar = new on(context);
        onVar.setCacheType(26);
        z(onVar, 15, ave.a9);
        this.w = onVar;
        ws7.i(onVar);
        onVar.setMaxLines(3);
        onVar.setEllipsize(truncateAt);
        onVar.setGravity(8388659);
        addView(onVar);
        c6 c6Var = new c6(context, (byte) 15);
        this.M = c6Var;
        final ec4 ec4Var = new ec4(context, wueVar);
        this.N = ec4Var;
        ec4Var.setMonoCopier(new lb4(this));
        final Object[] objArr = 0 == true ? 1 : 0;
        ec4Var.setOnLinkPressListener(new z96(this) { // from class: mb4
            public final /* synthetic */ xb4 b;

            {
                this.b = this;
            }

            @Override // z96
            public final void a(ClickableSpan clickableSpan) {
                z77 z77Var;
                byte b2 = objArr;
                xb4 xb4Var = this.b;
                switch (b2) {
                    case 0:
                        tb4 tb4Var = xb4Var.T;
                        if (tb4Var != null && (z77Var = xb4Var.U) != null) {
                            if (!((mq7) tb4Var).Z1(z77Var, clickableSpan)) {
                                ((mq7) xb4Var.T).u3.A(ec4Var, xb4Var.U, xb4Var.V, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(xb4Var.N);
                            break;
                        }
                        break;
                    default:
                        if (xb4Var.T != null && xb4Var.U != null) {
                            ec4 ec4Var2 = ec4Var;
                            ec4Var2.performHapticFeedback(0);
                            tb4 tb4Var2 = xb4Var.T;
                            z77 z77Var2 = xb4Var.U;
                            ArrayList arrayList = xb4Var.V;
                            mq7 mq7Var = (mq7) tb4Var2;
                            rq7 rq7Var = mq7Var.F3;
                            oq7 oq7Var = (oq7) rq7Var.Z.get(rq7.I1(mq7Var.q3, z77Var2));
                            if (!(oq7Var != null ? oq7Var.b() : rq7Var.Y.b())) {
                                mq7Var.u3.z(ec4Var2, z77Var2, arrayList, clickableSpan);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        ec4Var.setOnLinkLongPressListener(new z96(this) { // from class: mb4
            public final /* synthetic */ xb4 b;

            {
                this.b = this;
            }

            @Override // z96
            public final void a(ClickableSpan clickableSpan) {
                z77 z77Var;
                byte b2 = b;
                xb4 xb4Var = this.b;
                switch (b2) {
                    case 0:
                        tb4 tb4Var = xb4Var.T;
                        if (tb4Var != null && (z77Var = xb4Var.U) != null) {
                            if (!((mq7) tb4Var).Z1(z77Var, clickableSpan)) {
                                ((mq7) xb4Var.T).u3.A(ec4Var, xb4Var.U, xb4Var.V, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(xb4Var.N);
                            break;
                        }
                        break;
                    default:
                        if (xb4Var.T != null && xb4Var.U != null) {
                            ec4 ec4Var2 = ec4Var;
                            ec4Var2.performHapticFeedback(0);
                            tb4 tb4Var2 = xb4Var.T;
                            z77 z77Var2 = xb4Var.U;
                            ArrayList arrayList = xb4Var.V;
                            mq7 mq7Var = (mq7) tb4Var2;
                            rq7 rq7Var = mq7Var.F3;
                            oq7 oq7Var = (oq7) rq7Var.Z.get(rq7.I1(mq7Var.q3, z77Var2));
                            if (!(oq7Var != null ? oq7Var.b() : rq7Var.Y.b())) {
                                mq7Var.u3.z(ec4Var2, z77Var2, arrayList, clickableSpan);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        ec4Var.setTextSize(1, oia.S0);
        bwe.X(ec4Var, i3, wueVar);
        ec4Var.setLinkTextColor(ave.u0(i5, wueVar));
        ec4Var.setIncludeFontPadding(false);
        ec4Var.setGravity(8388659);
        ws7.i(ec4Var);
        c6Var.addView(ec4Var);
        addView(c6Var);
        int i6 = ave.h6;
        TextView textView4 = new TextView(context);
        z(textView4, 15, i6);
        this.x = textView4;
        textView4.setText(rf6.M0(2131744862, null));
        textView4.setSingleLine(true);
        addView(textView4);
        ke keVar = new ke((byte) 21, context, (Object) this);
        this.P = keVar;
        ob4 ob4Var = new ob4(context, (byte) 0);
        this.O = ob4Var;
        ob4Var.setHorizontalScrollBarEnabled(false);
        ob4Var.setLayoutDirection(0);
        ob4Var.addView(keVar, new FrameLayout.LayoutParams(-2, -1));
        ob4Var.setVisibility(4);
        ob4Var.setOnScrollChangeListener(new lw(this, b));
        addView(ob4Var);
        int i7 = 0;
        while (true) {
            rb4[] rb4VarArr = this.e;
            if (i7 >= rb4VarArr.length) {
                break;
            }
            rb4 rb4Var = new rb4(context);
            rb4VarArr[i7] = rb4Var;
            rb4Var.setRoundRadius(pm.M(8.0f));
            rb4Var.getImageReceiver().n1 = (byte) 1;
            addView(rb4Var);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.f;
            if (i2 >= textViewArr.length) {
                this.P0.setTextSize(pm.M(12.0f));
                this.P0.setTypeface(pm.o());
                this.P0.setColor(-1);
                a();
                return;
            }
            TextView pb4Var = new pb4(context);
            z(pb4Var, 12, ave.A6);
            pb4Var.setTextColor(-1);
            pb4Var.setGravity(17);
            textViewArr[i2] = pb4Var;
            addView(pb4Var);
            i2++;
        }
    }

    public static String E(z77 z77Var) {
        TLRPC.Document I0 = z77Var.I0();
        if (z77.Z4(z77Var.k) && I0 != null) {
            ArrayList<jvb> arrayList = I0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                jvb jvbVar = arrayList.get(i);
                i++;
                jvb jvbVar2 = jvbVar;
                if (jvbVar2 instanceof qvb) {
                    return pm.h0((int) jvbVar2.duration, false, false);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.text.Spannable] */
    public static CharSequence F(int i, TextPaint textPaint, CharSequence charSequence) {
        CharSequence charSequence2 = charSequence;
        charSequence2 = charSequence;
        if (charSequence != null && i > 0) {
            SpannableStringBuilder spannableStringBuilder = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableStringBuilder(charSequence);
            spannableStringBuilder.setSpan(new ub4(textPaint.getFontMetricsInt(), i), 0, spannableStringBuilder.length(), 18);
            charSequence2 = spannableStringBuilder;
        }
        return charSequence2;
    }

    public static SpannableStringBuilder G(CharSequence charSequence, TextPaint textPaint, float f, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼ ");
        fn2 fn2Var = new fn2(R.drawable.msg_translate, 0);
        fn2Var.c(Math.round(textPaint.getTextSize() * 1.15f));
        fn2Var.s = f;
        if (i != 0) {
            fn2Var.y = i;
        }
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public static float e(z77 z77Var) {
        int i;
        int i2;
        TLRPC.Document I0 = z77Var.I0();
        if (I0 != null) {
            ArrayList<jvb> arrayList = I0.attributes;
            int size = arrayList.size();
            i = 0;
            i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                jvb jvbVar = arrayList.get(i3);
                i3++;
                jvb jvbVar2 = jvbVar;
                if ((jvbVar2 instanceof qvb) || (jvbVar2 instanceof ovb)) {
                    i = jvbVar2.w;
                    i2 = jvbVar2.h;
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i <= 0 || i2 <= 0) {
            TLRPC.Photo s = s(z77Var);
            ArrayList<TLRPC.PhotoSize> arrayList2 = s != null ? s.sizes : I0 != null ? I0.thumbs : null;
            TLRPC.PhotoSize y = arrayList2 != null ? le4.y(arrayList2, pm.b1(false), false, null, false) : null;
            if (y != null) {
                i = y.w;
                i2 = y.h;
            }
        }
        if (i <= 0 || i2 <= 0) {
            return 1.0f;
        }
        return i / i2;
    }

    public static int l() {
        return pm.M(oia.S0 + 44);
    }

    public static int n() {
        return rf6.a0 ? pm.M(14.0f) : l();
    }

    public static boolean o(z77 z77Var) {
        if (z77Var.I1 != null) {
            return true;
        }
        if (s(z77Var) != null) {
            return !r0.sizes.isEmpty();
        }
        TLRPC.Document I0 = z77Var.I0();
        return (I0 == null || I0.thumbs.isEmpty()) ? false : true;
    }

    public static TLRPC.Photo s(z77 z77Var) {
        tcd tcdVar;
        fac facVar = z77Var.k;
        if (facVar != null && facVar.rich_message != null) {
            return z77.H1(facVar);
        }
        mfc s1 = z77.s1(facVar);
        TLRPC.Photo photo = s1 != null ? s1.photo : null;
        return (photo != null || s1 == null || (tcdVar = s1.webpage) == null) ? photo : tcdVar.photo;
    }

    public static int t() {
        return Math.max(11, oia.S0 - 1);
    }

    public static float u(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean y(wf0 wf0Var, z77 z77Var, int i, boolean z, String str, boolean z2) {
        BitmapDrawable bitmapDrawable;
        tq5 tq5Var;
        tq5 tq5Var2;
        boolean z3;
        String str2;
        String r;
        String str3;
        BitmapDrawable bitmapDrawable2 = z77Var.I1;
        TLRPC.Photo s = s(z77Var);
        TLRPC.Document I0 = z77Var.I0();
        tq5 tq5Var3 = null;
        if (s != null) {
            TLRPC.PhotoSize y = le4.y(s.sizes, i, z, null, true);
            tq5 j = y != null ? tq5.j(y, s) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = sq5.i(s.sizes);
            }
            TLRPC.PhotoSize y2 = (z2 || i > pm.M(72.0f)) ? le4.y(s.sizes, pm.M(72.0f), true, null, true) : le4.y(s.sizes, 40, false, null, false);
            if (y2 != null && y2 != y) {
                tq5Var3 = tq5.j(y2, s);
            }
            z3 = i > pm.M(72.0f) && y2 != null && y2.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            tq5Var = j;
        } else {
            if (I0 == null) {
                bitmapDrawable = bitmapDrawable2;
                tq5Var = null;
                tq5Var2 = null;
                z3 = false;
                if (tq5Var != null && bitmapDrawable == null && tq5Var2 == null) {
                    return false;
                }
                if (!z2) {
                    r = "72_72";
                    str2 = str;
                } else {
                    if (z3) {
                        str2 = str;
                        str3 = str2;
                        wf0Var.a.X(tq5Var, str2, tq5Var2, str3, bitmapDrawable, 0L, null, z77Var, 1);
                        wf0Var.f();
                        return true;
                    }
                    str2 = str;
                    r = of4.r(str2, "_b");
                }
                str3 = r;
                wf0Var.a.X(tq5Var, str2, tq5Var2, str3, bitmapDrawable, 0L, null, z77Var, 1);
                wf0Var.f();
                return true;
            }
            TLRPC.PhotoSize y3 = le4.y(I0.thumbs, i, z, null, true);
            tq5 d = y3 != null ? tq5.d(y3, I0) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = sq5.i(I0.thumbs);
            }
            TLRPC.PhotoSize y4 = (z2 || i > pm.M(72.0f)) ? le4.y(I0.thumbs, pm.M(72.0f), true, null, true) : le4.y(I0.thumbs, 40, false, null, false);
            if (y4 != null && y4 != y3) {
                tq5Var3 = tq5.d(y4, I0);
            }
            z3 = i > pm.M(72.0f) && y4 != null && y4.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            tq5Var = d;
        }
        tq5Var2 = tq5Var3;
        if (tq5Var != null) {
        }
        if (!z2) {
        }
        str3 = r;
        wf0Var.a.X(tq5Var, str2, tq5Var2, str3, bitmapDrawable, 0L, null, z77Var, 1);
        wf0Var.f();
        return true;
    }

    public final float A(float f, float f2) {
        float f3 = this.p0;
        return f3 >= 1.0f ? f2 : pm.V1(f, f2, f3);
    }

    public final void B() {
        z77 z77Var;
        tb4 tb4Var = this.T;
        if (tb4Var == null || (z77Var = this.U) == null) {
            return;
        }
        mq7 mq7Var = (mq7) tb4Var;
        rq7 rq7Var = mq7Var.F3;
        oq7 oq7Var = (oq7) rq7Var.Z.get(rq7.I1(mq7Var.q3, z77Var));
        if (oq7Var == null) {
            oq7Var = rq7Var.Y;
        }
        float f = oq7Var.a;
        mq7 mq7Var2 = (mq7) this.T;
        oq7 oq7Var2 = (oq7) mq7Var2.F3.a0.get(rq7.I1(mq7Var2.q3, this.U));
        float f2 = oq7Var2 != null ? oq7Var2.a : 0.0f;
        float max = Math.max(0.0f, Math.min(1.0f, f));
        float max2 = Math.max(0.0f, Math.min(1.0f, f2));
        if (this.h0 == max && this.i0 == max2) {
            return;
        }
        this.h0 = max;
        this.i0 = max2;
        boolean z = max >= 1.0f;
        if (this.c0 && z != this.S0) {
            this.S0 = z;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.S;
                if (i >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.Q;
                if (i >= arrayList2.size()) {
                    break;
                }
                if (z77.Z4(((z77) arrayList.get(i)).k)) {
                    ImageReceiver imageReceiver = ((wf0) arrayList2.get(i)).getImageReceiver();
                    imageReceiver.x0 = z;
                    if (z) {
                        imageReceiver.u0(false);
                    } else {
                        imageReceiver.v0();
                        g82.g((View) arrayList2.get(i));
                    }
                }
                i++;
            }
            C();
        }
        requestLayout();
        invalidate();
    }

    public final void C() {
        int i;
        kb4 kb4Var = this.R0;
        pm.r(kb4Var);
        if (isAttachedToWindow() && this.c0 && this.S0) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                ArrayList arrayList = this.S;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.Q;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (z77.Z4(((z77) arrayList.get(i2)).k)) {
                    tn l = ((wf0) arrayList2.get(i2)).getImageReceiver().l();
                    if (l != null && (i = l.d[4]) > 0) {
                        ((pb4) this.R.get(i2)).d(pm.h0(Math.max(0, (i - l.o()) / 1000), false, false));
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                pm.i3(kb4Var, 250L);
            }
        }
    }

    public final void D(boolean z) {
        if (this.U != null) {
            int i = this.I;
            String str = this.J;
            boolean z2 = this.K;
            v();
            if (i == this.I && TextUtils.equals(str, this.J) && z2 == this.K) {
                return;
            }
            boolean z3 = z2 != this.K;
            boolean z4 = z && isAttachedToWindow() && isLaidOut() && getHeight() > 0;
            wb4 wb4Var = this.H;
            wb4 wb4Var2 = this.y;
            if (z4) {
                this.r0 = this.v0;
                this.s0 = this.w0;
                this.t0 = this.x0;
                this.u0 = this.y0;
                this.C0 = A(this.C0, this.B0);
                w();
                sb4[] sb4VarArr = this.F0;
                if (z3) {
                    sb4VarArr[0] = sb4.a(this.w);
                    sb4 a = sb4.a(this.M);
                    sb4VarArr[1] = a;
                    if (a != null) {
                        a.c = true;
                    }
                }
                sb4VarArr[2] = sb4.a(wb4Var2);
                sb4VarArr[3] = sb4.a(wb4Var);
            }
            boolean z5 = wb4Var.getVisibility() == 0;
            boolean z6 = wb4Var2.getVisibility() == 0;
            if (z3) {
                f();
            }
            g();
            this.A0 = z4 && !z5 && wb4Var.getVisibility() == 0;
            this.D0 = z4 && !z6 && wb4Var2.getVisibility() == 0;
            if (!z4) {
                i();
                requestLayout();
                return;
            }
            ValueAnimator valueAnimator = this.q0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.p0 = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.q0 = ofFloat;
            ofFloat.addUpdateListener(new nb4(this, r1));
            this.q0.addListener(new qf2((Object) this, (byte) 26));
            r1 = (this.A0 || this.D0) ? (byte) 1 : (byte) 0;
            this.q0.setDuration(r1 != 0 ? 380L : 320L);
            this.q0.setInterpolator(r1 != 0 ? t43.f : t43.h);
            this.q0.start();
            requestLayout();
        }
    }

    public final void a() {
        int i = this.J0;
        int i2 = oia.S0;
        if (i == i2) {
            return;
        }
        this.J0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.n.setTextSize(1, c50.A(i2, 2.0f, 13.0f, 3.0f));
        this.r.setTextSize(1, f);
        TextView textView = this.s;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.L;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.w.setTextSize(1, t());
        this.N.setTextSize(1, oia.S0);
        this.x.setTextSize(1, t());
        this.y.setTextSize(1, f);
        this.H.setTextSize(1, oia.S0 - 1);
    }

    public final void b(boolean z) {
        int M = pm.M(8.0f);
        rb4[] rb4VarArr = this.e;
        if (!z) {
            rb4VarArr[0].getImageReceiver().p0(M, 0, 0, M);
            rb4VarArr[1].getImageReceiver().p0(0, M, 0, 0);
            rb4VarArr[2].getImageReceiver().p0(0, 0, M, 0);
        } else {
            for (rb4 rb4Var : rb4VarArr) {
                rb4Var.setRoundRadius(M);
            }
        }
    }

    @Override // vx5
    public final void c(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // vx5
    public final void d(Canvas canvas, float f) {
        this.T0 = true;
        draw(canvas);
        this.T0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float M;
        float f4 = this.N0;
        if (f4 == 0.0f) {
            super.dispatchDraw(canvas);
            k(canvas);
            j(canvas);
            return;
        }
        boolean z = rf6.a0;
        int width = getWidth();
        int height = getHeight();
        if (z) {
            float f5 = width;
            f = f5;
            f2 = f5 - f4;
        } else {
            f = f4;
            f2 = 0.0f;
        }
        int i = ave.xi;
        wue wueVar = this.b;
        int u0 = ave.u0(i, wueVar);
        Paint paint = this.O0;
        paint.setColor(u0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.Q0 == null) {
            Drawable mutate = getContext().getDrawable(R.drawable.news_compact).mutate();
            this.Q0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = rf6.M0(2131747844, null);
        float min = Math.min(1.0f, f4 / pm.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (pm.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = pm.M(88.0f) / 2.0f;
        }
        float f7 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float V1 = pm.V1(0.6f, 1.0f, min) * (min >= 1.0f ? 1.1f : 1.0f);
        int M2 = pm.M(24.0f);
        canvas.save();
        canvas.scale(V1, V1, M, f7 - pm.M(8.0f));
        float f8 = M2 / f3;
        this.Q0.setBounds((int) (M - f8), (int) ((f7 - pm.M(8.0f)) - f8), (int) (M + f8), (int) ((f7 - pm.M(8.0f)) + f8));
        int i2 = (int) (min * 255.0f);
        this.Q0.setAlpha(i2);
        this.Q0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.P0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f7 + pm.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(ave.u0(ave.X5, wueVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        k(canvas);
        j(canvas);
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:156:0x02ad, code lost:
    
        if (r10 != null) goto L173;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x016e A[LOOP:2: B:84:0x016c->B:85:0x016e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0195  */
    /* JADX WARN: Type inference failed for: r6v14, types: [android.text.SpannableStringBuilder, int[], java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f() {
        String str;
        ArrayList<fec> arrayList;
        int i;
        CharSequence charSequence;
        int i2;
        int length;
        int i3;
        int i4;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        int i5;
        int i6;
        int length2;
        int i7;
        int i8;
        int i9;
        boolean z2;
        CharSequence charSequence2;
        wue wueVar;
        float f;
        ArrayList<fec> arrayList2;
        CharSequence charSequence3;
        ?? r6;
        boolean isEmpty;
        ec4 ec4Var;
        CharSequence m;
        CharSequence F;
        CharSequence z1;
        ArrayList<fec> arrayList3;
        Object[] objArr;
        int i10;
        boolean o;
        z77 z77Var = this.U;
        fac facVar = z77Var.k;
        long E0 = z77.E0(facVar);
        ArrayList arrayList4 = z77Var.b2;
        if (this.K) {
            TLRPC.TL_textWithEntities tL_textWithEntities = facVar.translatedText;
            str = tL_textWithEntities.text;
            arrayList = tL_textWithEntities.entities;
        } else {
            str = facVar.message;
            arrayList = facVar.entities;
        }
        ArrayList<fec> arrayList5 = arrayList;
        boolean z3 = TextUtils.isEmpty(str) && facVar.rich_message == null;
        if (!z3 || facVar.media == null || z77Var.T3()) {
            i = -1;
        } else {
            ArrayList arrayList6 = this.W;
            mfc mfcVar = z77Var.k.media;
            i = ((mfcVar instanceof hgc) || (mfcVar instanceof kgc) || (mfcVar instanceof wfc) || (mfcVar instanceof TLRPC.TL_messageMediaInvoice)) ? ave.i9 : (z77Var.D != 14 || (mfcVar instanceof egc) || (arrayList6 != null && arrayList6.size() > 1)) ? ave.j9 : ave.i9;
        }
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList7 = this.W;
            if (arrayList7 == null || arrayList7.size() <= 1) {
                charSequence = z77Var.D == 14 ? c50.j("🎧 \u2068", z77Var.B1(true), " - ", z77Var.D1(true), "\u2069") : z77Var.v;
            } else {
                int size = arrayList7.size();
                boolean z4 = false;
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList7.get(i11);
                    i11++;
                    z77 z77Var2 = (z77) obj;
                    z4 |= z77.Z4(z77Var2.k) || z77Var2.u4();
                }
                charSequence = rf6.G(arrayList7.size(), z4 ? "Media" : "Photos", new Object[0]);
            }
        } else {
            charSequence = str;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
        boolean isEmpty2 = TextUtils.isEmpty(str);
        on onVar = this.w;
        if (!isEmpty2 && arrayList5 != null && !arrayList5.isEmpty() && spannableStringBuilder2.length() == str.length()) {
            z77.Q5(spannableStringBuilder2, arrayList5, onVar.getPaint().getFontMetricsInt(), false);
        }
        if (!z3 && z77Var.z != null) {
            ArrayList arrayList8 = this.W;
            if (arrayList8 != null && !arrayList8.isEmpty()) {
                int size2 = arrayList8.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size2) {
                        o = false;
                        break;
                    }
                    Object obj2 = arrayList8.get(i12);
                    i12++;
                    if (o((z77) obj2)) {
                        o = true;
                        break;
                    }
                }
            } else {
                o = o(z77Var);
            }
            if (!o) {
                i2 = 0;
                spannableStringBuilder2.insert(0, (CharSequence) (z77.Z4(z77Var.k) ? "📹 " : z77.f5(z77Var.k) ? "🎤 " : z77Var.W3() ? "🎧 " : z77.f4(z77Var.k) ? "🖼 " : "📎 "));
                tx3[] tx3VarArr = (tx3[]) spannableStringBuilder2.getSpans(i2, spannableStringBuilder2.length(), tx3.class);
                length = tx3VarArr.length;
                for (i3 = i2; i3 < length; i3++) {
                    spannableStringBuilder2.removeSpan(tx3VarArr[i3]);
                }
                for (i4 = 0; i4 < spannableStringBuilder2.length(); i4++) {
                    if (spannableStringBuilder2.charAt(i4) == '\n') {
                        spannableStringBuilder2.replace(i4, i4 + 1, (CharSequence) " ");
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    spannableStringBuilder = spannableStringBuilder2;
                    z = z3;
                    i5 = i;
                    i6 = 0;
                    z77.b(spannableStringBuilder, arrayList5, false, true, false, false, 0);
                } else {
                    z = z3;
                    spannableStringBuilder = spannableStringBuilder2;
                    i5 = i;
                    i6 = 0;
                }
                Object[] spans = spannableStringBuilder.getSpans(i6, spannableStringBuilder.length(), Object.class);
                length2 = spans.length;
                i7 = i6;
                while (i7 < length2) {
                    Object obj3 = spans[i7];
                    if ((obj3 instanceof ClickableSpan) || (obj3 instanceof dff) || (obj3 instanceof TypefaceSpan) || (obj3 instanceof qk2) || (obj3 instanceof mk2) || (obj3 instanceof p69) || (obj3 instanceof ParagraphStyle)) {
                        arrayList3 = arrayList5;
                        objArr = spans;
                        i10 = length2;
                        spannableStringBuilder.removeSpan(obj3);
                    } else if ((obj3 instanceof xef) || ((obj3 instanceof StyleSpan) && ((StyleSpan) obj3).getStyle() == 1)) {
                        arrayList3 = arrayList5;
                        objArr = spans;
                        i10 = length2;
                        spannableStringBuilder.removeSpan(obj3);
                    } else {
                        if (obj3 instanceof rte) {
                            qte qteVar = ((rte) obj3).b;
                            arrayList3 = arrayList5;
                            if (qteVar.b() == pm.o()) {
                                int spanStart = spannableStringBuilder.getSpanStart(obj3);
                                int spanEnd = spannableStringBuilder.getSpanEnd(obj3);
                                objArr = spans;
                                int spanFlags = spannableStringBuilder.getSpanFlags(obj3);
                                i10 = length2;
                                qte qteVar2 = new qte(qteVar);
                                qteVar2.a &= -2;
                                spannableStringBuilder.removeSpan(obj3);
                                if (qteVar2.a != 0) {
                                    spannableStringBuilder.setSpan(new rte(qteVar2, 0), spanStart, spanEnd, spanFlags);
                                }
                            }
                        } else {
                            arrayList3 = arrayList5;
                        }
                        objArr = spans;
                        i10 = length2;
                    }
                    i7++;
                    arrayList5 = arrayList3;
                    spans = objArr;
                    length2 = i10;
                }
                ArrayList<fec> arrayList9 = arrayList5;
                wue wueVar2 = this.b;
                i8 = i5;
                if (i8 < 0) {
                    i9 = 0;
                    spannableStringBuilder.setSpan(new nq4(i8, wueVar2), 0, spannableStringBuilder.length(), 33);
                } else {
                    i9 = 0;
                }
                if (arrayList4 != null || arrayList4.isEmpty()) {
                    z2 = true;
                } else {
                    int indexOf = spannableStringBuilder.toString().toLowerCase().indexOf((String) arrayList4.get(i9));
                    if (indexOf > 40) {
                        for (int i13 = indexOf - 20; i13 < indexOf; i13++) {
                            if (Character.isWhitespace(spannableStringBuilder.charAt(i13))) {
                                z2 = true;
                                spannableStringBuilder.delete(0, i13 + 1);
                                spannableStringBuilder.insert(0, (CharSequence) "…");
                                break;
                            }
                        }
                    }
                    z2 = true;
                    charSequence2 = pm.z1(spannableStringBuilder, arrayList4, wueVar2);
                }
                charSequence2 = spannableStringBuilder;
                onVar.setText(F(t() != 15 ? Math.max(pm.M(1.0f), (int) (pm.M(19.0f) - onVar.getPaint().getFontSpacing())) : pm.M(1.0f), onVar.getPaint(), wx3.m(charSequence2, onVar.getPaint().getFontMetricsInt(), false, null, 0)));
                this.j0 = 1.0f;
                if (TextUtils.isEmpty(str)) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str);
                    r6 = 0;
                    wueVar = wueVar2;
                    arrayList2 = arrayList9;
                    z77.b(spannableStringBuilder3, arrayList2, false, true, false, false, 0);
                    charSequence3 = spannableStringBuilder3;
                    f = 1.0f;
                } else {
                    wueVar = wueVar2;
                    f = 1.0f;
                    Object obj4 = null;
                    arrayList2 = arrayList9;
                    if (!z || this.S.isEmpty()) {
                        charSequence3 = z77Var.v;
                        r6 = obj4;
                        if (i8 >= 0) {
                            r6 = obj4;
                            if (!TextUtils.isEmpty(charSequence3)) {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(charSequence3);
                                spannableStringBuilder4.setSpan(new nq4(i8, wueVar), 0, spannableStringBuilder4.length(), 33);
                                charSequence3 = spannableStringBuilder4;
                                r6 = obj4;
                            }
                        }
                    } else {
                        charSequence3 = null;
                        r6 = obj4;
                    }
                }
                isEmpty = TextUtils.isEmpty(charSequence3);
                this.b0 = !isEmpty;
                if (!isEmpty && arrayList4 != null && !arrayList4.isEmpty() && (z1 = pm.z1(charSequence3, arrayList4, wueVar)) != null) {
                    charSequence3 = z1;
                }
                boolean z5 = this.b0;
                ec4Var = this.N;
                m = !z5 ? wx3.m(charSequence3, ec4Var.getPaint().getFontMetricsInt(), false, r6, 0) : r6;
                if (this.b0 && !TextUtils.isEmpty(str) && arrayList2 != null && !arrayList2.isEmpty() && m.length() == str.length()) {
                    m = z77.Q5(m, arrayList2, ec4Var.getPaint().getFontMetricsInt(), false);
                }
                ec4Var.setAccentColor(this.g0);
                F = !this.b0 ? F(pm.M(f), ec4Var.getPaint(), new SpannableStringBuilder(m)) : r6;
                boolean z6 = (!facVar.noforwards || gg7.w1(this.a).I2(E0)) ? z2 : false;
                ec4Var.W = false;
                ec4Var.a0 = false;
                ec4Var.e0 = 0;
                if (F != null) {
                    ec4Var.d0 = r6;
                    ec4Var.setText((CharSequence) r6);
                } else {
                    SpannableStringBuilder spannableStringBuilder5 = F instanceof SpannableStringBuilder ? (SpannableStringBuilder) F : new SpannableStringBuilder(F);
                    for (qk2 qk2Var : (qk2[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), qk2.class)) {
                        int spanStart2 = spannableStringBuilder5.getSpanStart(qk2Var);
                        int spanEnd2 = spannableStringBuilder5.getSpanEnd(qk2Var);
                        if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                            spannableStringBuilder5.setSpan(new ac4(qk2Var, spanStart2 == 0 ? z2 : false, (spanEnd2 >= spannableStringBuilder5.length() || spanEnd2 + 1 >= spannableStringBuilder5.length()) ? z2 : false, z6, ec4Var.getPaint()), spanStart2, spanEnd2, 33);
                        }
                    }
                    for (q69 q69Var : (q69[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), q69.class)) {
                        int spanStart3 = spannableStringBuilder5.getSpanStart(q69Var);
                        int spanEnd3 = spannableStringBuilder5.getSpanEnd(q69Var);
                        if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                            q69Var.b = false;
                            spannableStringBuilder5.setSpan(new dc4(pm.M(oia.S0 - 2)), spanStart3, spanEnd3, 33);
                        }
                    }
                    ec4Var.d0 = spannableStringBuilder5;
                    ec4Var.f(spannableStringBuilder5);
                    ec4Var.requestLayout();
                }
                ec4Var.setAlpha(f);
            }
        }
        i2 = 0;
        tx3[] tx3VarArr2 = (tx3[]) spannableStringBuilder2.getSpans(i2, spannableStringBuilder2.length(), tx3.class);
        length = tx3VarArr2.length;
        while (i3 < length) {
        }
        while (i4 < spannableStringBuilder2.length()) {
        }
        if (TextUtils.isEmpty(str)) {
        }
        Object[] spans2 = spannableStringBuilder.getSpans(i6, spannableStringBuilder.length(), Object.class);
        length2 = spans2.length;
        i7 = i6;
        while (i7 < length2) {
        }
        ArrayList<fec> arrayList92 = arrayList5;
        wue wueVar22 = this.b;
        i8 = i5;
        if (i8 < 0) {
        }
        if (arrayList4 != null) {
        }
        z2 = true;
        charSequence2 = spannableStringBuilder;
        onVar.setText(F(t() != 15 ? Math.max(pm.M(1.0f), (int) (pm.M(19.0f) - onVar.getPaint().getFontSpacing())) : pm.M(1.0f), onVar.getPaint(), wx3.m(charSequence2, onVar.getPaint().getFontMetricsInt(), false, null, 0)));
        this.j0 = 1.0f;
        if (TextUtils.isEmpty(str)) {
        }
        isEmpty = TextUtils.isEmpty(charSequence3);
        this.b0 = !isEmpty;
        if (!isEmpty) {
            charSequence3 = z1;
        }
        boolean z52 = this.b0;
        ec4Var = this.N;
        if (!z52) {
        }
        if (this.b0) {
            m = z77.Q5(m, arrayList2, ec4Var.getPaint().getFontMetricsInt(), false);
        }
        ec4Var.setAccentColor(this.g0);
        if (!this.b0) {
        }
        if (facVar.noforwards) {
        }
        ec4Var.W = false;
        ec4Var.a0 = false;
        ec4Var.e0 = 0;
        if (F != null) {
        }
        ec4Var.setAlpha(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011b A[LOOP:0: B:41:0x0119->B:42:0x011b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        int i;
        CharSequence charSequence;
        String a0;
        boolean z;
        wb4 wb4Var;
        SpannableStringBuilder G;
        String H0;
        int i2 = this.I;
        String str = this.J;
        String A0 = (str == null || "?".equals(str) || (H0 = paf.H0(str, null, null)) == null) ? null : paf.A0(H0);
        String M0 = i2 == 1 ? rf6.M0(2131747787, null) : i2 == 2 ? A0 != null ? A0 : "" : null;
        boolean z2 = i2 == 1;
        wb4 wb4Var2 = this.y;
        if (wb4Var2.R != z2) {
            wb4Var2.R = z2;
            wb4Var2.invalidate();
        }
        wb4Var2.setText(M0 == null ? null : G(M0, wb4Var2.getPaint(), pm.M(1.0f), 0));
        this.B0 = i2 != 2 ? 0.0f : 1.0f;
        wb4Var2.setVisibility(M0 == null ? 8 : 0);
        if (i2 == 1) {
            charSequence = rf6.M0(2131747788, null);
        } else {
            if (i2 == 2 || i2 == 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i2 == 2) {
                    String str2 = this.J;
                    if (A0 == null) {
                        a0 = rf6.M0(2131747791, null);
                    } else {
                        boolean[] zArr = new boolean[1];
                        String H02 = paf.H0(str2, null, zArr);
                        a0 = (!zArr[0] || H02 == null) ? rf6.a0(null, null, 2131747789, A0) : rf6.a0(null, null, 2131747790, H02);
                    }
                    spannableStringBuilder.append((CharSequence) a0);
                    spannableStringBuilder.append((CharSequence) " ");
                }
                String M02 = rf6.M0(i2 == 2 ? 2131744857 : 2131747806, null);
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) M02);
                int u0 = i2 == 3 ? ave.u0(ave.D6, this.b) : 0;
                spannableStringBuilder.setSpan(new g41(this, (byte) 5), length, spannableStringBuilder.length(), 33);
                i = u0;
                charSequence = spannableStringBuilder;
                z = i2 == 1;
                wb4Var = this.H;
                if (wb4Var.R != z) {
                    wb4Var.R = z;
                    wb4Var.invalidate();
                }
                G = charSequence != null ? G(charSequence, wb4Var.getPaint(), 0.0f, i) : null;
                if (i != 0 && qp8.B(G)) {
                    for (ClickableSpan clickableSpan : (ClickableSpan[]) G.getSpans(0, G.length(), ClickableSpan.class)) {
                        G.setSpan(clickableSpan, 0, G.getSpanEnd(clickableSpan), 33);
                    }
                }
                if (!TextUtils.equals(wb4Var.getText(), G != null ? G : "")) {
                    wb4Var.b.e(false);
                }
                wb4Var.setText(G);
                wb4Var.setVisibility(charSequence == null ? 8 : 0);
            }
            charSequence = null;
        }
        i = 0;
        if (i2 == 1) {
        }
        wb4Var = this.H;
        if (wb4Var.R != z) {
        }
        if (charSequence != null) {
        }
        if (i != 0) {
            while (r5 < r4) {
            }
        }
        if (!TextUtils.equals(wb4Var.getText(), G != null ? G : "")) {
        }
        wb4Var.setText(G);
        wb4Var.setVisibility(charSequence == null ? 8 : 0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<z77> getMedia() {
        return this.S;
    }

    public z77 getMessage() {
        return this.U;
    }

    public int getMorphHeight() {
        return Math.round(pm.Y1(this.h0, this.k0, this.l0));
    }

    public float getProgress() {
        return this.h0;
    }

    public float getShowMoreBottom() {
        TextView textView = this.x;
        return (textView.getScaleY() * textView.getMeasuredHeight()) + textView.getY();
    }

    public final boolean h(z77 z77Var) {
        if (!z77.Z4(z77Var.k) || z77Var.u4()) {
            return false;
        }
        boolean z = oia.a;
        if (!a3i.e(1024) || z77Var.L3() || z77Var.E2()) {
            return false;
        }
        if (z77Var.z0 || z77Var.y0) {
            return true;
        }
        return z77Var.B() && ls3.q(this.a).d(z77Var);
    }

    public final void i() {
        ValueAnimator valueAnimator = this.q0;
        if (valueAnimator != null) {
            this.q0 = null;
            valueAnimator.cancel();
        }
        this.p0 = 1.0f;
        this.A0 = false;
        this.D0 = false;
        w();
    }

    public final void j(Canvas canvas) {
        if (!this.f0 || this.T0) {
            return;
        }
        float Y1 = pm.Y1(this.h0, pm.M(14.0f), l());
        if (rf6.a0) {
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - Y1, getHeight() - 1, ave.h0);
        } else {
            canvas.drawLine(Y1, getHeight() - 1, getWidth(), getHeight() - 1, ave.h0);
        }
    }

    public final void k(Canvas canvas) {
        if (this.p0 < 1.0f) {
            for (sb4 sb4Var : this.F0) {
                if (sb4Var != null) {
                    Paint paint = sb4Var.d;
                    Bitmap bitmap = sb4Var.b;
                    View view = sb4Var.a;
                    if (sb4Var.e > 0.0f && !bitmap.isRecycled()) {
                        canvas.save();
                        canvas.translate(view.getLeft(), view.getTop());
                        canvas.concat(view.getMatrix());
                        paint.setAlpha((int) (Math.min(1.0f, sb4Var.e) * 255.0f));
                        if (sb4Var.c) {
                            canvas.clipRect(0, 0, Math.max(bitmap.getWidth(), view.getWidth()), Math.max(view.getHeight(), 1));
                        }
                        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                        canvas.restore();
                    }
                }
            }
        }
    }

    public final float m(int i) {
        float f = this.p0;
        if (f >= 1.0f || this.F0[i] == null) {
            return 1.0f;
        }
        return f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        D(false);
        if (this.c0) {
            C();
        }
        this.d.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
        pm.r(this.R0);
        this.d.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x041f A[EDGE_INSN: B:115:0x041f->B:116:0x041f BREAK  A[LOOP:0: B:70:0x0383->B:103:0x0414], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0514 A[EDGE_INSN: B:163:0x0514->B:164:0x0514 BREAK  A[LOOP:2: B:135:0x048f->B:157:0x050d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0407  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        wb4 wb4Var;
        float f3;
        float A;
        sb4 sb4Var;
        sb4 sb4Var2;
        int i5;
        sb4 sb4Var3;
        sb4 sb4Var4;
        float f4;
        boolean z2;
        float f5;
        int M;
        boolean z3;
        int i6;
        int size;
        TextView[] textViewArr;
        boolean z4;
        int i7;
        int M2;
        int i8;
        int i9;
        int i10;
        float x;
        boolean z5;
        int measuredWidth = getMeasuredWidth();
        float f6 = this.h0;
        boolean z6 = rf6.a0;
        int round = Math.round(((((oia.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f);
        int i11 = oia.S0 + 20;
        float f7 = round;
        int M3 = pm.M(f7);
        View view = this.r;
        int measuredHeight = view.getMeasuredHeight();
        TextView textView = this.n;
        float max = (Math.max(M3, Math.max(measuredHeight, Math.round(textView.getMeasuredHeight() * 0.8666667f))) / 2.0f) + pm.M(10.0f);
        float M4 = pm.M(12.0f);
        int M5 = pm.M(20.0f);
        int measuredHeight2 = textView.getMeasuredHeight();
        int measuredHeight3 = view.getMeasuredHeight();
        View view2 = this.s;
        float V1 = pm.V1(max, (Math.max(M5, Math.max(measuredHeight2, Math.max(measuredHeight3, view2.getMeasuredHeight()))) / 2.0f) + M4, f6);
        float f8 = i11;
        int M6 = pm.M(f8) / 2;
        wf0 wf0Var = this.c;
        wf0Var.setRoundRadius(M6);
        r(wf0Var, pm.M(14.0f), pm.V1(max - (pm.M(f7) / 2.0f), pm.M(12.0f), f6), pm.V1(f7, f8, f6) / f8);
        float V12 = pm.V1(0.8666667f, 1.0f, this.h0);
        float measuredWidth2 = textView.getMeasuredWidth() * V12;
        int M7 = pm.M(round + 20);
        int l = l();
        textView.setTextColor(en2.f(f6, ave.u0(ave.A6, this.b), this.g0));
        float Y1 = pm.Y1(f6, M7, l);
        r(textView, Y1, V1 - ((textView.getMeasuredHeight() * V12) / 2.0f), V12);
        float m = m(2);
        if (this.D0) {
            float f9 = this.p0;
            if (f9 < 1.0f) {
                f2 = pm.V1(0.6f, 1.0f, f9);
                f = u(this.p0, 0.0f, 0.6f);
                wb4Var = this.y;
                int measuredHeight4 = wb4Var.getMeasuredHeight();
                int measuredWidth3 = wb4Var.getMeasuredWidth();
                r(wb4Var, Y1 + measuredWidth2 + pm.M(6.0f), V1 - ((measuredHeight4 * f2) / 2.0f), f2);
                if (this.p0 >= 1.0f) {
                    f3 = V1;
                    int ceil = (int) Math.ceil(Math.max(0.0f, this.y0 - pm.M(6.0f)) / f2);
                    boolean z7 = rf6.a0;
                    Rect rect = this.E0;
                    if (z7) {
                        rect.set(measuredWidth3 - ceil, 0, measuredWidth3, measuredHeight4);
                    } else {
                        rect.set(0, 0, ceil, measuredHeight4);
                    }
                    wb4Var.setClipBounds(rect);
                } else {
                    f3 = V1;
                    if (wb4Var.getClipBounds() != null) {
                        wb4Var.setClipBounds(null);
                    }
                }
                float u = 1.0f - u(f6, 0.0f, 0.5f);
                wb4Var.setAlpha(f * u);
                A = A(this.C0, this.B0);
                if (wb4Var.W != A) {
                    wb4Var.W = A;
                    wb4Var.f();
                }
                sb4[] sb4VarArr = this.F0;
                sb4Var = sb4VarArr[2];
                if (sb4Var != null) {
                    sb4Var.e = (1.0f - this.p0) * u;
                }
                float V13 = pm.V1(M7 + measuredWidth2 + pm.M(6.0f) + this.y0, (measuredWidth - pm.M(14.0f)) - view.getMeasuredWidth(), f6);
                float measuredHeight5 = f3 - (view.getMeasuredHeight() / 2.0f);
                r(view, V13, measuredHeight5, 1.0f);
                float V14 = pm.V1(0.7f, 1.0f, f6);
                r(view2, (V13 - pm.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight5, 1.0f);
                view2.setPivotX(!rf6.a0 ? 0.0f : view2.getMeasuredWidth());
                view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
                view2.setScaleX(V14);
                view2.setScaleY(V14);
                view2.setAlpha(f6);
                float Y12 = pm.Y1(f6, pm.M(14.0f), l);
                float Y13 = pm.Y1(f6, this.m0, this.n0);
                float u2 = u(f6, 0.0f, 0.6f);
                float u3 = u(f6, 0.3f, 1.0f);
                float V15 = pm.V1(1.0f, oia.S0 / t(), f6);
                View view3 = this.w;
                r(view3, Y12, Y13, V15);
                view3.setVisibility(u2 >= 1.0f ? 0 : 4);
                float f10 = 1.0f - u2;
                view3.setAlpha(m(0) * this.j0 * f10);
                sb4Var2 = sb4VarArr[0];
                if (sb4Var2 != null) {
                    sb4Var2.e = (1.0f - this.p0) * this.j0 * f10;
                }
                float V16 = pm.V1(t() / oia.S0, 1.0f, f6);
                float Y14 = pm.Y1(f6, this.m0, this.o0);
                i5 = 3;
                float m2 = m(3);
                if (this.A0) {
                    float f11 = this.p0;
                    if (f11 < 1.0f) {
                        Y14 = dd8.u(this.z0, this.x0, V16, Y14);
                        m2 = u(f11, 0.2f, 1.0f);
                    }
                }
                View view4 = this.H;
                r(view4, Y12, Y14, V16);
                view4.setAlpha(m2 * u3);
                sb4Var3 = sb4VarArr[3];
                if (sb4Var3 != null) {
                    sb4Var3.e = (1.0f - this.p0) * u3;
                }
                View view5 = this.M;
                r(view5, Y12, Y13, V16);
                ec4 ec4Var = this.N;
                ec4Var.layout(0, 0, ec4Var.getMeasuredWidth(), ec4Var.getMeasuredHeight());
                view5.setAlpha(m(1) * u3);
                sb4Var4 = sb4VarArr[1];
                if (sb4Var4 != null) {
                    sb4Var4.e = (1.0f - this.p0) * u3;
                }
                view5.setVisibility((this.b0 || u3 <= 0.0f) ? 4 : 0);
                boolean z8 = this.H0 >= this.G0;
                f4 = 4.0f;
                float M8 = ((pm.M(4.0f) + view5.getMeasuredHeight()) * V16) + Y13;
                View view6 = this.x;
                r(view6, Y12, M8, 1.0f);
                float f12 = !z8 ? (1.0f - this.i0) * u3 : 0.0f;
                view6.setAlpha(f12);
                view6.setVisibility(f12 <= 0.0f ? 0 : 4);
                int measuredHeight6 = view5.getMeasuredHeight() + (!z8 ? Math.round((1.0f - this.i0) * (pm.M(4.0f) + Math.max(pm.M(20.0f), view6.getMeasuredHeight()))) : 0);
                z2 = this.b0;
                int i12 = this.n0;
                f5 = 8.0f;
                if (z2) {
                    M = pm.M(4.0f);
                } else {
                    i12 += measuredHeight6;
                    M = pm.M(8.0f);
                }
                int i13 = M + i12;
                ob4 ob4Var = this.O;
                ob4Var.layout(0, i13, measuredWidth, ob4Var.getMeasuredHeight() + i13);
                z3 = f6 <= 0.0f && !this.S.isEmpty();
                ob4Var.setVisibility(z3 ? 0 : 4);
                if (z3) {
                    q();
                }
                i6 = 0;
                while (true) {
                    ArrayList arrayList = this.Q;
                    size = arrayList.size();
                    textViewArr = this.f;
                    if (i6 < size) {
                        break;
                    }
                    ArrayList arrayList2 = this.R;
                    pb4 pb4Var = (pb4) arrayList2.get(i6);
                    float f13 = f5;
                    boolean z9 = i6 < this.e0 && p(i6);
                    float f14 = f4;
                    if (i6 < this.e0 && i6 < textViewArr.length) {
                        boolean[] zArr = this.h;
                        if (z9 != zArr[i6]) {
                            zArr[i6] = z9;
                            if (z9) {
                                z5 = false;
                                if (pb4Var.b) {
                                    pb4Var.c(false, false);
                                    pb4Var.c(true, true);
                                }
                            } else {
                                ((pb4) textViewArr[i6]).a(pb4Var);
                                z5 = false;
                                ((pb4) textViewArr[i6]).c(false, true);
                                pb4Var.c(false, false);
                            }
                            if (!this.S0 && i6 >= this.e0) {
                                pb4Var.c(z5, true);
                            }
                            ((wf0) arrayList.get(i6)).setAlpha(i6 >= this.e0 ? p(i6) ? 1.0f : 0.0f : f6);
                            ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.e0 ? p(i6) ? 1.0f : 0.0f : f6);
                            i6++;
                            f5 = f13;
                            f4 = f14;
                        }
                    }
                    z5 = false;
                    if (!this.S0) {
                        pb4Var.c(z5, true);
                    }
                    ((wf0) arrayList.get(i6)).setAlpha(i6 >= this.e0 ? p(i6) ? 1.0f : 0.0f : f6);
                    ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.e0 ? p(i6) ? 1.0f : 0.0f : f6);
                    i6++;
                    f5 = f13;
                    f4 = f14;
                }
                float f15 = f5;
                float f16 = f4;
                z4 = f6 <= 0.0f || this.e0 < 3;
                if (z4 != this.d0) {
                    this.d0 = z4;
                    b(z4);
                }
                rb4[] rb4VarArr = this.e;
                if (f6 > 0.0f) {
                    for (int i14 = 0; i14 < this.e0; i14++) {
                        rb4VarArr[i14].setRoundRadius(Math.round(pm.Y1(f6, pm.M(f15), pm.M(10.0f))));
                    }
                }
                if (z6) {
                    i7 = 2;
                    M2 = (measuredWidth - pm.M(11.0f)) - (this.e0 == 2 ? pm.M(100.0f) : pm.M(72.0f));
                } else {
                    M2 = pm.M(11.0f);
                    i7 = 2;
                }
                int M9 = pm.M(10.0f);
                int M10 = pm.M(72.0f);
                int E = qp8.E(2.0f, pm.M(72.0f), i7);
                i8 = 0;
                while (true) {
                    i9 = this.e0;
                    if (i8 < i9) {
                        break;
                    }
                    float f17 = M9;
                    if (i9 >= i5) {
                        x = i8 == 0 ? M2 : (M2 + M10) - E;
                        if (i8 == 2) {
                            f17 = (M9 + M10) - E;
                        }
                    } else {
                        x = dd8.x(52.0f, i8, M2);
                    }
                    if (f6 > 0.0f && i8 < this.K0.length) {
                        x = pm.V1(x, (n() + this.K0[i8]) - ob4Var.getScrollX(), f6);
                        f17 = pm.V1(f17, i13, f6);
                    }
                    rb4 rb4Var = rb4VarArr[i8];
                    int round2 = Math.round(x);
                    int round3 = Math.round(f17);
                    int i15 = M2;
                    rb4Var.layout(round2, round3, rb4Var.getMeasuredWidth() + round2, rb4Var.getMeasuredHeight() + round3);
                    rb4Var.setAlpha(p(i8) ? 0.0f : 1.0f);
                    float u4 = u(f6, 0.2f, 1.0f);
                    if (rb4Var.N != u4) {
                        rb4Var.N = u4;
                        if (rb4Var.K) {
                            rb4Var.invalidate();
                        }
                    }
                    i8++;
                    M2 = i15;
                    i5 = 3;
                }
                float Y15 = pm.Y1(f6, pm.M(f16), pm.M(6.0f));
                i10 = 0;
                while (i10 < textViewArr.length) {
                    TextView textView2 = textViewArr[i10];
                    rb4 rb4Var2 = rb4VarArr[i10];
                    int round4 = Math.round(rb4Var2.getRight() - Y15);
                    int round5 = Math.round(rb4Var2.getBottom() - Y15);
                    textView2.layout(round4 - textView2.getMeasuredWidth(), round5 - pm.M(16.0f), round4, round5);
                    textView2.setAlpha((i10 >= this.e0 || p(i10)) ? 0.0f : this.e0 <= 2 ? 1.0f : u(f6, 0.4f, 1.0f));
                    i10++;
                }
            }
        }
        f = m;
        f2 = 1.0f;
        wb4Var = this.y;
        int measuredHeight42 = wb4Var.getMeasuredHeight();
        int measuredWidth32 = wb4Var.getMeasuredWidth();
        r(wb4Var, Y1 + measuredWidth2 + pm.M(6.0f), V1 - ((measuredHeight42 * f2) / 2.0f), f2);
        if (this.p0 >= 1.0f) {
        }
        float u5 = 1.0f - u(f6, 0.0f, 0.5f);
        wb4Var.setAlpha(f * u5);
        A = A(this.C0, this.B0);
        if (wb4Var.W != A) {
        }
        sb4[] sb4VarArr2 = this.F0;
        sb4Var = sb4VarArr2[2];
        if (sb4Var != null) {
        }
        float V132 = pm.V1(M7 + measuredWidth2 + pm.M(6.0f) + this.y0, (measuredWidth - pm.M(14.0f)) - view.getMeasuredWidth(), f6);
        float measuredHeight52 = f3 - (view.getMeasuredHeight() / 2.0f);
        r(view, V132, measuredHeight52, 1.0f);
        float V142 = pm.V1(0.7f, 1.0f, f6);
        r(view2, (V132 - pm.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight52, 1.0f);
        view2.setPivotX(!rf6.a0 ? 0.0f : view2.getMeasuredWidth());
        view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
        view2.setScaleX(V142);
        view2.setScaleY(V142);
        view2.setAlpha(f6);
        float Y122 = pm.Y1(f6, pm.M(14.0f), l);
        float Y132 = pm.Y1(f6, this.m0, this.n0);
        float u22 = u(f6, 0.0f, 0.6f);
        float u32 = u(f6, 0.3f, 1.0f);
        float V152 = pm.V1(1.0f, oia.S0 / t(), f6);
        View view32 = this.w;
        r(view32, Y122, Y132, V152);
        view32.setVisibility(u22 >= 1.0f ? 0 : 4);
        float f102 = 1.0f - u22;
        view32.setAlpha(m(0) * this.j0 * f102);
        sb4Var2 = sb4VarArr2[0];
        if (sb4Var2 != null) {
        }
        float V162 = pm.V1(t() / oia.S0, 1.0f, f6);
        float Y142 = pm.Y1(f6, this.m0, this.o0);
        i5 = 3;
        float m22 = m(3);
        if (this.A0) {
        }
        View view42 = this.H;
        r(view42, Y122, Y142, V162);
        view42.setAlpha(m22 * u32);
        sb4Var3 = sb4VarArr2[3];
        if (sb4Var3 != null) {
        }
        View view52 = this.M;
        r(view52, Y122, Y132, V162);
        ec4 ec4Var2 = this.N;
        ec4Var2.layout(0, 0, ec4Var2.getMeasuredWidth(), ec4Var2.getMeasuredHeight());
        view52.setAlpha(m(1) * u32);
        sb4Var4 = sb4VarArr2[1];
        if (sb4Var4 != null) {
        }
        view52.setVisibility((this.b0 || u32 <= 0.0f) ? 4 : 0);
        if (this.H0 >= this.G0) {
        }
        f4 = 4.0f;
        float M82 = ((pm.M(4.0f) + view52.getMeasuredHeight()) * V162) + Y132;
        View view62 = this.x;
        r(view62, Y122, M82, 1.0f);
        if (!z8) {
        }
        view62.setAlpha(f12);
        view62.setVisibility(f12 <= 0.0f ? 0 : 4);
        int measuredHeight62 = view52.getMeasuredHeight() + (!z8 ? Math.round((1.0f - this.i0) * (pm.M(4.0f) + Math.max(pm.M(20.0f), view62.getMeasuredHeight()))) : 0);
        z2 = this.b0;
        int i122 = this.n0;
        f5 = 8.0f;
        if (z2) {
        }
        int i132 = M + i122;
        ob4 ob4Var2 = this.O;
        ob4Var2.layout(0, i132, measuredWidth, ob4Var2.getMeasuredHeight() + i132);
        if (f6 <= 0.0f) {
        }
        ob4Var2.setVisibility(z3 ? 0 : 4);
        if (z3) {
        }
        i6 = 0;
        while (true) {
            ArrayList arrayList3 = this.Q;
            size = arrayList3.size();
            textViewArr = this.f;
            if (i6 < size) {
            }
            ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.e0 ? p(i6) ? 1.0f : 0.0f : f6);
            i6++;
            f5 = f13;
            f4 = f14;
        }
        float f152 = f5;
        float f162 = f4;
        if (f6 <= 0.0f) {
        }
        if (z4 != this.d0) {
        }
        rb4[] rb4VarArr2 = this.e;
        if (f6 > 0.0f) {
        }
        if (z6) {
        }
        int M92 = pm.M(10.0f);
        int M102 = pm.M(72.0f);
        int E2 = qp8.E(2.0f, pm.M(72.0f), i7);
        i8 = 0;
        while (true) {
            i9 = this.e0;
            if (i8 < i9) {
            }
            i8++;
            M2 = i15;
            i5 = 3;
        }
        float Y152 = pm.Y1(f6, pm.M(f162), pm.M(6.0f));
        i10 = 0;
        while (i10 < textViewArr.length) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        float f = this.h0;
        int M2 = size - (this.a0 ? (this.e0 == 2 ? pm.M(100.0f) : pm.M(72.0f)) + pm.M(40.0f) : pm.M(25.0f));
        int l = (size - l()) - pm.M(14.0f);
        TextView textView = this.r;
        int ceil = (int) Math.ceil(qp8.e(textView, textView.getPaint()));
        TextView textView2 = this.s;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        int M3 = textView2.getVisibility() == 8 ? 0 : pm.M(10.0f) + textView2.getMeasuredWidth();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pm.M(140.0f), TLObject.FLAG_31);
        wb4 wb4Var = this.y;
        wb4Var.measure(makeMeasureSpec, 0);
        this.y0 = A(this.u0, wb4Var.getVisibility() == 8 ? 0.0f : pm.M(6.0f) + wb4Var.getMeasuredWidth());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (pm.Y1(f, zo6.A(Math.round(((((oia.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, M2, ceil) - Math.round(this.y0), ((l - ceil) - M3) - pm.M(8.0f)) / pm.V1(0.8666667f, 1.0f, this.h0))), TLObject.FLAG_31);
        TextView textView3 = this.n;
        textView3.measure(makeMeasureSpec2, 0);
        this.m0 = pm.M(5.0f) + pm.M(10.0f) + Math.max(pm.M(Math.round(((((oia.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.n0 = pm.M(4.0f) + pm.M(12.0f) + Math.max(pm.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_31);
        wb4 wb4Var2 = this.H;
        wb4Var2.measure(makeMeasureSpec3, 0);
        float M4 = wb4Var2.getVisibility() == 8 ? 0.0f : pm.M(6.0f) + wb4Var2.getMeasuredHeight();
        this.z0 = M4;
        float A = A(this.t0, M4);
        this.x0 = A;
        int i3 = this.n0;
        this.o0 = i3;
        this.n0 = Math.round(A) + i3;
        int i4 = TLObject.FLAG_30;
        this.w.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30), 0);
        this.v0 = A(this.r0, r12.getMeasuredHeight());
        int E = qp8.E(2.0f, pm.M(72.0f), 2);
        this.k0 = Math.max(pm.M(11.0f) + Math.round(this.v0) + this.m0, this.a0 ? pm.M(94.0f) : 0);
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_30);
        ec4 ec4Var = this.N;
        ec4Var.measure(makeMeasureSpec4, 0);
        this.G0 = this.b0 ? ec4Var.getMeasuredHeight() : 0;
        Layout layout = ec4Var.getLayout();
        int lineBottom = (layout == null || layout.getLineCount() <= 10) ? this.G0 : layout.getLineBottom(9);
        this.H0 = lineBottom;
        boolean z = lineBottom < this.G0;
        float A2 = A(this.s0, Math.round(pm.Y1(this.i0, lineBottom, r13)));
        this.w0 = A2;
        int round = Math.round(A2);
        this.M.measure(View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(round, TLObject.FLAG_30));
        this.x.measure(0, 0);
        int round2 = z ? Math.round((1.0f - this.i0) * (pm.M(4.0f) + Math.max(pm.M(20.0f), r9.getMeasuredHeight()))) : 0;
        ArrayList arrayList = this.S;
        int size2 = arrayList.size();
        if (this.K0.length != size2) {
            this.K0 = new int[size2];
            this.L0 = new int[size2];
        }
        if (size2 == 0) {
            this.I0 = 0;
        } else if (size2 == 1) {
            float e = e((z77) arrayList.get(0));
            float f2 = l;
            float min = Math.min(f2 / e, Math.min(pm.M(420.0f), 1.25f * f2));
            this.L0[0] = (int) Math.min(f2, e * min);
            this.I0 = (int) Math.max(min, pm.M(120.0f));
        } else {
            float f3 = l;
            this.I0 = (int) Math.min(pm.M(220.0f), 0.75f * f3);
            int i5 = 0;
            int i6 = 0;
            while (i5 < size2) {
                float e2 = e((z77) arrayList.get(i5));
                this.K0[i5] = i6;
                int[] iArr = this.L0;
                float f4 = this.I0;
                iArr[i5] = (int) Math.min(f3, Math.max(f4 * 0.5f, Math.min(f4 * 1.6f, f4 * e2)));
                i6 = dd8.v(4.0f, this.L0[i5], i6);
                i5++;
                i4 = TLObject.FLAG_30;
            }
        }
        int i7 = i4;
        this.O.measure(View.MeasureSpec.makeMeasureSpec(size, i7), View.MeasureSpec.makeMeasureSpec(this.I0, i7));
        int i8 = this.n0;
        boolean z2 = this.b0;
        int i9 = (z2 ? round + round2 : 0) + i8;
        if (this.I0 > 0) {
            int i10 = round + round2;
            if (z2) {
                i8 += i10;
                M = pm.M(8.0f);
            } else {
                M = pm.M(4.0f);
            }
            i9 = M + i8 + this.I0;
        }
        this.l0 = zo6.f(12.0f, i9, pm.M(oia.S0 + 44));
        int M5 = pm.M(oia.S0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30));
        int i11 = 0;
        while (true) {
            rb4[] rb4VarArr = this.e;
            if (i11 >= rb4VarArr.length) {
                break;
            }
            int i12 = this.e0;
            int M6 = i12 >= 3 ? E : i12 == 2 ? pm.M(48.0f) : pm.M(72.0f);
            int M7 = (this.e0 < 3 || i11 <= 0) ? pm.M(72.0f) : E;
            if (i11 < this.e0) {
                if (i11 < this.L0.length && f > 0.0f) {
                    M6 = Math.round(pm.Y1(f, M6, r8[i11]));
                    M7 = Math.round(pm.Y1(f, M7, this.I0));
                }
            }
            rb4VarArr[i11].measure(View.MeasureSpec.makeMeasureSpec(M6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M7, TLObject.FLAG_30));
            i11++;
        }
        for (TextView textView4 : this.f) {
            textView4.measure(View.MeasureSpec.makeMeasureSpec(this.e0 == 2 ? pm.M(40.0f) : pm.M(64.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(16.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, Math.round(pm.Y1(f, this.k0, this.l0)));
    }

    public final boolean p(int i) {
        if (this.h0 < 1.0f) {
            return false;
        }
        ArrayList arrayList = this.Q;
        return i < arrayList.size() && ((wf0) arrayList.get(i)).getImageReceiver().B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    public final void q() {
        if (this.c0) {
            return;
        }
        ArrayList arrayList = this.S;
        if (arrayList.isEmpty()) {
            return;
        }
        ?? r2 = 1;
        this.c0 = true;
        if (this.M0.length != arrayList.size()) {
            this.M0 = new String[arrayList.size()];
        }
        boolean z = false;
        int i = 0;
        while (i < arrayList.size()) {
            String[] strArr = this.M0;
            Point point = pm.q;
            int min = (int) (Math.min(point.x, point.y) / pm.p);
            strArr[i] = min + "_" + ((int) (min * 1.34f));
            z77 z77Var = (z77) arrayList.get(i);
            boolean h = h(z77Var);
            ArrayList arrayList2 = this.Q;
            if (h) {
                wf0 wf0Var = (wf0) arrayList2.get(i);
                String str = this.M0[i];
                boolean z2 = this.h0 >= 1.0f ? r2 : z;
                TLRPC.Document I0 = z77Var.I0();
                tq5 tq5Var = null;
                TLRPC.PhotoSize y = le4.y(I0.thumbs, pm.b1(z), z, null, r2);
                TLRPC.PhotoSize y2 = le4.y(I0.thumbs, 40, z, null, z);
                ImageReceiver imageReceiver = wf0Var.getImageReceiver();
                imageReceiver.A0 = r2;
                imageReceiver.x0 = z2;
                imageReceiver.L(r2);
                tq5 c = tq5.c(I0);
                tq5 d = tq5.d(y, I0);
                if (y2 != null && y2 != y) {
                    tq5Var = tq5.d(y2, I0);
                }
                imageReceiver.W(c, "g", d, str, tq5Var, of4.r(str, "_b"), z77Var.I1, I0.size, null, z77Var, 0);
                if (z2) {
                    imageReceiver.u0(false);
                }
            } else {
                y((wf0) arrayList2.get(i), z77Var, pm.b1(z), false, this.M0[i], false);
            }
            i++;
            r2 = 1;
            z = false;
        }
        for (int i2 = 0; i2 < this.e0 && i2 < arrayList.size(); i2++) {
            y(this.e[i2], (z77) arrayList.get(i2), pm.b1(false), false, this.M0[i2], true);
        }
        this.S0 = this.h0 >= 1.0f;
        C();
    }

    public final void r(View view, float f, float f2, float f3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        view.setPivotX(rf6.a0 ? measuredWidth : 0.0f);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (rf6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public void setHost(tb4 tb4Var) {
        this.T = tb4Var;
    }

    public void setMessage(z77 z77Var) {
        x(z77Var, null);
    }

    @Override // vx5
    public void setScrimHidden(boolean z) {
        if (this.U0 != z) {
            this.U0 = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v() {
        int i;
        tb4 tb4Var;
        boolean z;
        fac facVar = this.U.k;
        tb4 tb4Var2 = this.T;
        if (tb4Var2 != null) {
            mq7 mq7Var = (mq7) tb4Var2;
            if (mq7Var.q3 == 0) {
                i = mq7Var.F3.u0.k(facVar);
                this.I = i;
                tb4Var = this.T;
                String str = null;
                if (tb4Var != null) {
                    z77 z77Var = this.U;
                    mq7 mq7Var2 = (mq7) tb4Var;
                    if (mq7Var2.q3 == 0) {
                        str = mq7Var2.F3.u0.j(z77Var.k);
                    }
                }
                this.J = str;
                z = (this.I == 2 || facVar.translatedText == null || TextUtils.isEmpty(facVar.message) || TextUtils.isEmpty(facVar.translatedText.text)) ? false : true;
                this.K = z;
                if (z && this.I == 2) {
                    this.I = 0;
                    return;
                }
            }
        }
        i = 0;
        this.I = i;
        tb4Var = this.T;
        String str2 = null;
        if (tb4Var != null) {
        }
        this.J = str2;
        if (this.I == 2) {
        }
        this.K = z;
        if (z) {
        }
    }

    public final void w() {
        int i = 0;
        while (true) {
            sb4[] sb4VarArr = this.F0;
            if (i >= sb4VarArr.length) {
                return;
            }
            sb4 sb4Var = sb4VarArr[i];
            if (sb4Var != null) {
                sb4Var.b.recycle();
            }
            sb4VarArr[i] = null;
            i++;
        }
    }

    public final void x(z77 z77Var, ArrayList arrayList) {
        String str;
        int i;
        int e;
        CharSequence charSequence;
        TextView[] textViewArr;
        rb4[] rb4VarArr;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        ArrayList arrayList4 = arrayList;
        a();
        this.U = z77Var;
        fac facVar = z77Var.k;
        long E0 = z77.E0(facVar);
        int i3 = this.a;
        TLObject O0 = E0 < 0 ? gg7.w1(i3).O0(Long.valueOf(-E0)) : gg7.w1(i3).b2(Long.valueOf(E0));
        nd0 nd0Var = new nd0((wue) null);
        if (O0 instanceof iqb) {
            iqb iqbVar = (iqb) O0;
            nd0Var.o(iqbVar);
            str = iqbVar.title;
            i = gd2.F(iqbVar);
        } else if (O0 instanceof s8d) {
            s8d s8dVar = (s8d) O0;
            nd0Var.p(s8dVar);
            str = iif.r(s8dVar);
            i = iif.f(s8dVar);
        } else {
            str = "";
            i = 0;
        }
        wue wueVar = this.b;
        if (i < 7) {
            e = ave.u0(ave.l8[i], wueVar);
        } else {
            a01 a01Var = gg7.w1(i3).K3;
            wf7 g = a01Var != null ? a01Var.g(i) : null;
            e = g != null ? g.e(0, wueVar) : ave.u0(ave.l8[0], wueVar);
        }
        this.g0 = e;
        this.c.g(O0, nd0Var);
        long c = nth.c(O0);
        TextView textView = this.n;
        cn cnVar = this.d;
        if (c != 0) {
            cnVar.j(c, false);
            cnVar.k(Integer.valueOf(ave.u0(ave.t9, wueVar)));
            textView.setCompoundDrawables(cnVar, null, null, null);
        } else {
            cnVar.g(null, false);
            textView.setCompoundDrawables(null, null, null, null);
        }
        ArrayList arrayList5 = z77Var.b2;
        if (arrayList5 == null || arrayList5.isEmpty() || (charSequence = pm.z1(str, arrayList5, wueVar)) == null) {
            charSequence = str;
        }
        textView.setText(wx3.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
        long j = facVar.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        String P = (currentTimeMillis < 3600 || currentTimeMillis >= 86400) ? rf6.P(j) : rf6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        TextView textView2 = this.r;
        textView2.setText(P);
        int i4 = facVar.views;
        String S = i4 > 0 ? rf6.S(null, i4) : null;
        TextView textView3 = this.s;
        textView3.setText(S);
        textView3.setVisibility(facVar.views > 0 ? 0 : 8);
        this.W = arrayList4;
        boolean z = true;
        if (arrayList4 == null || arrayList4.size() <= 1) {
            arrayList4 = new ArrayList(1);
            arrayList4.add(z77Var);
        }
        this.V = arrayList4;
        ArrayList arrayList6 = this.S;
        arrayList6.clear();
        int size = arrayList4.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList4.get(i5);
            i5++;
            z77 z77Var2 = (z77) obj;
            if (o(z77Var2)) {
                arrayList6.add(z77Var2);
            }
        }
        i();
        v();
        f();
        g();
        this.e0 = 0;
        int i6 = 0;
        while (true) {
            textViewArr = this.f;
            if (i6 >= textViewArr.length) {
                break;
            }
            pb4 pb4Var = (pb4) textViewArr[i6];
            pb4Var.c(false, false);
            pb4Var.a = null;
            this.h[i6] = false;
            i6++;
        }
        int i7 = 0;
        while (true) {
            int size2 = arrayList4.size();
            rb4VarArr = this.e;
            if (i7 >= size2 || (i2 = this.e0) >= rb4VarArr.length) {
                break;
            }
            rb4 rb4Var = rb4VarArr[i2];
            rb4Var.setImageDrawable(null);
            if (y(rb4Var, (z77) arrayList4.get(i7), pm.M(72.0f), true, "72_72", false)) {
                textViewArr[this.e0].setText(E((z77) arrayList4.get(i7)));
                boolean z2 = z77.Z4(((z77) arrayList4.get(i7)).k) && !h((z77) arrayList4.get(i7));
                if (rb4Var.K != z2) {
                    rb4Var.K = z2;
                    rb4Var.invalidate();
                }
                this.e0++;
            }
            i7++;
        }
        this.a0 = this.e0 > 0;
        int i8 = 0;
        while (i8 < rb4VarArr.length) {
            rb4VarArr[i8].setVisibility(i8 < this.e0 ? 0 : 8);
            if (i8 >= this.e0) {
                rb4VarArr[i8].setImageDrawable(null);
            }
            i8++;
        }
        boolean z3 = this.e0 < 3;
        this.d0 = z3;
        b(z3);
        int i9 = 0;
        while (i9 < textViewArr.length) {
            TextView textView4 = textViewArr[i9];
            textView4.setVisibility((i9 >= this.e0 || TextUtils.isEmpty(textView4.getText())) ? 8 : 0);
            i9++;
        }
        this.c0 = false;
        this.O.scrollTo(0, 0);
        while (true) {
            arrayList2 = this.Q;
            int size3 = arrayList2.size();
            int size4 = arrayList6.size();
            arrayList3 = this.R;
            if (size3 >= size4) {
                break;
            }
            rb4 rb4Var2 = new rb4(getContext());
            rb4Var2.setRoundRadius(pm.M(10.0f));
            rb4Var2.getImageReceiver().n1 = (byte) 2;
            rb4Var2.getImageReceiver().k1 = new lb4(this);
            rb4Var2.setTag(Integer.valueOf(arrayList2.size()));
            arrayList2.add(rb4Var2);
            ke keVar = this.P;
            keVar.addView(rb4Var2);
            pb4 pb4Var2 = new pb4(getContext());
            z(pb4Var2, 12, ave.A6);
            pb4Var2.setTextColor(-1);
            pb4Var2.setGravity(17);
            pb4Var2.setTag(Integer.valueOf(arrayList3.size()));
            arrayList3.add(pb4Var2);
            keVar.addView(pb4Var2);
        }
        int i10 = 0;
        while (i10 < arrayList2.size()) {
            wf0 wf0Var = (wf0) arrayList2.get(i10);
            TextView textView5 = (TextView) arrayList3.get(i10);
            wf0Var.setImageDrawable(null);
            boolean z4 = i10 < arrayList6.size() ? z : false;
            wf0Var.setVisibility(z4 ? 0 : 8);
            String E = z4 ? E((z77) arrayList6.get(i10)) : null;
            pb4 pb4Var3 = (pb4) textView5;
            pb4Var3.c(false, false);
            pb4Var3.a = null;
            textView5.setText(E);
            textView5.setVisibility(TextUtils.isEmpty(E) ? 8 : 0);
            boolean z5 = z4 && h((z77) arrayList6.get(i10));
            rb4 rb4Var3 = (rb4) wf0Var;
            boolean z6 = z4 && z77.Z4(((z77) arrayList6.get(i10)).k) && !z5;
            if (rb4Var3.K != z6) {
                rb4Var3.K = z6;
                rb4Var3.invalidate();
            }
            z77 z77Var3 = z5 ? (z77) arrayList6.get(i10) : null;
            rb4Var3.L = i3;
            if (rb4Var3.M != z77Var3) {
                rb4Var3.M = z77Var3;
                if (z77Var3 == null) {
                    g82.g(rb4Var3);
                }
            }
            i10++;
            z = true;
        }
        pm.r(this.R0);
        setContentDescription(str + ", " + ((Object) textView2.getText()) + ", " + ((Object) this.w.getText()));
        tb4 tb4Var = this.T;
        if (tb4Var != null) {
            mq7 mq7Var = (mq7) tb4Var;
            rq7 rq7Var = mq7Var.F3;
            oq7 oq7Var = (oq7) rq7Var.Z.get(rq7.I1(mq7Var.q3, z77Var));
            if (oq7Var == null) {
                oq7Var = rq7Var.Y;
            }
            this.h0 = Math.max(0.0f, Math.min(1.0f, oq7Var.a));
            mq7 mq7Var2 = (mq7) this.T;
            oq7 oq7Var2 = (oq7) mq7Var2.F3.a0.get(rq7.I1(mq7Var2.q3, z77Var));
            this.i0 = Math.max(0.0f, Math.min(1.0f, oq7Var2 != null ? oq7Var2.a : 0.0f));
        }
        if (this.h0 > 0.0f) {
            q();
        }
        requestLayout();
    }

    public final void z(TextView textView, int i, int i2) {
        textView.setTextSize(1, i);
        bwe.X(textView, i2, this.b);
        textView.setIncludeFontPadding(false);
        textView.setElegantTextHeight(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            textView.setFallbackLineSpacing(false);
        }
        if (i3 >= 35) {
            textView.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        textView.setGravity(16);
    }
}
