// default package

import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class x77 {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final boolean d;
    public float e;
    public final ArrayList f = new ArrayList();
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;

    /* JADX WARN: Can't wrap try/catch for region: R(15:217|(3:218|219|220)|221|(1:223)(11:253|(1:255)|225|226|227|(1:229)(1:250)|230|231|(1:249)(1:235)|(5:238|239|(1:244)|241|242)|243)|224|225|226|227|(0)(0)|230|231|(1:233)|249|(1:248)(5:238|239|(0)|241|242)|243) */
    /* JADX WARN: Can't wrap try/catch for region: R(48:123|(1:125)|126|(1:128)(1:377)|129|(1:131)(1:376)|132|(1:134)|135|(1:375)(2:138|(37:140|141|(4:143|(1:(2:146|147))(1:348)|347|147)(2:349|(1:(5:352|(1:354)(1:360)|355|(1:357)(1:359)|358)(7:361|(1:363)(1:373)|364|(1:366)(1:372)|367|(1:369)(1:371)|370)))|148|(2:150|(1:152)(2:342|(1:344)(1:345)))(1:346)|153|(1:155)(1:(1:340)(30:341|157|(3:159|(1:322)(3:165|(1:167)(1:321)|168)|169)(4:323|(1:325)(6:326|327|328|(1:335)(1:332)|333|334)|288|289)|170|(1:176)|177|178|179|(1:183)|184|185|186|187|188|(1:190)|191|(1:193)|194|(3:196|(8:198|199|200|201|202|203|205|206)|212)|213|(6:215|(17:217|218|219|220|221|(1:223)(11:253|(1:255)|225|226|227|(1:229)(1:250)|230|231|(1:249)(1:235)|(5:238|239|(1:244)|241|242)|243)|224|225|226|227|(0)(0)|230|231|(1:233)|249|(1:248)(5:238|239|(0)|241|242)|243)|258|259|(1:(1:262))(2:(1:298)|299)|263)(3:300|(5:302|(1:304)(1:311)|305|(1:307)(1:310)|308)(1:312)|309)|264|(1:266)(2:290|(3:292|(1:294)(1:296)|295))|267|(1:271)|272|(5:278|(1:280)(4:284|(1:286)|282|283)|281|282|283)|287|288|289))|156|157|(0)(0)|170|(3:172|174|176)|177|178|179|(2:181|183)|184|185|186|187|188|(0)|191|(0)|194|(0)|213|(0)(0)|264|(0)(0)|267|(2:269|271)|272|(7:274|276|278|(0)(0)|281|282|283)|287|288|289))|374|141|(0)(0)|148|(0)(0)|153|(0)(0)|156|157|(0)(0)|170|(0)|177|178|179|(0)|184|185|186|187|188|(0)|191|(0)|194|(0)|213|(0)(0)|264|(0)(0)|267|(0)|272|(0)|287|288|289|121) */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x055f, code lost:
    
        r4 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x04d0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x04d1, code lost:
    
        qe4.g(r0, true);
        r0 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x04b9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x04ba, code lost:
    
        if (r6 == 0) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x04bc, code lost:
    
        r34.e = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x04c0, code lost:
    
        qe4.g(r0, true);
        r13 = 0.0f;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x068c  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x77(z77 z77Var, CharSequence charSequence, TextPaint textPaint, int i) {
        boolean z;
        boolean z2;
        int i2;
        int M;
        StaticLayout v5;
        boolean z3;
        float f;
        int i3;
        int M2;
        boolean z4;
        ArrayList arrayList;
        boolean z5;
        int i4;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        ArrayList arrayList2;
        TextPaint textPaint2;
        int i5;
        int c;
        boolean z10;
        CharSequence charSequence2;
        float f2;
        int i6;
        StaticLayout staticLayout;
        int lineCount;
        int i7;
        int ceil;
        int i8;
        int i9;
        int max;
        int c2;
        float f3;
        float f4;
        int i10;
        float f5;
        int i11;
        int c3;
        CharSequence charSequence3;
        float lineLeft;
        int i12;
        StaticLayout staticLayout2;
        int i13;
        boolean z11;
        fac facVar;
        z77 z77Var2 = z77Var;
        CharSequence charSequence4 = charSequence;
        this.a = charSequence4;
        this.c = 0;
        boolean z12 = (z77Var2 == null || (facVar = z77Var2.k) == null || !facVar.noforwards) ? false : true;
        if (z77Var2 != null && !z12) {
            z12 = gg7.w1(z77Var2.K1).I2(z77.E0(z77Var2.k));
        }
        boolean z13 = z12;
        boolean z14 = z77Var2 != null && oia.B0 && !z77Var2.c4() && textPaint == ave.i2;
        float M3 = (z77Var2 == null || !oia.B0 || z77Var2.c4()) ? 0.0f : pm.M(1.0f);
        boolean z15 = charSequence4 instanceof Spanned;
        this.g = z15 && ((qk2[]) ((Spanned) charSequence4).getSpans(0, charSequence4.length(), qk2.class)).length > 0;
        this.j = z15 && ((p69[]) ((Spanned) charSequence4).getSpans(0, charSequence4.length(), p69.class)).length > 0;
        this.l = false;
        this.i = false;
        if (z15) {
            Spanned spanned = (Spanned) charSequence4;
            q69[] q69VarArr = (q69[]) spanned.getSpans(0, spanned.length(), q69.class);
            for (q69 q69Var : q69VarArr) {
                q69Var.b = false;
            }
            z2 = q69VarArr.length == 1 && spanned.getSpanStart(q69VarArr[0]) == 0 && spanned.getSpanEnd(q69VarArr[0]) == spanned.length();
            this.l = z2;
            qk2[] qk2VarArr = (qk2[]) spanned.getSpans(0, spanned.length(), qk2.class);
            z = qk2VarArr.length == 1 && spanned.getSpanStart(qk2VarArr[0]) == 0 && spanned.getSpanEnd(qk2VarArr[0]) == spanned.length();
            this.i = z;
        } else {
            z = false;
            z2 = false;
        }
        try {
            if (z2) {
                M = pm.M(32.0f);
            } else {
                if (!z) {
                    i2 = i;
                    v5 = z77.v5(charSequence4, textPaint, i2, 1.0f, M3, false, Layout.Alignment.ALIGN_NORMAL, z77Var2 == null && z77Var2.h5());
                    if (z77Var2 != null && z77Var2.k2) {
                        i13 = z77Var2.D == 0 ? z77Var2.L2() ? 7 : 12 : 22;
                        i13 = z77Var2.n5() ? i13 - 8 : i13;
                        if (v5.getLineCount() > i13) {
                            String M0 = rf6.M0(2131745902, null);
                            f = 0.0f;
                            boolean z16 = true;
                            z3 = z13;
                            int ceil2 = (int) Math.ceil(textPaint.measureText("… ".concat(M0)) + pm.M(1.0f));
                            int i14 = 0;
                            float f6 = 0.0f;
                            while (true) {
                                z11 = z16;
                                if (i14 >= i13) {
                                    break;
                                }
                                f6 = Math.max(f6, v5.getLineRight(i14));
                                i14++;
                                z16 = z11;
                            }
                            int i15 = i13 - 1;
                            int lineStart = v5.getLineStart(i15);
                            int lineEnd = v5.getLineEnd(i15) - 1;
                            while (lineEnd >= lineStart && v5.getPrimaryHorizontal(lineEnd) >= f6 - ceil2) {
                                lineEnd--;
                            }
                            while (lineEnd >= lineStart && !Character.isWhitespace(charSequence4.charAt(lineEnd))) {
                                lineEnd--;
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(charSequence4.subSequence(0, lineEnd)).append((CharSequence) "… ").append((CharSequence) M0);
                            append.setSpan(new ul2((byte) 5), append.length() - M0.length(), append.length(), 33);
                            try {
                                v5 = z77.w5(append, textPaint, i2, M3, false);
                                charSequence4 = append;
                                if (this.l) {
                                    M2 = pm.M(32.0f);
                                } else {
                                    if (!this.i) {
                                        i3 = i2;
                                        int lineCount2 = v5.getLineCount();
                                        z4 = Build.VERSION.SDK_INT < 24;
                                        int ceil3 = !z4 ? 1 : (int) Math.ceil(lineCount2 / 10.0f);
                                        arrayList = new ArrayList();
                                        if (!(charSequence4 instanceof Spanned) && (this.j || this.g)) {
                                            z77.S((Spanned) charSequence4, arrayList);
                                        } else {
                                            if (!z4 || ceil3 == 1) {
                                                z5 = false;
                                                arrayList.add(new y77(0, v5.getText().length()));
                                                int size = arrayList.size();
                                                this.h = z5;
                                                this.k = z5;
                                                this.l = z5;
                                                StaticLayout staticLayout3 = v5;
                                                i4 = 0;
                                                while (i4 < arrayList.size()) {
                                                    w77 w77Var = new w77();
                                                    y77 y77Var = (y77) arrayList.get(i4);
                                                    boolean z17 = y77Var.d;
                                                    String str = y77Var.f;
                                                    int i16 = y77Var.a;
                                                    StaticLayout staticLayout4 = staticLayout3;
                                                    int i17 = y77Var.b;
                                                    w77Var.L = z17;
                                                    w77Var.M = y77Var.c;
                                                    boolean z18 = y77Var.e;
                                                    w77Var.N = z18;
                                                    if (z18) {
                                                        w77Var.I = z77Var2;
                                                    }
                                                    w77Var.c = i4;
                                                    w77Var.a = i4 == 0;
                                                    boolean z19 = i4 == arrayList.size() - 1;
                                                    w77Var.b = z19;
                                                    if (z19) {
                                                        this.k = w77Var.M;
                                                        this.h = w77Var.L;
                                                    }
                                                    boolean z20 = w77Var.a;
                                                    if (z20 && z19) {
                                                        z6 = z19;
                                                        if (w77Var.M) {
                                                            z7 = true;
                                                            this.l = z7;
                                                            float f7 = 8.0f;
                                                            if (w77Var.M) {
                                                                z8 = z3;
                                                                if (w77Var.L) {
                                                                    if (z14) {
                                                                        w77Var.r(str, z8);
                                                                        w77Var.f = w77Var.i() + (w77Var.a ? 0 : pm.M(8.0f));
                                                                        w77Var.h = pm.M(12.0f) + (w77Var.b ? 0 : pm.M(8.0f));
                                                                    } else {
                                                                        w77Var.q(i17 - i16, str, z8);
                                                                        w77Var.f = pm.M(4.0f) + w77Var.Q + (w77Var.a ? 0 : pm.M(5.0f));
                                                                        w77Var.h = pm.M(4.0f) + (w77Var.b ? 0 : pm.M(7.0f)) + (w77Var.R ? pm.M(38.0f) : 0);
                                                                    }
                                                                }
                                                            } else {
                                                                if (!z20) {
                                                                    f7 = 6.0f;
                                                                } else if (z6) {
                                                                    int M4 = pm.M(6.0f);
                                                                    w77Var.h = M4;
                                                                    w77Var.f = M4;
                                                                    z8 = z3;
                                                                }
                                                                w77Var.f = pm.M(f7);
                                                                w77Var.h = pm.M(7.0f);
                                                                z8 = z3;
                                                            }
                                                            z9 = w77Var.L;
                                                            if (z9) {
                                                                arrayList2 = arrayList;
                                                                textPaint2 = textPaint;
                                                            } else {
                                                                int i18 = i17 - i16;
                                                                arrayList2 = arrayList;
                                                                textPaint2 = i18 > 220 ? ave.l2 : i18 > 80 ? ave.k2 : ave.j2;
                                                            }
                                                            if (!w77Var.M) {
                                                                c = pm.M(32.0f);
                                                            } else if (z9) {
                                                                c = w77Var.c();
                                                            } else {
                                                                i5 = i3;
                                                                boolean z21 = z14;
                                                                if (size == 1) {
                                                                    z10 = z8;
                                                                    if (w77Var.L && !w77Var.M && (staticLayout4.getText() instanceof Spannable)) {
                                                                        SpannableString b = !TextUtils.isEmpty(str) ? tk2.b(charSequence4.subSequence(i16, i17).toString(), str) : new SpannableString(charSequence4.subSequence(i16, i17));
                                                                        w77Var.s = i5;
                                                                        i12 = 0;
                                                                        staticLayout2 = z77.w5(b, textPaint2, i5, M3, false);
                                                                        i2 = i5;
                                                                    } else {
                                                                        i12 = 0;
                                                                        w77Var.s = i2;
                                                                        staticLayout2 = staticLayout4;
                                                                    }
                                                                    w77Var.e = staticLayout2;
                                                                    w77Var.n = i12;
                                                                    w77Var.r = staticLayout2.getText().length();
                                                                    w77Var.w = staticLayout2.getHeight();
                                                                    w77Var.J = (int) Math.min(textPaint.getTextSize() * 1.4f * 3.0f, w77Var.w);
                                                                    staticLayout = staticLayout2;
                                                                } else {
                                                                    z10 = z8;
                                                                    if (i17 < i16) {
                                                                        charSequence2 = charSequence4;
                                                                        f2 = M3;
                                                                        i6 = i3;
                                                                        z3 = z10;
                                                                    } else {
                                                                        w77Var.n = i16;
                                                                        w77Var.r = i17;
                                                                        try {
                                                                            SpannableString valueOf = (!w77Var.L || w77Var.M) ? SpannableString.valueOf(charSequence4.subSequence(i16, i17)) : tk2.b(charSequence4.subSequence(i16, i17).toString(), str);
                                                                            w77Var.s = i5;
                                                                            StaticLayout w5 = z77.w5(valueOf, textPaint2, i5, M3, false);
                                                                            w77Var.e = w5;
                                                                            w77Var.w = w5.getHeight();
                                                                            w77Var.J = (int) Math.min(textPaint.getTextSize() * 1.4f * 3.0f, w77Var.w);
                                                                            staticLayout = staticLayout4;
                                                                        } catch (Exception e) {
                                                                            charSequence2 = charSequence4;
                                                                            f2 = M3;
                                                                            i6 = i3;
                                                                            z3 = z10;
                                                                            qe4.g(e, true);
                                                                        }
                                                                    }
                                                                    staticLayout3 = staticLayout4;
                                                                    i4++;
                                                                    i3 = i6;
                                                                    arrayList = arrayList2;
                                                                    z14 = z21;
                                                                    charSequence4 = charSequence2;
                                                                    M3 = f2;
                                                                }
                                                                if (w77Var.L && (w77Var.e.getText() instanceof Spannable) && TextUtils.isEmpty(str)) {
                                                                    tk2.c((Spannable) w77Var.e.getText(), 0, w77Var.e.getText().length(), str);
                                                                }
                                                                this.f.add(w77Var);
                                                                lineCount = w77Var.e.getLineCount();
                                                                lineLeft = w77Var.e.getLineLeft(lineCount - 1);
                                                                if (i4 == 0 && lineLeft >= f) {
                                                                    this.e = lineLeft;
                                                                }
                                                                float f8 = lineLeft;
                                                                float f9 = w77Var.e.getLineWidth(lineCount - 1);
                                                                staticLayout4 = staticLayout;
                                                                int ceil4 = (int) Math.ceil(f9);
                                                                ceil4 = ceil4 > i3 + 80 ? i3 : ceil4;
                                                                i7 = size - 1;
                                                                if (i4 == i7) {
                                                                    this.b = ceil4;
                                                                }
                                                                float f10 = ceil4;
                                                                z3 = z10;
                                                                ceil = (int) Math.ceil(Math.max(0.0f, f8) + f10);
                                                                if (w77Var.M) {
                                                                    w77Var.H = 0.0f;
                                                                    int i19 = 0;
                                                                    while (i19 < lineCount) {
                                                                        int i20 = ceil4;
                                                                        try {
                                                                            charSequence3 = charSequence4;
                                                                            try {
                                                                                w77Var.H = Math.max(w77Var.H, w77Var.e.getLineRight(i19));
                                                                            } catch (Exception unused) {
                                                                                w77Var.H = this.c;
                                                                                i19++;
                                                                                ceil4 = i20;
                                                                                charSequence4 = charSequence3;
                                                                            }
                                                                        } catch (Exception unused2) {
                                                                            charSequence3 = charSequence4;
                                                                        }
                                                                        i19++;
                                                                        ceil4 = i20;
                                                                        charSequence4 = charSequence3;
                                                                    }
                                                                }
                                                                int i21 = ceil4;
                                                                charSequence2 = charSequence4;
                                                                if (lineCount > 1) {
                                                                    int i22 = ceil;
                                                                    int i23 = i21;
                                                                    int i24 = 0;
                                                                    float f11 = 0.0f;
                                                                    float f12 = 0.0f;
                                                                    boolean z22 = false;
                                                                    while (i24 < lineCount) {
                                                                        int i25 = lineCount;
                                                                        try {
                                                                            f3 = w77Var.e.getLineWidth(i24);
                                                                        } catch (Exception unused3) {
                                                                            f3 = 0.0f;
                                                                        }
                                                                        if (w77Var.M) {
                                                                            c3 = pm.M(32.0f);
                                                                        } else {
                                                                            c3 = w77Var.L ? w77Var.c() : c3;
                                                                            float f13 = w77Var.e.getLineLeft(i24);
                                                                            float f14 = f13;
                                                                            if (f3 <= i3 + 20) {
                                                                                f4 = i3;
                                                                                i10 = i2;
                                                                                f5 = 0.0f;
                                                                            } else {
                                                                                f4 = f3;
                                                                                i10 = i2;
                                                                                f5 = f14;
                                                                            }
                                                                            float f15 = M3;
                                                                            if (f5 <= 0.0f || w77Var.e.getParagraphDirection(i24) == -1) {
                                                                                this.e = Math.min(this.e, f5);
                                                                                i11 = 1;
                                                                                w77Var.x = (byte) (w77Var.x | 1);
                                                                                this.d = true;
                                                                            } else {
                                                                                w77Var.x = (byte) (w77Var.x | 2);
                                                                                i11 = 1;
                                                                            }
                                                                            if (!z22 && f5 == 0.0f) {
                                                                                try {
                                                                                    if (w77Var.e.getParagraphDirection(i24) != i11) {
                                                                                    }
                                                                                } catch (Exception unused4) {
                                                                                }
                                                                                z22 = true;
                                                                            }
                                                                            f11 = Math.max(f11, f4);
                                                                            float f16 = f5 + f4;
                                                                            f12 = Math.max(f12, f16);
                                                                            i23 = Math.max(i23, (int) Math.ceil(f4));
                                                                            i22 = Math.max(i22, (int) Math.ceil(f16));
                                                                            i24++;
                                                                            i3 = i3;
                                                                            lineCount = i25;
                                                                            i2 = i10;
                                                                            M3 = f15;
                                                                        }
                                                                        f3 += c3;
                                                                        float f132 = w77Var.e.getLineLeft(i24);
                                                                        float f142 = f132;
                                                                        if (f3 <= i3 + 20) {
                                                                        }
                                                                        float f152 = M3;
                                                                        if (f5 <= 0.0f) {
                                                                        }
                                                                        this.e = Math.min(this.e, f5);
                                                                        i11 = 1;
                                                                        w77Var.x = (byte) (w77Var.x | 1);
                                                                        this.d = true;
                                                                        if (!z22) {
                                                                            if (w77Var.e.getParagraphDirection(i24) != i11) {
                                                                            }
                                                                            z22 = true;
                                                                        }
                                                                        f11 = Math.max(f11, f4);
                                                                        float f162 = f5 + f4;
                                                                        f12 = Math.max(f12, f162);
                                                                        i23 = Math.max(i23, (int) Math.ceil(f4));
                                                                        i22 = Math.max(i22, (int) Math.ceil(f162));
                                                                        i24++;
                                                                        i3 = i3;
                                                                        lineCount = i25;
                                                                        i2 = i10;
                                                                        M3 = f152;
                                                                    }
                                                                    i8 = i2;
                                                                    f2 = M3;
                                                                    int i26 = i3;
                                                                    if (!z22) {
                                                                        if (i4 == i7) {
                                                                            this.b = i23;
                                                                        }
                                                                        f12 = f11;
                                                                    } else if (i4 == i7) {
                                                                        this.b = ceil;
                                                                    }
                                                                    max = Math.max(this.c, (int) Math.ceil(f12));
                                                                    this.c = max;
                                                                    i6 = i26;
                                                                    ceil = i22;
                                                                    f = 0.0f;
                                                                } else {
                                                                    i8 = i2;
                                                                    f2 = M3;
                                                                    int i27 = i3;
                                                                    f = 0.0f;
                                                                    if (f8 > 0.0f) {
                                                                        float min = Math.min(this.e, f8);
                                                                        this.e = min;
                                                                        i9 = min == 0.0f ? (int) (f10 + f8) : i21;
                                                                        this.d = size != 1;
                                                                        w77Var.x = (byte) (w77Var.x | 1);
                                                                    } else {
                                                                        w77Var.x = (byte) (w77Var.x | 2);
                                                                        i9 = i21;
                                                                    }
                                                                    i6 = i27;
                                                                    max = Math.max(this.c, Math.min(i6, i9));
                                                                    this.c = max;
                                                                }
                                                                if (w77Var.Y) {
                                                                    max = Math.max(max, i6);
                                                                    this.c = max;
                                                                } else {
                                                                    ore oreVar = w77Var.P;
                                                                    if (oreVar != null) {
                                                                        max = (int) Math.max(max, Math.min(oreVar.c + pm.M(15.0f), w77Var.e == null ? f : r4.getWidth()));
                                                                        this.c = max;
                                                                    }
                                                                }
                                                                if (!w77Var.Y && w77Var.R) {
                                                                    this.c = Math.max(max, Math.min(i6, w77Var.k()));
                                                                }
                                                                z77Var2 = z77Var;
                                                                if (z77Var != null && !z77Var2.N0 && !z77Var2.L2) {
                                                                    if (w77Var.M) {
                                                                        c2 = w77Var.L ? w77Var.c() : c2;
                                                                        ssa.b(null, w77Var.e, -1, ceil, null, w77Var.y);
                                                                    } else {
                                                                        c2 = pm.M(32.0f);
                                                                    }
                                                                    ceil -= c2;
                                                                    ssa.b(null, w77Var.e, -1, ceil, null, w77Var.y);
                                                                }
                                                                i2 = i8;
                                                                staticLayout3 = staticLayout4;
                                                                i4++;
                                                                i3 = i6;
                                                                arrayList = arrayList2;
                                                                z14 = z21;
                                                                charSequence4 = charSequence2;
                                                                M3 = f2;
                                                            }
                                                            i5 = i3 - c;
                                                            boolean z212 = z14;
                                                            if (size == 1) {
                                                            }
                                                            if (w77Var.L) {
                                                                tk2.c((Spannable) w77Var.e.getText(), 0, w77Var.e.getText().length(), str);
                                                            }
                                                            this.f.add(w77Var);
                                                            lineCount = w77Var.e.getLineCount();
                                                            lineLeft = w77Var.e.getLineLeft(lineCount - 1);
                                                            if (i4 == 0) {
                                                                this.e = lineLeft;
                                                            }
                                                            float f82 = lineLeft;
                                                            float f92 = w77Var.e.getLineWidth(lineCount - 1);
                                                            staticLayout4 = staticLayout;
                                                            int ceil42 = (int) Math.ceil(f92);
                                                            if (ceil42 > i3 + 80) {
                                                            }
                                                            i7 = size - 1;
                                                            if (i4 == i7) {
                                                            }
                                                            float f102 = ceil42;
                                                            z3 = z10;
                                                            ceil = (int) Math.ceil(Math.max(0.0f, f82) + f102);
                                                            if (w77Var.M) {
                                                            }
                                                            int i212 = ceil42;
                                                            charSequence2 = charSequence4;
                                                            if (lineCount > 1) {
                                                            }
                                                            if (w77Var.Y) {
                                                            }
                                                            if (!w77Var.Y) {
                                                                this.c = Math.max(max, Math.min(i6, w77Var.k()));
                                                            }
                                                            z77Var2 = z77Var;
                                                            if (z77Var != null) {
                                                                if (w77Var.M) {
                                                                }
                                                                ceil -= c2;
                                                                ssa.b(null, w77Var.e, -1, ceil, null, w77Var.y);
                                                            }
                                                            i2 = i8;
                                                            staticLayout3 = staticLayout4;
                                                            i4++;
                                                            i3 = i6;
                                                            arrayList = arrayList2;
                                                            z14 = z212;
                                                            charSequence4 = charSequence2;
                                                            M3 = f2;
                                                        }
                                                    } else {
                                                        z6 = z19;
                                                    }
                                                    z7 = false;
                                                    this.l = z7;
                                                    float f72 = 8.0f;
                                                    if (w77Var.M) {
                                                    }
                                                    z9 = w77Var.L;
                                                    if (z9) {
                                                    }
                                                    if (!w77Var.M) {
                                                    }
                                                    i5 = i3 - c;
                                                    boolean z2122 = z14;
                                                    if (size == 1) {
                                                    }
                                                    if (w77Var.L) {
                                                    }
                                                    this.f.add(w77Var);
                                                    lineCount = w77Var.e.getLineCount();
                                                    lineLeft = w77Var.e.getLineLeft(lineCount - 1);
                                                    if (i4 == 0) {
                                                    }
                                                    float f822 = lineLeft;
                                                    float f922 = w77Var.e.getLineWidth(lineCount - 1);
                                                    staticLayout4 = staticLayout;
                                                    int ceil422 = (int) Math.ceil(f922);
                                                    if (ceil422 > i3 + 80) {
                                                    }
                                                    i7 = size - 1;
                                                    if (i4 == i7) {
                                                    }
                                                    float f1022 = ceil422;
                                                    z3 = z10;
                                                    ceil = (int) Math.ceil(Math.max(0.0f, f822) + f1022);
                                                    if (w77Var.M) {
                                                    }
                                                    int i2122 = ceil422;
                                                    charSequence2 = charSequence4;
                                                    if (lineCount > 1) {
                                                    }
                                                    if (w77Var.Y) {
                                                    }
                                                    if (!w77Var.Y) {
                                                    }
                                                    z77Var2 = z77Var;
                                                    if (z77Var != null) {
                                                    }
                                                    i2 = i8;
                                                    staticLayout3 = staticLayout4;
                                                    i4++;
                                                    i3 = i6;
                                                    arrayList = arrayList2;
                                                    z14 = z2122;
                                                    charSequence4 = charSequence2;
                                                    M3 = f2;
                                                }
                                                return;
                                            }
                                            int i28 = 0;
                                            int i29 = 0;
                                            while (i28 < ceil3) {
                                                int min2 = Math.min(10, lineCount2 - i29);
                                                int lineStart2 = v5.getLineStart(i29);
                                                int i30 = min2 + i29;
                                                int i31 = lineCount2;
                                                int lineEnd2 = v5.getLineEnd(i30 - 1);
                                                if (lineEnd2 >= lineStart2) {
                                                    arrayList.add(new y77(lineStart2, lineEnd2));
                                                    i29 = i30;
                                                }
                                                i28++;
                                                lineCount2 = i31;
                                            }
                                        }
                                        z5 = false;
                                        int size2 = arrayList.size();
                                        this.h = z5;
                                        this.k = z5;
                                        this.l = z5;
                                        StaticLayout staticLayout32 = v5;
                                        i4 = 0;
                                        while (i4 < arrayList.size()) {
                                        }
                                        return;
                                    }
                                    M2 = pm.M(15.0f);
                                }
                                i3 = M2 + i2;
                                int lineCount22 = v5.getLineCount();
                                if (Build.VERSION.SDK_INT < 24) {
                                }
                                if (!z4) {
                                }
                                arrayList = new ArrayList();
                                if (!(charSequence4 instanceof Spanned)) {
                                }
                                if (z4) {
                                }
                                z5 = false;
                                arrayList.add(new y77(0, v5.getText().length()));
                                int size22 = arrayList.size();
                                this.h = z5;
                                this.k = z5;
                                this.l = z5;
                                StaticLayout staticLayout322 = v5;
                                i4 = 0;
                                while (i4 < arrayList.size()) {
                                }
                                return;
                            } catch (Exception e2) {
                                qe4.g(e2, z11);
                                return;
                            }
                        }
                    }
                    z3 = z13;
                    f = 0.0f;
                    if (this.l) {
                    }
                    i3 = M2 + i2;
                    int lineCount222 = v5.getLineCount();
                    if (Build.VERSION.SDK_INT < 24) {
                    }
                    if (!z4) {
                    }
                    arrayList = new ArrayList();
                    if (!(charSequence4 instanceof Spanned)) {
                    }
                    if (z4) {
                    }
                    z5 = false;
                    arrayList.add(new y77(0, v5.getText().length()));
                    int size222 = arrayList.size();
                    this.h = z5;
                    this.k = z5;
                    this.l = z5;
                    StaticLayout staticLayout3222 = v5;
                    i4 = 0;
                    while (i4 < arrayList.size()) {
                    }
                    return;
                }
                M = pm.M(15.0f);
            }
            v5 = z77.v5(charSequence4, textPaint, i2, 1.0f, M3, false, Layout.Alignment.ALIGN_NORMAL, z77Var2 == null && z77Var2.h5());
            if (z77Var2 != null) {
                if (z77Var2.D == 0) {
                }
                if (z77Var2.n5()) {
                }
                if (v5.getLineCount() > i13) {
                }
            }
            z3 = z13;
            f = 0.0f;
            if (this.l) {
            }
            i3 = M2 + i2;
            int lineCount2222 = v5.getLineCount();
            if (Build.VERSION.SDK_INT < 24) {
            }
            if (!z4) {
            }
            arrayList = new ArrayList();
            if (!(charSequence4 instanceof Spanned)) {
            }
            if (z4) {
            }
            z5 = false;
            arrayList.add(new y77(0, v5.getText().length()));
            int size2222 = arrayList.size();
            this.h = z5;
            this.k = z5;
            this.l = z5;
            StaticLayout staticLayout32222 = v5;
            i4 = 0;
            while (i4 < arrayList.size()) {
            }
            return;
        } catch (Exception e3) {
            qe4.g(e3, true);
            return;
        }
        i2 = i - M;
    }

    public final void a(x77 x77Var) {
        if (x77Var == null) {
            return;
        }
        ArrayList arrayList = x77Var.f;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i >= Math.min(arrayList2.size(), arrayList.size())) {
                return;
            }
            ((w77) arrayList2.get(i)).K = ((w77) arrayList.get(i)).K;
            i++;
        }
    }

    public final int b() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i >= arrayList.size()) {
                return i2;
            }
            int i3 = ((w77) arrayList.get(i)).f;
            w77 w77Var = (w77) arrayList.get(i);
            i2 += ((w77Var.N && w77Var.h()) ? w77Var.J : w77Var.w) + i3 + ((w77) arrayList.get(i)).h;
            i++;
        }
    }

    public final int c(nc2 nc2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i >= arrayList.size()) {
                return i2;
            }
            i2 += ((w77) arrayList.get(i)).n(nc2Var) + ((w77) arrayList.get(i)).f + ((w77) arrayList.get(i)).h;
            i++;
        }
    }
}
