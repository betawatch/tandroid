// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.icu.util.ULocale;
import android.os.Build;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.ViewParent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.a;
import org.telegram.ui.Components.d;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zp3 implements br3 {
    public static final f73 J0 = new f73(0.3d, 0.0d, 0.2d, 1.0d);
    public static final HashMap K0 = new HashMap();
    public static final String[] L0;
    public ValueAnimator B0;
    public hr3 F;
    public yu1 F0;
    public cr3 G;
    public float G0;
    public vo3 H;
    public ValueAnimator H0;
    public int I;
    public String J;
    public String L;
    public boolean M;
    public int O;
    public boolean P;
    public float Q;
    public float R;
    public long S;
    public float U;
    public long V;
    public long W;
    public long X;
    public boolean Y;
    public gn Z;
    public qq3 a;
    public long b;
    public ac2 b0;
    public float c;
    public float c0;
    public boolean d;
    public ValueAnimator d0;
    public gn e;
    public final d f;
    public boolean g0;
    public final Context h;
    public float[] i0;
    public float[] j0;
    public int k0;
    public String m0;
    public final cyb n;
    public int o0;
    public boolean p0;
    public long q0;
    public long r0;
    public cq3 s;
    public long s0;
    public pq3 w;
    public LinearGradient x0;
    public boolean y0;
    public float z0;
    public byte r = 0;
    public final dq3 x = new dq3();
    public final RectF y = new RectF();
    public final int[] E = new int[2];
    public uo3 K = vo3.c;
    public String N = "";
    public long T = -100000;
    public final RectF a0 = new RectF();
    public int e0 = -6440822;
    public final yc3 f0 = new yc3((byte) 21);
    public final d7 h0 = new d7(this, 16);
    public final tp3 l0 = new tp3(this, 7);
    public final tp3 n0 = new tp3(this, 8);
    public final p1 t0 = new p1(this, 23);
    public final tp3 u0 = new tp3(this, 9);
    public final tp3 v0 = new tp3(this, 10);
    public final tp3 w0 = new tp3(this, 11);
    public final Matrix A0 = new Matrix();
    public final int[] C0 = new int[2];
    public final int[] D0 = new int[2];
    public final float[] E0 = new float[2];
    public final ks I0 = new ks(this, 2);

    static {
        String[] strArr = {"en", "US", "ru", "RU", "uk", "UA", "be", "BY", "uz", "UZ", "kk", "KZ", "ky", "KG", "tg", "TJ", "tk", "TM", "az", "AZ", "hy", "AM", "ka", "GE", "ar", "SA", "fa", "IR", "he", "IL", "iw", "IL", "tr", "TR", "de", "DE", "fr", "FR", "es", "ES", "pt", "PT", "it", "IT", "nl", "NL", "pl", "PL", "cs", "CZ", "sk", "SK", "sl", "SI", "hr", "HR", "sr", "RS", "bs", "BA", "mk", "MK", "bg", "BG", "ro", "RO", "hu", "HU", "el", "GR", "sq", "AL", "da", "DK", "sv", "SE", "no", "NO", "nb", "NO", "nn", "NO", "fi", "FI", "et", "EE", "lv", "LV", "lt", "LT", "is", "IS", "ga", "IE", "cy", "GB", "ca", "ES", "eu", "ES", "gl", "ES", "mt", "MT", "lb", "LU", "zh", "CN", "yue", "HK", "wuu", "CN", "nan", "TW", "ja", "JP", "ko", "KR", "vi", "VN", "th", "TH", "id", "ID", "ms", "MY", "tl", "PH", "fil", "PH", "km", "KH", "lo", "LA", "my", "MM", "mn", "MN", "hi", "IN", "bn", "BD", "ur", "PK", "pa", "IN", "gu", "IN", "mr", "IN", "ta", "IN", "te", "IN", "kn", "IN", "ml", "IN", "or", "IN", "as", "IN", "ne", "NP", "si", "LK", "ps", "AF", "ku", "IQ", "sw", "KE", "am", "ET", "so", "SO", "ha", "NG", "yo", "NG", "ig", "NG", "zu", "ZA", "xh", "ZA", "af", "ZA", "mg", "MG", "rw", "RW", "tt", "RU", "ba", "RU", "ce", "RU", "cv", "RU"};
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i2 >= 200) {
                L0 = new String[]{"tinylid: no verdict yet"};
                return;
            } else {
                K0.put(strArr[i], strArr[i2]);
                i += 2;
            }
        }
    }

    public zp3(Context context, d dVar) {
        this.h = context;
        this.f = dVar;
        this.n = dVar.a.K4;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String C(String str, String str2, Locale locale) {
        String displayName;
        int i;
        Locale build = new Locale.Builder().setLanguage(str).setScript(str2).build();
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                displayName = ULocale.forLocale(build).getDisplayName(ULocale.forLocale(locale));
            } catch (Exception unused) {
            }
            if (displayName != null) {
                int max = Math.max(displayName.lastIndexOf(40), displayName.lastIndexOf(65288));
                int max2 = Math.max(displayName.lastIndexOf(41), displayName.lastIndexOf(65289));
                if (max >= 0 && max2 > (i = max + 1)) {
                    String trim = displayName.substring(i, max2).trim();
                    if (!trim.isEmpty()) {
                        return trim;
                    }
                }
            }
            return build.getDisplayScript(locale);
        }
        displayName = null;
        if (displayName != null) {
        }
        return build.getDisplayScript(locale);
    }

    public static void K(TLRPC.TL_error tL_error) {
        m41 Y = m41.Y();
        if (Y == null) {
            return;
        }
        if (tL_error == null) {
            cg4.b("Dictation: style request failed (no error from the server)");
        } else if ("AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) || "SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
            Y.I(R.raw.star_premium_2, ki6.M0(2131754986, null), bm.V2(ki6.M0(2131754987, null))).j();
        } else {
            Y.g0(tL_error, false);
        }
    }

    public static String L(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        jp3 Z = DictationAsr.Z(language);
        return (Z == null || Z.d(language).length < 2) ? t(str) : R(DictationAsr.A0(Z, language));
    }

    public static String R(String str) {
        String S = S(str);
        if (S == null) {
            return t(str);
        }
        return t(str) + " (" + S + ")";
    }

    public static String S(String str) {
        String str2;
        String[] split = str.split("-");
        if (split.length < 2) {
            return null;
        }
        StringBuilder sb = new StringBuilder("Language");
        for (String str3 : split) {
            sb.append(f(str3));
        }
        String K02 = ki6.K0(sb.toString());
        if (!TextUtils.isEmpty(K02)) {
            return K02;
        }
        Locale locale = ki6.D0().y;
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        boolean z = true;
        for (int i = 1; i < split.length; i++) {
            if (split[i].matches("[A-Za-z]{4}")) {
                str2 = C(split[0], split[i], locale);
            } else {
                if (split[i].matches("[A-Za-z]{2}|[0-9]{3}")) {
                    str2 = new Locale.Builder().setRegion(split[i]).build().getDisplayCountry(locale);
                }
                str2 = null;
            }
            if (TextUtils.isEmpty(str2) || str2.equalsIgnoreCase(split[i])) {
                z = false;
            }
            if (i > 1) {
                sb2.append(", ");
                sb3.append(", ");
            }
            if (str2 != null && !str2.isEmpty()) {
                sb2.append(str2.substring(0, 1).toUpperCase(locale));
                sb2.append(str2.substring(1));
            }
            sb3.append(f(split[i]));
        }
        return z ? sb2.toString() : sb3.toString();
    }

    public static String f(String str) {
        if (str.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String substring = str.substring(0, 1);
        Locale locale = Locale.ROOT;
        sb.append(substring.toUpperCase(locale));
        sb.append(str.substring(1).toLowerCase(locale));
        return sb.toString();
    }

    public static String[] g(String[] strArr, float[] fArr, int i) {
        if (strArr == null || fArr == null || strArr.length != fArr.length) {
            return L0;
        }
        int length = fArr.length;
        Integer[] numArr = new Integer[length];
        for (int i2 = 0; i2 < length; i2++) {
            numArr[i2] = Integer.valueOf(i2);
        }
        Arrays.sort(numArr, new yo3(fArr, (byte) 1));
        int i3 = 0;
        while (i3 < 5 && i3 < length && fArr[numArr[i3].intValue()] > 0.0f) {
            i3++;
        }
        String[] strArr2 = new String[i3 + 1];
        strArr2[0] = o40.l(new StringBuilder("tinylid: "), i < 1000 ? ds1.q(i, " ms") : String.format(Locale.US, "%.1f s", Float.valueOf(i / 1000.0f)), " of speech");
        int i4 = 0;
        while (i4 < i3) {
            int i5 = i4 + 1;
            strArr2[i5] = String.format(Locale.US, "%-6s %5.1f%%", strArr[numArr[i4].intValue()], Float.valueOf(fArr[numArr[i4].intValue()] * 100.0f));
            i4 = i5;
        }
        return strArr2;
    }

    public static String t(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        Locale locale = ki6.D0().y;
        String displayLanguage = locale != null ? new Locale(language).getDisplayLanguage(locale) : null;
        if (displayLanguage == null || displayLanguage.isEmpty() || displayLanguage.equalsIgnoreCase(language)) {
            String G0 = bec.G0(language);
            return G0 != null ? G0 : language;
        }
        return displayLanguage.substring(0, 1).toUpperCase(locale) + displayLanguage.substring(1);
    }

    public static int x(int i, int i2, boolean z) {
        int i3 = i | (-16777216);
        int i4 = i2 | (-16777216);
        int i5 = i3;
        for (int i6 = 1; i6 <= 20 && hp2.g(i5, i4) < 4.5d; i6++) {
            i5 = hp2.f(i6 * 0.04f, i3, z ? -1 : -16777216);
        }
        return i5;
    }

    public final String A(String str) {
        if (str == null) {
            str = "";
        }
        this.N = str;
        if (this.O <= 0) {
            return str;
        }
        int length = str.length();
        int i = this.O;
        String substring = length > i ? str.substring(i) : "";
        int i2 = 0;
        while (i2 < substring.length() && Character.isWhitespace(substring.charAt(i2))) {
            i2++;
        }
        String substring2 = substring.substring(i2);
        if (substring2.isEmpty()) {
            return "";
        }
        return (this.P ? " " : "").concat(substring2);
    }

    public final String B() {
        Editable text = this.f.a.F0.getText();
        return text == null ? "" : text.subSequence(Math.min(this.I, text.length()), text.length()).toString();
    }

    public final void D(String str) {
        cr3 cr3Var;
        DictationAsr.r0(str);
        DictationAsr.v(DictationAsr.Z(str), str);
        this.w.setLanguage(L(str));
        if (this.r != 1 || (cr3Var = this.G) == null) {
            return;
        }
        cr3Var.m(str);
    }

    public final void E() {
        cg4.b("Dictation: send from listening (" + z() + " chars)");
        cr3 cr3Var = this.G;
        if (cr3Var != null) {
            cr3Var.c();
        }
        this.G = null;
        bm.r(this.t0);
        this.F.a();
        this.s.setStopIsland(false);
        d dVar = this.f;
        dVar.d(null);
        G(false);
        this.Q = 0.0f;
        this.w.setIsland(false);
        this.w.setSettings(false);
        this.w.setStopMode(false);
        H();
        F(false);
        J(0);
        this.c0 = 0.0f;
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        dVar.e(0.0f);
        this.s.e();
        dVar.b();
        dVar.a.D1();
    }

    public final void F(boolean z) {
        az1 az1Var = this.f.a.F0;
        if (az1Var == null || !z || az1Var == null) {
            return;
        }
        az1Var.invalidate();
    }

    public final void G(boolean z) {
        if (z) {
            this.b = 0L;
        }
        this.Y = z;
        ac2 ac2Var = this.b0;
        if (ac2Var != null) {
            ac2Var.invalidate();
        }
    }

    public final void H() {
        yu1 yu1Var;
        gw1 gw1Var = this.f.a.E3;
        es1 es1Var = gw1Var != null ? gw1Var.A0 : null;
        if (es1Var == null || (yu1Var = this.F0) == null) {
            return;
        }
        if (yu1Var != es1Var) {
            ks ksVar = this.I0;
            if (yu1Var != null) {
                yu1Var.u0(ksVar);
            }
            this.F0 = es1Var;
            es1Var.i(ksVar);
        }
        ValueAnimator valueAnimator = this.H0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G0, 0.0f);
        this.H0 = ofFloat;
        ofFloat.addUpdateListener(new rp3(this, (byte) 2));
        this.H0.addListener(new zi2(this, (byte) 15));
        this.H0.setDuration(300L);
        this.H0.setInterpolator(f73.h);
        this.H0.start();
    }

    public final void I(float f, float f2) {
        cq3 cq3Var = this.s;
        if (cq3Var != null && (cq3Var.a1 != f || cq3Var.Z0 != f2)) {
            cq3Var.a1 = f;
            cq3Var.Z0 = f2;
            cq3Var.invalidate();
        }
        pq3 pq3Var = this.w;
        if (pq3Var != null) {
            if (pq3Var.m0 == f && pq3Var.l0 == f2) {
                return;
            }
            pq3Var.m0 = f;
            pq3Var.l0 = f2;
            pq3Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(int i) {
        this.r = i;
        az1 az1Var = this.f.a.F0;
        if (az1Var != null) {
            az1Var.o1 = s();
        }
    }

    public final void M(boolean z) {
        String str;
        vo3 vo3Var;
        byte b = this.r;
        if (b == 1 || b == 2) {
            return;
        }
        this.p0 = z;
        if (b == 4 && (vo3Var = this.H) != null) {
            vo3Var.b();
        }
        n();
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.B0 = null;
        d dVar = this.f;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        chatActivityEnterView.A1 = 0.0f;
        chatActivityEnterView.v2();
        Editable text = dVar.a.F0.getText();
        byte b2 = this.r;
        if (b2 == 3 || b2 == 4) {
            this.w.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
            H();
            hr3 hr3Var = this.F;
            if (hr3Var != null) {
                hr3Var.f(false);
            }
        }
        this.J = null;
        this.K = vo3.c;
        int length = text == null ? 0 : text.length();
        if (length > 0 && !Character.isWhitespace(text.charAt(length - 1))) {
            this.M = true;
            text.append(' ');
            this.M = false;
            length++;
        }
        this.I = length;
        this.N = "";
        this.O = 0;
        this.P = false;
        J(1);
        dVar.b();
        this.V = SystemClock.uptimeMillis();
        bm.r(this.l0);
        tp3 tp3Var = this.n0;
        DictationAsr.i0(tp3Var);
        DictationAsr.j(tp3Var);
        Q(true);
        if (!z) {
            b(1.0f, 220L, f73.h);
        }
        bm.r(this.u0);
        cq3 cq3Var = this.s;
        float[] fArr = this.i0;
        int i = this.o0;
        cq3Var.getClass();
        boolean z2 = fArr != null;
        cq3Var.R = z2;
        if (z2) {
            cq3Var.S = fArr[0] - cq3Var.getLeft();
            cq3Var.T = fArr[1] - cq3Var.getTop();
            cq3Var.U.setColor(i);
        }
        cq3 cq3Var2 = this.s;
        float[] fArr2 = this.j0;
        int i2 = this.k0;
        int[] iArr = cq3Var2.o0;
        boolean z3 = fArr2 != null;
        cq3Var2.A0 = z3;
        if (z3) {
            cq3Var2.getLocationInWindow(iArr);
            cq3Var2.B0 = fArr2[0] - iArr[0];
            cq3Var2.C0 = fArr2[1] - iArr[1];
            cq3Var2.D0 = fArr2[2];
            cq3Var2.E0 = i2;
            cq3Var2.F0 = 0L;
            Drawable drawable = cq3Var2.J0;
            if (drawable == null) {
                drawable = cq3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
                cq3Var2.J0 = drawable;
            }
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        if (this.j0 == null) {
            str = "null";
        } else {
            str = ((int) this.j0[0]) + "," + ((int) this.j0[1]) + " r" + ((int) this.j0[2]);
        }
        cg4.b("Dictation: commit morph from circle ".concat(str));
        this.j0 = null;
        this.i0 = null;
        if (!z) {
            this.s.setShown(true);
            this.s.setRightMode(0);
        }
        this.x.f();
        G(true);
        F(true);
        if (!z) {
            this.s.setStopIsland(true);
        }
        String v0 = DictationAsr.v0();
        this.w.setLanguage(v0 != null ? L(v0) : null);
        this.w.setDetected(DictationAsr.O() ? L0 : null);
        this.w.setSettings(true);
        long uptimeMillis = SystemClock.uptimeMillis();
        this.s0 = uptimeMillis;
        this.r0 = uptimeMillis;
        this.V = uptimeMillis;
        this.q0 = 0L;
        if (!z) {
            bm.g3(this.t0, 300L);
        }
        boolean z4 = oj7.e1().getInt("design_dictation_mode", 1) == 2;
        ChatActivityEnterView chatActivityEnterView2 = dVar.a;
        cr3 cr3Var = new cr3(this.h, chatActivityEnterView2.R, chatActivityEnterView2.F3, z4, this);
        this.G = cr3Var;
        cr3Var.A = true;
        cg4.b("Dictation: start simulated=" + z4);
        cr3 cr3Var2 = this.G;
        cr3Var2.i();
        bm.g3(new vj3(this, cr3Var2, (byte) 16), (z4 || z) ? 120L : 420L);
    }

    public final ArrayList N() {
        n();
        ArrayList arrayList = new ArrayList();
        arrayList.add(vo3.c);
        arrayList.addAll(this.H.c());
        return arrayList;
    }

    public final void O() {
        Editable text = this.f.a.F0.getText();
        if (text == null || text.length() <= 0 || text.length() != this.I || !Character.isWhitespace(text.charAt(text.length() - 1))) {
            return;
        }
        this.M = true;
        text.delete(text.length() - 1, text.length());
        this.M = false;
    }

    public final void P() {
        Drawable backgroundImage;
        if (!this.g0) {
            this.g0 = true;
            ArrayList arrayList = eq3.g;
            yc3 yc3Var = this.f0;
            if (!arrayList.contains(yc3Var)) {
                arrayList.add(yc3Var);
            }
        }
        try {
            pwa pwaVar = this.f.a.b2;
            if ((pwaVar != null) && (backgroundImage = pwaVar.getBackgroundImage()) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(8, 8, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Rect rect = new Rect(backgroundImage.getBounds());
                backgroundImage.setBounds(0, 0, 8, 8);
                backgroundImage.draw(canvas);
                backgroundImage.setBounds(rect);
                long j = 0;
                long j2 = 0;
                long j3 = 0;
                for (int i = 0; i < 8; i++) {
                    for (int i2 = 0; i2 < 8; i2++) {
                        int pixel = createBitmap.getPixel(i2, i);
                        j += Color.red(pixel);
                        j2 += Color.green(pixel);
                        j3 += Color.blue(pixel);
                    }
                }
                createBitmap.recycle();
                this.e0 = Color.rgb((int) (j / 64), (int) (j2 / 64), (int) (j3 / 64));
            }
        } catch (Throwable unused) {
        }
        int i3 = gyb.X5;
        cyb cybVar = this.n;
        int u0 = gyb.u0(i3, cybVar);
        boolean c = dq3.c(u0);
        dq3 dq3Var = this.x;
        if (dq3Var.h != c) {
            dq3Var.h = c;
        }
        int i4 = gyb.Je;
        dq3.h(gyb.u0(i4, cybVar));
        dq3Var.g(this.e0, gyb.u0(i4, cybVar));
        int[] iArr = dq3Var.B;
        int i5 = iArr[0];
        int i6 = iArr[1];
        if (w45.e != i5 || w45.f != i6) {
            w45.e = i5;
            w45.f = i6;
            Arrays.fill(w45.g[0], (Object) null);
        }
        if (this.s != null) {
            int u02 = gyb.u0(i4, cybVar) | (-16777216);
            cq3 cq3Var = this.s;
            int f = hp2.f(0.1f, u02, iArr[6]);
            int i7 = iArr[4];
            cq3Var.e1 = u02;
            cq3Var.f1 = f;
            cq3Var.g1 = i7;
            if (!cq3Var.p0) {
                cq3Var.q0 = u02;
                cq3Var.r0 = f;
                cq3Var.s0 = null;
                cq3Var.invalidate();
            }
            this.s.setDayIconBase(gyb.u0(gyb.Fl, cybVar));
        }
        this.x0 = null;
        ac2 ac2Var = this.b0;
        if (ac2Var != null) {
            ac2Var.invalidate();
        }
        cq3 cq3Var2 = this.s;
        if (cq3Var2 != null) {
            int i8 = gyb.Fl;
            int u03 = gyb.u0(i8, cybVar);
            int u04 = gyb.u0(i4, cybVar);
            cq3Var2.d.setColor(u03);
            cq3Var2.e.setColor(u04);
            cq3Var2.f.setColor(u04);
            cq3Var2.invalidate();
            cq3 cq3Var3 = this.s;
            int u05 = gyb.u0(i8, cybVar);
            Paint paint = cq3Var3.d0;
            Paint paint2 = cq3Var3.c0;
            cq3Var3.p0 = c;
            cq3Var3.q0 = c ? dq3.e(-13665281) : cq3Var3.e1;
            cq3Var3.r0 = c ? dq3.e(-7447553) : cq3Var3.f1;
            cq3Var3.s0 = null;
            cq3Var3.b0.setColor(c ? 1714435648 : -1493172225);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(bm.O(0.66f));
            paint2.setColor(c ? 654311423 : 436207616);
            paint.setColor(16777216);
            paint.setShadowLayer(bm.O(1.0f), 0.0f, bm.O(0.33333334f), c ? 1711276032 : 855638016);
            cq3Var3.e0.setColor(u05);
            cq3Var3.invalidate();
            this.s.setSendIconColor(gyb.u0(gyb.Nf, cybVar));
        }
        hr3 hr3Var = this.F;
        if (hr3Var != null) {
            hr3Var.c(x(gyb.u0(i4, cybVar), u0, c), gyb.u0(gyb.Fe, cybVar), c);
        }
        pq3 pq3Var = this.w;
        if (pq3Var != null) {
            pq3Var.f();
        }
    }

    public final void Q(boolean z) {
        String concat = !DictationAsr.X(new long[2]) ? null : " ".concat(ki6.a0(null, null, 2131744888, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))));
        if (z || !TextUtils.equals(concat, this.m0)) {
            this.m0 = concat;
            d dVar = this.f;
            if (concat == null) {
                dVar.d(ki6.M0(2131744873, null));
                return;
            }
            String M0 = ki6.M0(2131744887, null);
            ChatActivityEnterView chatActivityEnterView = dVar.a;
            chatActivityEnterView.V1("", true);
            az1 az1Var = chatActivityEnterView.F0;
            if (az1Var != null) {
                az1Var.r(TextUtils.concat(M0, concat));
            }
        }
    }

    @Override // br3
    public final void a(String str, String str2) {
        if (s()) {
            byte b = 0;
            if (!TextUtils.isEmpty(str)) {
                String A = A(str);
                if (this.O <= 0 || !A.isEmpty()) {
                    this.M = true;
                    this.F.e(this.I, -1, A);
                    this.M = false;
                }
            }
            hr3 hr3Var = this.F;
            Editable editableText = hr3Var.a.getEditableText();
            if (editableText != null) {
                hr3Var.d(editableText, editableText.length());
            }
            d dVar = this.f;
            az1 az1Var = dVar.a.F0;
            InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
            if (inputMethodManager != null && az1Var != null) {
                inputMethodManager.restartInput(az1Var);
            }
            this.G = null;
            if (str2 != null) {
                cg4.b("Dictation: stopped with error: ".concat(str2));
            }
            if (z() <= 0 && (this.O <= 0 || dVar.a.F0.getText().toString().trim().length() <= 0)) {
                m();
                O();
                this.w.setIsland(false);
                this.w.setSettings(false);
                this.w.setStopMode(false);
                H();
                J(0);
                dVar.b();
                return;
            }
            J(3);
            dVar.b();
            this.I = 0;
            this.s.setCancelShown(false);
            if (!this.p0) {
                i();
            }
            this.s.setHandOff(true);
            this.s.setRightMode(2);
            dVar.d(null);
            G(false);
            this.Q = 0.0f;
            bm.g3(this.u0, 460L);
            this.w.setStopMode(false);
            this.w.e(ki6.M0(2131744885, null), false);
            az1 az1Var2 = dVar.a.F0;
            az1Var2.setSelection(az1Var2.length());
            if (!this.p0) {
                az1Var2.requestFocus();
                bm.g3(new xf3(az1Var2, (byte) 17), 120L);
            }
            bm.g3(new tp3(this, b), 90L);
        }
    }

    public final void b(float f, long j, f73 f73Var) {
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c0, f);
        this.d0 = ofFloat;
        ofFloat.addUpdateListener(new rp3(this, (byte) 1));
        this.d0.setDuration(j);
        this.d0.setInterpolator(f73Var);
        this.d0.start();
    }

    public final void c(uo3 uo3Var) {
        boolean z;
        if (this.r == 3) {
            if (this.I > this.f.a.F0.length()) {
                this.I = 0;
            }
            String str = this.J;
            if (str != null) {
                z = true;
            } else {
                str = B();
                this.J = str;
                z = false;
            }
            if (TextUtils.isEmpty(str.trim())) {
                if (z) {
                    return;
                }
                this.J = null;
                return;
            }
            J(4);
            this.b = 0L;
            this.W = SystemClock.uptimeMillis();
            this.w.e(uo3Var.d ? ki6.M0(2131744884, null) : ki6.a0(null, null, 2131744897, uo3Var.a()), true);
            this.F.a();
            this.F.f(true);
            this.x.f();
            cq3 cq3Var = this.s;
            if (cq3Var != null) {
                cq3Var.R0 = SystemClock.uptimeMillis();
                cq3Var.setVisibility(0);
                cq3Var.y = true;
                cq3Var.E = false;
                cq3Var.R = false;
                cq3Var.A0 = false;
                cq3Var.L0 = false;
                cq3Var.l0 = false;
                cq3Var.l1 = false;
                cq3Var.F.e(true, 1.0f);
                cq3Var.G.e(true, 0.0f);
                cq3Var.H.e(true, 0.0f);
                cq3Var.I.e(true, 0.0f);
                cq3Var.J.e(true, 1.0f);
                cq3Var.O0.e(true, 0.0f);
                cq3Var.b1 = 0L;
                cq3Var.N0.e(true, 1.0f);
                cq3Var.L = 3;
                cq3Var.invalidate();
            }
            ac2 ac2Var = this.b0;
            if (ac2Var != null) {
                ac2Var.invalidate();
            }
            uo3 uo3Var2 = this.K;
            this.K = uo3Var;
            this.H.a(uo3Var, str, new ug((Object) this, (Object) uo3Var2, z, (Object) uo3Var, (byte) 4));
        }
    }

    @Override // br3
    public final void d(String[] strArr, float[] fArr, int i) {
        pq3 pq3Var = this.w;
        if (pq3Var != null) {
            pq3Var.setDetected(g(strArr, fArr, i));
        }
    }

    @Override // br3
    public final void e(float f) {
        ChatActivityEnterView chatActivityEnterView;
        ChatActivityEnterView.RecordCircle recordCircle;
        this.Q = f;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (f > 0.38f) {
            long j = this.q0;
            if (j == 0) {
                this.q0 = uptimeMillis;
                j = uptimeMillis;
            }
            if (uptimeMillis - j >= 150) {
                this.V = uptimeMillis;
            }
        } else {
            this.q0 = 0L;
        }
        cq3 cq3Var = this.s;
        if (cq3Var != null) {
            cq3Var.setLevel(f);
        }
        if (this.p0 && (recordCircle = (chatActivityEnterView = this.f.a).C2) != null && chatActivityEnterView.u3) {
            recordCircle.setAmplitude(f * 1800.0f);
        }
    }

    @Override // br3
    public final void h(String str) {
        k(-1, str);
    }

    public final void i() {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B0 = ofFloat;
        ofFloat.addUpdateListener(new rp3(this, (byte) 0));
        this.B0.setDuration(220L);
        this.B0.setInterpolator(f73.g);
        this.B0.start();
    }

    public final void j(long j, long j2) {
        cq3 cq3Var = this.s;
        if (cq3Var == null) {
            return;
        }
        if (cq3Var.L == 3) {
            cq3Var.b1 = SystemClock.uptimeMillis() + j;
            cq3Var.c1 = Math.max(1L, j2);
            cq3Var.invalidate();
        }
        bm.g3(new tp3(this, (byte) 6), j + j2 + 60);
    }

    @Override // br3
    public final void k(int i, String str) {
        if (s()) {
            this.r0 = SystemClock.uptimeMillis();
            if (str == null) {
                str = "";
            }
            String A = A(str);
            int max = i < 0 ? -1 : Math.max(0, Math.min(A.length(), i - (str.length() - A.length())));
            this.M = true;
            this.F.e(this.I, max, A);
            this.M = false;
        }
    }

    @Override // br3
    public final void l(String str) {
        pq3 pq3Var = this.w;
        if (pq3Var != null) {
            pq3Var.setLanguage(str == null ? null : L(str));
        }
    }

    public final void m() {
        bm.r(this.t0);
        cq3 cq3Var = this.s;
        if (cq3Var != null) {
            cq3Var.setStopIsland(false);
        }
        bm.r(this.u0);
        bm.r(this.l0);
        tp3 tp3Var = this.v0;
        bm.r(tp3Var);
        tp3 tp3Var2 = this.w0;
        bm.r(tp3Var2);
        cq3 cq3Var2 = this.s;
        cq3Var2.L0 = true;
        cq3Var2.R = false;
        SystemClock.uptimeMillis();
        if (cq3Var2.J0 == null) {
            Drawable mutate = cq3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            cq3Var2.J0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        cq3Var2.invalidate();
        if (!this.p0) {
            i();
        }
        G(false);
        this.Q = 0.0f;
        bm.g3(tp3Var, 30L);
        bm.g3(tp3Var2, 310L);
    }

    public final void n() {
        rm0 rm0Var;
        jm0 jm0Var;
        d dVar = this.f;
        pwa pwaVar = dVar.a.b2;
        cq3 cq3Var = this.s;
        Context context = this.h;
        byte b = 0;
        if (cq3Var == null) {
            cq3 cq3Var2 = new cq3(context, this);
            this.s = cq3Var2;
            cq3Var2.setBorderColorSource(new sp3(this, b));
            this.s.setVisibility(8);
        }
        ViewParent parent = this.s.getParent();
        cq3 cq3Var3 = this.s;
        if (parent != pwaVar) {
            bm.E2(cq3Var3);
            pwaVar.addView(this.s, l3f.e(-1, -1, 80));
        } else {
            cq3Var3.bringToFront();
        }
        cq3 cq3Var4 = this.s;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        by1 by1Var = chatActivityEnterView.R0;
        a aVar = chatActivityEnterView.a1;
        cq3Var4.b = by1Var;
        cq3Var4.c = aVar;
        byte b2 = 2;
        cq3Var4.setBubbleProvider(new pd3(this, b2));
        pq3 pq3Var = this.w;
        if (pq3Var == null) {
            pq3Var = new pq3(context, this.n, this);
            this.w = pq3Var;
        }
        ViewParent parent2 = pq3Var.getParent();
        pq3 pq3Var2 = this.w;
        if (parent2 != pwaVar) {
            bm.E2(pq3Var2);
            pwaVar.addView(this.w, l3f.e(-1, -1, 80));
        } else {
            pq3Var2.bringToFront();
        }
        ChatActivityEnterView chatActivityEnterView2 = dVar.a;
        int i = ChatActivityEnterView.U7;
        ac2 F0 = chatActivityEnterView2.F0();
        ac2 ac2Var = this.b0;
        if (F0 != ac2Var) {
            if (ac2Var != null) {
                ac2Var.f = null;
            }
            this.b0 = F0;
            this.Z = F0 != null ? new gn(F0, 0L, 380L, new f73(0.22d, 0.61d, 0.36d, 1.0d)) : null;
            this.e = F0 != null ? new gn(F0, 1L, 300L, f73.g) : null;
        }
        ac2 ac2Var2 = this.b0;
        if (ac2Var2 != null) {
            ac2Var2.f = new sp3(this, (byte) 1);
            tm0 tm0Var = dVar.a.K1;
            if (tm0Var != null && (rm0Var = ac2Var2.r) != null && (jm0Var = rm0Var.w) != null) {
                rm0 c = tm0Var.c(this.w, jm0Var, false);
                rm0 c2 = tm0Var.c(this.w, this.b0.r.w, false);
                pq3 pq3Var3 = this.w;
                rm0 c3 = tm0Var.c(pq3Var3, this.b0.r.w, false);
                pq3Var3.I = c;
                pq3Var3.J = c2;
                pq3Var3.K = c3;
                c.s(bm.M(18.0f));
                c2.s(bm.M(18.0f));
                c3.s(bm.M(18.0f));
                pq3 pq3Var4 = this.w;
                pq3Var4.setGearGlass(tm0Var.c(pq3Var4, this.b0.r.w, false));
                cq3 cq3Var5 = this.s;
                if (cq3Var5 != null) {
                    cq3Var5.setStopGlass(tm0Var.c(cq3Var5, new yle(), false));
                }
            }
        }
        az1 az1Var = dVar.a.F0;
        if (this.F == null) {
            hr3 hr3Var = new hr3(az1Var);
            this.F = hr3Var;
            hr3Var.h = new sp3(this, b2);
            this.a = new qq3(az1Var);
            az1Var.addTextChangedListener(this.h0);
        }
        if (this.H == null) {
            this.H = new vo3(dVar.a.R);
        }
        P();
    }

    public final void o() {
        cr3 cr3Var = this.G;
        if (cr3Var != null) {
            cr3Var.c();
        }
        this.G = null;
        vo3 vo3Var = this.H;
        if (vo3Var != null) {
            vo3Var.b();
        }
        if (s()) {
            m();
        }
        pq3 pq3Var = this.w;
        if (pq3Var != null) {
            pq3Var.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
        }
        this.J = null;
        J(0);
        G(false);
        qq3 qq3Var = this.a;
        if (qq3Var != null) {
            qq3Var.c();
        }
        d dVar = this.f;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        chatActivityEnterView.F1 = 0L;
        chatActivityEnterView.G1 = null;
        cq3 cq3Var = this.s;
        if (cq3Var != null && cq3Var.getRightMode() == 3) {
            this.s.e();
        }
        hr3 hr3Var = this.F;
        if (hr3Var != null) {
            hr3Var.f(false);
        }
        F(false);
        H();
        dVar.b();
    }

    public final boolean p(RectF rectF) {
        rm0 rm0Var;
        ac2 ac2Var = this.b0;
        if (ac2Var == null || (rm0Var = ac2Var.r) == null) {
            return false;
        }
        Rect rect = rm0Var.T.m;
        if (rect.isEmpty()) {
            return false;
        }
        this.b0.getLocationInWindow(this.E);
        rectF.set(rect);
        rectF.offset(r3[0], r3[1]);
        return true;
    }

    public final boolean q() {
        return this.r != 0;
    }

    public final boolean r() {
        return this.p0 && this.r != 0;
    }

    public final boolean s() {
        byte b = this.r;
        return b == 1 || b == 2;
    }

    public final boolean u(float[] fArr) {
        az1 az1Var = this.f.a.F0;
        if (this.b0 == null || az1Var == null || az1Var.getLayout() == null) {
            return false;
        }
        this.b0.getLocationInWindow(this.C0);
        az1Var.getLocationInWindow(this.D0);
        fArr[0] = (az1Var.getTotalPaddingLeft() + (r5[0] - r3[0])) - az1Var.getScrollX();
        fArr[1] = (az1Var.getTotalPaddingTop() + (r5[1] - r3[1])) - az1Var.getScrollY();
        return true;
    }

    public final void v() {
        if (s()) {
            cr3 cr3Var = this.G;
            if (cr3Var != null) {
                cr3Var.c();
            }
            this.G = null;
            d dVar = this.f;
            Editable text = dVar.a.F0.getText();
            if (text != null && this.I <= text.length()) {
                this.M = true;
                this.F.a();
                text.delete(this.I, text.length());
                this.M = false;
            }
            O();
            m();
            F(false);
            this.w.setIsland(false);
            this.w.setSettings(false);
            this.w.setStopMode(false);
            H();
            J(0);
            dVar.b();
        }
    }

    public final void w() {
        if (this.r == 1) {
            bm.r(this.t0);
            J(2);
            this.s.setStopIsland(false);
            this.s.setRightMode(1);
            this.s.setCancelShown(false);
            cr3 cr3Var = this.G;
            if (cr3Var != null) {
                cr3Var.p();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(String str) {
        boolean z;
        Editable editable;
        long j;
        rm0 rm0Var;
        boolean c = dq3.c(gyb.u0(gyb.X5, this.n));
        boolean z2 = true;
        if (this.a != null && this.b0 != null) {
            float[] fArr = this.E0;
            if (u(fArr) && (rm0Var = this.b0.r) != null) {
                if (!rm0Var.T.m.isEmpty()) {
                    float centerY = (r7.centerY() - fArr[1]) * 0.9f;
                    z = this.a.b((((r7.width() * (-0.35f)) + r7.left) - fArr[0]) + centerY, (((r7.width() * 1.35f) + r7.left) - fArr[0]) + centerY, dq3.e(c ? -7358721 : -15363160), c);
                    this.F.f(false);
                    d dVar = this.f;
                    if (!z) {
                        az1 az1Var = dVar.a.F0;
                        Editable text = az1Var.getText();
                        if (text == null) {
                            return;
                        }
                        Layout layout = az1Var.getLayout();
                        int lineCount = layout != null ? layout.getLineCount() : 1;
                        int width = (az1Var.getWidth() - az1Var.getTotalPaddingLeft()) - az1Var.getTotalPaddingRight();
                        int lineCount2 = width <= 0 ? 1 : StaticLayout.Builder.obtain(str, 0, str.length(), az1Var.getPaint(), width).setLineSpacing(az1Var.getLineSpacingExtra(), az1Var.getLineSpacingMultiplier()).setIncludePad(az1Var.getIncludeFontPadding()).build().getLineCount();
                        f73 f73Var = qq3.J;
                        long max = Math.max(800L, Math.min(1200L, (Math.max(lineCount, lineCount2) * 70) + 700));
                        long uptimeMillis = SystemClock.uptimeMillis();
                        f73 f73Var2 = qq3.J;
                        ChatActivityEnterView chatActivityEnterView = dVar.a;
                        chatActivityEnterView.F1 = uptimeMillis + max;
                        chatActivityEnterView.G1 = f73Var2;
                        int min = Math.min(this.I, text.length());
                        this.M = true;
                        this.F.a();
                        BaseInputConnection.removeComposingSpans(text);
                        text.replace(min, text.length(), str);
                        az1Var.setSelection(text.length());
                        this.M = false;
                        InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
                        if (inputMethodManager != null) {
                            inputMethodManager.restartInput(az1Var);
                        }
                        this.a.a(max);
                        this.b = uptimeMillis + ((long) (max * 0.87f));
                        long min2 = Math.min(this.a.h(r0.w * 0.9f), max);
                        qq3 qq3Var = this.a;
                        this.a.H = new e40(this, min2, Math.min(qq3Var.h(((qq3Var.w + qq3Var.x) * 0.9f) + (qq3Var.b.getLayout() != null ? r5.getWidth() : 0.0f)) + ((long) (qq3Var.F * 1000.0f)), max), (byte) 3);
                        ac2 ac2Var = this.b0;
                        if (ac2Var != null) {
                            ac2Var.invalidate();
                        }
                        bm.g3(new tp3(this, (byte) 3), max + 32);
                        return;
                    }
                    j(0L, 240L);
                    az1 az1Var2 = dVar.a.F0;
                    Editable text2 = az1Var2.getText();
                    if (text2 != null) {
                        int min3 = Math.min(this.I, text2.length());
                        this.M = true;
                        this.F.a();
                        text2.replace(min3, text2.length(), str);
                        hr3 hr3Var = this.F;
                        int length = str.length() + min3;
                        Editable editableText = hr3Var.a.getEditableText();
                        if (editableText == null) {
                            editable = text2;
                            j = 45;
                        } else {
                            long uptimeMillis2 = SystemClock.uptimeMillis();
                            int i = 0;
                            loop0: while (min3 < length) {
                                while (min3 < length) {
                                    if (Character.isWhitespace(editableText.charAt(min3))) {
                                        min3++;
                                    } else {
                                        int i2 = min3;
                                        while (i2 < length && !Character.isWhitespace(editableText.charAt(i2))) {
                                            i2++;
                                        }
                                        boolean z3 = z2;
                                        long j2 = (i * 45) + uptimeMillis2;
                                        er3 er3Var = new er3(j2 + 260, hr3Var.b, hr3Var.c);
                                        er3Var.b = j2;
                                        editableText.setSpan(er3Var, min3, i2, 33);
                                        i++;
                                        min3 = i2;
                                        z2 = z3;
                                        text2 = text2;
                                        uptimeMillis2 = uptimeMillis2;
                                    }
                                }
                                break loop0;
                            }
                            editable = text2;
                            j = 45;
                            hr3Var.g();
                        }
                        this.X = (j * str.split("\\s+").length) + SystemClock.uptimeMillis() + 375;
                        ac2 ac2Var2 = this.b0;
                        if (ac2Var2 != null) {
                            ac2Var2.invalidate();
                        }
                        az1Var2.setSelection(editable.length());
                        this.M = false;
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        this.F.f(false);
        d dVar2 = this.f;
        if (!z) {
        }
    }

    public final int z() {
        Editable text = this.f.a.F0.getText();
        if (text == null) {
            return 0;
        }
        return Math.max(0, text.length() - Math.min(this.I, text.length()));
    }
}
