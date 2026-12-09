// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class y99 implements LeadingMarginSpan {
    public final float[] E;
    private final Path F;
    public final Paint G;
    public final float[] H;
    private final Path I;
    public int J;
    public jf4 K;
    public SpannableString L;
    public final boolean a;
    public boolean b = true;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final x99 s;
    public tl w;
    public final Drawable x;
    public final Paint y;

    public y99(boolean z, boolean z2, x99 x99Var) {
        Paint paint = new Paint(1);
        this.y = paint;
        this.E = new float[8];
        this.F = new Path();
        Paint paint2 = new Paint(1);
        this.G = paint2;
        this.H = new float[8];
        this.I = new Path();
        this.J = -1;
        this.a = z;
        this.s = x99Var;
        this.e = z2;
        this.x = k10.e(a.b, R.drawable.mini_quote);
        paint2.setColor(this.J);
        paint.setColor(vo2.o(this.J, 30));
    }

    public static void c(SpannableStringBuilder spannableStringBuilder) {
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        x99[] x99VarArr = (x99[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), x99.class);
        int i = 0;
        while (true) {
            if (i >= x99VarArr.length) {
                break;
            }
            x99 x99Var = x99VarArr[i];
            int spanStart = spannableStringBuilder.getSpanStart(x99Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(x99Var);
            treeSet.add(Integer.valueOf(spanStart));
            hashMap.put(Integer.valueOf(spanStart), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue() : 0) | (x99Var.a.e ? 16 : 1)));
            treeSet.add(Integer.valueOf(spanEnd));
            hashMap.put(Integer.valueOf(spanEnd), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanEnd)) ? ((Integer) hashMap.get(Integer.valueOf(spanEnd))).intValue() : 0) | 2));
            spannableStringBuilder.removeSpan(x99Var);
            spannableStringBuilder.removeSpan(x99Var.a);
            i++;
        }
        Iterator it = treeSet.iterator();
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int intValue = num.intValue();
            int intValue2 = ((Integer) hashMap.get(num)).intValue();
            if (i2 != intValue) {
                int i4 = intValue - 1;
                int i5 = (i4 < 0 || i4 >= spannableStringBuilder.length() || spannableStringBuilder.charAt(i4) != '\n') ? intValue : intValue - 1;
                if (i3 > 0) {
                    e(spannableStringBuilder, i2, i5, z);
                }
                i2 = intValue + 1;
                if (i2 >= spannableStringBuilder.length() || spannableStringBuilder.charAt(intValue) != '\n') {
                    i2 = intValue;
                }
            }
            if ((intValue2 & 2) != 0) {
                i3--;
            }
            if ((intValue2 & 1) != 0 || (intValue2 & 16) != 0) {
                i3++;
                z = (intValue2 & 16) != 0;
            }
        }
        if (i2 >= spannableStringBuilder.length() || i3 <= 0) {
            return;
        }
        e(spannableStringBuilder, i2, spannableStringBuilder.length(), z);
    }

    public static void d(Spannable spannable, int i, int i2, boolean z) {
        y99[] y99VarArr = (y99[]) spannable.getSpans(i, i2, y99.class);
        if (y99VarArr == null || y99VarArr.length <= 0) {
            int j = Utilities.j(i, spannable.length(), 0);
            int j2 = Utilities.j(i2, spannable.length(), 0);
            x99 x99Var = new x99();
            y99 y99Var = new y99(false, z, x99Var);
            x99Var.a = y99Var;
            y99Var.c = j;
            y99Var.d = j2;
            spannable.setSpan(x99Var, j, j2, 33);
            spannable.setSpan(y99Var, j, j2, 33);
        }
    }

    public static int e(Editable editable, int i, int i2, boolean z) {
        if (editable == null) {
            return -1;
        }
        int j = Utilities.j(i, editable.length(), 0);
        int j2 = Utilities.j(i2, editable.length(), 0);
        if (j > 0 && editable.charAt(j - 1) != '\n') {
            editable.insert(j, "\n");
            j++;
            j2++;
        }
        int i3 = j2 + 1;
        if (j2 >= editable.length() || editable.charAt(j2) != '\n') {
            editable.insert(j2, "\n");
        }
        x99 x99Var = new x99();
        y99 y99Var = new y99(true, z, x99Var);
        x99Var.a = y99Var;
        y99Var.c = j;
        y99Var.d = j2;
        editable.setSpan(y99Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.setSpan(x99Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.insert(Utilities.j(j2, editable.length(), 0), "\ufeff");
        editable.delete(Utilities.j(j2, editable.length(), 0), Utilities.j(i3, editable.length(), 0));
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f(ow3 ow3Var, Layout layout, ArrayList arrayList, boolean[] zArr) {
        CharSequence charSequence;
        y99[] y99VarArr;
        boolean z;
        boolean z2;
        int lineStart;
        int i;
        boolean z3;
        int i2;
        ow3 ow3Var2 = ow3Var;
        if (layout != null) {
            CharSequence text = layout.getText();
            if (text != null && (text instanceof Spannable)) {
                Spannable spannable = (Spannable) text;
                if (arrayList != null) {
                    arrayList.clear();
                }
                boolean z4 = false;
                y99[] y99VarArr2 = (y99[]) spannable.getSpans(0, spannable.length(), y99.class);
                ArrayList arrayList2 = arrayList;
                int i3 = 0;
                while (i3 < y99VarArr2.length) {
                    y99 y99Var = y99VarArr2[i3];
                    boolean z5 = y99Var.n;
                    u99 u99Var = new u99(ow3Var2, layout, spannable, y99Var);
                    if (y99Var.a) {
                        int i4 = y99Var.c;
                        if (i4 == 0 || text.charAt(i4 - 1) == '\n') {
                            if (y99Var.d != text.length() && text.charAt(y99Var.d) != '\n') {
                                int i5 = y99Var.d;
                                while (i5 <= text.length() && i5 != text.length() && text.charAt(i5) != '\n') {
                                    i5++;
                                }
                                spannable.removeSpan(y99VarArr2[i3]);
                                spannable.removeSpan(y99VarArr2[i3].s);
                                spannable.setSpan(y99VarArr2[i3], y99Var.c, i5, 33);
                                spannable.setSpan(y99VarArr2[i3].s, y99Var.c, i5, 33);
                                u99Var = new u99(ow3Var2, layout, spannable, y99VarArr2[i3]);
                            }
                            boolean z6 = spannable instanceof SpannableStringBuilder;
                            y99 y99Var2 = u99Var.e;
                            if (z6) {
                                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) spannable;
                                int i6 = y99Var2.d - 1;
                                boolean z7 = (i6 < 0 || spannableStringBuilder.charAt(i6) != '\n') ? z4 : true;
                                if (u99Var.b()) {
                                    int i7 = y99Var2.d;
                                    if (i7 - 2 >= 0) {
                                        z = true;
                                        if (layout.getLineRight(layout.getLineForOffset(i7 - 1)) - bm.M(12.0f) > u99Var.d - (y99Var2.K != null ? (bm.M(23.66f) + r12.a) + (bm.M(3.333f) << 1) : bm.M(23.66f) + (bm.M(3.333f) << 1))) {
                                            z3 = true;
                                            if (z7 != z3) {
                                                int i8 = y99Var2.d;
                                                if (z7) {
                                                    i2 = i8 - 1;
                                                    spannableStringBuilder.delete(i8 - 1, i8);
                                                    charSequence = text;
                                                    y99VarArr = y99VarArr2;
                                                } else {
                                                    i2 = i8 + 2;
                                                    boolean z8 = (Selection.getSelectionStart(spannableStringBuilder) == y99Var2.d && Selection.getSelectionStart(spannableStringBuilder) == Selection.getSelectionEnd(spannableStringBuilder)) ? z : z4;
                                                    int i9 = y99Var2.d;
                                                    if (y99Var2.L == null) {
                                                        SpannableString spannableString = new SpannableString("\n");
                                                        y99Var2.L = spannableString;
                                                        charSequence = text;
                                                        y99VarArr = y99VarArr2;
                                                        spannableString.setSpan(new w99(), 0, y99Var2.L.length(), 33);
                                                    } else {
                                                        charSequence = text;
                                                        y99VarArr = y99VarArr2;
                                                    }
                                                    spannableStringBuilder.insert(i9, (CharSequence) y99Var2.L);
                                                    if (z8) {
                                                        int selectionStart = Selection.getSelectionStart(spannableStringBuilder);
                                                        int i10 = y99Var2.d;
                                                        if (selectionStart != i10) {
                                                            Selection.setSelection(spannableStringBuilder, i10, i10);
                                                        }
                                                    }
                                                }
                                                y99Var2.d = Math.min(i2, spannable.length());
                                                spannable.removeSpan(y99VarArr[i3]);
                                                spannable.removeSpan(y99VarArr[i3].s);
                                                spannable.setSpan(y99VarArr[i3], y99Var2.c, y99Var2.d, 33);
                                                spannable.setSpan(y99VarArr[i3].s, y99Var2.c, y99Var2.d, 33);
                                                if (zArr != null) {
                                                    zArr[0] = z;
                                                }
                                            } else {
                                                charSequence = text;
                                                y99VarArr = y99VarArr2;
                                            }
                                        }
                                        z3 = z4;
                                        if (z7 != z3) {
                                        }
                                    }
                                }
                                z = true;
                                z3 = z4;
                                if (z7 != z3) {
                                }
                            } else {
                                charSequence = text;
                                y99VarArr = y99VarArr2;
                                z = true;
                            }
                            tl tlVar = y99Var2.w;
                            if (tlVar != null) {
                                spannable.removeSpan(tlVar);
                            }
                            if (y99Var2.e && (lineStart = layout.getLineStart(Math.min(layout.getLineForOffset(y99Var2.c) + 3, layout.getLineCount()))) < (i = y99Var2.d)) {
                                tl tlVar2 = y99Var2.w;
                                if (tlVar2 == null) {
                                    tlVar2 = new tl(y99Var2);
                                    y99Var2.w = tlVar2;
                                }
                                spannable.setSpan(tlVar2, lineStart, i, 33);
                            }
                        } else {
                            spannable.removeSpan(y99VarArr2[i3]);
                            spannable.removeSpan(y99VarArr2[i3].s);
                            tl tlVar3 = y99VarArr2[i3].w;
                            if (tlVar3 != null) {
                                spannable.removeSpan(tlVar3);
                            }
                            charSequence = text;
                            y99VarArr = y99VarArr2;
                            z2 = z4;
                            i3++;
                            ow3Var2 = ow3Var;
                            z4 = z2;
                            text = charSequence;
                            y99VarArr2 = y99VarArr;
                        }
                    } else {
                        charSequence = text;
                        y99VarArr = y99VarArr2;
                        z = true;
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    if (y99VarArr[i3].n == z5 || zArr == null) {
                        z2 = false;
                    } else {
                        z2 = false;
                        zArr[0] = z;
                    }
                    arrayList2.add(u99Var);
                    i3++;
                    ow3Var2 = ow3Var;
                    z4 = z2;
                    text = charSequence;
                    y99VarArr2 = y99VarArr;
                }
                return arrayList2;
            }
            if (arrayList != null) {
                arrayList.clear();
            }
        } else if (arrayList != null) {
            arrayList.clear();
            return arrayList;
        }
        return arrayList;
    }

    public static ArrayList g(Layout layout, ArrayList arrayList) {
        if (layout != null) {
            CharSequence text = layout.getText();
            if (text != null && (text instanceof Spanned)) {
                Spanned spanned = (Spanned) text;
                if (arrayList != null) {
                    arrayList.clear();
                }
                for (y99 y99Var : (y99[]) spanned.getSpans(0, spanned.length(), y99.class)) {
                    boolean z = y99Var.n;
                    u99 u99Var = new u99(null, layout, spanned, y99Var);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(u99Var);
                }
                return arrayList;
            }
            if (arrayList != null) {
                arrayList.clear();
            }
        } else if (arrayList != null) {
            arrayList.clear();
            return arrayList;
        }
        return arrayList;
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z) {
        return bm.M(this.b ? 8.0f : 10.0f);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }
}
