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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vr6 {
    public static final Set e = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("a", "abbr", "acronym", "b", "bdo", "big", "br", "button", "cite", "code", "dfn", "em", "i", "img", "input", "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", "span", "strong", "sub", "sup", "textarea", "time", "tt", "var")));
    public static final Set f = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("area", "base", "br", "col", "embed", "hr", "img", "input", "keygen", "link", "meta", "param", "source", "track", "wbr")));
    public static final Set g = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("address", "article", "aside", "blockquote", "canvas", "dd", "div", "dl", "dt", "fieldset", "figcaption", "figure", "footer", "form", "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", "li", "main", "nav", "noscript", "ol", "output", "p", "pre", "section", "table", "tfoot", "ul", MediaStreamTrack.VIDEO_TRACK_KIND)));
    public final ArrayList a = new ArrayList(0);
    public oo5 b = new oo5("", 0, Collections.EMPTY_MAP, null);
    public boolean c;
    public boolean d;

    public vr6(ukf ukfVar, bm2 bm2Var) {
    }

    public static Map a(w3c w3cVar) {
        pz pzVar = w3cVar.m;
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
                ei6.j("Object must not be null");
                return null;
            }
            ozVar.a = str2.trim();
            if (str2.length() == 0) {
                ei6.j("String must not be empty");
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
    
        irb.c(r0);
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
    
        z1e.a(r17, '\n');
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
    
        r12 = ukf.j0(r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r7v1, types: [t06] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Appendable appendable, String str) {
        r3c r3cVar;
        String j0;
        int length;
        d4c d4cVar = new d4c(new ul1(str), new q68(0));
        while (true) {
            if (d4cVar.e) {
                StringBuilder sb = d4cVar.g;
                int length2 = sb.length();
                po5 po5Var = null;
                r3c r3cVar2 = d4cVar.l;
                if (length2 > 0) {
                    String sb2 = sb.toString();
                    sb.delete(0, sb.length());
                    d4cVar.f = null;
                    r3cVar2.e = sb2;
                    r3cVar = r3cVar2;
                } else {
                    String str2 = d4cVar.f;
                    if (str2 != null) {
                        r3cVar2.e = str2;
                        d4cVar.f = null;
                        r3cVar = r3cVar2;
                    } else {
                        d4cVar.e = false;
                        r3cVar = d4cVar.d;
                    }
                }
                int i = r3cVar.b;
                if (6 == i) {
                    return;
                }
                int F = zs8.F(i);
                Set set = g;
                ArrayList arrayList = this.a;
                Set set2 = e;
                if (F == 1) {
                    w3c w3cVar = (w3c) r3cVar;
                    boolean contains = set2.contains(w3cVar.f);
                    String str3 = w3cVar.f;
                    Set set3 = f;
                    if (contains) {
                        CharSequence charSequence = (CharSequence) appendable;
                        po5 po5Var2 = new po5(charSequence.length(), str3, a(w3cVar));
                        if (this.d) {
                            int length3 = charSequence.length();
                            if (length3 > 0 && '\n' != charSequence.charAt(length3 - 1)) {
                                z1e.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        if (set3.contains(str3) || w3cVar.l) {
                            String j02 = ukf.j0(po5Var2);
                            if (j02 != null && j02.length() > 0) {
                                try {
                                    appendable.append(j02);
                                } catch (IOException e2) {
                                    irb.c(e2);
                                    return;
                                }
                            }
                            int length4 = charSequence.length();
                            if (po5Var2.d <= -1) {
                                po5Var2.d = length4;
                            }
                        }
                        arrayList.add(po5Var2);
                    } else {
                        if ("p".equals(this.b.a)) {
                            this.b.b(((CharSequence) appendable).length());
                            z1e.a(appendable, '\n');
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
                                z1e.a(appendable, '\n');
                            }
                        } else if (this.d) {
                            CharSequence charSequence3 = (CharSequence) appendable;
                            int length6 = charSequence3.length();
                            if (length6 > 0 && '\n' != charSequence3.charAt(length6 - 1)) {
                                z1e.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        CharSequence charSequence4 = (CharSequence) appendable;
                        int length7 = charSequence4.length();
                        Map a = a(w3cVar);
                        oo5 oo5Var = this.b;
                        oo5 oo5Var2 = new oo5(str3, length7, a, oo5Var);
                        boolean z = set3.contains(str3) || w3cVar.l;
                        if (z) {
                            String j03 = ukf.j0(oo5Var2);
                            if (j03 != null && j03.length() > 0) {
                                try {
                                    appendable.append(j03);
                                } catch (IOException e3) {
                                    irb.c(e3);
                                    return;
                                }
                            }
                            oo5Var2.b(charSequence4.length());
                        }
                        ArrayList arrayList2 = oo5Var.f;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList(2);
                            oo5Var.f = arrayList2;
                        }
                        arrayList2.add(oo5Var2);
                        if (!z) {
                            this.b = oo5Var2;
                        }
                    }
                } else if (F == 2) {
                    v3c v3cVar = (v3c) r3cVar;
                    boolean contains2 = set2.contains(v3cVar.f);
                    String str4 = v3cVar.f;
                    if (contains2) {
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size <= -1) {
                                break;
                            }
                            po5 po5Var3 = (po5) arrayList.get(size);
                            if (str4.equals(po5Var3.a) && po5Var3.d < 0) {
                                po5Var = po5Var3;
                                break;
                            }
                            size--;
                        }
                        if (po5Var != null) {
                            CharSequence charSequence5 = (CharSequence) appendable;
                            if (po5Var.b == charSequence5.length() && (j0 = ukf.j0(po5Var)) != null) {
                                try {
                                    appendable.append(j0);
                                } catch (IOException e4) {
                                    irb.c(e4);
                                    return;
                                }
                            }
                            int length8 = charSequence5.length();
                            if (po5Var.d <= -1) {
                                po5Var.d = length8;
                            }
                        }
                    } else {
                        oo5 oo5Var3 = this.b;
                        while (oo5Var3 != null && !str4.equals(oo5Var3.a) && oo5Var3.d <= -1) {
                            oo5Var3 = oo5Var3.e;
                        }
                    }
                } else if (F == 4) {
                    r3c r3cVar3 = r3cVar;
                    if (this.c) {
                        try {
                            appendable.append(r3cVar3.e);
                        } catch (IOException e5) {
                            irb.c(e5);
                            return;
                        }
                    } else {
                        if (this.d) {
                            CharSequence charSequence6 = (CharSequence) appendable;
                            int length9 = charSequence6.length();
                            if (length9 > 0 && '\n' != charSequence6.charAt(length9 - 1)) {
                                z1e.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        String str5 = r3cVar3.e;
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
                                    z1e.a(appendable, ' ');
                                }
                                z1e.a(appendable, charAt);
                                z2 = false;
                            }
                        }
                        if (z2 && length10 < charSequence7.length()) {
                            z1e.a(appendable, ' ');
                        }
                    }
                }
                r3cVar.s();
            } else {
                d4cVar.c.c(d4cVar, d4cVar.a);
            }
        }
    }
}
