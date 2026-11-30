// default package

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public abstract class vk2 {
    public static int c;
    public static final bp8 a = new bp8(new h22(13), new h22(14));
    public static final LinkedHashMap b = new LinkedHashMap(8, 0.75f, true);
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    public static void a(Spannable spannable, int i, int i2, l36 l36Var) {
        Object[] spans;
        Object[] spans2;
        if (i != i2) {
            boolean z = spannable instanceof pk2;
            if (z) {
                int i3 = pk2.b;
                spans = ((pk2) spannable).c(i, i2, ok2.class);
            } else {
                spans = spannable.getSpans(i, i2, ok2.class);
            }
            for (ok2 ok2Var : (ok2[]) spans) {
                d(spannable, i, i2, ok2Var);
                spannable.removeSpan(ok2Var);
            }
            if (z) {
                int i4 = pk2.b;
                spans2 = ((pk2) spannable).c(i, i2, tk2.class);
            } else {
                spans2 = spannable.getSpans(i, i2, tk2.class);
            }
            for (tk2 tk2Var : (tk2[]) spans2) {
                d(spannable, i, i2, tk2Var);
                spannable.removeSpan(tk2Var);
            }
            if (l36Var != null) {
                int[] b2 = l36Var.b();
                for (int i5 = 0; i5 < b2.length; i5 += 3) {
                    int i6 = b2[i5] + i;
                    int i7 = b2[i5 + 1] + i;
                    int i8 = b2[i5 + 2];
                    if (i6 >= i && i7 <= i2 && i6 < i7) {
                        int i9 = i8 & ep7.d4;
                        if (i9 != 0) {
                            spannable.setSpan(new ok2(i9), i6, i7, 33);
                        }
                        if ((i8 & 768) != 0) {
                            spannable.setSpan(new tk2(i8), i6, i7, 33);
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
        String b2 = bp8.b(str);
        if (b2.isEmpty() || charSequence.length() == 0) {
            return new SpannableString(charSequence);
        }
        String charSequence2 = charSequence.toString();
        nk2 nk2Var = new nk2(b2, charSequence2);
        boolean z = !(charSequence instanceof Spanned) && charSequence2.length() <= 65536;
        LinkedHashMap linkedHashMap = b;
        synchronized (linkedHashMap) {
            if (z) {
                SpannableString spannableString = (SpannableString) linkedHashMap.get(nk2Var);
                if (spannableString != null) {
                    return spannableString;
                }
            }
            pk2 pk2Var = new pk2(charSequence);
            if (z) {
                linkedHashMap.put(nk2Var, pk2Var);
                c += charSequence2.length();
                while (true) {
                    LinkedHashMap linkedHashMap2 = b;
                    if (linkedHashMap2.size() <= 8 && c <= 65536) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                    c -= ((nk2) entry.getKey()).b.length();
                    linkedHashMap2.remove(entry.getKey());
                }
            }
            c(pk2Var, 0, pk2Var.length(), b2);
            return pk2Var;
        }
    }

    public static void c(Spannable spannable, final int i, final int i2, String str) {
        uk2 uk2Var;
        ap8 ap8Var;
        if (spannable == null) {
            return;
        }
        if (i < 0 || i2 < i || i2 > spannable.length()) {
            throw new IndexOutOfBoundsException();
        }
        final rk2 rk2Var = new rk2(spannable.subSequence(i, i2).toString());
        final long j = (i << 32) | (i2 & 4294967295L);
        synchronized (d) {
            ArrayList arrayList = e;
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    uk2Var = new uk2(spannable);
                    arrayList.add(uk2Var);
                    break;
                }
                uk2Var = (uk2) it.next();
                Spannable spannable2 = (Spannable) uk2Var.a.get();
                if (spannable2 == null) {
                    it.remove();
                } else if (spannable2 == spannable) {
                    break;
                }
            }
            rk2 rk2Var2 = (rk2) uk2Var.b.put(Long.valueOf(j), rk2Var);
            if (rk2Var2 != null && (ap8Var = rk2Var2.b) != null) {
                ap8Var.a = null;
            }
        }
        final uk2 uk2Var2 = uk2Var;
        ap8 d2 = a.d(rk2Var.a, str, new yo8() { // from class: kk2
            @Override // yo8
            public final void g(rn4 rn4Var) {
                boolean z;
                uk2 uk2Var3 = uk2.this;
                long j2 = j;
                rk2 rk2Var3 = rk2Var;
                int i3 = i;
                int i4 = i2;
                synchronized (vk2.d) {
                    Spannable spannable3 = (Spannable) uk2Var3.a.get();
                    if (spannable3 == null || uk2Var3.b.get(Long.valueOf(j2)) != rk2Var3) {
                        return;
                    }
                    if (!(spannable3 instanceof pk2) || ((pk2) spannable3).a) {
                        z = false;
                    } else {
                        vk2.a(spannable3, i3, i4, (l36) rn4Var.b);
                        z = true;
                    }
                    gl.d3(new lk2(uk2Var3, j2, rk2Var3, i3, i4, z, rn4Var));
                }
            }
        });
        synchronized (d) {
            if (uk2Var2.b.get(Long.valueOf(j)) == rk2Var) {
                rk2Var.b = d2;
            } else {
                d2.a = null;
            }
        }
    }

    public static void d(Spannable spannable, int i, int i2, CharacterStyle characterStyle) {
        int spanStart;
        int spanEnd;
        if (spannable instanceof pk2) {
            pk2 pk2Var = (pk2) spannable;
            int i3 = pk2.b;
            spanStart = pk2Var.b(characterStyle);
            spanEnd = pk2Var.a(characterStyle);
        } else {
            spanStart = spannable.getSpanStart(characterStyle);
            spanEnd = spannable.getSpanEnd(characterStyle);
        }
        if (spanStart >= 0 && spanStart < i) {
            spannable.setSpan(characterStyle instanceof ok2 ? new ok2(((ok2) characterStyle).a) : new tk2(((tk2) characterStyle).b), spanStart, Math.min(i, spanEnd), 33);
        }
        if (spanEnd > i2) {
            spannable.setSpan(characterStyle instanceof ok2 ? new ok2(((ok2) characterStyle).a) : new tk2(((tk2) characterStyle).b), Math.max(i2, spanStart), spanEnd, 33);
        }
    }
}
