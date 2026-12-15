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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wa9 implements LeadingMarginSpan {
    public final float[] E;
    private final Path F;
    public final Paint G;
    public final float[] H;
    private final Path I;
    public int J;
    public zf4 K;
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
    public final va9 s;
    public tl w;
    public final Drawable x;
    public final Paint y;

    public wa9(boolean z, boolean z2, va9 va9Var) {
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
        this.s = va9Var;
        this.e = z2;
        this.x = o40.e(a.b, R.drawable.mini_quote);
        paint2.setColor(this.J);
        paint.setColor(hp2.o(this.J, 30));
    }

    public static void c(SpannableStringBuilder spannableStringBuilder) {
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        va9[] va9VarArr = (va9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), va9.class);
        int i = 0;
        while (true) {
            if (i >= va9VarArr.length) {
                break;
            }
            va9 va9Var = va9VarArr[i];
            int spanStart = spannableStringBuilder.getSpanStart(va9Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(va9Var);
            treeSet.add(Integer.valueOf(spanStart));
            hashMap.put(Integer.valueOf(spanStart), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanStart)) ? ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue() : 0) | (va9Var.a.e ? 16 : 1)));
            treeSet.add(Integer.valueOf(spanEnd));
            hashMap.put(Integer.valueOf(spanEnd), Integer.valueOf((hashMap.containsKey(Integer.valueOf(spanEnd)) ? ((Integer) hashMap.get(Integer.valueOf(spanEnd))).intValue() : 0) | 2));
            spannableStringBuilder.removeSpan(va9Var);
            spannableStringBuilder.removeSpan(va9Var.a);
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
        wa9[] wa9VarArr = (wa9[]) spannable.getSpans(i, i2, wa9.class);
        if (wa9VarArr == null || wa9VarArr.length <= 0) {
            int j = Utilities.j(i, spannable.length(), 0);
            int j2 = Utilities.j(i2, spannable.length(), 0);
            va9 va9Var = new va9();
            wa9 wa9Var = new wa9(false, z, va9Var);
            va9Var.a = wa9Var;
            wa9Var.c = j;
            wa9Var.d = j2;
            spannable.setSpan(va9Var, j, j2, 33);
            spannable.setSpan(wa9Var, j, j2, 33);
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
        va9 va9Var = new va9();
        wa9 wa9Var = new wa9(true, z, va9Var);
        va9Var.a = wa9Var;
        wa9Var.c = j;
        wa9Var.d = j2;
        editable.setSpan(wa9Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.setSpan(va9Var, Utilities.j(j, editable.length(), 0), Utilities.j(j2, editable.length(), 0), 33);
        editable.insert(Utilities.j(j2, editable.length(), 0), "\ufeff");
        editable.delete(Utilities.j(j2, editable.length(), 0), Utilities.j(i3, editable.length(), 0));
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f(cx3 cx3Var, Layout layout, ArrayList arrayList, boolean[] zArr) {
        CharSequence charSequence;
        wa9[] wa9VarArr;
        boolean z;
        boolean z2;
        int lineStart;
        int i;
        boolean z3;
        int i2;
        cx3 cx3Var2 = cx3Var;
        if (layout != null) {
            CharSequence text = layout.getText();
            if (text != null && (text instanceof Spannable)) {
                Spannable spannable = (Spannable) text;
                if (arrayList != null) {
                    arrayList.clear();
                }
                boolean z4 = false;
                wa9[] wa9VarArr2 = (wa9[]) spannable.getSpans(0, spannable.length(), wa9.class);
                ArrayList arrayList2 = arrayList;
                int i3 = 0;
                while (i3 < wa9VarArr2.length) {
                    wa9 wa9Var = wa9VarArr2[i3];
                    boolean z5 = wa9Var.n;
                    sa9 sa9Var = new sa9(cx3Var2, layout, spannable, wa9Var);
                    if (wa9Var.a) {
                        int i4 = wa9Var.c;
                        if (i4 == 0 || text.charAt(i4 - 1) == '\n') {
                            if (wa9Var.d != text.length() && text.charAt(wa9Var.d) != '\n') {
                                int i5 = wa9Var.d;
                                while (i5 <= text.length() && i5 != text.length() && text.charAt(i5) != '\n') {
                                    i5++;
                                }
                                spannable.removeSpan(wa9VarArr2[i3]);
                                spannable.removeSpan(wa9VarArr2[i3].s);
                                spannable.setSpan(wa9VarArr2[i3], wa9Var.c, i5, 33);
                                spannable.setSpan(wa9VarArr2[i3].s, wa9Var.c, i5, 33);
                                sa9Var = new sa9(cx3Var2, layout, spannable, wa9VarArr2[i3]);
                            }
                            boolean z6 = spannable instanceof SpannableStringBuilder;
                            wa9 wa9Var2 = sa9Var.e;
                            if (z6) {
                                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) spannable;
                                int i6 = wa9Var2.d - 1;
                                boolean z7 = (i6 < 0 || spannableStringBuilder.charAt(i6) != '\n') ? z4 : true;
                                if (sa9Var.b()) {
                                    int i7 = wa9Var2.d;
                                    if (i7 - 2 >= 0) {
                                        z = true;
                                        if (layout.getLineRight(layout.getLineForOffset(i7 - 1)) - bm.M(12.0f) > sa9Var.d - (wa9Var2.K != null ? (bm.M(23.66f) + r12.a) + (bm.M(3.333f) << 1) : bm.M(23.66f) + (bm.M(3.333f) << 1))) {
                                            z3 = true;
                                            if (z7 != z3) {
                                                int i8 = wa9Var2.d;
                                                if (z7) {
                                                    i2 = i8 - 1;
                                                    spannableStringBuilder.delete(i8 - 1, i8);
                                                    charSequence = text;
                                                    wa9VarArr = wa9VarArr2;
                                                } else {
                                                    i2 = i8 + 2;
                                                    boolean z8 = (Selection.getSelectionStart(spannableStringBuilder) == wa9Var2.d && Selection.getSelectionStart(spannableStringBuilder) == Selection.getSelectionEnd(spannableStringBuilder)) ? z : z4;
                                                    int i9 = wa9Var2.d;
                                                    if (wa9Var2.L == null) {
                                                        SpannableString spannableString = new SpannableString("\n");
                                                        wa9Var2.L = spannableString;
                                                        charSequence = text;
                                                        wa9VarArr = wa9VarArr2;
                                                        spannableString.setSpan(new ua9(), 0, wa9Var2.L.length(), 33);
                                                    } else {
                                                        charSequence = text;
                                                        wa9VarArr = wa9VarArr2;
                                                    }
                                                    spannableStringBuilder.insert(i9, (CharSequence) wa9Var2.L);
                                                    if (z8) {
                                                        int selectionStart = Selection.getSelectionStart(spannableStringBuilder);
                                                        int i10 = wa9Var2.d;
                                                        if (selectionStart != i10) {
                                                            Selection.setSelection(spannableStringBuilder, i10, i10);
                                                        }
                                                    }
                                                }
                                                wa9Var2.d = Math.min(i2, spannable.length());
                                                spannable.removeSpan(wa9VarArr[i3]);
                                                spannable.removeSpan(wa9VarArr[i3].s);
                                                spannable.setSpan(wa9VarArr[i3], wa9Var2.c, wa9Var2.d, 33);
                                                spannable.setSpan(wa9VarArr[i3].s, wa9Var2.c, wa9Var2.d, 33);
                                                if (zArr != null) {
                                                    zArr[0] = z;
                                                }
                                            } else {
                                                charSequence = text;
                                                wa9VarArr = wa9VarArr2;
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
                                wa9VarArr = wa9VarArr2;
                                z = true;
                            }
                            tl tlVar = wa9Var2.w;
                            if (tlVar != null) {
                                spannable.removeSpan(tlVar);
                            }
                            if (wa9Var2.e && (lineStart = layout.getLineStart(Math.min(layout.getLineForOffset(wa9Var2.c) + 3, layout.getLineCount()))) < (i = wa9Var2.d)) {
                                tl tlVar2 = wa9Var2.w;
                                if (tlVar2 == null) {
                                    tlVar2 = new tl(wa9Var2);
                                    wa9Var2.w = tlVar2;
                                }
                                spannable.setSpan(tlVar2, lineStart, i, 33);
                            }
                        } else {
                            spannable.removeSpan(wa9VarArr2[i3]);
                            spannable.removeSpan(wa9VarArr2[i3].s);
                            tl tlVar3 = wa9VarArr2[i3].w;
                            if (tlVar3 != null) {
                                spannable.removeSpan(tlVar3);
                            }
                            charSequence = text;
                            wa9VarArr = wa9VarArr2;
                            z2 = z4;
                            i3++;
                            cx3Var2 = cx3Var;
                            z4 = z2;
                            text = charSequence;
                            wa9VarArr2 = wa9VarArr;
                        }
                    } else {
                        charSequence = text;
                        wa9VarArr = wa9VarArr2;
                        z = true;
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    if (wa9VarArr[i3].n == z5 || zArr == null) {
                        z2 = false;
                    } else {
                        z2 = false;
                        zArr[0] = z;
                    }
                    arrayList2.add(sa9Var);
                    i3++;
                    cx3Var2 = cx3Var;
                    z4 = z2;
                    text = charSequence;
                    wa9VarArr2 = wa9VarArr;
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
                for (wa9 wa9Var : (wa9[]) spanned.getSpans(0, spanned.length(), wa9.class)) {
                    boolean z = wa9Var.n;
                    sa9 sa9Var = new sa9(null, layout, spanned, wa9Var);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(sa9Var);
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
