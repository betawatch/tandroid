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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class y67 {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final float d;
    public final ArrayList e = new ArrayList();
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    /* JADX WARN: Can't wrap try/catch for region: R(15:203|(3:204|205|206)|207|(1:209)(12:240|(1:242)|211|212|213|(1:215)(1:237)|216|217|(2:219|(3:221|(5:224|225|(1:230)|227|228)|229))(1:236)|235|(1:234)(5:224|225|(0)|227|228)|229)|210|211|212|213|(0)(0)|216|217|(0)(0)|235|(0)(0)|229) */
    /* JADX WARN: Can't wrap try/catch for region: R(45:110|(1:112)|113|(1:115)(1:359)|116|(1:118)(1:358)|119|(1:121)|122|(1:357)(2:125|(34:127|128|(3:130|(1:(1:133))(1:330)|329)(2:331|(1:(5:334|(1:336)(1:342)|337|(1:339)(1:341)|340)(7:343|(1:345)(1:355)|346|(1:348)(1:354)|349|(1:351)(1:353)|352)))|134|(3:136|(1:138)(2:324|(1:326)(1:327))|139)(1:328)|140|(1:142)(1:(1:322)(27:323|144|(3:146|(1:299)(3:152|(1:154)(1:298)|155)|156)(3:(1:301)(7:302|303|304|(3:309|310|(3:312|307|308))|306|307|308)|269|270)|157|(1:163)|164|165|166|(1:170)|171|172|173|174|175|(1:177)|178|(1:180)|181|(3:183|(7:185|186|187|188|189|191|192)|198)|199|(6:201|(17:203|204|205|206|207|(1:209)(12:240|(1:242)|211|212|213|(1:215)(1:237)|216|217|(2:219|(3:221|(5:224|225|(1:230)|227|228)|229))(1:236)|235|(1:234)(5:224|225|(0)|227|228)|229)|210|211|212|213|(0)(0)|216|217|(0)(0)|235|(0)(0)|229)|245|246|(1:(1:249))(2:(1:279)|280)|250)(3:281|(3:283|(1:285)(1:288)|286)(1:289)|287)|251|(1:253)(2:271|(3:273|(1:275)(1:277)|276))|(5:259|(1:261)(4:265|(1:267)|263|264)|262|263|264)|268|269|270))|143|144|(0)(0)|157|(3:159|161|163)|164|165|166|(2:168|170)|171|172|173|174|175|(0)|178|(0)|181|(0)|199|(0)(0)|251|(0)(0)|(7:255|257|259|(0)(0)|262|263|264)|268|269|270))|356|128|(0)(0)|134|(0)(0)|140|(0)(0)|143|144|(0)(0)|157|(0)|164|165|166|(0)|171|172|173|174|175|(0)|178|(0)|181|(0)|199|(0)(0)|251|(0)(0)|(0)|268|269|270|108) */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0564, code lost:
    
        r11 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x04d5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x04d6, code lost:
    
        ed4.g(r0, true);
        r0 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x04bd, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x04be, code lost:
    
        if (r6 == 0) goto L255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x04c0, code lost:
    
        r36.d = r40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x04c4, code lost:
    
        ed4.g(r0, true);
        r14 = 0.0f;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x05aa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x05b6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05b6 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y67(a77 a77Var, CharSequence charSequence, TextPaint textPaint, int i) {
        boolean z;
        boolean z2;
        int i2;
        int M;
        StaticLayout f5;
        float f;
        float f2;
        float f3;
        CharSequence charSequence2;
        int i3;
        int M2;
        boolean z3;
        ArrayList arrayList;
        float f4;
        boolean z4;
        int i4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        TextPaint textPaint2;
        int i5;
        int c;
        int i6;
        CharSequence charSequence3;
        ArrayList arrayList2;
        boolean z9;
        boolean z10;
        float f6;
        boolean z11;
        SpannableString b;
        StaticLayout staticLayout;
        int lineCount;
        int i7;
        int ceil;
        int i8;
        int max;
        int c2;
        float f7;
        float f8;
        boolean z12;
        float f9;
        int i9;
        int i10;
        int c3;
        int i11;
        float lineLeft;
        int i12;
        TLRPC.Message message;
        CharSequence charSequence4 = charSequence;
        this.a = charSequence4;
        this.c = 0;
        boolean z13 = (a77Var == null || (message = a77Var.k) == null || !message.noforwards) ? false : true;
        if (a77Var != null && !z13) {
            z13 = ef7.s1(a77Var.K1).E2(a77.B0(a77Var.k));
        }
        boolean z14 = z13;
        boolean z15 = a77Var != null && a77Var.P2() && !a77Var.O3() && textPaint == xrb.o2;
        boolean z16 = charSequence4 instanceof Spanned;
        this.f = z16 && ((tk2[]) ((Spanned) charSequence4).getSpans(0, charSequence4.length(), tk2.class)).length > 0;
        this.i = z16 && ((e59[]) ((Spanned) charSequence4).getSpans(0, charSequence4.length(), e59.class)).length > 0;
        this.k = false;
        this.h = false;
        if (z16) {
            Spanned spanned = (Spanned) charSequence4;
            f59[] f59VarArr = (f59[]) spanned.getSpans(0, spanned.length(), f59.class);
            for (f59 f59Var : f59VarArr) {
                f59Var.b = false;
            }
            z2 = f59VarArr.length == 1 && spanned.getSpanStart(f59VarArr[0]) == 0 && spanned.getSpanEnd(f59VarArr[0]) == spanned.length();
            this.k = z2;
            tk2[] tk2VarArr = (tk2[]) spanned.getSpans(0, spanned.length(), tk2.class);
            z = tk2VarArr.length == 1 && spanned.getSpanStart(tk2VarArr[0]) == 0 && spanned.getSpanEnd(tk2VarArr[0]) == spanned.length();
            this.h = z;
        } else {
            z = false;
            z2 = false;
        }
        try {
            if (z2) {
                M = hl.M(32.0f);
            } else {
                if (!z) {
                    i2 = i;
                    f5 = a77.f5(1.0f, 0.0f, i2, Layout.Alignment.ALIGN_NORMAL, textPaint, charSequence4, false);
                    if (a77Var != null && a77Var.j2) {
                        i12 = a77Var.D == 0 ? a77Var.z2() ? 7 : 12 : 22;
                        i12 = a77Var.Y4() ? i12 - 8 : i12;
                        if (f5.getLineCount() > i12) {
                            String M0 = xd6.M0(2131746090, null);
                            f = 15.0f;
                            f2 = 32.0f;
                            int ceil2 = (int) Math.ceil(textPaint.measureText("… ".concat(M0)) + hl.M(1.0f));
                            float f10 = 0.0f;
                            for (int i13 = 0; i13 < i12; i13++) {
                                f10 = Math.max(f10, f5.getLineRight(i13));
                            }
                            int i14 = i12 - 1;
                            int lineStart = f5.getLineStart(i14);
                            int lineEnd = f5.getLineEnd(i14) - 1;
                            while (lineEnd >= lineStart && f5.getPrimaryHorizontal(lineEnd) >= f10 - ceil2) {
                                lineEnd--;
                            }
                            while (lineEnd >= lineStart && !Character.isWhitespace(charSequence4.charAt(lineEnd))) {
                                lineEnd--;
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(charSequence4.subSequence(0, lineEnd)).append((CharSequence) "… ").append((CharSequence) M0);
                            append.setSpan(new v57((byte) 2), append.length() - M0.length(), append.length(), 33);
                            try {
                                f3 = 0.0f;
                                f5 = a77.f5(1.0f, 0.0f, i2, Layout.Alignment.ALIGN_NORMAL, textPaint, append, false);
                                charSequence2 = append;
                                if (this.k) {
                                    M2 = hl.M(f2);
                                } else {
                                    if (!this.h) {
                                        i3 = i2;
                                        int lineCount2 = f5.getLineCount();
                                        z3 = Build.VERSION.SDK_INT < 24;
                                        int ceil3 = !z3 ? 1 : (int) Math.ceil(lineCount2 / 10.0f);
                                        arrayList = new ArrayList();
                                        if (!(charSequence2 instanceof Spanned) && (this.i || this.f)) {
                                            a77.R((Spanned) charSequence2, arrayList);
                                        } else {
                                            if (!z3 || ceil3 == 1) {
                                                f4 = f3;
                                                z4 = false;
                                                arrayList.add(new z67(0, f5.getText().length()));
                                                int size = arrayList.size();
                                                this.g = z4;
                                                this.j = z4;
                                                this.k = z4;
                                                int i15 = i2;
                                                i4 = 0;
                                                StaticLayout staticLayout2 = f5;
                                                CharSequence charSequence5 = charSequence2;
                                                while (i4 < arrayList.size()) {
                                                    x67 x67Var = new x67();
                                                    z67 z67Var = (z67) arrayList.get(i4);
                                                    boolean z17 = z67Var.d;
                                                    String str = z67Var.f;
                                                    int i16 = z67Var.a;
                                                    StaticLayout staticLayout3 = staticLayout2;
                                                    int i17 = z67Var.b;
                                                    x67Var.I = z17;
                                                    x67Var.J = z67Var.c;
                                                    boolean z18 = z67Var.e;
                                                    x67Var.K = z18;
                                                    if (z18) {
                                                        x67Var.F = a77Var;
                                                    }
                                                    x67Var.c = i4;
                                                    x67Var.a = i4 == 0;
                                                    boolean z19 = i4 == arrayList.size() + (-1);
                                                    x67Var.b = z19;
                                                    if (z19) {
                                                        this.j = x67Var.J;
                                                        this.g = x67Var.I;
                                                    }
                                                    boolean z20 = x67Var.a;
                                                    if (z20 && z19) {
                                                        z5 = z19;
                                                        if (x67Var.J) {
                                                            z6 = true;
                                                            this.k = z6;
                                                            float f11 = 8.0f;
                                                            if (!x67Var.J) {
                                                                if (!z20) {
                                                                    f11 = 6.0f;
                                                                } else if (z5) {
                                                                    int M3 = hl.M(6.0f);
                                                                    x67Var.h = M3;
                                                                    x67Var.f = M3;
                                                                }
                                                                x67Var.f = hl.M(f11);
                                                                x67Var.h = hl.M(7.0f);
                                                            } else if (x67Var.I) {
                                                                if (z15) {
                                                                    x67Var.p(str, z14);
                                                                    x67Var.f = x67Var.i() + (x67Var.a ? 0 : hl.M(8.0f));
                                                                    x67Var.h = hl.M(12.0f) + (x67Var.b ? 0 : hl.M(8.0f));
                                                                } else {
                                                                    x67Var.o(i17 - i16, str, z14);
                                                                    x67Var.f = hl.M(4.0f) + x67Var.N + (x67Var.a ? 0 : hl.M(5.0f));
                                                                    x67Var.h = hl.M(4.0f) + (x67Var.b ? 0 : hl.M(7.0f)) + (x67Var.O ? hl.M(38.0f) : 0);
                                                                }
                                                            }
                                                            z7 = x67Var.I;
                                                            if (z7) {
                                                                z8 = z7;
                                                                textPaint2 = textPaint;
                                                            } else {
                                                                int i18 = i17 - i16;
                                                                z8 = z7;
                                                                textPaint2 = i18 > 220 ? xrb.r2 : i18 > 80 ? xrb.q2 : xrb.p2;
                                                            }
                                                            if (!x67Var.J) {
                                                                c = hl.M(f2);
                                                            } else if (z8) {
                                                                c = x67Var.c();
                                                            } else {
                                                                i5 = i3;
                                                                if (size == 1) {
                                                                    if (x67Var.I && !x67Var.J && (staticLayout3.getText() instanceof Spannable)) {
                                                                        SpannableString b2 = !TextUtils.isEmpty(str) ? wk2.b(charSequence5.subSequence(i16, i17).toString(), str) : new SpannableString(charSequence5.subSequence(i16, i17));
                                                                        x67Var.s = i5;
                                                                        staticLayout = a77.f5(1.0f, 0.0f, i5, Layout.Alignment.ALIGN_NORMAL, textPaint2, b2, false);
                                                                        i15 = i5;
                                                                    } else {
                                                                        x67Var.s = i15;
                                                                        staticLayout = staticLayout3;
                                                                    }
                                                                    x67Var.e = staticLayout;
                                                                    x67Var.n = 0;
                                                                    x67Var.r = staticLayout.getText().length();
                                                                    x67Var.w = staticLayout.getHeight();
                                                                    x67Var.G = (int) Math.min(textPaint.getTextSize() * 1.4f * 3.0f, x67Var.w);
                                                                } else {
                                                                    if (i17 < i16) {
                                                                        i6 = size;
                                                                        charSequence3 = charSequence5;
                                                                        arrayList2 = arrayList;
                                                                        z9 = z14;
                                                                        z10 = z15;
                                                                        f6 = f4;
                                                                    } else {
                                                                        x67Var.n = i16;
                                                                        x67Var.r = i17;
                                                                        try {
                                                                            if (x67Var.I) {
                                                                                try {
                                                                                    if (!x67Var.J) {
                                                                                        b = wk2.b(charSequence5.subSequence(i16, i17).toString(), str);
                                                                                        x67Var.s = i5;
                                                                                        StaticLayout f52 = a77.f5(1.0f, 0.0f, i5, Layout.Alignment.ALIGN_NORMAL, textPaint2, b, false);
                                                                                        x67Var.e = f52;
                                                                                        x67Var.w = f52.getHeight();
                                                                                        x67Var.G = (int) Math.min(textPaint.getTextSize() * 1.4f * 3.0f, x67Var.w);
                                                                                        staticLayout = staticLayout3;
                                                                                    }
                                                                                } catch (Exception e) {
                                                                                    e = e;
                                                                                    i6 = size;
                                                                                    charSequence3 = charSequence5;
                                                                                    arrayList2 = arrayList;
                                                                                    z9 = z14;
                                                                                    z10 = z15;
                                                                                    z11 = true;
                                                                                    f6 = f4;
                                                                                    ed4.g(e, z11);
                                                                                    staticLayout2 = staticLayout3;
                                                                                    i4++;
                                                                                    f4 = f6;
                                                                                    charSequence5 = charSequence3;
                                                                                    arrayList = arrayList2;
                                                                                    z14 = z9;
                                                                                    z15 = z10;
                                                                                    size = i6;
                                                                                }
                                                                            }
                                                                            b = SpannableString.valueOf(charSequence5.subSequence(i16, i17));
                                                                            x67Var.s = i5;
                                                                            StaticLayout f522 = a77.f5(1.0f, 0.0f, i5, Layout.Alignment.ALIGN_NORMAL, textPaint2, b, false);
                                                                            x67Var.e = f522;
                                                                            x67Var.w = f522.getHeight();
                                                                            x67Var.G = (int) Math.min(textPaint.getTextSize() * 1.4f * 3.0f, x67Var.w);
                                                                            staticLayout = staticLayout3;
                                                                        } catch (Exception e2) {
                                                                            e = e2;
                                                                            i6 = size;
                                                                            charSequence3 = charSequence5;
                                                                            arrayList2 = arrayList;
                                                                            z9 = z14;
                                                                            z10 = z15;
                                                                            f6 = f4;
                                                                            z11 = true;
                                                                        }
                                                                    }
                                                                    staticLayout2 = staticLayout3;
                                                                    i4++;
                                                                    f4 = f6;
                                                                    charSequence5 = charSequence3;
                                                                    arrayList = arrayList2;
                                                                    z14 = z9;
                                                                    z15 = z10;
                                                                    size = i6;
                                                                }
                                                                if (x67Var.I && (x67Var.e.getText() instanceof Spannable) && TextUtils.isEmpty(str)) {
                                                                    wk2.c((Spannable) x67Var.e.getText(), 0, x67Var.e.getText().length(), str);
                                                                }
                                                                this.e.add(x67Var);
                                                                lineCount = x67Var.e.getLineCount();
                                                                lineLeft = x67Var.e.getLineLeft(lineCount - 1);
                                                                if (i4 == 0 && lineLeft >= f4) {
                                                                    this.d = lineLeft;
                                                                }
                                                                float f12 = lineLeft;
                                                                float f13 = x67Var.e.getLineWidth(lineCount - 1);
                                                                int i19 = size;
                                                                staticLayout3 = staticLayout;
                                                                int ceil4 = (int) Math.ceil(f13);
                                                                ceil4 = ceil4 > i3 + 80 ? i3 : ceil4;
                                                                i7 = i19 - 1;
                                                                if (i4 == i7) {
                                                                    this.b = ceil4;
                                                                }
                                                                float f14 = ceil4;
                                                                int i20 = i15;
                                                                charSequence3 = charSequence5;
                                                                ceil = (int) Math.ceil(Math.max(0.0f, f12) + f14);
                                                                if (x67Var.J) {
                                                                    x67Var.E = 0.0f;
                                                                    int i21 = 0;
                                                                    while (i21 < lineCount) {
                                                                        try {
                                                                            i11 = ceil4;
                                                                            try {
                                                                                x67Var.E = Math.max(x67Var.E, x67Var.e.getLineRight(i21));
                                                                            } catch (Exception unused) {
                                                                                x67Var.E = this.c;
                                                                                i21++;
                                                                                ceil4 = i11;
                                                                            }
                                                                        } catch (Exception unused2) {
                                                                            i11 = ceil4;
                                                                        }
                                                                        i21++;
                                                                        ceil4 = i11;
                                                                    }
                                                                }
                                                                int i22 = ceil4;
                                                                arrayList2 = arrayList;
                                                                if (lineCount > 1) {
                                                                    int i23 = i22;
                                                                    int i24 = 0;
                                                                    float f15 = 0.0f;
                                                                    float f16 = 0.0f;
                                                                    boolean z21 = false;
                                                                    int i25 = ceil;
                                                                    while (i24 < lineCount) {
                                                                        int i26 = lineCount;
                                                                        try {
                                                                            f7 = x67Var.e.getLineWidth(i24);
                                                                        } catch (Exception unused3) {
                                                                            f7 = 0.0f;
                                                                        }
                                                                        if (x67Var.J) {
                                                                            c3 = hl.M(f2);
                                                                        } else {
                                                                            c3 = x67Var.I ? x67Var.c() : c3;
                                                                            float f17 = x67Var.e.getLineLeft(i24);
                                                                            float f18 = f17;
                                                                            if (f7 <= i3 + 20) {
                                                                                z12 = z14;
                                                                                f9 = i3;
                                                                                f8 = 0.0f;
                                                                            } else {
                                                                                f8 = f18;
                                                                                z12 = z14;
                                                                                f9 = f7;
                                                                            }
                                                                            boolean z22 = z15;
                                                                            if (f8 > 0.0f) {
                                                                                i9 = i19;
                                                                                if (x67Var.e.getParagraphDirection(i24) != -1) {
                                                                                    x67Var.x = (byte) (x67Var.x | 2);
                                                                                    i10 = 1;
                                                                                    if (z21 && f8 == 0.0f) {
                                                                                        try {
                                                                                            if (x67Var.e.getParagraphDirection(i24) != i10) {
                                                                                            }
                                                                                        } catch (Exception unused4) {
                                                                                        }
                                                                                        z21 = true;
                                                                                    }
                                                                                    f16 = Math.max(f16, f9);
                                                                                    float f19 = f8 + f9;
                                                                                    f15 = Math.max(f15, f19);
                                                                                    i23 = Math.max(i23, (int) Math.ceil(f9));
                                                                                    i25 = Math.max(i25, (int) Math.ceil(f19));
                                                                                    i24++;
                                                                                    lineCount = i26;
                                                                                    z14 = z12;
                                                                                    z15 = z22;
                                                                                    i19 = i9;
                                                                                }
                                                                            } else {
                                                                                i9 = i19;
                                                                            }
                                                                            this.d = Math.min(this.d, f8);
                                                                            i10 = 1;
                                                                            x67Var.x = (byte) (x67Var.x | 1);
                                                                            if (z21) {
                                                                                if (x67Var.e.getParagraphDirection(i24) != i10) {
                                                                                }
                                                                                z21 = true;
                                                                            }
                                                                            f16 = Math.max(f16, f9);
                                                                            float f192 = f8 + f9;
                                                                            f15 = Math.max(f15, f192);
                                                                            i23 = Math.max(i23, (int) Math.ceil(f9));
                                                                            i25 = Math.max(i25, (int) Math.ceil(f192));
                                                                            i24++;
                                                                            lineCount = i26;
                                                                            z14 = z12;
                                                                            z15 = z22;
                                                                            i19 = i9;
                                                                        }
                                                                        f7 += c3;
                                                                        float f172 = x67Var.e.getLineLeft(i24);
                                                                        float f182 = f172;
                                                                        if (f7 <= i3 + 20) {
                                                                        }
                                                                        boolean z222 = z15;
                                                                        if (f8 > 0.0f) {
                                                                        }
                                                                        this.d = Math.min(this.d, f8);
                                                                        i10 = 1;
                                                                        x67Var.x = (byte) (x67Var.x | 1);
                                                                        if (z21) {
                                                                        }
                                                                        f16 = Math.max(f16, f9);
                                                                        float f1922 = f8 + f9;
                                                                        f15 = Math.max(f15, f1922);
                                                                        i23 = Math.max(i23, (int) Math.ceil(f9));
                                                                        i25 = Math.max(i25, (int) Math.ceil(f1922));
                                                                        i24++;
                                                                        lineCount = i26;
                                                                        z14 = z12;
                                                                        z15 = z222;
                                                                        i19 = i9;
                                                                    }
                                                                    z9 = z14;
                                                                    z10 = z15;
                                                                    i6 = i19;
                                                                    if (!z21) {
                                                                        if (i4 == i7) {
                                                                            this.b = i23;
                                                                        }
                                                                        f15 = f16;
                                                                    } else if (i4 == i7) {
                                                                        this.b = ceil;
                                                                    }
                                                                    max = Math.max(this.c, (int) Math.ceil(f15));
                                                                    this.c = max;
                                                                    ceil = i25;
                                                                    f6 = 0.0f;
                                                                } else {
                                                                    z9 = z14;
                                                                    z10 = z15;
                                                                    i6 = i19;
                                                                    f6 = 0.0f;
                                                                    if (f12 > 0.0f) {
                                                                        float min = Math.min(this.d, f12);
                                                                        this.d = min;
                                                                        i8 = min == 0.0f ? (int) (f14 + f12) : i22;
                                                                        x67Var.x = (byte) (x67Var.x | 1);
                                                                    } else {
                                                                        x67Var.x = (byte) (x67Var.x | 2);
                                                                        i8 = i22;
                                                                    }
                                                                    max = Math.max(this.c, Math.min(i3, i8));
                                                                    this.c = max;
                                                                }
                                                                if (x67Var.V) {
                                                                    this.c = Math.max(max, i3);
                                                                } else {
                                                                    mob mobVar = x67Var.M;
                                                                    if (mobVar != null) {
                                                                        this.c = (int) Math.max(max, Math.min(mobVar.c + hl.M(f), x67Var.e == null ? f6 : r8.getWidth()));
                                                                    }
                                                                }
                                                                if (a77Var != null && !a77Var.N0 && !a77Var.K2) {
                                                                    if (x67Var.J) {
                                                                        c2 = x67Var.I ? x67Var.c() : c2;
                                                                        hta.b(null, x67Var.e, -1, ceil, null, x67Var.y);
                                                                    } else {
                                                                        c2 = hl.M(f2);
                                                                    }
                                                                    ceil -= c2;
                                                                    hta.b(null, x67Var.e, -1, ceil, null, x67Var.y);
                                                                }
                                                                i15 = i20;
                                                                staticLayout2 = staticLayout3;
                                                                i4++;
                                                                f4 = f6;
                                                                charSequence5 = charSequence3;
                                                                arrayList = arrayList2;
                                                                z14 = z9;
                                                                z15 = z10;
                                                                size = i6;
                                                            }
                                                            i5 = i3 - c;
                                                            if (size == 1) {
                                                            }
                                                            if (x67Var.I) {
                                                                wk2.c((Spannable) x67Var.e.getText(), 0, x67Var.e.getText().length(), str);
                                                            }
                                                            this.e.add(x67Var);
                                                            lineCount = x67Var.e.getLineCount();
                                                            lineLeft = x67Var.e.getLineLeft(lineCount - 1);
                                                            if (i4 == 0) {
                                                                this.d = lineLeft;
                                                            }
                                                            float f122 = lineLeft;
                                                            float f132 = x67Var.e.getLineWidth(lineCount - 1);
                                                            int i192 = size;
                                                            staticLayout3 = staticLayout;
                                                            int ceil42 = (int) Math.ceil(f132);
                                                            if (ceil42 > i3 + 80) {
                                                            }
                                                            i7 = i192 - 1;
                                                            if (i4 == i7) {
                                                            }
                                                            float f142 = ceil42;
                                                            int i202 = i15;
                                                            charSequence3 = charSequence5;
                                                            ceil = (int) Math.ceil(Math.max(0.0f, f122) + f142);
                                                            if (x67Var.J) {
                                                            }
                                                            int i222 = ceil42;
                                                            arrayList2 = arrayList;
                                                            if (lineCount > 1) {
                                                            }
                                                            if (x67Var.V) {
                                                            }
                                                            if (a77Var != null) {
                                                                if (x67Var.J) {
                                                                }
                                                                ceil -= c2;
                                                                hta.b(null, x67Var.e, -1, ceil, null, x67Var.y);
                                                            }
                                                            i15 = i202;
                                                            staticLayout2 = staticLayout3;
                                                            i4++;
                                                            f4 = f6;
                                                            charSequence5 = charSequence3;
                                                            arrayList = arrayList2;
                                                            z14 = z9;
                                                            z15 = z10;
                                                            size = i6;
                                                        }
                                                    } else {
                                                        z5 = z19;
                                                    }
                                                    z6 = false;
                                                    this.k = z6;
                                                    float f112 = 8.0f;
                                                    if (!x67Var.J) {
                                                    }
                                                    z7 = x67Var.I;
                                                    if (z7) {
                                                    }
                                                    if (!x67Var.J) {
                                                    }
                                                    i5 = i3 - c;
                                                    if (size == 1) {
                                                    }
                                                    if (x67Var.I) {
                                                    }
                                                    this.e.add(x67Var);
                                                    lineCount = x67Var.e.getLineCount();
                                                    lineLeft = x67Var.e.getLineLeft(lineCount - 1);
                                                    if (i4 == 0) {
                                                    }
                                                    float f1222 = lineLeft;
                                                    float f1322 = x67Var.e.getLineWidth(lineCount - 1);
                                                    int i1922 = size;
                                                    staticLayout3 = staticLayout;
                                                    int ceil422 = (int) Math.ceil(f1322);
                                                    if (ceil422 > i3 + 80) {
                                                    }
                                                    i7 = i1922 - 1;
                                                    if (i4 == i7) {
                                                    }
                                                    float f1422 = ceil422;
                                                    int i2022 = i15;
                                                    charSequence3 = charSequence5;
                                                    ceil = (int) Math.ceil(Math.max(0.0f, f1222) + f1422);
                                                    if (x67Var.J) {
                                                    }
                                                    int i2222 = ceil422;
                                                    arrayList2 = arrayList;
                                                    if (lineCount > 1) {
                                                    }
                                                    if (x67Var.V) {
                                                    }
                                                    if (a77Var != null) {
                                                    }
                                                    i15 = i2022;
                                                    staticLayout2 = staticLayout3;
                                                    i4++;
                                                    f4 = f6;
                                                    charSequence5 = charSequence3;
                                                    arrayList = arrayList2;
                                                    z14 = z9;
                                                    z15 = z10;
                                                    size = i6;
                                                }
                                                return;
                                            }
                                            int i27 = 0;
                                            int i28 = 0;
                                            while (i27 < ceil3) {
                                                int min2 = Math.min(10, lineCount2 - i28);
                                                int lineStart2 = f5.getLineStart(i28);
                                                int i29 = min2 + i28;
                                                float f20 = f3;
                                                int lineEnd2 = f5.getLineEnd(i29 - 1);
                                                if (lineEnd2 >= lineStart2) {
                                                    arrayList.add(new z67(lineStart2, lineEnd2));
                                                    i28 = i29;
                                                }
                                                i27++;
                                                f3 = f20;
                                            }
                                        }
                                        f4 = f3;
                                        z4 = false;
                                        int size2 = arrayList.size();
                                        this.g = z4;
                                        this.j = z4;
                                        this.k = z4;
                                        int i152 = i2;
                                        i4 = 0;
                                        StaticLayout staticLayout22 = f5;
                                        CharSequence charSequence52 = charSequence2;
                                        while (i4 < arrayList.size()) {
                                        }
                                        return;
                                    }
                                    M2 = hl.M(f);
                                }
                                i3 = M2 + i2;
                                int lineCount22 = f5.getLineCount();
                                if (Build.VERSION.SDK_INT < 24) {
                                }
                                if (!z3) {
                                }
                                arrayList = new ArrayList();
                                if (!(charSequence2 instanceof Spanned)) {
                                }
                                if (z3) {
                                }
                                f4 = f3;
                                z4 = false;
                                arrayList.add(new z67(0, f5.getText().length()));
                                int size22 = arrayList.size();
                                this.g = z4;
                                this.j = z4;
                                this.k = z4;
                                int i1522 = i2;
                                i4 = 0;
                                StaticLayout staticLayout222 = f5;
                                CharSequence charSequence522 = charSequence2;
                                while (i4 < arrayList.size()) {
                                }
                                return;
                            } catch (Exception e3) {
                                ed4.g(e3, true);
                                return;
                            }
                        }
                    }
                    f = 15.0f;
                    f2 = 32.0f;
                    f3 = 0.0f;
                    charSequence2 = charSequence4;
                    if (this.k) {
                    }
                    i3 = M2 + i2;
                    int lineCount222 = f5.getLineCount();
                    if (Build.VERSION.SDK_INT < 24) {
                    }
                    if (!z3) {
                    }
                    arrayList = new ArrayList();
                    if (!(charSequence2 instanceof Spanned)) {
                    }
                    if (z3) {
                    }
                    f4 = f3;
                    z4 = false;
                    arrayList.add(new z67(0, f5.getText().length()));
                    int size222 = arrayList.size();
                    this.g = z4;
                    this.j = z4;
                    this.k = z4;
                    int i15222 = i2;
                    i4 = 0;
                    StaticLayout staticLayout2222 = f5;
                    CharSequence charSequence5222 = charSequence2;
                    while (i4 < arrayList.size()) {
                    }
                    return;
                }
                M = hl.M(15.0f);
            }
            f5 = a77.f5(1.0f, 0.0f, i2, Layout.Alignment.ALIGN_NORMAL, textPaint, charSequence4, false);
            if (a77Var != null) {
                if (a77Var.D == 0) {
                }
                if (a77Var.Y4()) {
                }
                if (f5.getLineCount() > i12) {
                }
            }
            f = 15.0f;
            f2 = 32.0f;
            f3 = 0.0f;
            charSequence2 = charSequence4;
            if (this.k) {
            }
            i3 = M2 + i2;
            int lineCount2222 = f5.getLineCount();
            if (Build.VERSION.SDK_INT < 24) {
            }
            if (!z3) {
            }
            arrayList = new ArrayList();
            if (!(charSequence2 instanceof Spanned)) {
            }
            if (z3) {
            }
            f4 = f3;
            z4 = false;
            arrayList.add(new z67(0, f5.getText().length()));
            int size2222 = arrayList.size();
            this.g = z4;
            this.j = z4;
            this.k = z4;
            int i152222 = i2;
            i4 = 0;
            StaticLayout staticLayout22222 = f5;
            CharSequence charSequence52222 = charSequence2;
            while (i4 < arrayList.size()) {
            }
            return;
        } catch (Exception e4) {
            ed4.g(e4, true);
            return;
        }
        i2 = i - M;
    }

    public final void a(y67 y67Var) {
        if (y67Var == null) {
            return;
        }
        ArrayList arrayList = y67Var.e;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= Math.min(arrayList2.size(), arrayList.size())) {
                return;
            }
            ((x67) arrayList2.get(i)).H = ((x67) arrayList.get(i)).H;
            i++;
        }
    }

    public final int b() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i >= arrayList.size()) {
                return i2;
            }
            int i3 = ((x67) arrayList.get(i)).f;
            x67 x67Var = (x67) arrayList.get(i);
            i2 += ((x67Var.K && x67Var.h()) ? x67Var.G : x67Var.w) + i3 + ((x67) arrayList.get(i)).h;
            i++;
        }
    }

    public final int c(mc2 mc2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i >= arrayList.size()) {
                return i2;
            }
            i2 += ((x67) arrayList.get(i)).l(mc2Var) + ((x67) arrayList.get(i)).f + ((x67) arrayList.get(i)).h;
            i++;
        }
    }
}
