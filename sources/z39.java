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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class z39 implements LeadingMarginSpan {
    public final float[] E;
    private final Path F;
    public final Paint G;
    public final float[] H;
    private final Path I;
    public int J;
    public vc4 K;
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
    public final y39 s;
    public yk w;
    public final Drawable x;
    public final Paint y;

    public z39(boolean z, boolean z2, y39 y39Var) {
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
        this.s = y39Var;
        this.e = z2;
        this.x = b00.e(a.b, R.drawable.mini_quote);
        paint2.setColor(this.J);
        paint.setColor(en2.o(this.J, 30));
    }

    public static void c(SpannableStringBuilder spannableStringBuilder) {
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        y39[] y39VarArr = (y39[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), y39.class);
        int i = 0;
        while (true) {
            if (i >= y39VarArr.length) {
                break;
            }
            y39 y39Var = y39VarArr[i];
            int spanStart = spannableStringBuilder.getSpanStart(y39Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(y39Var);
            treeSet.add(Integer.valueOf(spanStart));
            hashMap.put(Integer.valueOf(spanStart), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue() : 0) | (y39Var.a.e ? 16 : 1)));
            treeSet.add(Integer.valueOf(spanEnd));
            hashMap.put(Integer.valueOf(spanEnd), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanEnd)) ? ((Integer) hashMap.get(Integer.valueOf(spanEnd))).intValue() : 0) | 2));
            spannableStringBuilder.removeSpan(y39Var);
            spannableStringBuilder.removeSpan(y39Var.a);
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
        z39[] z39VarArr = (z39[]) spannable.getSpans(i, i2, z39.class);
        if (z39VarArr == null || z39VarArr.length <= 0) {
            int j = Utilities.j(i, spannable.length(), 0);
            int j2 = Utilities.j(i2, spannable.length(), 0);
            y39 y39Var = new y39();
            z39 z39Var = new z39(false, z, y39Var);
            y39Var.a = z39Var;
            z39Var.c = j;
            z39Var.d = j2;
            spannable.setSpan(y39Var, j, j2, 33);
            spannable.setSpan(z39Var, j, j2, 33);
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
        y39 y39Var = new y39();
        z39 z39Var = new z39(true, z, y39Var);
        y39Var.a = z39Var;
        z39Var.c = j;
        z39Var.d = j2;
        editable.setSpan(z39Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.setSpan(y39Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.insert(Utilities.j(j2, editable.length(), 0), "\ufeff");
        editable.delete(Utilities.j(j2, editable.length(), 0), Utilities.j(i3, editable.length(), 0));
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f(lu3 lu3Var, Layout layout, ArrayList arrayList, boolean[] zArr) {
        CharSequence charSequence;
        z39[] z39VarArr;
        boolean z;
        boolean z2;
        int lineStart;
        int i;
        boolean z3;
        int i2;
        lu3 lu3Var2 = lu3Var;
        if (layout != null) {
            CharSequence text = layout.getText();
            if (text != null && (text instanceof Spannable)) {
                Spannable spannable = (Spannable) text;
                if (arrayList != null) {
                    arrayList.clear();
                }
                boolean z4 = false;
                z39[] z39VarArr2 = (z39[]) spannable.getSpans(0, spannable.length(), z39.class);
                ArrayList arrayList2 = arrayList;
                int i3 = 0;
                while (i3 < z39VarArr2.length) {
                    z39 z39Var = z39VarArr2[i3];
                    boolean z5 = z39Var.n;
                    v39 v39Var = new v39(lu3Var2, layout, spannable, z39Var);
                    if (z39Var.a) {
                        int i4 = z39Var.c;
                        if (i4 == 0 || text.charAt(i4 - 1) == '\n') {
                            if (z39Var.d != text.length() && text.charAt(z39Var.d) != '\n') {
                                int i5 = z39Var.d;
                                while (i5 <= text.length() && i5 != text.length() && text.charAt(i5) != '\n') {
                                    i5++;
                                }
                                spannable.removeSpan(z39VarArr2[i3]);
                                spannable.removeSpan(z39VarArr2[i3].s);
                                spannable.setSpan(z39VarArr2[i3], z39Var.c, i5, 33);
                                spannable.setSpan(z39VarArr2[i3].s, z39Var.c, i5, 33);
                                v39Var = new v39(lu3Var2, layout, spannable, z39VarArr2[i3]);
                            }
                            boolean z6 = spannable instanceof SpannableStringBuilder;
                            z39 z39Var2 = v39Var.e;
                            if (z6) {
                                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) spannable;
                                int i6 = z39Var2.d - 1;
                                boolean z7 = (i6 < 0 || spannableStringBuilder.charAt(i6) != '\n') ? z4 : true;
                                if (v39Var.b()) {
                                    int i7 = z39Var2.d;
                                    if (i7 - 2 >= 0) {
                                        z = true;
                                        if (layout.getLineRight(layout.getLineForOffset(i7 - 1)) - gl.M(12.0f) > v39Var.d - (z39Var2.K != null ? (gl.M(23.66f) + r12.a) + (gl.M(3.333f) << 1) : gl.M(23.66f) + (gl.M(3.333f) << 1))) {
                                            z3 = true;
                                            if (z7 != z3) {
                                                int i8 = z39Var2.d;
                                                if (z7) {
                                                    i2 = i8 - 1;
                                                    spannableStringBuilder.delete(i8 - 1, i8);
                                                    charSequence = text;
                                                    z39VarArr = z39VarArr2;
                                                } else {
                                                    i2 = i8 + 2;
                                                    boolean z8 = (Selection.getSelectionStart(spannableStringBuilder) == z39Var2.d && Selection.getSelectionStart(spannableStringBuilder) == Selection.getSelectionEnd(spannableStringBuilder)) ? z : z4;
                                                    int i9 = z39Var2.d;
                                                    if (z39Var2.L == null) {
                                                        SpannableString spannableString = new SpannableString("\n");
                                                        z39Var2.L = spannableString;
                                                        charSequence = text;
                                                        z39VarArr = z39VarArr2;
                                                        spannableString.setSpan(new x39(), 0, z39Var2.L.length(), 33);
                                                    } else {
                                                        charSequence = text;
                                                        z39VarArr = z39VarArr2;
                                                    }
                                                    spannableStringBuilder.insert(i9, (CharSequence) z39Var2.L);
                                                    if (z8) {
                                                        int selectionStart = Selection.getSelectionStart(spannableStringBuilder);
                                                        int i10 = z39Var2.d;
                                                        if (selectionStart != i10) {
                                                            Selection.setSelection(spannableStringBuilder, i10, i10);
                                                        }
                                                    }
                                                }
                                                z39Var2.d = Math.min(i2, spannable.length());
                                                spannable.removeSpan(z39VarArr[i3]);
                                                spannable.removeSpan(z39VarArr[i3].s);
                                                spannable.setSpan(z39VarArr[i3], z39Var2.c, z39Var2.d, 33);
                                                spannable.setSpan(z39VarArr[i3].s, z39Var2.c, z39Var2.d, 33);
                                                if (zArr != null) {
                                                    zArr[0] = z;
                                                }
                                            } else {
                                                charSequence = text;
                                                z39VarArr = z39VarArr2;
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
                                z39VarArr = z39VarArr2;
                                z = true;
                            }
                            yk ykVar = z39Var2.w;
                            if (ykVar != null) {
                                spannable.removeSpan(ykVar);
                            }
                            if (z39Var2.e && (lineStart = layout.getLineStart(Math.min(layout.getLineForOffset(z39Var2.c) + 3, layout.getLineCount()))) < (i = z39Var2.d)) {
                                yk ykVar2 = z39Var2.w;
                                if (ykVar2 == null) {
                                    ykVar2 = new yk(z39Var2);
                                    z39Var2.w = ykVar2;
                                }
                                spannable.setSpan(ykVar2, lineStart, i, 33);
                            }
                        } else {
                            spannable.removeSpan(z39VarArr2[i3]);
                            spannable.removeSpan(z39VarArr2[i3].s);
                            yk ykVar3 = z39VarArr2[i3].w;
                            if (ykVar3 != null) {
                                spannable.removeSpan(ykVar3);
                            }
                            charSequence = text;
                            z39VarArr = z39VarArr2;
                            z2 = z4;
                            i3++;
                            lu3Var2 = lu3Var;
                            z4 = z2;
                            text = charSequence;
                            z39VarArr2 = z39VarArr;
                        }
                    } else {
                        charSequence = text;
                        z39VarArr = z39VarArr2;
                        z = true;
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    if (z39VarArr[i3].n == z5 || zArr == null) {
                        z2 = false;
                    } else {
                        z2 = false;
                        zArr[0] = z;
                    }
                    arrayList2.add(v39Var);
                    i3++;
                    lu3Var2 = lu3Var;
                    z4 = z2;
                    text = charSequence;
                    z39VarArr2 = z39VarArr;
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
                for (z39 z39Var : (z39[]) spanned.getSpans(0, spanned.length(), z39.class)) {
                    boolean z = z39Var.n;
                    v39 v39Var = new v39(null, layout, spanned, z39Var);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(v39Var);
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
        return gl.M(this.b ? 8.0f : 10.0f);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }
}
