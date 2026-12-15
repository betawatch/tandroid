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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class yr6 {
    public static final Set e = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("a", "abbr", "acronym", "b", "bdo", "big", "br", "button", "cite", "code", "dfn", "em", "i", "img", "input", "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", "span", "strong", "sub", "sup", "textarea", "time", "tt", "var")));
    public static final Set f = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("area", "base", "br", "col", "embed", "hr", "img", "input", "keygen", "link", "meta", "param", "source", "track", "wbr")));
    public static final Set g = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("address", "article", "aside", "blockquote", "canvas", "dd", "div", "dl", "dt", "fieldset", "figcaption", "figure", "footer", "form", "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", "li", "main", "nav", "noscript", "ol", "output", "p", "pre", "section", "table", "tfoot", "ul", MediaStreamTrack.VIDEO_TRACK_KIND)));
    public final ArrayList a = new ArrayList(0);
    public ro5 b = new ro5("", 0, Collections.EMPTY_MAP, null);
    public boolean c;
    public boolean d;

    public yr6(glf glfVar, bm2 bm2Var) {
    }

    public static Map a(f4c f4cVar) {
        pz pzVar = f4cVar.m;
        int i = pzVar.a;
        if (i <= 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap hashMap = new HashMap(i);
        int i2 = 0;
        while (true) {
            if (!(i2 < pzVar.a)) {
                return DesugarCollections.unmodifiableMap(hashMap);
            }
            String str = pzVar.c[i2];
            String str2 = pzVar.b[i2];
            if (str == null) {
                str = "";
            }
            oz ozVar = new oz();
            if (str2 == null) {
                hi6.j("Object must not be null");
                return null;
            }
            ozVar.a = str2.trim();
            if (str2.length() == 0) {
                hi6.j("String must not be empty");
                return null;
            }
            ozVar.b = str;
            ozVar.c = pzVar;
            i2++;
            hashMap.put(ozVar.a.toLowerCase(Locale.US), ozVar.b);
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
    
        trb.c(r0);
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
    
        l2e.a(r17, '\n');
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
    
        r12 = glf.j0(r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r7v1, types: [w06] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Appendable appendable, String str) {
        a4c a4cVar;
        String j0;
        int length;
        m4c m4cVar = new m4c(new ul1(str), new u68(0));
        while (true) {
            if (m4cVar.e) {
                StringBuilder sb = m4cVar.g;
                int length2 = sb.length();
                so5 so5Var = null;
                a4c a4cVar2 = m4cVar.l;
                if (length2 > 0) {
                    String sb2 = sb.toString();
                    sb.delete(0, sb.length());
                    m4cVar.f = null;
                    a4cVar2.e = sb2;
                    a4cVar = a4cVar2;
                } else {
                    String str2 = m4cVar.f;
                    if (str2 != null) {
                        a4cVar2.e = str2;
                        m4cVar.f = null;
                        a4cVar = a4cVar2;
                    } else {
                        m4cVar.e = false;
                        a4cVar = m4cVar.d;
                    }
                }
                int i = a4cVar.b;
                if (6 == i) {
                    return;
                }
                int F = dt8.F(i);
                Set set = g;
                ArrayList arrayList = this.a;
                Set set2 = e;
                if (F == 1) {
                    f4c f4cVar = (f4c) a4cVar;
                    boolean contains = set2.contains(f4cVar.f);
                    String str3 = f4cVar.f;
                    Set set3 = f;
                    if (contains) {
                        CharSequence charSequence = (CharSequence) appendable;
                        so5 so5Var2 = new so5(charSequence.length(), str3, a(f4cVar));
                        if (this.d) {
                            int length3 = charSequence.length();
                            if (length3 > 0 && '\n' != charSequence.charAt(length3 - 1)) {
                                l2e.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        if (set3.contains(str3) || f4cVar.l) {
                            String j02 = glf.j0(so5Var2);
                            if (j02 != null && j02.length() > 0) {
                                try {
                                    appendable.append(j02);
                                } catch (IOException e2) {
                                    trb.c(e2);
                                    return;
                                }
                            }
                            int length4 = charSequence.length();
                            if (so5Var2.d <= -1) {
                                so5Var2.d = length4;
                            }
                        }
                        arrayList.add(so5Var2);
                    } else {
                        if ("p".equals(this.b.a)) {
                            this.b.b(((CharSequence) appendable).length());
                            l2e.a(appendable, '\n');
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
                                l2e.a(appendable, '\n');
                            }
                        } else if (this.d) {
                            CharSequence charSequence3 = (CharSequence) appendable;
                            int length6 = charSequence3.length();
                            if (length6 > 0 && '\n' != charSequence3.charAt(length6 - 1)) {
                                l2e.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        CharSequence charSequence4 = (CharSequence) appendable;
                        int length7 = charSequence4.length();
                        Map a = a(f4cVar);
                        ro5 ro5Var = this.b;
                        ro5 ro5Var2 = new ro5(str3, length7, a, ro5Var);
                        boolean z = set3.contains(str3) || f4cVar.l;
                        if (z) {
                            String j03 = glf.j0(ro5Var2);
                            if (j03 != null && j03.length() > 0) {
                                try {
                                    appendable.append(j03);
                                } catch (IOException e3) {
                                    trb.c(e3);
                                    return;
                                }
                            }
                            ro5Var2.b(charSequence4.length());
                        }
                        ArrayList arrayList2 = ro5Var.f;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList(2);
                            ro5Var.f = arrayList2;
                        }
                        arrayList2.add(ro5Var2);
                        if (!z) {
                            this.b = ro5Var2;
                        }
                    }
                } else if (F == 2) {
                    e4c e4cVar = (e4c) a4cVar;
                    boolean contains2 = set2.contains(e4cVar.f);
                    String str4 = e4cVar.f;
                    if (contains2) {
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size <= -1) {
                                break;
                            }
                            so5 so5Var3 = (so5) arrayList.get(size);
                            if (str4.equals(so5Var3.a) && so5Var3.d < 0) {
                                so5Var = so5Var3;
                                break;
                            }
                            size--;
                        }
                        if (so5Var != null) {
                            CharSequence charSequence5 = (CharSequence) appendable;
                            if (so5Var.b == charSequence5.length() && (j0 = glf.j0(so5Var)) != null) {
                                try {
                                    appendable.append(j0);
                                } catch (IOException e4) {
                                    trb.c(e4);
                                    return;
                                }
                            }
                            int length8 = charSequence5.length();
                            if (so5Var.d <= -1) {
                                so5Var.d = length8;
                            }
                        }
                    } else {
                        ro5 ro5Var3 = this.b;
                        while (ro5Var3 != null && !str4.equals(ro5Var3.a) && ro5Var3.d <= -1) {
                            ro5Var3 = ro5Var3.e;
                        }
                    }
                } else if (F == 4) {
                    a4c a4cVar3 = a4cVar;
                    if (this.c) {
                        try {
                            appendable.append(a4cVar3.e);
                        } catch (IOException e5) {
                            trb.c(e5);
                            return;
                        }
                    } else {
                        if (this.d) {
                            CharSequence charSequence6 = (CharSequence) appendable;
                            int length9 = charSequence6.length();
                            if (length9 > 0 && '\n' != charSequence6.charAt(length9 - 1)) {
                                l2e.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        String str5 = a4cVar3.e;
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
                                    l2e.a(appendable, ' ');
                                }
                                l2e.a(appendable, charAt);
                                z2 = false;
                            }
                        }
                        if (z2 && length10 < charSequence7.length()) {
                            l2e.a(appendable, ' ');
                        }
                    }
                }
                a4cVar.s();
            } else {
                m4cVar.c.c(m4cVar, m4cVar.a);
            }
        }
    }
}
