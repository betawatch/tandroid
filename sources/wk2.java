// default package

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public abstract class wk2 {
    public static int c;
    public static final jq8 a = new jq8(new h22(15), new h22(16));
    public static final LinkedHashMap b = new LinkedHashMap(8, 0.75f, true);
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    public static void a(Spannable spannable, int i, int i2, o46 o46Var) {
        Object[] spans;
        Object[] spans2;
        if (i != i2) {
            boolean z = spannable instanceof qk2;
            if (z) {
                int i3 = qk2.b;
                spans = ((qk2) spannable).c(i, i2, pk2.class);
            } else {
                spans = spannable.getSpans(i, i2, pk2.class);
            }
            for (pk2 pk2Var : (pk2[]) spans) {
                d(spannable, i, i2, pk2Var);
                spannable.removeSpan(pk2Var);
            }
            if (z) {
                int i4 = qk2.b;
                spans2 = ((qk2) spannable).c(i, i2, uk2.class);
            } else {
                spans2 = spannable.getSpans(i, i2, uk2.class);
            }
            for (uk2 uk2Var : (uk2[]) spans2) {
                d(spannable, i, i2, uk2Var);
                spannable.removeSpan(uk2Var);
            }
            if (o46Var != null) {
                int[] b2 = o46Var.b();
                for (int i5 = 0; i5 < b2.length; i5 += 3) {
                    int i6 = b2[i5] + i;
                    int i7 = b2[i5 + 1] + i;
                    int i8 = b2[i5 + 2];
                    if (i6 >= i && i7 <= i2 && i6 < i7) {
                        int i9 = i8 & lq7.d4;
                        if (i9 != 0) {
                            spannable.setSpan(new pk2(i9), i6, i7, 33);
                        }
                        if ((i8 & 768) != 0) {
                            spannable.setSpan(new uk2(i8), i6, i7, 33);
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
        String b2 = jq8.b(str);
        if (b2.isEmpty() || charSequence.length() == 0) {
            return new SpannableString(charSequence);
        }
        String charSequence2 = charSequence.toString();
        ok2 ok2Var = new ok2(b2, charSequence2);
        boolean z = !(charSequence instanceof Spanned) && charSequence2.length() <= 65536;
        LinkedHashMap linkedHashMap = b;
        synchronized (linkedHashMap) {
            if (z) {
                SpannableString spannableString = (SpannableString) linkedHashMap.get(ok2Var);
                if (spannableString != null) {
                    return spannableString;
                }
            }
            qk2 qk2Var = new qk2(charSequence);
            if (z) {
                linkedHashMap.put(ok2Var, qk2Var);
                c += charSequence2.length();
                while (true) {
                    LinkedHashMap linkedHashMap2 = b;
                    if (linkedHashMap2.size() <= 8 && c <= 65536) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                    c -= ((ok2) entry.getKey()).b.length();
                    linkedHashMap2.remove(entry.getKey());
                }
            }
            c(qk2Var, 0, qk2Var.length(), b2);
            return qk2Var;
        }
    }

    public static void c(Spannable spannable, final int i, final int i2, String str) {
        vk2 vk2Var;
        iq8 iq8Var;
        if (spannable == null) {
            return;
        }
        if (i < 0 || i2 < i || i2 > spannable.length()) {
            throw new IndexOutOfBoundsException();
        }
        final sk2 sk2Var = new sk2(spannable.subSequence(i, i2).toString());
        final long j = (i << 32) | (i2 & 4294967295L);
        synchronized (d) {
            ArrayList arrayList = e;
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    vk2Var = new vk2(spannable);
                    arrayList.add(vk2Var);
                    break;
                }
                vk2Var = (vk2) it.next();
                Spannable spannable2 = (Spannable) vk2Var.a.get();
                if (spannable2 == null) {
                    it.remove();
                } else if (spannable2 == spannable) {
                    break;
                }
            }
            sk2 sk2Var2 = (sk2) vk2Var.b.put(Long.valueOf(j), sk2Var);
            if (sk2Var2 != null && (iq8Var = sk2Var2.b) != null) {
                iq8Var.a = null;
            }
        }
        final vk2 vk2Var2 = vk2Var;
        iq8 d2 = a.d(sk2Var.a, str, new gq8() { // from class: lk2
            @Override // gq8
            public final void f(wn4 wn4Var) {
                boolean z;
                vk2 vk2Var3 = vk2.this;
                long j2 = j;
                sk2 sk2Var3 = sk2Var;
                int i3 = i;
                int i4 = i2;
                synchronized (wk2.d) {
                    Spannable spannable3 = (Spannable) vk2Var3.a.get();
                    if (spannable3 == null || vk2Var3.b.get(Long.valueOf(j2)) != sk2Var3) {
                        return;
                    }
                    if (!(spannable3 instanceof qk2) || ((qk2) spannable3).a) {
                        z = false;
                    } else {
                        wk2.a(spannable3, i3, i4, (o46) wn4Var.b);
                        z = true;
                    }
                    hl.d3(new mk2(vk2Var3, j2, sk2Var3, i3, i4, z, wn4Var));
                }
            }
        });
        synchronized (d) {
            if (vk2Var2.b.get(Long.valueOf(j)) == sk2Var) {
                sk2Var.b = d2;
            } else {
                d2.a = null;
            }
        }
    }

    public static void d(Spannable spannable, int i, int i2, CharacterStyle characterStyle) {
        int spanStart;
        int spanEnd;
        if (spannable instanceof qk2) {
            qk2 qk2Var = (qk2) spannable;
            int i3 = qk2.b;
            spanStart = qk2Var.b(characterStyle);
            spanEnd = qk2Var.a(characterStyle);
        } else {
            spanStart = spannable.getSpanStart(characterStyle);
            spanEnd = spannable.getSpanEnd(characterStyle);
        }
        if (spanStart >= 0 && spanStart < i) {
            spannable.setSpan(characterStyle instanceof pk2 ? new pk2(((pk2) characterStyle).a) : new uk2(((uk2) characterStyle).b), spanStart, Math.min(i, spanEnd), 33);
        }
        if (spanEnd > i2) {
            spannable.setSpan(characterStyle instanceof pk2 ? new pk2(((pk2) characterStyle).a) : new uk2(((uk2) characterStyle).b), Math.max(i2, spanStart), spanEnd, 33);
        }
    }
}
