// default package

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class xj2 {
    public static int c;
    public static final cp8 a = new cp8(new nw1(18), new nw1(19));
    public static final LinkedHashMap b = new LinkedHashMap(8, 0.75f, true);
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    public static void a(Spannable spannable, int i, int i2, s36 s36Var) {
        Object[] spans;
        Object[] spans2;
        if (i != i2) {
            boolean z = spannable instanceof rj2;
            if (z) {
                int i3 = rj2.b;
                spans = ((rj2) spannable).c(i, i2, qj2.class);
            } else {
                spans = spannable.getSpans(i, i2, qj2.class);
            }
            for (qj2 qj2Var : (qj2[]) spans) {
                d(spannable, i, i2, qj2Var);
                spannable.removeSpan(qj2Var);
            }
            if (z) {
                int i4 = rj2.b;
                spans2 = ((rj2) spannable).c(i, i2, vj2.class);
            } else {
                spans2 = spannable.getSpans(i, i2, vj2.class);
            }
            for (vj2 vj2Var : (vj2[]) spans2) {
                d(spannable, i, i2, vj2Var);
                spannable.removeSpan(vj2Var);
            }
            if (s36Var != null) {
                int[] b2 = s36Var.b();
                for (int i5 = 0; i5 < b2.length; i5 += 3) {
                    int i6 = b2[i5] + i;
                    int i7 = b2[i5 + 1] + i;
                    int i8 = b2[i5 + 2];
                    if (i6 >= i && i7 <= i2 && i6 < i7) {
                        int i9 = i8 & jq7.d4;
                        if (i9 != 0) {
                            spannable.setSpan(new qj2(i9), i6, i7, 33);
                        }
                        if ((i8 & 768) != 0) {
                            spannable.setSpan(new vj2(i8), i6, i7, 33);
                        }
                    }
                }
            }
        }
    }

    public static SpannableString b(CharSequence charSequence, String str) {
        if (charSequence == null) {
            charSequence = "";
        }
        String b2 = cp8.b(str);
        if (b2.isEmpty() || charSequence.length() == 0) {
            return new SpannableString(charSequence);
        }
        String charSequence2 = charSequence.toString();
        pj2 pj2Var = new pj2(b2, charSequence2);
        boolean z = !(charSequence instanceof Spanned) && charSequence2.length() <= 65536;
        LinkedHashMap linkedHashMap = b;
        synchronized (linkedHashMap) {
            if (z) {
                SpannableString spannableString = (SpannableString) linkedHashMap.get(pj2Var);
                if (spannableString != null) {
                    return spannableString;
                }
            }
            rj2 rj2Var = new rj2(charSequence);
            if (z) {
                linkedHashMap.put(pj2Var, rj2Var);
                c += charSequence2.length();
                while (true) {
                    LinkedHashMap linkedHashMap2 = b;
                    if (linkedHashMap2.size() <= 8 && c <= 65536) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                    c -= ((pj2) entry.getKey()).b.length();
                    linkedHashMap2.remove(entry.getKey());
                }
            }
            c(rj2Var, 0, rj2Var.length(), b2);
            return rj2Var;
        }
    }

    public static void c(Spannable spannable, final int i, final int i2, String str) {
        wj2 wj2Var;
        bp8 bp8Var;
        if (spannable == null) {
            return;
        }
        if (i < 0 || i2 < i || i2 > spannable.length()) {
            throw new IndexOutOfBoundsException();
        }
        final tj2 tj2Var = new tj2(spannable.subSequence(i, i2).toString());
        final long j = (i << 32) | (i2 & 4294967295L);
        synchronized (d) {
            ArrayList arrayList = e;
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    wj2Var = new wj2(spannable);
                    arrayList.add(wj2Var);
                    break;
                }
                wj2Var = (wj2) it.next();
                Spannable spannable2 = (Spannable) wj2Var.a.get();
                if (spannable2 == null) {
                    it.remove();
                } else if (spannable2 == spannable) {
                    break;
                }
            }
            tj2 tj2Var2 = (tj2) wj2Var.b.put(Long.valueOf(j), tj2Var);
            if (tj2Var2 != null && (bp8Var = tj2Var2.b) != null) {
                bp8Var.a = null;
            }
        }
        final wj2 wj2Var2 = wj2Var;
        bp8 e2 = a.e(tj2Var.a, str, new zo8() { // from class: nj2
            @Override // zo8
            public final void a(u38 u38Var) {
                boolean z;
                wj2 wj2Var3 = wj2.this;
                long j2 = j;
                tj2 tj2Var3 = tj2Var;
                int i3 = i;
                int i4 = i2;
                synchronized (xj2.d) {
                    Spannable spannable3 = (Spannable) wj2Var3.a.get();
                    if (spannable3 == null || wj2Var3.b.get(Long.valueOf(j2)) != tj2Var3) {
                        return;
                    }
                    if (!(spannable3 instanceof rj2) || ((rj2) spannable3).a) {
                        z = false;
                    } else {
                        xj2.a(spannable3, i3, i4, (s36) u38Var.b);
                        z = true;
                    }
                    pm.h3(new dr6(wj2Var3, j2, tj2Var3, i3, i4, z, u38Var));
                }
            }
        });
        synchronized (d) {
            if (wj2Var2.b.get(Long.valueOf(j)) == tj2Var) {
                tj2Var.b = e2;
            } else {
                e2.a = null;
            }
        }
    }

    public static void d(Spannable spannable, int i, int i2, CharacterStyle characterStyle) {
        int spanStart;
        int spanEnd;
        if (spannable instanceof rj2) {
            rj2 rj2Var = (rj2) spannable;
            int i3 = rj2.b;
            spanStart = rj2Var.b(characterStyle);
            spanEnd = rj2Var.a(characterStyle);
        } else {
            spanStart = spannable.getSpanStart(characterStyle);
            spanEnd = spannable.getSpanEnd(characterStyle);
        }
        if (spanStart >= 0 && spanStart < i) {
            spannable.setSpan(characterStyle instanceof qj2 ? new qj2(((qj2) characterStyle).a) : new vj2(((vj2) characterStyle).b), spanStart, Math.min(i, spanEnd), 33);
        }
        if (spanEnd > i2) {
            spannable.setSpan(characterStyle instanceof qj2 ? new qj2(((qj2) characterStyle).a) : new vj2(((vj2) characterStyle).b), Math.max(i2, spanStart), spanEnd, 33);
        }
    }
}
