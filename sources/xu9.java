// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xu9 {
    public int A;
    public final int B;
    public int C;
    public ule D;
    public pd2 E;
    public id2 F;
    public m61 G;
    public Paint H;
    public mie I;
    public uh6 J;
    public final RectF K;
    public boolean L;
    public int M;
    public float N;
    public boolean O;
    public xu9 P;
    public View Q;
    public jza R;
    public int S;
    public int T;
    public sn U;
    public float V;
    public tt9 W;
    public int X;
    public IdentityHashMap Y;
    public final int a;
    public final dc7 b;
    public qoc c;
    public boolean d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;
    public Drawable i;
    public final HashMap j;
    public final HashMap k;
    public final ArrayList l;
    public final HashMap m;
    public final ArrayList n;
    public final ArrayList o;
    public final ArrayList p;
    public CharSequence q;
    public mq7 r;
    public boolean s;
    public float t;
    public boolean u;
    public boolean v;
    public final TextPaint w;
    public final TextPaint x;
    public final al9 y;
    public final cl2 z;

    public xu9(int i, int i2, ule uleVar) {
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.j = new HashMap();
        this.k = new HashMap();
        this.l = new ArrayList();
        this.m = new HashMap();
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = "";
        this.t = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.w = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.x = textPaint2;
        this.y = new al9(null);
        this.z = new cl2((byte) 17);
        this.K = new RectF();
        this.b = null;
        this.a = i;
        this.B = i2;
        this.D = uleVar;
        this.M = apa.S0;
        this.N = nm.p;
        textPaint.setTextSize(nm.M(r6));
        textPaint2.setTextSize(nm.M(this.M));
    }

    public static float J(int i, int i2, float[] fArr) {
        float f = 0.0f;
        while (i < i2) {
            f += fArr[i];
            i++;
        }
        return 1000.0f / Math.max(1.0E-4f, f);
    }

    public static String M(TL_iv.pageBlockOrderedList pageblockorderedlist, ekc ekcVar, int i) {
        if (!TextUtils.isEmpty(ekcVar.num)) {
            boolean endsWith = ekcVar.num.endsWith(".");
            String str = ekcVar.num;
            return endsWith ? str : sh4.q(str, ".");
        }
        if (TLObject.hasFlag(ekcVar.flags, 8)) {
            return mob.k(new StringBuilder(), ekcVar.value, ".");
        }
        if (!TLObject.hasFlag(pageblockorderedlist.flags, 1)) {
            return (i + 1) + ".";
        }
        StringBuilder sb = new StringBuilder();
        int i2 = pageblockorderedlist.start;
        if (pageblockorderedlist.reversed) {
            i = -i;
        }
        sb.append(i2 + i);
        sb.append(".");
        return sb.toString();
    }

    public static boolean N(int i, ArrayList arrayList) {
        return i > 0 && (arrayList.get(i - 1) instanceof TL_iv.pageBlockParagraph);
    }

    public static int Q(int i, int i2) {
        return i2 == 0 ? i : (i & (-16)) | i2;
    }

    public static void Y(StringBuilder sb, ArrayList arrayList, ArrayList arrayList2) {
        int i = 0;
        while (i < arrayList.size() && i < arrayList2.size() && arrayList.get(i) == arrayList2.get(i)) {
            i++;
        }
        while (arrayList.size() > i) {
            sb.append("</blockquote>");
            arrayList.remove(arrayList.size() - 1);
        }
        while (arrayList.size() < arrayList2.size()) {
            sb.append("<blockquote>");
            arrayList.add((qt9) arrayList2.get(arrayList.size()));
        }
    }

    public static SpannableStringBuilder Z(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (uu9 uu9Var : (uu9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), uu9.class)) {
            int spanStart = spannableStringBuilder.getSpanStart(uu9Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(uu9Var);
            if (spanEnd > spanStart) {
                int i = uu9Var.b;
                int i2 = (i & 16) != 0 ? 1 : 0;
                if ((i & 32) != 0) {
                    i2 |= 2;
                }
                if ((i & 64) != 0) {
                    i2 |= 16;
                }
                if ((i & 128) != 0) {
                    i2 |= 8;
                }
                if ((i & 256) != 0) {
                    i2 |= 4;
                }
                if ((i & 2048) != 0) {
                    i2 |= TLObject.FLAG_14;
                }
                if ((i & TLObject.FLAG_12) != 0) {
                    i2 |= 32768;
                }
                if ((i & TLObject.FLAG_13) != 0) {
                    i2 |= 65536;
                }
                if (i2 != 0) {
                    oke okeVar = new oke();
                    okeVar.a = i2;
                    spannableStringBuilder.setSpan(new pke(okeVar, 0), spanStart, spanEnd, 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    public static void a(StringBuilder sb, CharSequence charSequence, int i, int i2, boolean z) {
        if (i2 > i) {
            SpannableStringBuilder Z = Z(charSequence.subSequence(i, i2));
            StringBuilder sb2 = new StringBuilder();
            ms9.g(sb2, Z);
            String sb3 = sb2.toString();
            if (sb3.isEmpty()) {
                return;
            }
            sb.append(z ? "<cite>" : "<p>");
            sb.append(sb3);
            sb.append(z ? "</cite>" : "</p>");
        }
    }

    public static void d(StringBuilder sb, ArrayList arrayList) {
        while (!arrayList.isEmpty()) {
            sb.append(((Boolean) sh4.n(1, arrayList)).booleanValue() ? "</ol>" : "</ul>");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0530, code lost:
    
        if (r12[r5] > r12[r14]) goto L153;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ub7[] e(float[] fArr) {
        ub7 ub7Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        int length = fArr.length;
        ub7[] ub7VarArr = new ub7[length];
        if (length != 0) {
            StringBuilder sb = new StringBuilder();
            int i6 = 0;
            float f2 = 0.0f;
            int i7 = 0;
            boolean z = false;
            while (true) {
                if (i7 >= length) {
                    break;
                }
                float f3 = fArr[i7];
                float f4 = f3 > 0.0f ? f3 : 1.0f;
                ub7 ub7Var2 = new ub7();
                ub7VarArr[i7] = ub7Var2;
                ub7Var2.g = f4;
                if (f4 > 1.2f) {
                    sb.append("w");
                } else if (f4 < 0.8f) {
                    sb.append("n");
                } else {
                    sb.append("q");
                }
                f2 += f4;
                if (f4 > 2.0f) {
                    z = true;
                }
                i7++;
            }
            float f5 = f2 / length;
            int M = nm.M(120.0f);
            float M2 = nm.M(120.0f);
            Point point = nm.q;
            int min = (int) (M2 / (Math.min(point.x, point.y) / 1000.0f));
            int M3 = (int) (nm.M(40.0f) / (Math.min(point.x, point.y) / 1000.0f));
            float f6 = 814.0f;
            float M4 = nm.M(100.0f) / 814.0f;
            if (length == 1) {
                ub7VarArr[0].a(Math.round(Math.min(1000.0f / r0.g, 407.0f)) / 814.0f, 0, 0, 0, 0, 1000, 15);
                return ub7VarArr;
            }
            int i8 = 2;
            int i9 = 1;
            int i10 = 3;
            if (!z && (length == 2 || length == 3 || length == 4)) {
                if (length == 2) {
                    ub7 ub7Var3 = ub7VarArr[0];
                    ub7 ub7Var4 = ub7VarArr[1];
                    String sb2 = sb.toString();
                    if (sb2.equals("ww") && f5 > 1.7199017f) {
                        if (ub7Var3.g - ub7Var4.g < 0.2f) {
                            float round = Math.round(Math.min(1000.0f / r7, Math.min(1000.0f / r11, 407.0f))) / 814.0f;
                            ub7Var3.a(round, 0, 0, 0, 0, 1000, 7);
                            ub7Var4.a(round, 0, 0, 1, 1, 1000, 11);
                            return ub7VarArr;
                        }
                    }
                    if (sb2.equals("ww") || sb2.equals("qq")) {
                        float round2 = Math.round(Math.min(500.0f / ub7Var3.g, Math.min(500.0f / ub7Var4.g, 814.0f))) / 814.0f;
                        ub7Var3.a(round2, 0, 0, 0, 0, 500, 13);
                        ub7Var4.a(round2, 1, 1, 0, 0, 500, 14);
                        return ub7VarArr;
                    }
                    float f7 = ub7Var3.g;
                    int max = (int) Math.max(400.0f, Math.round((1000.0f / f7) / ((1.0f / ub7Var4.g) + (1.0f / f7))));
                    int i11 = 1000 - max;
                    if (i11 < min) {
                        max -= min - i11;
                    } else {
                        min = i11;
                    }
                    float min2 = Math.min(814.0f, Math.round(Math.min(min / ub7Var3.g, max / ub7Var4.g))) / 814.0f;
                    ub7Var3.a(min2, 0, 0, 0, 0, min, 13);
                    ub7Var4.a(min2, 1, 1, 0, 0, max, 14);
                    return ub7VarArr;
                }
                if (length == 3) {
                    ub7 ub7Var5 = ub7VarArr[0];
                    ub7 ub7Var6 = ub7VarArr[1];
                    ub7 ub7Var7 = ub7VarArr[2];
                    if (sb.charAt(0) != 'n') {
                        float round3 = Math.round(Math.min(1000.0f / ub7Var5.g, 537.24005f)) / 814.0f;
                        ub7Var5.a(round3, 0, 1, 0, 0, 1000, 7);
                        float min3 = Math.min(814.0f - round3, Math.round(Math.min(500.0f / ub7Var6.g, 500.0f / ub7Var7.g))) / 814.0f;
                        float f8 = min3 < M4 ? M4 : min3;
                        ub7Var6.a(f8, 0, 0, 1, 1, 500, 9);
                        ub7Var7.a(f8, 1, 1, 1, 1, 500, 10);
                        return ub7VarArr;
                    }
                    float f9 = ub7Var6.g;
                    float min4 = Math.min(407.0f, Math.round((f9 * 1000.0f) / (ub7Var7.g + f9)));
                    int max2 = (int) Math.max(min, Math.min(500.0f, Math.round(Math.min(ub7Var7.g * min4, ub7Var6.g * r4))));
                    ub7Var5.a(1.0f, 0, 0, 0, 1, Math.round(Math.min((ub7Var5.g * 814.0f) + M3, 1000 - max2)), 13);
                    ub7Var6.a((814.0f - min4) / 814.0f, 1, 1, 0, 0, max2, 6);
                    ub7Var7.a(min4 / 814.0f, 1, 1, 1, 1, max2, 10);
                    return ub7VarArr;
                }
                ub7 ub7Var8 = ub7VarArr[0];
                ub7 ub7Var9 = ub7VarArr[1];
                ub7 ub7Var10 = ub7VarArr[2];
                ub7 ub7Var11 = ub7VarArr[3];
                if (sb.charAt(0) != 'w') {
                    int max3 = Math.max(min, Math.round(814.0f / ((1.0f / ub7Var11.g) + ((1.0f / ub7Var10.g) + (1.0f / ub7Var9.g)))));
                    float f10 = M;
                    float f11 = max3;
                    float min5 = Math.min(0.33f, Math.max(f10, f11 / ub7Var9.g) / 814.0f);
                    float min6 = Math.min(0.33f, Math.max(f10, f11 / ub7Var10.g) / 814.0f);
                    float f12 = (1.0f - min5) - min6;
                    ub7Var8.a(min5 + min6 + f12, 0, 0, 0, 2, Math.round(Math.min((ub7Var8.g * 814.0f) + M3, 1000 - max3)), 13);
                    ub7Var9.a(min5, 1, 1, 0, 0, max3, 6);
                    ub7Var10.a(min6, 1, 1, 1, 1, max3, 2);
                    ub7Var11.a(f12, 1, 1, 2, 2, max3, 10);
                    return ub7VarArr;
                }
                float round4 = Math.round(Math.min(1000.0f / ub7Var8.g, 537.24005f)) / 814.0f;
                ub7Var8.a(round4, 0, 2, 0, 0, 1000, 7);
                float round5 = Math.round(1000.0f / ((ub7Var9.g + ub7Var10.g) + ub7Var11.g));
                float f13 = min;
                int max4 = (int) Math.max(f13, Math.min(400.0f, ub7Var9.g * round5));
                int max5 = (int) Math.max(Math.max(f13, 330.0f), ub7Var11.g * round5);
                int i12 = (1000 - max4) - max5;
                if (i12 < nm.M(58.0f)) {
                    int M5 = nm.M(58.0f) - i12;
                    i12 = nm.M(58.0f);
                    int i13 = M5 / 2;
                    max4 -= i13;
                    max5 -= M5 - i13;
                }
                int i14 = max4;
                float min7 = Math.min(814.0f - round4, round5) / 814.0f;
                float f14 = min7 < M4 ? M4 : min7;
                ub7Var9.a(f14, 0, 0, 1, 1, i14, 9);
                ub7Var10.a(f14, 1, 1, 1, 1, i12, 8);
                ub7Var11.a(f14, 2, 2, 1, 1, max5, 10);
                return ub7VarArr;
            }
            float[] fArr2 = new float[length];
            for (int i15 = 0; i15 < length; i15++) {
                float f15 = ub7VarArr[i15].g;
                if (f5 > 1.1f) {
                    fArr2[i15] = Math.max(1.0f, f15);
                } else {
                    fArr2[i15] = Math.min(1.0f, f15);
                }
                fArr2[i15] = Math.max(0.66667f, Math.min(1.7f, fArr2[i15]));
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i16 = 1;
            while (i16 < length) {
                int i17 = length - i16;
                if (i16 > 3 || i17 > 3) {
                    f = f6;
                } else {
                    arrayList.add(new int[]{i16, i17});
                    f = f6;
                    arrayList2.add(new float[]{J(0, i16, fArr2), J(i16, length, fArr2)});
                }
                i16++;
                f6 = f;
            }
            float f16 = f6;
            for (int i18 = 1; i18 < length - 1; i18++) {
                int i19 = 1;
                while (true) {
                    int i20 = length - i18;
                    if (i19 < i20) {
                        int i21 = i20 - i19;
                        if (i18 <= 3) {
                            if (i19 <= (f5 < 0.85f ? 4 : 3) && i21 <= 3) {
                                arrayList.add(new int[]{i18, i19, i21});
                                float J = J(0, i18, fArr2);
                                int i22 = i18 + i19;
                                float J2 = J(i18, i22, fArr2);
                                float J3 = J(i22, length, fArr2);
                                i5 = i8;
                                float[] fArr3 = new float[3];
                                fArr3[0] = J;
                                fArr3[1] = J2;
                                fArr3[i5] = J3;
                                arrayList2.add(fArr3);
                                i19++;
                                i8 = i5;
                            }
                        }
                        i5 = i8;
                        i19++;
                        i8 = i5;
                    }
                }
            }
            int i23 = i8;
            for (int i24 = 1; i24 < length - 2; i24++) {
                int i25 = 1;
                while (true) {
                    int i26 = length - i24;
                    if (i25 < i26) {
                        int i27 = 1;
                        while (true) {
                            int i28 = i26 - i25;
                            if (i27 < i28) {
                                int i29 = i28 - i27;
                                if (i24 > i10 || i25 > i10 || i27 > i10 || i29 > i10) {
                                    i3 = i6;
                                    i4 = i10;
                                } else {
                                    arrayList.add(new int[]{i24, i25, i27, i29});
                                    float J4 = J(i6, i24, fArr2);
                                    int i30 = i24 + i25;
                                    float J5 = J(i24, i30, fArr2);
                                    i3 = i6;
                                    int i31 = i30 + i27;
                                    float J6 = J(i30, i31, fArr2);
                                    float J7 = J(i31, length, fArr2);
                                    i4 = i10;
                                    float[] fArr4 = new float[4];
                                    fArr4[i3] = J4;
                                    fArr4[1] = J5;
                                    fArr4[i23] = J6;
                                    fArr4[i4] = J7;
                                    arrayList2.add(fArr4);
                                }
                                i27++;
                                i6 = i3;
                                i10 = i4;
                            }
                        }
                        i25++;
                    }
                }
            }
            int i32 = i6;
            int i33 = i10;
            int i34 = i32;
            int i35 = -1;
            float f17 = 0.0f;
            while (i34 < arrayList.size()) {
                float[] fArr5 = (float[]) arrayList2.get(i34);
                int[] iArr = (int[]) arrayList.get(i34);
                int length2 = fArr5.length;
                float f18 = Float.MAX_VALUE;
                float f19 = 0.0f;
                for (int i36 = i32; i36 < length2; i36++) {
                    float f20 = fArr5[i36];
                    f19 += f20;
                    if (f20 < f18) {
                        f18 = f20;
                    }
                }
                float abs = Math.abs(f19 - 1333.3334f);
                int i37 = i9;
                if (iArr.length > i37) {
                    int i38 = iArr[i32];
                    int i39 = iArr[i37];
                    if (i38 <= i39) {
                        i = i23;
                        if (iArr.length <= i || i39 <= iArr[i]) {
                            i2 = i33;
                            if (iArr.length > i2) {
                            }
                        }
                    } else {
                        i = i23;
                    }
                    i2 = i33;
                    abs *= 1.2f;
                } else {
                    i = i23;
                    i2 = i33;
                }
                if (f18 < min) {
                    abs *= 1.5f;
                }
                if (i35 == -1 || abs < f17) {
                    i35 = i34;
                    f17 = abs;
                }
                i34++;
                i23 = i;
                i33 = i2;
                i9 = 1;
            }
            if (i35 == -1) {
                int i40 = i32;
                while (i40 < length) {
                    int i41 = i40;
                    ub7VarArr[i40].a(0.4f, 0, 0, i41, i40, 1000, 3);
                    i40 = i41 + 1;
                }
            } else {
                int[] iArr2 = (int[]) arrayList.get(i35);
                float[] fArr6 = (float[]) arrayList2.get(i35);
                int i42 = i32;
                int i43 = i42;
                while (i43 < iArr2.length) {
                    int i44 = iArr2[i43];
                    float f21 = fArr6[i43];
                    ub7 ub7Var12 = null;
                    int i45 = i42;
                    int i46 = i32;
                    int i47 = 1000;
                    while (i46 < i44) {
                        int i48 = (int) (fArr2[i45] * f21);
                        int i49 = i47 - i48;
                        ub7 ub7Var13 = ub7VarArr[i45];
                        int i50 = i43 == 0 ? 4 : i32;
                        if (i43 == iArr2.length - 1) {
                            i50 |= 8;
                        }
                        if (i46 == 0) {
                            i50 |= 1;
                        }
                        if (i46 == i44 - 1) {
                            i50 |= 2;
                            ub7Var = ub7Var13;
                        } else {
                            ub7Var = ub7Var12;
                        }
                        ub7Var13.a(Math.max(M4, f21 / f16), i46, i46, i43, i43, i48, i50);
                        i45++;
                        i46++;
                        i47 = i49;
                        ub7Var12 = ub7Var;
                    }
                    if (ub7Var12 != null) {
                        ub7Var12.e += i47;
                        ub7Var12.i += i47;
                    }
                    i43++;
                    i42 = i45;
                }
            }
        }
        return ub7VarArr;
    }

    public static int q(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockHeading1) {
            return 1;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading2) {
            return 2;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading3) {
            return 3;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading4) {
            return 4;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading5) {
            return 5;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading6) {
            return 6;
        }
        if ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks)) {
            return 9;
        }
        if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            return 12;
        }
        return pageBlock instanceof TL_iv.pageBlockFooter ? 7 : 0;
    }

    public static String w(TL_iv.RichText richText) {
        StringBuilder sb = new StringBuilder();
        x(richText, sb);
        return sb.toString();
    }

    public static void x(TL_iv.RichText richText, StringBuilder sb) {
        if (richText instanceof TL_iv.textPlain) {
            sb.append(((TL_iv.textPlain) richText).text);
            return;
        }
        if (richText instanceof TL_iv.textDiff) {
            TL_iv.textDiff textdiff = (TL_iv.textDiff) richText;
            if (!dw9.j(textdiff.text)) {
                x(textdiff.text, sb);
                return;
            } else {
                if (dw9.j(textdiff.old_text)) {
                    return;
                }
                x(textdiff.old_text, sb);
                return;
            }
        }
        if (richText instanceof TL_iv.textConcat) {
            for (int i = 0; i < richText.texts.size(); i++) {
                x(richText.texts.get(i), sb);
            }
            return;
        }
        TL_iv.RichText richText2 = richText.text;
        if (richText2 != null) {
            x(richText2, sb);
        }
    }

    public static oke y(int i) {
        oke okeVar = new oke();
        okeVar.a = i;
        return okeVar;
    }

    public static boolean z(TLRPC.PeerColor peerColor) {
        return (peerColor instanceof TLRPC.TL_peerColorCollectible) || ((peerColor instanceof TLRPC.TL_peerColor) && (peerColor.flags & 1) != 0);
    }

    public final boolean A() {
        pd2 pd2Var = this.E;
        return pd2Var != null && pd2Var.Gb > 0;
    }

    public final boolean B() {
        jn jnVar;
        if (E()) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.n;
                if (i >= arrayList.size()) {
                    break;
                }
                ike ikeVar = (ike) arrayList.get(i);
                if ((ikeVar instanceof wu9) && (jnVar = ((wu9) ikeVar).I) != null && !jnVar.a.isEmpty()) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public final boolean C() {
        dc7 dc7Var = this.b;
        if (dc7Var == null) {
            return false;
        }
        dc7Var.getClass();
        return apa.B0 && !dc7Var.c4();
    }

    public final boolean D() {
        dc7 dc7Var = this.b;
        return dc7Var != null && dc7Var.c4();
    }

    public final boolean E() {
        mq7 mq7Var = this.r;
        return mq7Var == null || !mq7Var.h;
    }

    public final boolean F() {
        pd2 pd2Var = this.E;
        return pd2Var != null && pd2Var.Y2();
    }

    public final boolean G() {
        ike[] M;
        tt9 tt9Var = this.W;
        if (tt9Var != null && (M = tt9Var.M()) != null) {
            for (ike ikeVar : M) {
                if (ikeVar instanceof wu9) {
                    wu9 wu9Var = (wu9) ikeVar;
                    if (wu9Var.Q != null || wu9Var.U != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean H() {
        qoc qocVar = this.c;
        return qocVar != null && qocVar.rtl;
    }

    public final void I(xu9 xu9Var) {
        String str;
        String str2;
        TL_iv.pageBlockGroup pageblockgroup;
        boolean z;
        int i = 0;
        this.A = 0;
        this.C = 0;
        View view = this.Q;
        ArrayList arrayList = this.g;
        if (view != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                tt9 tt9Var = (tt9) arrayList.get(i2);
                View view2 = tt9Var.b0;
                if (view2 != null && view2 == view) {
                    tt9Var.W();
                    CheckBoxBase checkBoxBase = tt9Var.r;
                    if (checkBoxBase != null) {
                        checkBoxBase.l = false;
                    }
                    tt9Var.b0 = null;
                }
            }
        }
        this.e.clear();
        this.f.clear();
        arrayList.clear();
        this.h.clear();
        this.j.clear();
        this.k.clear();
        this.l.clear();
        this.m.clear();
        this.n.clear();
        this.o.clear();
        this.p.clear();
        this.q = "";
        this.M = apa.S0;
        this.N = nm.p;
        this.w.setTextSize(nm.M(apa.S0));
        this.x.setTextSize(nm.M(apa.S0));
        this.d = false;
        this.c = null;
        dc7 dc7Var = this.b;
        if (dc7Var == null || dc7Var.k == null || dc7Var.H0() == null) {
            return;
        }
        qoc H0 = dc7Var.H0();
        this.c = H0;
        this.d = H0.part;
        this.P = xu9Var;
        ArrayList arrayList2 = new ArrayList(this.c.blocks.size());
        ArrayList arrayList3 = new ArrayList(this.c.blocks.size());
        for (int i3 = 0; i3 < this.c.blocks.size(); i3++) {
            TL_iv.PageBlock pageBlock = this.c.blocks.get(i3);
            if (pageBlock instanceof TL_iv.pageBlockGroup) {
                TL_iv.pageBlockGroup pageblockgroup2 = (TL_iv.pageBlockGroup) pageBlock;
                ArrayList<TL_iv.PageBlock> unwrap = TL_iv.pageBlockGroup.unwrap(pageblockgroup2.blocks);
                if (unwrap != null) {
                    for (int i4 = 0; i4 < unwrap.size(); i4++) {
                        arrayList2.add(unwrap.get(i4));
                        arrayList3.add(pageblockgroup2);
                    }
                }
            } else {
                arrayList2.add(pageBlock);
                arrayList3.add(null);
            }
        }
        HashMap hashMap = new HashMap();
        int i5 = 0;
        TL_iv.pageBlockGroup pageblockgroup3 = null;
        String str3 = null;
        String str4 = "after:";
        while (i5 < arrayList2.size()) {
            TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) arrayList2.get(i5);
            TL_iv.pageBlockGroup pageblockgroup4 = (TL_iv.pageBlockGroup) arrayList3.get(i5);
            if (pageblockgroup4 != pageblockgroup3 || i5 == 0) {
                if (pageblockgroup4 == null || pageblockgroup4.id == null) {
                    str = str4;
                } else {
                    String str5 = "group:" + pageblockgroup4.id;
                    int intValue = hashMap.containsKey(str5) ? ((Integer) hashMap.get(str5)).intValue() : i;
                    hashMap.put(str5, Integer.valueOf(intValue + 1));
                    if (intValue != 0) {
                        str5 = str5 + "#" + intValue;
                    }
                    str4 = str5;
                    str = "after:".concat(str4);
                }
                str2 = str;
                str3 = str4;
                pageblockgroup = pageblockgroup4;
            } else {
                pageblockgroup = pageblockgroup3;
                str2 = str4;
            }
            int size = arrayList.size();
            String str6 = str3;
            tt9 j = j(pageBlock2, 0, new Rect(), 0, N(i5, arrayList2));
            for (int i6 = size; i6 < arrayList.size(); i6++) {
                ((tt9) arrayList.get(i6)).P = str6;
                ((tt9) arrayList.get(i6)).Q = pageblockgroup4 != null && pageblockgroup4.no_animate;
            }
            if ((j instanceof nu9) && (((z = pageBlock2 instanceof TL_iv.pageBlockParagraph)) || l.H(pageBlock2))) {
                nu9 nu9Var = (nu9) j;
                nu9Var.k0((i5 == 0 && z) ? 0 : nu9Var.f0, i5 == arrayList2.size() + (-1) ? 0 : nu9Var.g0);
            }
            i5++;
            str3 = str6;
            pageblockgroup3 = pageblockgroup;
            str4 = str2;
            i = 0;
        }
        int i7 = 0;
        while (i7 < arrayList.size()) {
            tt9 tt9Var2 = (tt9) arrayList.get(i7);
            if ((tt9Var2 instanceof nu9) && tt9Var2.w > 0) {
                int i8 = i7 + 1;
                ((nu9) tt9Var2).k0(nm.M(i7 > 0 && ((tt9) arrayList.get(i7 + (-1))).w > 0 ? 3.0f : 6.0f), nm.M(i8 < arrayList.size() && ((tt9) arrayList.get(i8)).w > 0 ? 3.0f : 6.0f));
            }
            i7++;
        }
        this.P = null;
        if (this.r != null) {
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                ((tt9) arrayList.get(i9)).O = this.r;
            }
            this.r.k(p());
        }
        if (view != null) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                ((tt9) arrayList.get(i10)).o(view);
            }
        }
        P();
        W();
    }

    public final boolean K(qoc qocVar, int i) {
        return (this.c == qocVar && this.M == apa.S0 && Math.abs(this.N - nm.p) <= 0.1f && i == this.B) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L(MotionEvent motionEvent) {
        int i;
        float f;
        int actionMasked = motionEvent.getActionMasked();
        boolean X = X();
        ArrayList arrayList = this.g;
        if (X && (arrayList.get(0) instanceof ew9)) {
            i = -this.S;
        } else {
            if (C()) {
                f = 0.0f;
                if (actionMasked == 0 || (motionEvent.getX() >= f && motionEvent.getX() <= this.C + this.T)) {
                    if (this.d) {
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        RectF rectF = this.K;
                        if (actionMasked == 0) {
                            if (rectF.contains(x, y)) {
                                this.L = true;
                                m61 m61Var = this.G;
                                if (m61Var != null) {
                                    m61Var.c(true);
                                    return true;
                                }
                                return true;
                            }
                        } else if (this.L) {
                            if (actionMasked == 2) {
                                if (!rectF.contains(x, y)) {
                                    m61 m61Var2 = this.G;
                                    if (m61Var2 != null) {
                                        m61Var2.c(false);
                                    }
                                    this.L = false;
                                    return true;
                                }
                            } else if (actionMasked == 1 || actionMasked == 3) {
                                m61 m61Var3 = this.G;
                                if (m61Var3 != null) {
                                    m61Var3.c(false);
                                }
                                boolean z = actionMasked == 1 && rectF.contains(x, y);
                                this.L = false;
                                if (z && this.F != null && this.E != null) {
                                    View view = this.Q;
                                    if (view != null) {
                                        view.performHapticFeedback(3, 2);
                                    }
                                    this.F.A(this.E);
                                }
                            }
                            return true;
                        }
                    }
                    if (actionMasked != 0) {
                        this.W = null;
                        float y2 = motionEvent.getY();
                        int i2 = 0;
                        int i3 = 0;
                        while (true) {
                            if (i2 >= arrayList.size()) {
                                break;
                            }
                            tt9 tt9Var = (tt9) arrayList.get(i2);
                            if (tt9Var.S()) {
                                int J = tt9Var.J();
                                float f2 = i3;
                                if (y2 < f2 || y2 >= i3 + J) {
                                    i3 += J;
                                } else {
                                    motionEvent.offsetLocation(0.0f, -i3);
                                    boolean g0 = tt9Var.g0(motionEvent);
                                    motionEvent.offsetLocation(0.0f, f2);
                                    if (g0) {
                                        this.W = tt9Var;
                                        this.X = i3;
                                        return true;
                                    }
                                }
                            }
                            i2++;
                        }
                    } else if (this.W != null) {
                        motionEvent.offsetLocation(0.0f, -this.X);
                        boolean g02 = this.W.g0(motionEvent);
                        motionEvent.offsetLocation(0.0f, this.X);
                        if (actionMasked != 1 && actionMasked != 3) {
                            return g02;
                        }
                        this.W = null;
                        return g02;
                    }
                }
                return false;
            }
            i = this.S;
        }
        f = i;
        if (actionMasked == 0) {
        }
        if (this.d) {
        }
        if (actionMasked != 0) {
        }
        return false;
    }

    public final ArrayList O(int i) {
        ArrayList arrayList = new ArrayList();
        if (i >= 0) {
            ArrayList arrayList2 = this.h;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                qt9 qt9Var = (qt9) obj;
                if (i >= qt9Var.a && i <= qt9Var.b) {
                    arrayList.add(qt9Var);
                }
            }
            Collections.sort(arrayList, new il7((byte) 26));
        }
        return arrayList;
    }

    public final void P() {
        ArrayList arrayList;
        this.A = 0;
        this.C = 0;
        ArrayList arrayList2 = this.n;
        arrayList2.clear();
        ArrayList arrayList3 = this.o;
        arrayList3.clear();
        ArrayList arrayList4 = this.p;
        arrayList4.clear();
        int i = 0;
        while (true) {
            arrayList = this.g;
            if (i >= arrayList.size()) {
                break;
            }
            this.C = Math.max(this.C, ((tt9) arrayList.get(i)).L());
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            tt9 tt9Var = (tt9) arrayList.get(i2);
            if (tt9Var instanceof mu9) {
                mu9 mu9Var = (mu9) tt9Var;
                int i3 = this.C;
                int i4 = mu9Var.k0;
                int i5 = mu9Var.j0;
                Rect rect = mu9Var.b;
                int max = Math.max(i4, Math.min(i5, Math.max(0, (i3 - rect.left) - rect.right)));
                mu9Var.l0 = max;
                che cheVar = mu9Var.d0;
                cheVar.setRenderWidth(max);
                mu9Var.m0 = cheVar.getRenderHeight();
            }
        }
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            tt9 tt9Var2 = (tt9) arrayList.get(i7);
            boolean S = tt9Var2.S();
            tt9Var2.S = i6;
            tt9Var2.T = 0;
            tt9Var2.W = S;
            Rect rect2 = tt9Var2.b;
            tt9Var2.a0(rect2.left, rect2.top + i6, i7);
            if (S) {
                ike[] M = tt9Var2.M();
                if (M != null) {
                    for (ike ikeVar : M) {
                        if (ikeVar != null && ikeVar.a() != null) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            arrayList3.add(Integer.valueOf(sb.length()));
                            arrayList4.add(Integer.valueOf(i7));
                            arrayList2.add(ikeVar);
                            CharSequence text = ikeVar.a().getText();
                            if (text != null) {
                                sb.append(text);
                            }
                        }
                    }
                }
                int J = tt9Var2.J();
                tt9Var2.T = J;
                i6 += J;
            }
        }
        this.A = i6;
        this.q = sb;
    }

    public final void R(int i, int i2) {
        if (this.S == i && this.T == i2) {
            return;
        }
        this.S = i;
        this.T = i2;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i3 >= arrayList.size()) {
                return;
            }
            tt9 tt9Var = (tt9) arrayList.get(i3);
            if (tt9Var instanceof zt9) {
                zt9 zt9Var = (zt9) tt9Var;
                wu9 wu9Var = zt9Var.d0;
                wu9Var.c = (nm.M(53.0f) + (zt9Var.Y - zt9Var.a.S)) - wu9Var.f;
            }
            i3++;
        }
    }

    public final void S(pd2 pd2Var, id2 id2Var) {
        this.E = pd2Var;
        this.F = id2Var;
    }

    public final void T(CharacterStyle characterStyle, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        if (!(characterStyle instanceof uu9)) {
            spannableStringBuilder.setSpan(characterStyle, i, i2, 33);
            return;
        }
        int i3 = ((uu9) characterStyle).b;
        uu9[] uu9VarArr = (uu9[]) spannableStringBuilder.getSpans(i, i2, uu9.class);
        if (uu9VarArr == null || uu9VarArr.length <= 0) {
            U(spannableStringBuilder, i, i2, i3);
            return;
        }
        Arrays.sort(uu9VarArr, Comparator$-CC.comparingInt(new bp1(spannableStringBuilder, (byte) 2)));
        for (int i4 = 0; i4 < uu9VarArr.length; i4++) {
            int spanStart = spannableStringBuilder.getSpanStart(uu9VarArr[i4]);
            int spanEnd = spannableStringBuilder.getSpanEnd(uu9VarArr[i4]);
            if (spanStart > i) {
                U(spannableStringBuilder, i, spanStart, i3);
            }
            i = Math.max(i, spanEnd);
        }
        if (i < i2) {
            U(spannableStringBuilder, i, i2, i3);
        }
    }

    public final void U(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
        while (i < i2) {
            int nextSpanTransition = spannableStringBuilder.nextSpanTransition(i, i2, URLSpan.class);
            spannableStringBuilder.setSpan(new uu9(this, i3, ((URLSpan[]) spannableStringBuilder.getSpans(i, nextSpanTransition, URLSpan.class)).length > 0), i, nextSpanTransition, 33);
            i = nextSpanTransition;
        }
    }

    public final void V(mq7 mq7Var) {
        this.r = mq7Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                return;
            }
            ((tt9) arrayList.get(i)).O = mq7Var;
            arrayList.get(i);
            ((tt9) arrayList.get(i)).getClass();
            i++;
        }
    }

    public final void W() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                return;
            }
            ((tt9) arrayList.get(i)).e0();
            i++;
        }
    }

    public final boolean X() {
        ArrayList arrayList = this.g;
        if (arrayList.isEmpty()) {
            return false;
        }
        tt9 tt9Var = (tt9) arrayList.get(0);
        return (tt9Var instanceof gu9) || (tt9Var instanceof su9) || (tt9Var instanceof yt9) || (tt9Var instanceof ku9) || (tt9Var instanceof ew9);
    }

    public final void a0(int i) {
        wu9 wu9Var;
        View view;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i2 >= arrayList.size()) {
                return;
            }
            ike ikeVar = (ike) arrayList.get(i2);
            if ((ikeVar instanceof wu9) && (view = (wu9Var = (wu9) ikeVar).W) != null) {
                nn.release(view, wu9Var.I);
                wu9Var.I = null;
                wu9Var.I = nn.update(i, wu9Var.W, wu9Var.a.v && !wu9Var.w, (jn) null, wu9Var.b);
            }
            i2++;
        }
    }

    public final void b(View view) {
        View view2 = this.Q;
        if (view == view2) {
            return;
        }
        if (view2 != null) {
            f(view2);
        }
        this.Q = view;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                return;
            }
            ((tt9) arrayList.get(i)).o(view);
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00df, code lost:
    
        if (z(r11.color) != false) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(bxb bxbVar, k2d k2dVar) {
        zhc zhcVar;
        ukc ukcVar;
        TLRPC.PeerColor peerColor;
        this.y.a(this.b, k2dVar, bxbVar, this.D, 1);
        dc7 dc7Var = this.b;
        if (dc7Var == null || dc7Var.c4() || dc7Var.f6()) {
            return;
        }
        boolean z = true;
        if (dc7Var.e1 < 0 && dc7Var.g1 == null && (!dc7Var.E4() || (peerColor = dc7Var.Z0) == null || peerColor.color == -1)) {
            TLRPC.Message message = dc7Var.k;
            int i = this.a;
            if (message != null && (zhcVar = message.fwd_from) != null && (ukcVar = zhcVar.from_id) != null) {
                long n = gj3.n(ukcVar);
                z = n >= 0 ? false : false;
            } else if (gj3.B(dc7.E0(message)) || dc7Var.D3()) {
                if (k2dVar != null) {
                }
            } else {
                if (dc7Var.B3() && bxbVar != null) {
                    if (bxbVar.signature_profiles) {
                        long d1 = dc7Var.d1();
                        if (d1 < 0) {
                        }
                    } else {
                        z = z(bxbVar.color);
                    }
                }
            }
        }
        if (z) {
            return;
        }
        ule uleVar = this.D;
        this.y.p(yle.u0(yle.xi, this.D), uleVar != null ? uleVar.a() : yle.I.o());
    }

    public final void f(View view) {
        View view2 = this.Q;
        if (view2 != view || view2 == null) {
            return;
        }
        jza jzaVar = this.R;
        if (jzaVar != null) {
            jzaVar.b(view);
            this.R = null;
        }
        this.Q = null;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                break;
            }
            tt9 tt9Var = (tt9) arrayList.get(i);
            View view3 = tt9Var.b0;
            if (view3 != null && view3 == view) {
                tt9Var.W();
                CheckBoxBase checkBoxBase = tt9Var.r;
                if (checkBoxBase != null) {
                    checkBoxBase.l = false;
                }
                tt9Var.b0 = null;
            }
            i++;
        }
        if (view == this.E) {
            this.E = null;
            this.F = null;
        }
    }

    public final void g(Canvas canvas, int i, int i2, wd2 wd2Var) {
        float f;
        float f2;
        xu9 xu9Var;
        wd2 wd2Var2;
        id2 id2Var;
        R(i, i2);
        this.w.linkColor = yle.u0(D() ? yle.Sc : yle.Rc, this.D);
        boolean z = this.d;
        int min = Math.min(this.A, nm.M(900.0f));
        if (z) {
            canvas.saveLayerAlpha(-i, 0.0f, this.C + i2, min, ex7.d4, 31);
        }
        pd2 pd2Var = this.E;
        boolean z2 = pd2Var != null && pd2Var.qd > 0;
        if (z2) {
            float f3 = pd2Var.od - pd2Var.x0;
            f2 = pd2Var.qd + f3;
            f = f3;
            wd2Var2 = wd2Var;
            xu9Var = this;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            xu9Var = this;
            wd2Var2 = wd2Var;
        }
        xu9Var.h(canvas, wd2Var2, z2, f, f2);
        if (z) {
            RectF rectF = nm.P;
            rectF.set(-i, min - nm.M(32.0f), this.C + i2, min);
            this.z.l(canvas, rectF, 3, 1.0f);
            canvas.restore();
            int u0 = yle.u0(D() ? yle.Ib : yle.vd, this.D);
            if (this.I == null) {
                this.I = new mie(fj6.M0(2131744862, null), 16.0f, nm.o());
            }
            m61 m61Var = this.G;
            if (m61Var == null) {
                this.G = new m61(this.Q, 1.5f, 2.0f);
            } else {
                View view = m61Var.a;
                View view2 = this.Q;
                if (view != view2) {
                    m61Var.a = view2;
                }
            }
            Paint paint = this.H;
            if (paint == null) {
                paint = new Paint(1);
                this.H = paint;
            }
            paint.setColor(yle.q1(0.1f, u0));
            float M = nm.M(42.0f);
            float f4 = this.I.c;
            float M2 = ((this.C + this.S) + this.T) - nm.M(24.0f);
            int i3 = this.C;
            float f5 = (((i3 + r13) + this.T) / 2.0f) - this.S;
            float M3 = nm.M(4.0f) + min;
            float f6 = M2 / 2.0f;
            RectF rectF2 = this.K;
            rectF2.set(f5 - f6, M3, f5 + f6, M + M3);
            pd2 pd2Var2 = this.E;
            boolean z3 = (pd2Var2 == null || (id2Var = this.F) == null || !id2Var.p1(pd2Var2, 7)) ? false : true;
            uh6 uh6Var = this.J;
            if (uh6Var != null && !z3 && !uh6Var.c() && !this.J.d()) {
                this.J.a();
            }
            uh6 uh6Var2 = this.J;
            if (uh6Var2 == null) {
                if (z3) {
                    uh6 uh6Var3 = new uh6();
                    this.J = uh6Var3;
                    uh6Var3.x.setStrokeWidth(nm.M(1.25f));
                    this.J.D = true;
                }
            } else if (z3 && (uh6Var2.c() || this.J.d())) {
                uh6 uh6Var4 = this.J;
                uh6Var4.b = -1L;
                uh6Var4.c = -1L;
            }
            uh6 uh6Var5 = this.J;
            if (uh6Var5 != null) {
                uh6Var5.g(yle.q1(0.1f, u0), yle.q1(0.3f, u0), yle.q1(0.3f, u0), yle.q1(1.2f, u0));
            }
            float a = this.G.a(0.075f);
            boolean z4 = a != 1.0f;
            if (z4) {
                canvas.save();
                canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            }
            canvas.drawRoundRect(rectF2, nm.M(8.0f), nm.M(8.0f), this.H);
            uh6 uh6Var6 = this.J;
            if (uh6Var6 != null && !uh6Var6.c()) {
                this.J.e(rectF2);
                this.J.j(8.0f);
                this.J.draw(canvas);
                View view3 = this.Q;
                if (view3 != null) {
                    view3.invalidate();
                }
            }
            this.I.c(rectF2.centerX() - (f4 / 2.0f), rectF2.centerY(), 1.0f, u0, canvas);
            if (z4) {
                canvas.restore();
            }
        }
    }

    public final void h(Canvas canvas, wd2 wd2Var, boolean z, float f, float f2) {
        View view;
        float f3;
        float f4;
        Canvas canvas2;
        zt9 zt9Var;
        float f5;
        int i;
        float f6;
        int J;
        int i2;
        float f7;
        Canvas canvas3 = canvas;
        float f8 = 0.0f;
        float f9 = 1.0f;
        int i3 = 0;
        if (!this.h.isEmpty()) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                qt9 qt9Var = (qt9) arrayList.get(i4);
                int r = r(qt9Var.a, wd2Var);
                int i6 = qt9Var.b;
                ArrayList arrayList2 = this.g;
                float f10 = 4.0f;
                if (i6 < 0 || i6 >= arrayList2.size() || wd2Var == null || !(this.s || this.u)) {
                    int i7 = i3;
                    int i8 = i7;
                    while (true) {
                        if (i7 >= arrayList2.size()) {
                            i2 = this.A;
                            break;
                        }
                        tt9 tt9Var = (tt9) arrayList2.get(i7);
                        boolean S = tt9Var.S();
                        Rect rect = tt9Var.b;
                        if (S) {
                            float f11 = f10;
                            int J2 = ((wd2Var == null || !(this.s || this.u)) ? tt9Var.J() : nm.Y1(Math.max(f8, Math.min(1.0f, wd2Var.N1)), tt9Var.V, tt9Var.T)) + i8;
                            if (i7 != i6 || rect.bottom <= nm.M(f11)) {
                                f7 = f11;
                            } else {
                                f7 = f11;
                                J2 = y69.f(f7, rect.bottom, J2);
                            }
                            i8 = J2;
                        } else {
                            f7 = f10;
                        }
                        if (i7 == i6) {
                            i2 = i8;
                            break;
                        } else {
                            i7++;
                            f10 = f7;
                            f8 = 0.0f;
                        }
                    }
                } else {
                    float max = Math.max(f8, Math.min(1.0f, wd2Var.N1));
                    tt9 tt9Var2 = (tt9) arrayList2.get(i6);
                    int d = h50.d(4.0f, tt9Var2.b.bottom, i3);
                    float f12 = (tt9Var2.U + tt9Var2.V) - (tt9Var2.X ? d : i3);
                    float f13 = tt9Var2.S + tt9Var2.T;
                    if (!tt9Var2.W) {
                        d = i3;
                    }
                    i2 = Math.round(nm.V1(f12, f13 - d, max));
                }
                int i9 = qt9Var.b;
                ArrayList arrayList3 = this.g;
                float f14 = 1.0f;
                for (int i10 = qt9Var.a; i10 < Math.min(i9 + 1, arrayList3.size()); i10++) {
                    tt9 tt9Var3 = (tt9) arrayList3.get(i10);
                    if (tt9Var3.S()) {
                        f14 *= tt9Var3.A();
                    }
                }
                int M = nm.M(3.0f) * qt9Var.d;
                int i11 = qt9Var.e + M;
                int i12 = M + qt9Var.f;
                if (i2 - r > i11 + i12) {
                    r += i11;
                    i2 -= i12;
                }
                RectF rectF = nm.P;
                rectF.set(qt9Var.c, r, this.C - nm.M(qt9Var.d * 12), i2);
                canvas3.save();
                canvas3.scale(f14, f14, rectF.centerX(), rectF.centerY());
                float floor = (float) Math.floor(apa.U0 / 3.0f);
                this.y.d(canvas3, rectF, floor, floor, floor, 1.0f, false, false);
                this.y.f(canvas3, rectF, 1.0f);
                canvas3.restore();
                size = size;
                i4 = i5;
                f8 = 0.0f;
                i3 = 0;
            }
        }
        int i13 = 0;
        while (i13 < this.g.size()) {
            tt9 tt9Var4 = (tt9) this.g.get(i13);
            if ((tt9Var4 instanceof iu9) && (tt9Var4.W || tt9Var4.X)) {
                iu9 iu9Var = (iu9) tt9Var4;
                int r2 = iu9Var.c0.r();
                wu9 wu9Var = iu9Var.d0;
                int max2 = Math.max(r2, wu9Var != null ? wu9Var.r() : 0);
                if (max2 > 0) {
                    boolean z2 = wd2Var != null && (this.s || this.u);
                    float max3 = z2 ? Math.max(0.0f, Math.min(f9, wd2Var.N1)) : f9;
                    float V1 = z2 ? nm.V1(iu9Var.X ? f9 : 0.0f, iu9Var.W ? f9 : 0.0f, max3) : iu9Var.W ? f9 : 0.0f;
                    if (V1 > 0.0f) {
                        float f15 = ((this.C + this.T) - this.S) / 2.0f;
                        float f16 = max2 / 2.0f;
                        float M2 = (f15 - f16) - nm.M(30.0f);
                        float M3 = f15 + f16 + nm.M(30.0f);
                        if (z2) {
                            f6 = nm.V1(iu9Var.U, iu9Var.S, max3);
                            J = nm.Y1(max3, iu9Var.V, iu9Var.T);
                        } else {
                            f6 = iu9Var.S;
                            J = iu9Var.J();
                        }
                        float M4 = nm.M(8.0f) + f6;
                        float M5 = (f6 + J) - nm.M(8.0f);
                        if (M5 > M4) {
                            RectF rectF2 = nm.P;
                            rectF2.set(M2, M4, M3, M5);
                            float floor2 = (float) Math.floor(apa.U0 / 2.0f);
                            this.y.d(canvas3, rectF2, floor2, floor2, floor2, V1, false, false);
                            Drawable drawable = this.i;
                            if (drawable == null) {
                                drawable = a.b.getDrawable(R.drawable.mini_quote).mutate();
                                this.i = drawable;
                            }
                            drawable.setColorFilter(this.y.h(), PorterDuff.Mode.SRC_IN);
                            this.i.setAlpha((int) (V1 * 255.0f));
                            int intrinsicWidth = this.i.getIntrinsicWidth();
                            int intrinsicHeight = this.i.getIntrinsicHeight();
                            canvas3.save();
                            canvas3.clipRect(M2, M4, M3, M5);
                            int i14 = (int) M2;
                            int i15 = (int) M4;
                            i = i13;
                            this.i.setBounds(nm.M(8.0f) + i14, nm.M(7.0f) + i15, y69.v(8.0f, i14, intrinsicWidth), y69.v(7.0f, i15, intrinsicHeight));
                            canvas3.scale(-1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            canvas3.save();
                            canvas3.clipRect(M2, M4, M3, M5);
                            int i16 = (int) M3;
                            int i17 = (int) M5;
                            this.i.setBounds(zt6.A(8.0f, i16, intrinsicWidth), zt6.A(7.0f, i17, intrinsicHeight), i16 - nm.M(8.0f), i17 - nm.M(7.0f));
                            canvas3.scale(1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            this.i.setAlpha(ex7.d4);
                            i13 = i + 1;
                            f9 = 1.0f;
                        }
                    }
                }
            }
            i = i13;
            i13 = i + 1;
            f9 = 1.0f;
        }
        dc7 dc7Var = this.b;
        boolean z3 = this.O || (dc7Var != null && mk7.w1(this.a).o4.E(dc7Var));
        if (z3 || this.U != null) {
            sn snVar = this.U;
            if (snVar == null) {
                sn snVar2 = new sn(0L, 350L, i63.h);
                this.U = snVar2;
                snVar = snVar2;
            }
            float f17 = snVar.f(false, z3 ? 1.0f : 0.0f);
            this.V = f17;
            if (f17 > 0.0f && (view = this.Q) != null) {
                view.invalidate();
            }
        } else {
            this.V = 0.0f;
        }
        if (wd2Var == null || !(this.s || this.u)) {
            f3 = 1.0f;
            f4 = 1.0f;
        } else {
            f3 = 1.0f;
            f4 = Math.max(0.0f, Math.min(1.0f, wd2Var.N1));
        }
        this.t = f4;
        if (f4 >= f3) {
            this.s = false;
            this.u = false;
        }
        boolean z4 = this.s;
        boolean z5 = (z4 || this.u) ? false : z;
        boolean z6 = z4 && f4 < 1.0f;
        if (z6) {
            ArrayList arrayList4 = this.g;
            for (int i18 = 0; i18 < arrayList4.size(); i18++) {
                tt9 tt9Var5 = (tt9) arrayList4.get(i18);
                if (tt9Var5 instanceof zt9) {
                    zt9 zt9Var2 = (zt9) tt9Var5;
                    zt9Var2.j0 = nm.V1(zt9Var2.U, zt9Var2.S, f4) + zt9Var2.J();
                    int i19 = i18 + 1;
                    while (true) {
                        if (i19 >= arrayList4.size()) {
                            f5 = Float.MAX_VALUE;
                            break;
                        }
                        tt9 tt9Var6 = (tt9) arrayList4.get(i19);
                        do {
                            tt9Var6 = tt9Var6.R;
                            if (tt9Var6 == null) {
                                f5 = nm.V1(((tt9) arrayList4.get(i19)).U, ((tt9) arrayList4.get(i19)).S, f4);
                                break;
                            }
                        } while (tt9Var6 != zt9Var2);
                        i19++;
                    }
                    zt9Var2.k0 = f5;
                }
            }
        }
        ArrayList arrayList5 = this.g;
        for (int i20 = 0; i20 < arrayList5.size(); i20++) {
            tt9 tt9Var7 = (tt9) arrayList5.get(i20);
            if (tt9Var7 instanceof ou9) {
                ou9 ou9Var = (ou9) tt9Var7;
                ou9Var.o0 = nm.V1(ou9Var.n0 ? 1.0f : 0.0f, ou9Var.m0 ? 1.0f : 0.0f, f4);
                ou9Var.p0 = nm.Y1(f4, ou9Var.V, ou9Var.T);
            }
        }
        int i21 = 0;
        while (i21 < this.g.size()) {
            tt9 tt9Var8 = (tt9) this.g.get(i21);
            if (tt9Var8.W || tt9Var8.X) {
                float V12 = nm.V1(tt9Var8.U, tt9Var8.S, f4);
                boolean z7 = tt9Var8 instanceof au9;
                float V13 = z7 ? 1.0f : nm.V1(tt9Var8.X ? 1.0f : 0.0f, tt9Var8.W ? 1.0f : 0.0f, f4);
                if (V13 > 0.0f) {
                    int J3 = tt9Var8.J();
                    if (!z5 || (J3 + V12 > f && V12 < f2)) {
                        canvas3.save();
                        if (z6 && (zt9Var = tt9Var8.R) != null && !z7) {
                            float f18 = -3.4028235E38f;
                            float f19 = Float.MAX_VALUE;
                            for (zt9Var = tt9Var8.R; zt9Var != null; zt9Var = zt9Var.R) {
                                f18 = Math.max(f18, zt9Var.j0);
                                f19 = Math.min(f19, zt9Var.k0);
                            }
                            if (f19 <= f18) {
                                canvas3.restore();
                            } else {
                                canvas3.clipRect(-this.S, f18, this.C + this.T, f19);
                            }
                        }
                        canvas3.translate(0.0f, V12);
                        if (V13 < 1.0f) {
                            canvas2 = canvas3;
                            int saveLayerAlpha = canvas2.saveLayerAlpha(-this.S, 0.0f, this.C + this.T, J3, (int) (V13 * 255.0f), 31);
                            tt9Var8.u(canvas2);
                            canvas2.restoreToCount(saveLayerAlpha);
                        } else {
                            canvas2 = canvas3;
                            tt9Var8.u(canvas2);
                        }
                        canvas2.restore();
                        i21++;
                        canvas3 = canvas2;
                    }
                }
            }
            canvas2 = canvas3;
            i21++;
            canvas3 = canvas2;
        }
        if (f4 >= f3) {
            W();
        }
    }

    public final void i(Canvas canvas, ColorFilter colorFilter) {
        if (!E()) {
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                return;
            }
            tt9 tt9Var = (tt9) arrayList.get(i);
            if (tt9Var.W) {
                canvas.save();
                canvas.translate(0.0f, tt9Var.S);
                tt9Var.t(canvas, colorFilter);
                canvas.restore();
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v121 */
    /* JADX WARN: Type inference failed for: r0v69, types: [nu9, ou9] */
    /* JADX WARN: Type inference failed for: r0v96, types: [int] */
    public final tt9 j(TL_iv.PageBlock pageBlock, int i, Rect rect, int i2, boolean z) {
        int i3;
        TLRPC.Document s;
        TL_iv.pageBlockBlockquote pageblockblockquote;
        ju9 ju9Var;
        int i4;
        int i5;
        int i6;
        xu9 xu9Var;
        akc akcVar;
        tt9 tt9Var;
        TL_iv.PageBlock pageBlock2;
        xu9 xu9Var2;
        boolean N;
        xu9 xu9Var3 = this;
        Rect rect2 = rect;
        int i7 = rect2.left + rect2.right;
        int i8 = xu9Var3.B;
        if (i7 < i8) {
            boolean z2 = false;
            int i9 = 0;
            if (pageBlock instanceof TL_iv.pageBlockGroup) {
                ArrayList<TL_iv.PageBlock> unwrap = TL_iv.pageBlockGroup.unwrap(((TL_iv.pageBlockGroup) pageBlock).blocks);
                if (unwrap != null) {
                    tt9 tt9Var2 = null;
                    while (i9 < unwrap.size()) {
                        TL_iv.PageBlock pageBlock3 = unwrap.get(i9);
                        if (i9 == 0) {
                            xu9 xu9Var4 = xu9Var3;
                            pageBlock2 = pageBlock3;
                            xu9Var2 = xu9Var4;
                            N = z;
                        } else {
                            xu9 xu9Var5 = xu9Var3;
                            pageBlock2 = pageBlock3;
                            xu9Var2 = xu9Var5;
                            N = N(i9, unwrap);
                        }
                        tt9 j = xu9Var2.j(pageBlock2, i, rect2, i2, N);
                        xu9 xu9Var6 = xu9Var2;
                        if (j != null) {
                            tt9Var2 = j;
                        }
                        i9++;
                        xu9Var3 = xu9Var6;
                        rect2 = rect;
                    }
                    return tt9Var2;
                }
            } else {
                int i10 = i2;
                boolean z3 = pageBlock instanceof TL_iv.pageBlockThinking;
                ArrayList arrayList = xu9Var3.g;
                if (z3) {
                    qu9 qu9Var = new qu9(xu9Var3, new Rect(), i8, xu9Var3.l(pageBlock.text, 0));
                    arrayList.add(qu9Var);
                    return qu9Var;
                }
                if (l.H(pageBlock) || (pageBlock instanceof TL_iv.pageBlockFooter) || (pageBlock instanceof TL_iv.pageBlockParagraph)) {
                    boolean H = l.H(pageBlock);
                    nu9 nu9Var = new nu9(xu9Var3, rect, i8, xu9Var3.l(pageBlock.text, Q(i10, q(pageBlock))));
                    if (H) {
                        nu9Var.k0(nm.M(10.0f), nm.M(6.0f));
                    } else if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        nu9Var.k0(z ? 0 : nm.M(6.0f), nm.M(6.0f));
                    }
                    nu9Var.J = pageBlock instanceof TL_iv.pageBlockHeading1 ? 2131753983 : pageBlock instanceof TL_iv.pageBlockHeading2 ? 2131753982 : pageBlock instanceof TL_iv.pageBlockHeading3 ? 2131753981 : pageBlock instanceof TL_iv.pageBlockHeading4 ? 2131753980 : pageBlock instanceof TL_iv.pageBlockHeading5 ? 2131753979 : pageBlock instanceof TL_iv.pageBlockHeading6 ? 2131753978 : pageBlock instanceof TL_iv.pageBlockFooter ? 2131753985 : 0;
                    arrayList.add(nu9Var);
                    return nu9Var;
                }
                if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                    TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                    xu9 xu9Var7 = xu9Var3.P;
                    if (xu9Var7 != null) {
                        ArrayList arrayList2 = xu9Var7.g;
                        int size = arrayList2.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj = arrayList2.get(i11);
                            i11++;
                            tt9 tt9Var3 = (tt9) obj;
                            if (hu9.class.isInstance(tt9Var3) && (tt9Var3 instanceof hu9)) {
                                String str = ((hu9) tt9Var3).t0;
                                String w = w(pageBlock.text);
                                if ((str == null || str.length() > w.length() || w.length() <= 0) ? false : w.startsWith(str)) {
                                    tt9Var = (tt9) hu9.class.cast(tt9Var3);
                                    break;
                                }
                            }
                        }
                    }
                    tt9Var = null;
                    hu9 hu9Var = new hu9(xu9Var3, rect, xu9Var3.B, pageblockpreformatted, (hu9) tt9Var);
                    hu9Var.J = 2131754008;
                    arrayList.add(hu9Var);
                    return hu9Var;
                }
                xu9 xu9Var8 = xu9Var3;
                boolean z4 = pageBlock instanceof TL_iv.pageBlockList;
                TextPaint textPaint = xu9Var8.x;
                if (!z4) {
                    xu9 xu9Var9 = xu9Var8;
                    boolean z5 = true;
                    if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
                        TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
                        int i12 = i + 1;
                        textPaint.setTextSize(nm.M(apa.S0));
                        new TextPaint(textPaint).setTypeface(nm.o());
                        int M = nm.M(16.0f);
                        for (int i13 = 0; i13 < pageblockorderedlist.items.size(); i13++) {
                            M = Math.max(M, nm.M(8.0f) + ((int) Math.ceil(r1.measureText(M(pageblockorderedlist, r12, i13)))) + (pageblockorderedlist.items.get(i13).checkbox ? nm.M(26.0f) : 0));
                        }
                        Rect rect3 = new Rect(rect);
                        if (xu9Var9.H()) {
                            rect3.right += M;
                        } else {
                            rect3.left += M;
                        }
                        int i14 = 0;
                        while (i14 < pageblockorderedlist.items.size()) {
                            ekc ekcVar = pageblockorderedlist.items.get(i14);
                            if (ekcVar instanceof gkc) {
                                gkc gkcVar = (gkc) ekcVar;
                                nu9 nu9Var2 = new nu9(xu9Var9, new Rect(rect3), i8, xu9Var9.l(gkcVar.text, i10));
                                nu9Var2.n = M;
                                nu9Var2.d0(M(pageblockorderedlist, gkcVar, i14));
                                if (gkcVar.checkbox) {
                                    nu9Var2.c0(gkcVar, gkcVar.checked);
                                }
                                boolean z6 = gkcVar.checkbox;
                                boolean z7 = gkcVar.checked;
                                nu9Var2.w = i12;
                                nu9Var2.x = z5;
                                nu9Var2.y = z6;
                                nu9Var2.H = z7;
                                arrayList.add(nu9Var2);
                            } else if (ekcVar instanceof fkc) {
                                fkc fkcVar = (fkc) ekcVar;
                                if (!fkcVar.blocks.isEmpty()) {
                                    boolean z8 = false;
                                    int i15 = 0;
                                    while (i15 < fkcVar.blocks.size()) {
                                        xu9 xu9Var10 = xu9Var9;
                                        int i16 = i12;
                                        tt9 j2 = xu9Var10.j(fkcVar.blocks.get(i15), i16, new Rect(rect3), i10, N(i15, fkcVar.blocks));
                                        xu9Var9 = xu9Var10;
                                        i12 = i16;
                                        int i17 = i10;
                                        if (j2 != null && !z8) {
                                            j2.n = M;
                                            if (fkcVar.checkbox) {
                                                j2.c0(fkcVar, fkcVar.checked);
                                            }
                                            j2.d0(M(pageblockorderedlist, fkcVar, i14));
                                            if (fkcVar.checkbox) {
                                                j2.c0(fkcVar, fkcVar.checked);
                                            }
                                            boolean z9 = fkcVar.checkbox;
                                            boolean z10 = fkcVar.checked;
                                            j2.w = i12;
                                            j2.x = true;
                                            j2.y = z9;
                                            j2.H = z10;
                                            z8 = true;
                                        }
                                        i15++;
                                        i10 = i17;
                                    }
                                    i5 = i10;
                                    int size2 = arrayList.size();
                                    for (int size3 = arrayList.size(); size3 < size2; size3++) {
                                        tt9 tt9Var4 = (tt9) arrayList.get(size3);
                                        if (tt9Var4.w == 0) {
                                            tt9Var4.w = i12;
                                            tt9Var4.x = true;
                                        }
                                    }
                                    i14++;
                                    i10 = i5;
                                    z5 = true;
                                }
                            }
                            i5 = i10;
                            i14++;
                            i10 = i5;
                            z5 = true;
                        }
                        return null;
                    }
                    int i18 = i10;
                    boolean z11 = pageBlock instanceof TL_iv.pageBlockBlockquote;
                    ArrayList arrayList3 = xu9Var9.h;
                    if (z11) {
                        int i19 = rect.left;
                        int size4 = arrayList.size();
                        TL_iv.pageBlockBlockquote pageblockblockquote2 = (TL_iv.pageBlockBlockquote) pageBlock;
                        SpannableStringBuilder l = xu9Var9.l(pageBlock.text, Q(i18, q(pageBlock)));
                        TL_iv.RichText richText = pageblockblockquote2.caption;
                        SpannableStringBuilder l2 = (richText == null || TextUtils.isEmpty(w(richText))) ? null : xu9Var9.l(pageblockblockquote2.caption, Q(i18, 11));
                        if (pageblockblockquote2.collapsed) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
                            if (l2 != null) {
                                spannableStringBuilder.append('\n');
                                i4 = spannableStringBuilder.length();
                                spannableStringBuilder.append((CharSequence) l2);
                            } else {
                                i4 = -1;
                            }
                            int i20 = i4;
                            ?? ou9Var = new ou9(xu9Var9, new Rect(nm.M(12.0f) + rect.left, nm.M(4.0f) + rect.top, nm.M(20.0f) + rect.right, nm.M(4.0f) + rect.bottom), xu9Var9.B, pageblockblockquote2, spannableStringBuilder);
                            pageblockblockquote = pageblockblockquote2;
                            ou9Var.h0 = i20;
                            ou9Var.k0(nm.M(8.0f), nm.M(8.0f));
                            ju9Var = ou9Var;
                        } else {
                            pageblockblockquote = pageblockblockquote2;
                            ju9Var = new ju9(xu9Var9, new Rect(nm.M(12.0f) + rect.left, nm.M(12.0f) + rect.top, nm.M(12.0f) + rect.right, nm.M(14.0f) + rect.bottom), xu9Var9.B, l, l2, Layout.Alignment.ALIGN_NORMAL);
                        }
                        ju9Var.J = 2131753949;
                        arrayList.add(ju9Var);
                        arrayList3.add(new qt9(size4, arrayList.size() - 1, i19, i, nm.M(8.0f), pageblockblockquote.collapsed ? nm.M(8.0f) : 0));
                        return ju9Var;
                    }
                    ArrayList arrayList4 = arrayList;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                        int i21 = rect.left;
                        int i22 = i + 1;
                        float f = 6.0f;
                        int size5 = arrayList4.size();
                        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                        TL_iv.RichText richText2 = pageblockblockquoteblocks.caption;
                        boolean z12 = (richText2 == null || TextUtils.isEmpty(w(richText2))) ? false : true;
                        int i23 = 0;
                        while (i23 < pageblockblockquoteblocks.blocks.size()) {
                            float f2 = f;
                            ArrayList arrayList5 = arrayList4;
                            j(pageblockblockquoteblocks.blocks.get(i23), i22, new Rect(nm.M(12.0f) + rect.left, rect.top + (i23 == 0 ? nm.M(4.0f) : 0), nm.M(12.0f) + rect.right, rect.bottom + ((!(i23 == pageblockblockquoteblocks.blocks.size() + (-1)) || z12) ? 0 : nm.M(4.0f))), Q(i18, 9), N(i23, pageblockblockquoteblocks.blocks));
                            i23++;
                            i18 = i18;
                            arrayList4 = arrayList5;
                            f = f2;
                        }
                        int i24 = i18;
                        float f3 = f;
                        ArrayList arrayList6 = arrayList4;
                        if (arrayList6.size() > size5) {
                            ((tt9) arrayList6.get(size5)).I = 2131753949;
                        }
                        if (z12) {
                            nu9 nu9Var3 = new nu9(this, new Rect(nm.M(12.0f) + rect.left, rect.top, nm.M(12.0f) + rect.right, nm.M(f3) + rect.bottom), i8, new SpannableStringBuilder(l(pageblockblockquoteblocks.caption, Q(i24, 11))));
                            nu9Var3.h0 = 0;
                            nu9Var3.k0(nm.M(2.0f), 0);
                            arrayList6.add(nu9Var3);
                        }
                        arrayList3.add(new qt9(size5, arrayList6.size() - 1, i21, i, 0, 0));
                        return null;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                        TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
                        SpannableStringBuilder l3 = l(pageBlock.text, Q(i18, q(pageBlock)));
                        TL_iv.RichText richText3 = pageblockpullquote.caption;
                        iu9 iu9Var = new iu9(this, new Rect(nm.M(30.0f) + rect.left, nm.M(16.0f) + rect.top, nm.M(30.0f) + rect.right, nm.M(16.0f) + rect.bottom), this.B, l3, (richText3 == null || TextUtils.isEmpty(w(richText3))) ? null : l(pageblockpullquote.caption, Q(i18, 11)), Layout.Alignment.ALIGN_CENTER);
                        iu9Var.J = 2131753950;
                        arrayList4.add(iu9Var);
                        return iu9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                        vt9 vt9Var = new vt9(this, rect, i8, (TL_iv.pageBlockButtonRow) pageBlock);
                        vt9Var.J = 2131754867;
                        arrayList4.add(vt9Var);
                        return vt9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockTable) {
                        try {
                            mu9 mu9Var = new mu9(this, rect, i8, (TL_iv.pageBlockTable) pageBlock);
                            mu9Var.J = 2131754850;
                            arrayList4.add(mu9Var);
                            return mu9Var;
                        } catch (IllegalArgumentException unused) {
                            return null;
                        }
                    }
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        eu9 eu9Var = new eu9(this, rect, i8, (TL_iv.pageBlockMath) pageBlock);
                        arrayList4.add(eu9Var);
                        return eu9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockDivider) {
                        bu9 bu9Var = new bu9(this, rect, i8);
                        arrayList4.add(bu9Var);
                        return bu9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                        TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
                        gu9 gu9Var = new gu9(this, rect, this.B, pageblockphoto, arrayList4.isEmpty());
                        arrayList4.add(gu9Var);
                        k(pageblockphoto.caption, rect, i18);
                        return gu9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockVideo) {
                        TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                        su9 su9Var = new su9(this, rect, this.B, pageblockvideo, arrayList4.isEmpty());
                        arrayList4.add(su9Var);
                        k(pageblockvideo.caption, rect, i18);
                        return su9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockCollage) {
                        TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                        yt9 yt9Var = new yt9(this, rect, this.B, pageblockcollage, arrayList4.isEmpty());
                        arrayList4.add(yt9Var);
                        k(pageblockcollage.caption, rect, i18);
                        return yt9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                        TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                        ku9 ku9Var = new ku9(this, rect, this.B, pageblockslideshow, arrayList4.isEmpty());
                        arrayList4.add(ku9Var);
                        k(pageblockslideshow.caption, rect, i18);
                        return ku9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockMap) {
                        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
                        du9 du9Var = new du9(this, rect, i8, pageblockmap);
                        arrayList4.add(du9Var);
                        k(pageblockmap.caption, rect, i18);
                        return du9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockAudio) {
                        TL_iv.pageBlockAudio pageblockaudio = (TL_iv.pageBlockAudio) pageBlock;
                        HashMap hashMap = this.m;
                        if (((dc7) hashMap.get(pageblockaudio)) == null && (s = s(pageblockaudio.audio_id)) != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            int i25 = -Long.valueOf(pageblockaudio.audio_id).hashCode();
                            pageblockaudio.mid = i25;
                            tL_message.id = i25;
                            dc7 dc7Var = this.b;
                            tL_message.realId = dc7Var.Q1();
                            tL_message.dialog_id = dc7.E0(dc7Var.k);
                            ukc ukcVar = dc7Var.k.peer_id;
                            tL_message.peer_id = ukcVar;
                            int i26 = this.a;
                            if (ukcVar == null) {
                                llc llcVar = new llc();
                                tL_message.peer_id = llcVar;
                                llcVar.user_id = t9f.h(i26).e();
                            }
                            llc llcVar2 = new llc();
                            tL_message.from_id = llcVar2;
                            llcVar2.user_id = t9f.h(i26).e();
                            tL_message.date = (int) (System.currentTimeMillis() / 1000);
                            tL_message.message = "";
                            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                            tL_message.media = tL_messageMediaDocument;
                            tL_messageMediaDocument.flags |= 3;
                            tL_messageMediaDocument.document = s;
                            tL_message.flags |= 768;
                            dc7 dc7Var2 = new dc7(i26, tL_message, false, true);
                            this.l.add(dc7Var2);
                            hashMap.put(pageblockaudio, dc7Var2);
                        }
                        st9 st9Var = new st9(this, rect, i8, pageblockaudio);
                        arrayList4.add(st9Var);
                        k(pageblockaudio.caption, rect, i18);
                        return st9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockDocument) {
                        TL_iv.pageBlockDocument pageblockdocument = (TL_iv.pageBlockDocument) pageBlock;
                        cu9 cu9Var = new cu9(this, rect, i8, pageblockdocument);
                        arrayList4.add(cu9Var);
                        k(pageblockdocument.caption, rect, i18);
                        return cu9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockCover) {
                        return j(((TL_iv.pageBlockCover) pageBlock).cover, i, rect, i18, false);
                    }
                    if (pageBlock instanceof TL_iv.pageBlockAnchor) {
                        String str2 = ((TL_iv.pageBlockAnchor) pageBlock).name;
                        if (str2 == null) {
                            return null;
                        }
                        this.j.put(str2.toLowerCase(), Integer.valueOf(arrayList4.size()));
                        return null;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockEmbed) {
                        TL_iv.pageBlockEmbed pageblockembed = (TL_iv.pageBlockEmbed) pageBlock;
                        AtomicInteger atomicInteger = ew9.y0;
                        if (pageblockembed.html != null && z1g.m(pageblockembed.url)) {
                            if (z1g.m(pageblockembed.url)) {
                                String str3 = pageblockembed.url;
                                int k0 = i8 + (ew9.k0() << 1);
                                w1g w1gVar = z1g.m(str3) ? (w1g) z1g.a.get(str3) : null;
                                if (w1gVar != null && (i3 = w1gVar.e) != 0) {
                                    k0 = Math.min(k0, nm.M(Math.max(ex7.d3, i3)));
                                }
                                i8 = k0 - (ew9.k0() << 1);
                            }
                            ew9 ew9Var = new ew9(this, rect, i8, pageblockembed, arrayList4.isEmpty());
                            arrayList4.add(ew9Var);
                            k(pageblockembed.caption, rect, i18);
                            return ew9Var;
                        }
                    }
                    if (pageBlock instanceof TL_iv.pageBlockUnsupported) {
                        int M2 = uvg.a(i18, 9) ? nm.M(6.0f) : i > 0 ? nm.M(4.0f) : 0;
                        ru9 ru9Var = new ru9(this, new Rect((rect.left + M2) - nm.M(7.0f), Math.max(nm.M(14.0f), rect.top), (rect.right + M2) - nm.M(7.0f), Math.max(nm.M(14.0f), rect.bottom)), this.B, arrayList4.size(), i);
                        this.e.add(ru9Var);
                        if (i == 0) {
                            this.f.add(ru9Var);
                        }
                        arrayList4.add(ru9Var);
                        return ru9Var;
                    }
                    if (!(pageBlock instanceof TL_iv.pageBlockDetails)) {
                        boolean z13 = z21.a;
                        return null;
                    }
                    TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                    zt9 zt9Var = new zt9(this, rect, this.B, pageblockdetails, l(pageblockdetails.title, i18 & (-17)));
                    arrayList4.add(zt9Var);
                    for (int i27 = 0; i27 < pageblockdetails.blocks.size(); i27++) {
                        j(pageblockdetails.blocks.get(i27), i + 1, rect, i18, N(i27, pageblockdetails.blocks));
                    }
                    arrayList4.add(new au9(this, new Rect(rect.left, 0, rect.right, 0), i8));
                    for (int size6 = arrayList4.size(); size6 < arrayList4.size(); size6++) {
                        tt9 tt9Var5 = (tt9) arrayList4.get(size6);
                        if (tt9Var5.R == null) {
                            tt9Var5.R = zt9Var;
                        }
                    }
                    return zt9Var;
                }
                TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                int i28 = i + 1;
                textPaint.setTextSize(nm.M(apa.S0));
                int M3 = nm.M(16.0f);
                for (int i29 = 0; i29 < pageblocklist.items.size(); i29++) {
                    M3 = Math.max(M3, pageblocklist.items.get(i29).checkbox ? nm.M(26.0f) : nm.M(16.0f));
                }
                Rect rect4 = new Rect(rect);
                if (xu9Var8.H()) {
                    rect4.right += M3;
                } else {
                    rect4.left += M3;
                }
                int i30 = 0;
                while (i30 < pageblocklist.items.size()) {
                    zjc zjcVar = pageblocklist.items.get(i30);
                    String str4 = "•◦▪";
                    if (zjcVar instanceof ckc) {
                        ckc ckcVar = (ckc) zjcVar;
                        nu9 nu9Var4 = new nu9(xu9Var8, new Rect(rect4), i8, xu9Var8.l(ckcVar.text, i10));
                        nu9Var4.n = M3;
                        if (ckcVar.checkbox) {
                            nu9Var4.c0(ckcVar, ckcVar.checked);
                        } else {
                            nu9Var4.d0("•◦▪".charAt(i % 3) + "");
                        }
                        boolean z14 = ckcVar.checkbox;
                        boolean z15 = ckcVar.checked;
                        nu9Var4.w = i28;
                        nu9Var4.x = z2;
                        nu9Var4.y = z14;
                        nu9Var4.H = z15;
                        arrayList.add(nu9Var4);
                    } else if (zjcVar instanceof akc) {
                        akc akcVar2 = (akc) zjcVar;
                        if (!akcVar2.blocks.isEmpty()) {
                            boolean z16 = z2;
                            char c = z16 ? 1 : 0;
                            ?? r0 = z16;
                            while (r0 < akcVar2.blocks.size()) {
                                String str5 = str4;
                                int i31 = r0;
                                tt9 j3 = j(akcVar2.blocks.get(r0), i28, new Rect(rect4), i10, N(r0, akcVar2.blocks));
                                int i32 = i28;
                                if (j3 == null || c != 0) {
                                    akcVar = akcVar2;
                                } else {
                                    j3.n = M3;
                                    if (akcVar2.checkbox) {
                                        j3.c0(akcVar2, akcVar2.checked);
                                    } else {
                                        j3.d0(str5.charAt(i % 3) + "");
                                    }
                                    boolean z17 = akcVar2.checkbox;
                                    boolean z18 = akcVar2.checked;
                                    j3.w = i32;
                                    akcVar = akcVar2;
                                    j3.x = false;
                                    j3.y = z17;
                                    j3.H = z18;
                                    c = 1;
                                }
                                i28 = i32;
                                r0 = i31 + 1;
                                xu9Var8 = this;
                                akcVar2 = akcVar;
                                str4 = str5;
                                c = c;
                            }
                            i6 = i28;
                            xu9Var = xu9Var8;
                            int size7 = arrayList.size();
                            for (int size8 = arrayList.size(); size8 < size7; size8++) {
                                tt9 tt9Var6 = (tt9) arrayList.get(size8);
                                if (tt9Var6.w == 0) {
                                    tt9Var6.w = i6;
                                    tt9Var6.x = false;
                                }
                            }
                            i30++;
                            xu9Var8 = xu9Var;
                            z2 = false;
                            i28 = i6;
                        }
                    }
                    i6 = i28;
                    xu9Var = xu9Var8;
                    i30++;
                    xu9Var8 = xu9Var;
                    z2 = false;
                    i28 = i6;
                }
            }
        }
        return null;
    }

    public final void k(yjc yjcVar, Rect rect, int i) {
        if (yjcVar != null) {
            TL_iv.RichText richText = yjcVar.text;
            boolean z = false;
            boolean z2 = (richText == null || (richText instanceof TL_iv.textEmpty)) ? false : true;
            TL_iv.RichText richText2 = yjcVar.credit;
            if (richText2 != null && !(richText2 instanceof TL_iv.textEmpty)) {
                z = true;
            }
            if (z2 || z) {
                int Q = Q(i, 10);
                this.g.add(new xt9(this, new Rect(rect.left, nm.M(6.0f) + rect.top, rect.right, rect.bottom), this.B, z2 ? l(yjcVar.text, Q) : null, z ? l(yjcVar.credit, Q) : null));
            }
        }
    }

    public final SpannableStringBuilder l(TL_iv.RichText richText, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (i == 0) {
            m(richText, spannableStringBuilder, 0);
        } else {
            n(richText, spannableStringBuilder, i, new uu9(this, i, false));
        }
        if (richText != null && spannableStringBuilder.length() > 0) {
            spannableStringBuilder.setSpan(new rt9(richText, i), 0, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final void m(TL_iv.RichText richText, SpannableStringBuilder spannableStringBuilder, int i) {
        Object size;
        int length = spannableStringBuilder.length();
        if (!(richText instanceof TL_iv.textEmpty)) {
            if (richText instanceof TL_iv.textPlain) {
                spannableStringBuilder.append(((TL_iv.textPlain) richText).text);
            } else {
                if (richText instanceof TL_iv.textDiff) {
                    TL_iv.textDiff textdiff = (TL_iv.textDiff) richText;
                    boolean j = dw9.j(textdiff.text);
                    boolean j2 = dw9.j(textdiff.old_text);
                    if (!j) {
                        TL_iv.RichText richText2 = textdiff.text;
                        if (j2) {
                            n(richText2, spannableStringBuilder, i, new pke(y(TLObject.FLAG_12), 0));
                        } else {
                            n(richText2, spannableStringBuilder, i, new uza());
                        }
                    } else if (!j2) {
                        n(textdiff.old_text, spannableStringBuilder, i, new pke(y(TLObject.FLAG_13), 0));
                    }
                } else if (richText instanceof TL_iv.textBold) {
                    int i2 = i | 16;
                    n(richText.text, spannableStringBuilder, i2, new uu9(this, i2, false));
                } else if (richText instanceof TL_iv.textItalic) {
                    int i3 = i | 32;
                    n(richText.text, spannableStringBuilder, i3, new uu9(this, i3, false));
                } else if (richText instanceof TL_iv.textUnderline) {
                    int i4 = i | 64;
                    n(richText.text, spannableStringBuilder, i4, new uu9(this, i4, false));
                } else if (richText instanceof TL_iv.textStrike) {
                    int i5 = i | 128;
                    n(richText.text, spannableStringBuilder, i5, new uu9(this, i5, false));
                } else if (richText instanceof TL_iv.textFixed) {
                    int i6 = i | 256;
                    n(richText.text, spannableStringBuilder, i6, new uu9(this, i6, false));
                } else if (richText instanceof TL_iv.textUrl) {
                    n(richText.text, spannableStringBuilder, i, new b7f(((TL_iv.textUrl) richText).url, y(1024)));
                } else if (richText instanceof TL_iv.textEmail) {
                    n(richText.text, spannableStringBuilder, i, new b7f("mailto:" + ((TL_iv.textEmail) richText).email, y(1024)));
                } else if (richText instanceof TL_iv.textConcat) {
                    for (int i7 = 0; i7 < richText.texts.size(); i7++) {
                        m(richText.texts.get(i7), spannableStringBuilder, i);
                    }
                } else if (richText instanceof TL_iv.textSubscript) {
                    int i8 = i | 2048;
                    n(richText.text, spannableStringBuilder, i8, new uu9(this, i8, false));
                } else if (richText instanceof TL_iv.textSuperscript) {
                    int i9 = i | TLObject.FLAG_12;
                    n(richText.text, spannableStringBuilder, i9, new uu9(this, i9, false));
                } else if (richText instanceof TL_iv.textMarked) {
                    int i10 = i | TLObject.FLAG_13;
                    n(richText.text, spannableStringBuilder, i10, new uu9(this, i10, false));
                } else if (richText instanceof TL_iv.textPhone) {
                    TL_iv.textPhone textphone = (TL_iv.textPhone) richText;
                    String i11 = kh8.i(textphone.phone, false);
                    if (textphone.phone.startsWith("+")) {
                        i11 = h50.i("+", i11);
                    }
                    n(richText.text, spannableStringBuilder, i, new b7f(h50.i("tel:", i11), y(1024)));
                } else if (richText instanceof TL_iv.textAnchor) {
                    TL_iv.textAnchor textanchor = (TL_iv.textAnchor) richText;
                    String str = textanchor.name;
                    if (str != null) {
                        String lowerCase = str.toLowerCase();
                        if (textanchor.text instanceof TL_iv.textEmpty) {
                            HashMap hashMap = this.j;
                            if (!hashMap.containsKey(lowerCase)) {
                                hashMap.put(lowerCase, Integer.valueOf(this.g.size()));
                            }
                        } else {
                            this.k.put(lowerCase, textanchor);
                        }
                    }
                    TL_iv.RichText richText3 = richText.text;
                    String str2 = textanchor.name;
                    if (str2 != null) {
                        str2.toLowerCase();
                    }
                    n(richText3, spannableStringBuilder, i, new zv4((byte) 5));
                } else if (richText instanceof TL_iv.textMath) {
                    TL_iv.textMath textmath = (TL_iv.textMath) richText;
                    if (textmath.bitmap == null && !textmath.tried) {
                        textmath.tried = true;
                        r66 a = r66.a(textmath.source, nm.M(this.M + 4), true);
                        if (a != null) {
                            textmath.w = a.b;
                            textmath.h = a.c;
                            textmath.depth = a.d;
                            textmath.bitmap = a.a;
                        }
                    }
                    if (textmath.bitmap != null) {
                        int length2 = spannableStringBuilder.length();
                        spannableStringBuilder.append(" ");
                        int length3 = spannableStringBuilder.length();
                        spannableStringBuilder.setSpan(new jje(null, textmath.bitmap, textmath.w, textmath.h, yle.u0(yle.A6, this.D), textmath.depth), length2, length3, 33);
                        String str3 = textmath.source;
                        if (str3 != null && !str3.isEmpty()) {
                            spannableStringBuilder.setSpan(new dke(textmath.source), length2, length3, 33);
                        }
                    }
                } else if (richText instanceof TL_iv.textCustomEmoji) {
                    TL_iv.textCustomEmoji textcustomemoji = (TL_iv.textCustomEmoji) richText;
                    CharSequence charSequence = TextUtils.isEmpty(textcustomemoji.alt) ? "😀" : textcustomemoji.alt;
                    int length4 = spannableStringBuilder.length();
                    spannableStringBuilder.append(charSequence);
                    int length5 = spannableStringBuilder.length();
                    boolean a2 = uvg.a(i, 13);
                    int i12 = i & 15;
                    if (i12 < 1 || i12 > 6) {
                        size = new nn(textcustomemoji.document_id, a2 ? 1.0f : 1.2f, (Paint.FontMetricsInt) null).setSize(nm.M(this.M + 4 + (a2 ? -2 : 4)));
                    } else {
                        TextPaint textPaint = new TextPaint(this.w);
                        new uu9(this, i, true).a(textPaint);
                        size = new nn(textcustomemoji.document_id, 0.85f, textPaint.getFontMetricsInt());
                    }
                    spannableStringBuilder.setSpan(size, length4, length5, 33);
                } else if (richText instanceof TL_iv.textSpoiler) {
                    n(richText.text, spannableStringBuilder, i, new pke(y(256), 0));
                } else if (richText instanceof TL_iv.textMention) {
                    TLRPC.TL_messageEntityMention tL_messageEntityMention = new TLRPC.TL_messageEntityMention();
                    oke okeVar = new oke();
                    okeVar.d = tL_messageEntityMention;
                    n(richText.text, spannableStringBuilder, i, new z6f(w(richText), okeVar));
                } else if (richText instanceof TL_iv.textHashtag) {
                    TLRPC.TL_messageEntityHashtag tL_messageEntityHashtag = new TLRPC.TL_messageEntityHashtag();
                    oke okeVar2 = new oke();
                    okeVar2.d = tL_messageEntityHashtag;
                    n(richText.text, spannableStringBuilder, i, new z6f(w(richText), okeVar2));
                } else if (richText instanceof TL_iv.textBotCommand) {
                    n(richText.text, spannableStringBuilder, i, new w6f(w(richText), D() ? 1 : 0, null));
                } else if (richText instanceof TL_iv.textCashtag) {
                    TLRPC.TL_messageEntityCashtag tL_messageEntityCashtag = new TLRPC.TL_messageEntityCashtag();
                    oke okeVar3 = new oke();
                    okeVar3.d = tL_messageEntityCashtag;
                    n(richText.text, spannableStringBuilder, i, new z6f(w(richText), okeVar3));
                } else if (richText instanceof TL_iv.textAutoUrl) {
                    n(richText.text, spannableStringBuilder, i, new b7f(w(richText), y(1024)));
                } else if (richText instanceof TL_iv.textAutoEmail) {
                    n(richText.text, spannableStringBuilder, i, new b7f("mailto:".concat(w(richText)), y(1024)));
                } else if (richText instanceof TL_iv.textAutoPhone) {
                    String w = w(richText);
                    String i13 = kh8.i(w, false);
                    if (w.startsWith("+")) {
                        i13 = h50.i("+", i13);
                    }
                    n(richText.text, spannableStringBuilder, i, new b7f(h50.i("tel:", i13), y(1024)));
                } else if (richText instanceof TL_iv.textTonAddress) {
                    n(richText.text, spannableStringBuilder, i, new z6f("tonaddress:".concat(w(richText)), (oke) null));
                } else if (richText instanceof TL_iv.textBankCard) {
                    n(richText.text, spannableStringBuilder, i, new z6f("card:".concat(w(richText)), (oke) null));
                } else if (richText instanceof TL_iv.textMentionName) {
                    n(richText.text, spannableStringBuilder, i, new c7f(String.valueOf(((TL_iv.textMentionName) richText).user_id), D() ? 1 : 0, null));
                } else if (richText instanceof TL_iv.textDate) {
                    TL_iv.textDate textdate = (TL_iv.textDate) richText;
                    TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                    tL_messageEntityFormattedDate.relative = textdate.relative;
                    tL_messageEntityFormattedDate.short_time = textdate.short_time;
                    tL_messageEntityFormattedDate.long_time = textdate.long_time;
                    tL_messageEntityFormattedDate.short_date = textdate.short_date;
                    tL_messageEntityFormattedDate.long_date = textdate.long_date;
                    tL_messageEntityFormattedDate.day_of_week = textdate.day_of_week;
                    tL_messageEntityFormattedDate.date = textdate.date;
                    int i14 = i | 512;
                    TL_iv.RichText richText4 = richText.text;
                    uu9 uu9Var = new uu9(this, i14, false);
                    ht4 ht4Var = new ht4(w(richText), null, tL_messageEntityFormattedDate);
                    int length6 = spannableStringBuilder.length();
                    m(richText4, spannableStringBuilder, i14);
                    if (spannableStringBuilder.length() > length6) {
                        T(uu9Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                        T(ht4Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                    }
                } else if (richText instanceof TL_iv.textButton) {
                    int length7 = spannableStringBuilder.length();
                    spannableStringBuilder.append("*");
                    wt9 wt9Var = new wt9(this, this.B, (TL_iv.textButton) richText, null);
                    wt9Var.d = 1.2f;
                    spannableStringBuilder.setSpan(wt9Var, length7, spannableStringBuilder.length(), 33);
                }
            }
        }
        IdentityHashMap identityHashMap = this.Y;
        if (identityHashMap == null || richText == null) {
            return;
        }
        identityHashMap.put(richText, new int[]{length, spannableStringBuilder.length()});
    }

    public final void n(TL_iv.RichText richText, SpannableStringBuilder spannableStringBuilder, int i, CharacterStyle characterStyle) {
        int length = spannableStringBuilder.length();
        m(richText, spannableStringBuilder, i);
        if (spannableStringBuilder.length() > length) {
            T(characterStyle, spannableStringBuilder, length, spannableStringBuilder.length());
        }
    }

    public final SpannableStringBuilder o(TL_iv.RichText richText, int i, IdentityHashMap identityHashMap) {
        IdentityHashMap identityHashMap2 = this.Y;
        this.Y = identityHashMap;
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            m(richText, spannableStringBuilder, i);
            return spannableStringBuilder;
        } finally {
            this.Y = identityHashMap2;
        }
    }

    public final ArrayList p() {
        ArrayList arrayList = this.g;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            ((tt9) arrayList.get(i)).q(arrayList2);
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((kq7) arrayList2.get(i2)).getClass();
        }
        return arrayList2;
    }

    public final int r(int i, wd2 wd2Var) {
        ArrayList arrayList = this.g;
        if (i >= 0 && i < arrayList.size() && wd2Var != null && (this.s || this.u)) {
            float max = Math.max(0.0f, Math.min(1.0f, wd2Var.N1));
            tt9 tt9Var = (tt9) arrayList.get(i);
            return Math.round(nm.V1(tt9Var.U, tt9Var.S, max));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            tt9 tt9Var2 = (tt9) arrayList.get(i3);
            boolean S = tt9Var2.S();
            if (i3 == i) {
                return i2;
            }
            if (S) {
                i2 = ((wd2Var == null || !(this.s || this.u)) ? tt9Var2.J() : nm.Y1(Math.max(0.0f, Math.min(1.0f, wd2Var.N1)), tt9Var2.V, tt9Var2.T)) + i2;
            }
        }
        return this.A;
    }

    public final TLRPC.Document s(long j) {
        qoc qocVar = this.c;
        if (qocVar == null) {
            return null;
        }
        ArrayList<TLRPC.Document> arrayList = qocVar.documents;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.Document document = arrayList.get(i);
            i++;
            TLRPC.Document document2 = document;
            if (document2.id == j) {
                return document2;
            }
        }
        return null;
    }

    public final int t() {
        if (!this.d || this.A <= nm.M(900.0f)) {
            return this.A + (this.d ? nm.M(50.0f) : 0);
        }
        return nm.M(950.0f);
    }

    public final TLRPC.Photo u(long j) {
        qoc qocVar = this.c;
        if (qocVar == null) {
            return null;
        }
        ArrayList<TLRPC.Photo> arrayList = qocVar.photos;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.Photo photo = arrayList.get(i);
            i++;
            TLRPC.Photo photo2 = photo;
            if (photo2.id == j) {
                return photo2;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String v(int i, int i2) {
        int min;
        int max;
        int i3;
        tt9 tt9Var;
        int i4;
        String str;
        xu9 xu9Var = this;
        ArrayList arrayList = xu9Var.n;
        if (arrayList.isEmpty() || (max = Math.max(i, i2)) <= (min = Math.min(i, i2))) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        int i6 = -1;
        while (i5 < arrayList.size()) {
            Layout a = ((ike) arrayList.get(i5)).a();
            if (a != null && a.getText() != null) {
                CharSequence text = a.getText();
                ArrayList arrayList4 = xu9Var.o;
                int intValue = i5 < arrayList4.size() ? ((Integer) arrayList4.get(i5)).intValue() : 0;
                int length = text.length() + intValue;
                int max2 = Math.max(min, intValue);
                int min2 = Math.min(max, length);
                if (min2 > max2) {
                    ArrayList arrayList5 = xu9Var.p;
                    int intValue2 = i5 < arrayList5.size() ? ((Integer) arrayList5.get(i5)).intValue() : -1;
                    if (intValue2 >= 0) {
                        ArrayList arrayList6 = xu9Var.g;
                        if (intValue2 < arrayList6.size()) {
                            tt9Var = (tt9) arrayList6.get(intValue2);
                            String str2 = "";
                            if (tt9Var instanceof mu9) {
                                ArrayList O = xu9Var.O(intValue2);
                                if (arrayList2.size() != O.size()) {
                                    i3 = min;
                                } else {
                                    int i7 = 0;
                                    while (i7 < arrayList2.size()) {
                                        i3 = min;
                                        if (arrayList2.get(i7) == O.get(i7)) {
                                            i7++;
                                            min = i3;
                                        }
                                    }
                                    i3 = min;
                                    int i8 = max2 - intValue;
                                    int i9 = min2 - intValue;
                                    int i10 = !(tt9Var instanceof nu9) ? ((nu9) tt9Var).h0 : -1;
                                    boolean z = !(tt9Var instanceof pu9) && ((pu9) tt9Var).d0 == arrayList.get(i5);
                                    i4 = tt9Var == null ? tt9Var.w : 0;
                                    if (i4 > 0 || i10 >= 0) {
                                        d(sb, arrayList3);
                                        if (!(tt9Var instanceof hu9)) {
                                            SpannableStringBuilder Z = Z(text.subSequence(i8, i9));
                                            String str3 = ((hu9) tt9Var).v0;
                                            StringBuilder sb2 = new StringBuilder();
                                            ms9.g(sb2, Z);
                                            String sb3 = sb2.toString();
                                            if (!sb3.isEmpty()) {
                                                StringBuilder sb4 = new StringBuilder();
                                                if (TextUtils.isEmpty(str3)) {
                                                    sb4.append("<pre>");
                                                } else {
                                                    sb4.append("<pre language=\"");
                                                    sb4.append(ms9.s(str3));
                                                    sb4.append("\">");
                                                }
                                                str2 = h50.k(sb4, sb3, "</pre>");
                                            }
                                            sb.append(str2);
                                        } else if (z) {
                                            a(sb, text, i8, i9, true);
                                        } else if (i10 < 0) {
                                            a(sb, text, i8, i9, false);
                                        } else {
                                            a(sb, text, i8, Math.min(i9, i10 > 0 ? i10 - 1 : 0), false);
                                            a(sb, text, Math.max(i8, i10), i9, true);
                                        }
                                    } else {
                                        boolean z2 = tt9Var.x;
                                        while (true) {
                                            str = "</ul>";
                                            if (arrayList3.size() <= i4) {
                                                break;
                                            }
                                            if (((Boolean) sh4.n(1, arrayList3)).booleanValue()) {
                                                str = "</ol>";
                                            }
                                            sb.append(str);
                                        }
                                        while (arrayList3.size() < i4) {
                                            sb.append(z2 ? "<ol>" : "<ul>");
                                            arrayList3.add(Boolean.valueOf(z2));
                                        }
                                        if (!arrayList3.isEmpty() && ((Boolean) h50.g(1, arrayList3)).booleanValue() != z2) {
                                            sb.append(((Boolean) sh4.n(1, arrayList3)).booleanValue() ? "</ol>" : "</ul>");
                                            sb.append(z2 ? "<ol>" : "<ul>");
                                            arrayList3.add(Boolean.valueOf(z2));
                                        }
                                        sb.append("<li");
                                        if (tt9Var.y) {
                                            sb.append(" data-checkbox=\"1\"");
                                            if (tt9Var.H) {
                                                sb.append(" data-checked=\"1\"");
                                            }
                                        }
                                        sb.append('>');
                                        SpannableStringBuilder Z2 = Z(text.subSequence(i8, i9));
                                        StringBuilder sb5 = new StringBuilder();
                                        ms9.g(sb5, Z2);
                                        sb.append(sb5.toString());
                                        sb.append("</li>");
                                    }
                                }
                                d(sb, arrayList3);
                                Y(sb, arrayList2, O);
                                int i82 = max2 - intValue;
                                int i92 = min2 - intValue;
                                if (!(tt9Var instanceof nu9)) {
                                }
                                if (tt9Var instanceof pu9) {
                                }
                                if (tt9Var == null) {
                                }
                                if (i4 > 0) {
                                }
                                d(sb, arrayList3);
                                if (!(tt9Var instanceof hu9)) {
                                }
                            } else if (intValue2 != i6) {
                                d(sb, arrayList3);
                                Y(sb, arrayList2, xu9Var.O(intValue2));
                                TL_iv.pageBlockTable pageblocktable = ((mu9) tt9Var).c0;
                                if (pageblocktable != null) {
                                    StringBuilder sb6 = new StringBuilder();
                                    ms9.H(sb6, pageblocktable);
                                    str2 = sb6.toString();
                                }
                                sb.append(str2);
                                i3 = min;
                                i6 = intValue2;
                            }
                            i5++;
                            xu9Var = this;
                            min = i3;
                        }
                    }
                    tt9Var = null;
                    String str22 = "";
                    if (tt9Var instanceof mu9) {
                    }
                    i5++;
                    xu9Var = this;
                    min = i3;
                }
            }
            i3 = min;
            i5++;
            xu9Var = this;
            min = i3;
        }
        d(sb, arrayList3);
        while (!arrayList2.isEmpty()) {
            sb.append("</blockquote>");
            arrayList2.remove(arrayList2.size() - 1);
        }
        if (sb.length() == 0) {
            return null;
        }
        return sb.toString();
    }

    public xu9(dc7 dc7Var, int i, xu9 xu9Var) {
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.j = new HashMap();
        this.k = new HashMap();
        this.l = new ArrayList();
        this.m = new HashMap();
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = "";
        this.t = 1.0f;
        this.w = new TextPaint(1);
        this.x = new TextPaint(1);
        this.y = new al9(null);
        this.z = new cl2((byte) 17);
        this.K = new RectF();
        this.b = dc7Var;
        this.B = i;
        this.a = dc7Var.K1;
        I(xu9Var);
    }
}
