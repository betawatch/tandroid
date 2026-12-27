// default package

import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xy6 {
    public static final Set e = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("a", "abbr", "acronym", "b", "bdo", "big", "br", "button", "cite", "code", "dfn", "em", "i", "img", "input", "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", "span", "strong", "sub", "sup", "textarea", "time", "tt", "var")));
    public static final Set f = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("area", "base", "br", "col", "embed", "hr", "img", "input", "keygen", "link", "meta", "param", "source", "track", "wbr")));
    public static final Set g = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("address", "article", "aside", "blockquote", "canvas", "dd", "div", "dl", "dt", "fieldset", "figcaption", "figure", "footer", "form", "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", "li", "main", "nav", "noscript", "ol", "output", "p", "pre", "section", "table", "tfoot", "ul", MediaStreamTrack.VIDEO_TRACK_KIND)));
    public final ArrayList a = new ArrayList(0);
    public ju5 b = new ju5("", 0, Collections.EMPTY_MAP, null);
    public boolean c;
    public boolean d;

    public xy6(ceh cehVar, vqh vqhVar) {
    }

    public static Map a(yxd yxdVar) {
        u00 u00Var = yxdVar.m;
        int i = u00Var.a;
        if (i <= 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap hashMap = new HashMap(i);
        int i2 = 0;
        while (true) {
            if (!(i2 < u00Var.a)) {
                return DesugarCollections.unmodifiableMap(hashMap);
            }
            String str = u00Var.c[i2];
            String str2 = u00Var.b[i2];
            if (str == null) {
                str = "";
            }
            t00 t00Var = new t00();
            if (str2 == null) {
                po6.j("Object must not be null");
                return null;
            }
            t00Var.a = str2.trim();
            if (str2.length() == 0) {
                po6.j("String must not be empty");
                return null;
            }
            t00Var.b = str;
            t00Var.c = u00Var;
            i2++;
            hashMap.put(t00Var.a.toLowerCase(Locale.US), t00Var.b);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0160, code lost:
    
        if (r12 == null) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0162, code lost:
    
        r17.append(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0166, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0167, code lost:
    
        zwd.j(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x016a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x016b, code lost:
    
        r6.b(r11.length());
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0174, code lost:
    
        if (r4 == r6.d) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0176, code lost:
    
        r16.d = r10.contains(r6.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0182, code lost:
    
        if ("p".equals(r3) == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0184, code lost:
    
        vyf.a(r17, '\n');
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0187, code lost:
    
        r16.b = r6.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0149, code lost:
    
        r4 = r6.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x014f, code lost:
    
        if ("pre".equals(r3) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0151, code lost:
    
        r16.c = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0153, code lost:
    
        r11 = (java.lang.CharSequence) r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x015a, code lost:
    
        if (r4 != r11.length()) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x015c, code lost:
    
        r12 = ceh.G1(r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r7v1, types: [b76] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Appendable appendable, String str) {
        txd txdVar;
        String G1;
        int length;
        eyd eydVar = new eyd(new in1(str), new ue8(0));
        while (true) {
            if (eydVar.e) {
                StringBuilder sb = eydVar.g;
                int length2 = sb.length();
                ku5 ku5Var = null;
                txd txdVar2 = eydVar.l;
                if (length2 > 0) {
                    String sb2 = sb.toString();
                    sb.delete(0, sb.length());
                    eydVar.f = null;
                    txdVar2.e = sb2;
                    txdVar = txdVar2;
                } else {
                    String str2 = eydVar.f;
                    if (str2 != null) {
                        txdVar2.e = str2;
                        eydVar.f = null;
                        txdVar = txdVar2;
                    } else {
                        eydVar.e = false;
                        txdVar = eydVar.d;
                    }
                }
                int i = txdVar.b;
                if (6 == i) {
                    return;
                }
                int F = g19.F(i);
                Set set = g;
                ArrayList arrayList = this.a;
                Set set2 = e;
                if (F == 1) {
                    yxd yxdVar = (yxd) txdVar;
                    boolean contains = set2.contains(yxdVar.f);
                    String str3 = yxdVar.f;
                    Set set3 = f;
                    if (contains) {
                        CharSequence charSequence = (CharSequence) appendable;
                        ku5 ku5Var2 = new ku5(charSequence.length(), str3, a(yxdVar));
                        if (this.d) {
                            int length3 = charSequence.length();
                            if (length3 > 0 && '\n' != charSequence.charAt(length3 - 1)) {
                                vyf.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        if (set3.contains(str3) || yxdVar.l) {
                            String G12 = ceh.G1(ku5Var2);
                            if (G12 != null && G12.length() > 0) {
                                try {
                                    appendable.append(G12);
                                } catch (IOException e2) {
                                    zwd.j(e2);
                                    return;
                                }
                            }
                            int length4 = charSequence.length();
                            if (ku5Var2.d <= -1) {
                                ku5Var2.d = length4;
                            }
                        }
                        arrayList.add(ku5Var2);
                    } else {
                        if ("p".equals(this.b.a)) {
                            this.b.b(((CharSequence) appendable).length());
                            vyf.a(appendable, '\n');
                            this.b = this.b.e;
                        } else if ("li".equals(str3) && "li".equals(this.b.a)) {
                            this.b.b(((CharSequence) appendable).length());
                            this.b = this.b.e;
                        }
                        if (set.contains(str3)) {
                            this.c = "pre".equals(str3);
                            CharSequence charSequence2 = (CharSequence) appendable;
                            int length5 = charSequence2.length();
                            if (length5 > 0 && '\n' != charSequence2.charAt(length5 - 1)) {
                                vyf.a(appendable, '\n');
                            }
                        } else if (this.d) {
                            CharSequence charSequence3 = (CharSequence) appendable;
                            int length6 = charSequence3.length();
                            if (length6 > 0 && '\n' != charSequence3.charAt(length6 - 1)) {
                                vyf.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        CharSequence charSequence4 = (CharSequence) appendable;
                        int length7 = charSequence4.length();
                        Map a = a(yxdVar);
                        ju5 ju5Var = this.b;
                        ju5 ju5Var2 = new ju5(str3, length7, a, ju5Var);
                        boolean z = set3.contains(str3) || yxdVar.l;
                        if (z) {
                            String G13 = ceh.G1(ju5Var2);
                            if (G13 != null && G13.length() > 0) {
                                try {
                                    appendable.append(G13);
                                } catch (IOException e3) {
                                    zwd.j(e3);
                                    return;
                                }
                            }
                            ju5Var2.b(charSequence4.length());
                        }
                        ArrayList arrayList2 = ju5Var.f;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList(2);
                            ju5Var.f = arrayList2;
                        }
                        arrayList2.add(ju5Var2);
                        if (!z) {
                            this.b = ju5Var2;
                        }
                    }
                } else if (F == 2) {
                    xxd xxdVar = (xxd) txdVar;
                    boolean contains2 = set2.contains(xxdVar.f);
                    String str4 = xxdVar.f;
                    if (contains2) {
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size <= -1) {
                                break;
                            }
                            ku5 ku5Var3 = (ku5) arrayList.get(size);
                            if (str4.equals(ku5Var3.a) && ku5Var3.d < 0) {
                                ku5Var = ku5Var3;
                                break;
                            }
                            size--;
                        }
                        if (ku5Var != null) {
                            CharSequence charSequence5 = (CharSequence) appendable;
                            if (ku5Var.b == charSequence5.length() && (G1 = ceh.G1(ku5Var)) != null) {
                                try {
                                    appendable.append(G1);
                                } catch (IOException e4) {
                                    zwd.j(e4);
                                    return;
                                }
                            }
                            int length8 = charSequence5.length();
                            if (ku5Var.d <= -1) {
                                ku5Var.d = length8;
                            }
                        }
                    } else {
                        ju5 ju5Var3 = this.b;
                        while (ju5Var3 != null && !str4.equals(ju5Var3.a) && ju5Var3.d <= -1) {
                            ju5Var3 = ju5Var3.e;
                        }
                    }
                } else if (F == 4) {
                    txd txdVar3 = txdVar;
                    if (this.c) {
                        try {
                            appendable.append(txdVar3.e);
                        } catch (IOException e5) {
                            zwd.j(e5);
                            return;
                        }
                    } else {
                        if (this.d) {
                            CharSequence charSequence6 = (CharSequence) appendable;
                            int length9 = charSequence6.length();
                            if (length9 > 0 && '\n' != charSequence6.charAt(length9 - 1)) {
                                vyf.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        String str5 = txdVar3.e;
                        CharSequence charSequence7 = (CharSequence) appendable;
                        int length10 = charSequence7.length();
                        int length11 = str5.length();
                        boolean z2 = false;
                        for (int i2 = 0; i2 < length11; i2++) {
                            char charAt = str5.charAt(i2);
                            if (Character.isWhitespace(charAt)) {
                                z2 = true;
                            } else {
                                if (z2 && (length = charSequence7.length()) > 0 && !Character.isWhitespace(charSequence7.charAt(length - 1))) {
                                    vyf.a(appendable, ' ');
                                }
                                vyf.a(appendable, charAt);
                                z2 = false;
                            }
                        }
                        if (z2 && length10 < charSequence7.length()) {
                            vyf.a(appendable, ' ');
                        }
                    }
                }
                txdVar.s();
            } else {
                eydVar.c.c(eydVar, eydVar.a);
            }
        }
    }
}
