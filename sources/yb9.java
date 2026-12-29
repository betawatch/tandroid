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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yb9 implements LeadingMarginSpan {
    public final float[] H;
    private final Path I;
    public final Paint J;
    public final float[] K;
    private final Path L;
    public int M;
    public rg4 N;
    public SpannableString O;
    public final boolean a;
    public boolean b = true;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final xb9 s;
    public fm w;
    public final Drawable x;
    public final Paint y;

    public yb9(boolean z, boolean z2, xb9 xb9Var) {
        Paint paint = new Paint(1);
        this.y = paint;
        this.H = new float[8];
        this.I = new Path();
        Paint paint2 = new Paint(1);
        this.J = paint2;
        this.K = new float[8];
        this.L = new Path();
        this.M = -1;
        this.a = z;
        this.s = xb9Var;
        this.e = z2;
        this.x = h50.e(a.b, R.drawable.mini_quote);
        paint2.setColor(this.M);
        paint.setColor(so2.p(this.M, 30));
    }

    public static void c(SpannableStringBuilder spannableStringBuilder) {
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        xb9[] xb9VarArr = (xb9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xb9.class);
        int i = 0;
        while (true) {
            if (i >= xb9VarArr.length) {
                break;
            }
            xb9 xb9Var = xb9VarArr[i];
            int spanStart = spannableStringBuilder.getSpanStart(xb9Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(xb9Var);
            treeSet.add(Integer.valueOf(spanStart));
            hashMap.put(Integer.valueOf(spanStart), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue() : 0) | (xb9Var.a.e ? 16 : 1)));
            treeSet.add(Integer.valueOf(spanEnd));
            hashMap.put(Integer.valueOf(spanEnd), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanEnd)) ? ((Integer) hashMap.get(Integer.valueOf(spanEnd))).intValue() : 0) | 2));
            spannableStringBuilder.removeSpan(xb9Var);
            spannableStringBuilder.removeSpan(xb9Var.a);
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
        yb9[] yb9VarArr = (yb9[]) spannable.getSpans(i, i2, yb9.class);
        if (yb9VarArr == null || yb9VarArr.length <= 0) {
            int j = Utilities.j(i, spannable.length(), 0);
            int j2 = Utilities.j(i2, spannable.length(), 0);
            xb9 xb9Var = new xb9();
            yb9 yb9Var = new yb9(false, z, xb9Var);
            xb9Var.a = yb9Var;
            yb9Var.c = j;
            yb9Var.d = j2;
            spannable.setSpan(xb9Var, j, j2, 33);
            spannable.setSpan(yb9Var, j, j2, 33);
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
        xb9 xb9Var = new xb9();
        yb9 yb9Var = new yb9(true, z, xb9Var);
        xb9Var.a = yb9Var;
        yb9Var.c = j;
        yb9Var.d = j2;
        editable.setSpan(yb9Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.setSpan(xb9Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.insert(Utilities.j(j2, editable.length(), 0), "\ufeff");
        editable.delete(Utilities.j(j2, editable.length(), 0), Utilities.j(i3, editable.length(), 0));
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f(sx3 sx3Var, Layout layout, ArrayList arrayList, boolean[] zArr) {
        CharSequence charSequence;
        yb9[] yb9VarArr;
        boolean z;
        boolean z2;
        int lineStart;
        int i;
        boolean z3;
        int i2;
        sx3 sx3Var2 = sx3Var;
        if (layout != null) {
            CharSequence text = layout.getText();
            if (text != null && (text instanceof Spannable)) {
                Spannable spannable = (Spannable) text;
                if (arrayList != null) {
                    arrayList.clear();
                }
                boolean z4 = false;
                yb9[] yb9VarArr2 = (yb9[]) spannable.getSpans(0, spannable.length(), yb9.class);
                ArrayList arrayList2 = arrayList;
                int i3 = 0;
                while (i3 < yb9VarArr2.length) {
                    yb9 yb9Var = yb9VarArr2[i3];
                    boolean z5 = yb9Var.n;
                    ub9 ub9Var = new ub9(sx3Var2, layout, spannable, yb9Var);
                    if (yb9Var.a) {
                        int i4 = yb9Var.c;
                        if (i4 == 0 || text.charAt(i4 - 1) == '\n') {
                            if (yb9Var.d != text.length() && text.charAt(yb9Var.d) != '\n') {
                                int i5 = yb9Var.d;
                                while (i5 <= text.length() && i5 != text.length() && text.charAt(i5) != '\n') {
                                    i5++;
                                }
                                spannable.removeSpan(yb9VarArr2[i3]);
                                spannable.removeSpan(yb9VarArr2[i3].s);
                                spannable.setSpan(yb9VarArr2[i3], yb9Var.c, i5, 33);
                                spannable.setSpan(yb9VarArr2[i3].s, yb9Var.c, i5, 33);
                                ub9Var = new ub9(sx3Var2, layout, spannable, yb9VarArr2[i3]);
                            }
                            boolean z6 = spannable instanceof SpannableStringBuilder;
                            yb9 yb9Var2 = ub9Var.e;
                            if (z6) {
                                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) spannable;
                                int i6 = yb9Var2.d - 1;
                                boolean z7 = (i6 < 0 || spannableStringBuilder.charAt(i6) != '\n') ? z4 : true;
                                if (ub9Var.b()) {
                                    int i7 = yb9Var2.d;
                                    if (i7 - 2 >= 0) {
                                        z = true;
                                        if (layout.getLineRight(layout.getLineForOffset(i7 - 1)) - nm.M(12.0f) > ub9Var.d - (yb9Var2.N != null ? (nm.M(23.66f) + r12.a) + (nm.M(3.333f) << 1) : nm.M(23.66f) + (nm.M(3.333f) << 1))) {
                                            z3 = true;
                                            if (z7 != z3) {
                                                int i8 = yb9Var2.d;
                                                if (z7) {
                                                    i2 = i8 - 1;
                                                    spannableStringBuilder.delete(i8 - 1, i8);
                                                    charSequence = text;
                                                    yb9VarArr = yb9VarArr2;
                                                } else {
                                                    i2 = i8 + 2;
                                                    boolean z8 = (Selection.getSelectionStart(spannableStringBuilder) == yb9Var2.d && Selection.getSelectionStart(spannableStringBuilder) == Selection.getSelectionEnd(spannableStringBuilder)) ? z : z4;
                                                    int i9 = yb9Var2.d;
                                                    if (yb9Var2.O == null) {
                                                        SpannableString spannableString = new SpannableString("\n");
                                                        yb9Var2.O = spannableString;
                                                        charSequence = text;
                                                        yb9VarArr = yb9VarArr2;
                                                        spannableString.setSpan(new wb9(), 0, yb9Var2.O.length(), 33);
                                                    } else {
                                                        charSequence = text;
                                                        yb9VarArr = yb9VarArr2;
                                                    }
                                                    spannableStringBuilder.insert(i9, (CharSequence) yb9Var2.O);
                                                    if (z8) {
                                                        int selectionStart = Selection.getSelectionStart(spannableStringBuilder);
                                                        int i10 = yb9Var2.d;
                                                        if (selectionStart != i10) {
                                                            Selection.setSelection(spannableStringBuilder, i10, i10);
                                                        }
                                                    }
                                                }
                                                yb9Var2.d = Math.min(i2, spannable.length());
                                                spannable.removeSpan(yb9VarArr[i3]);
                                                spannable.removeSpan(yb9VarArr[i3].s);
                                                spannable.setSpan(yb9VarArr[i3], yb9Var2.c, yb9Var2.d, 33);
                                                spannable.setSpan(yb9VarArr[i3].s, yb9Var2.c, yb9Var2.d, 33);
                                                if (zArr != null) {
                                                    zArr[0] = z;
                                                }
                                            } else {
                                                charSequence = text;
                                                yb9VarArr = yb9VarArr2;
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
                                yb9VarArr = yb9VarArr2;
                                z = true;
                            }
                            fm fmVar = yb9Var2.w;
                            if (fmVar != null) {
                                spannable.removeSpan(fmVar);
                            }
                            if (yb9Var2.e && (lineStart = layout.getLineStart(Math.min(layout.getLineForOffset(yb9Var2.c) + 3, layout.getLineCount()))) < (i = yb9Var2.d)) {
                                fm fmVar2 = yb9Var2.w;
                                if (fmVar2 == null) {
                                    fmVar2 = new fm(yb9Var2);
                                    yb9Var2.w = fmVar2;
                                }
                                spannable.setSpan(fmVar2, lineStart, i, 33);
                            }
                        } else {
                            spannable.removeSpan(yb9VarArr2[i3]);
                            spannable.removeSpan(yb9VarArr2[i3].s);
                            fm fmVar3 = yb9VarArr2[i3].w;
                            if (fmVar3 != null) {
                                spannable.removeSpan(fmVar3);
                            }
                            charSequence = text;
                            yb9VarArr = yb9VarArr2;
                            z2 = z4;
                            i3++;
                            sx3Var2 = sx3Var;
                            z4 = z2;
                            text = charSequence;
                            yb9VarArr2 = yb9VarArr;
                        }
                    } else {
                        charSequence = text;
                        yb9VarArr = yb9VarArr2;
                        z = true;
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    if (yb9VarArr[i3].n == z5 || zArr == null) {
                        z2 = false;
                    } else {
                        z2 = false;
                        zArr[0] = z;
                    }
                    arrayList2.add(ub9Var);
                    i3++;
                    sx3Var2 = sx3Var;
                    z4 = z2;
                    text = charSequence;
                    yb9VarArr2 = yb9VarArr;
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
                for (yb9 yb9Var : (yb9[]) spanned.getSpans(0, spanned.length(), yb9.class)) {
                    boolean z = yb9Var.n;
                    ub9 ub9Var = new ub9(null, layout, spanned, yb9Var);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(ub9Var);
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
        return nm.M(this.b ? 8.0f : 10.0f);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }
}
