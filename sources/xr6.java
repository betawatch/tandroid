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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xr6 {
    public static final Set e = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("a", "abbr", "acronym", "b", "bdo", "big", "br", "button", "cite", "code", "dfn", "em", "i", "img", "input", "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", "span", "strong", "sub", "sup", "textarea", "time", "tt", "var")));
    public static final Set f = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("area", "base", "br", "col", "embed", "hr", "img", "input", "keygen", "link", "meta", "param", "source", "track", "wbr")));
    public static final Set g = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("address", "article", "aside", "blockquote", "canvas", "dd", "div", "dl", "dt", "fieldset", "figcaption", "figure", "footer", "form", "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", "li", "main", "nav", "noscript", "ol", "output", "p", "pre", "section", "table", "tfoot", "ul", MediaStreamTrack.VIDEO_TRACK_KIND)));
    public final ArrayList a = new ArrayList(0);
    public qo5 b = new qo5("", 0, Collections.EMPTY_MAP, null);
    public boolean c;
    public boolean d;

    public xr6(elf elfVar, bm2 bm2Var) {
    }

    public static Map a(d4c d4cVar) {
        pz pzVar = d4cVar.m;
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
                gi6.j("Object must not be null");
                return null;
            }
            ozVar.a = str2.trim();
            if (str2.length() == 0) {
                gi6.j("String must not be empty");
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
    
        prb.c(r0);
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
    
        j2e.a(r17, '\n');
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
    
        r12 = elf.j0(r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r7v1, types: [v06] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Appendable appendable, String str) {
        y3c y3cVar;
        String j0;
        int length;
        k4c k4cVar = new k4c(new ul1(str), new t68(0));
        while (true) {
            if (k4cVar.e) {
                StringBuilder sb = k4cVar.g;
                int length2 = sb.length();
                ro5 ro5Var = null;
                y3c y3cVar2 = k4cVar.l;
                if (length2 > 0) {
                    String sb2 = sb.toString();
                    sb.delete(0, sb.length());
                    k4cVar.f = null;
                    y3cVar2.e = sb2;
                    y3cVar = y3cVar2;
                } else {
                    String str2 = k4cVar.f;
                    if (str2 != null) {
                        y3cVar2.e = str2;
                        k4cVar.f = null;
                        y3cVar = y3cVar2;
                    } else {
                        k4cVar.e = false;
                        y3cVar = k4cVar.d;
                    }
                }
                int i = y3cVar.b;
                if (6 == i) {
                    return;
                }
                int F = ct8.F(i);
                Set set = g;
                ArrayList arrayList = this.a;
                Set set2 = e;
                if (F == 1) {
                    d4c d4cVar = (d4c) y3cVar;
                    boolean contains = set2.contains(d4cVar.f);
                    String str3 = d4cVar.f;
                    Set set3 = f;
                    if (contains) {
                        CharSequence charSequence = (CharSequence) appendable;
                        ro5 ro5Var2 = new ro5(charSequence.length(), str3, a(d4cVar));
                        if (this.d) {
                            int length3 = charSequence.length();
                            if (length3 > 0 && '\n' != charSequence.charAt(length3 - 1)) {
                                j2e.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        if (set3.contains(str3) || d4cVar.l) {
                            String j02 = elf.j0(ro5Var2);
                            if (j02 != null && j02.length() > 0) {
                                try {
                                    appendable.append(j02);
                                } catch (IOException e2) {
                                    prb.c(e2);
                                    return;
                                }
                            }
                            int length4 = charSequence.length();
                            if (ro5Var2.d <= -1) {
                                ro5Var2.d = length4;
                            }
                        }
                        arrayList.add(ro5Var2);
                    } else {
                        if ("p".equals(this.b.a)) {
                            this.b.b(((CharSequence) appendable).length());
                            j2e.a(appendable, '\n');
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
                                j2e.a(appendable, '\n');
                            }
                        } else if (this.d) {
                            CharSequence charSequence3 = (CharSequence) appendable;
                            int length6 = charSequence3.length();
                            if (length6 > 0 && '\n' != charSequence3.charAt(length6 - 1)) {
                                j2e.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        CharSequence charSequence4 = (CharSequence) appendable;
                        int length7 = charSequence4.length();
                        Map a = a(d4cVar);
                        qo5 qo5Var = this.b;
                        qo5 qo5Var2 = new qo5(str3, length7, a, qo5Var);
                        boolean z = set3.contains(str3) || d4cVar.l;
                        if (z) {
                            String j03 = elf.j0(qo5Var2);
                            if (j03 != null && j03.length() > 0) {
                                try {
                                    appendable.append(j03);
                                } catch (IOException e3) {
                                    prb.c(e3);
                                    return;
                                }
                            }
                            qo5Var2.b(charSequence4.length());
                        }
                        ArrayList arrayList2 = qo5Var.f;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList(2);
                            qo5Var.f = arrayList2;
                        }
                        arrayList2.add(qo5Var2);
                        if (!z) {
                            this.b = qo5Var2;
                        }
                    }
                } else if (F == 2) {
                    c4c c4cVar = (c4c) y3cVar;
                    boolean contains2 = set2.contains(c4cVar.f);
                    String str4 = c4cVar.f;
                    if (contains2) {
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size <= -1) {
                                break;
                            }
                            ro5 ro5Var3 = (ro5) arrayList.get(size);
                            if (str4.equals(ro5Var3.a) && ro5Var3.d < 0) {
                                ro5Var = ro5Var3;
                                break;
                            }
                            size--;
                        }
                        if (ro5Var != null) {
                            CharSequence charSequence5 = (CharSequence) appendable;
                            if (ro5Var.b == charSequence5.length() && (j0 = elf.j0(ro5Var)) != null) {
                                try {
                                    appendable.append(j0);
                                } catch (IOException e4) {
                                    prb.c(e4);
                                    return;
                                }
                            }
                            int length8 = charSequence5.length();
                            if (ro5Var.d <= -1) {
                                ro5Var.d = length8;
                            }
                        }
                    } else {
                        qo5 qo5Var3 = this.b;
                        while (qo5Var3 != null && !str4.equals(qo5Var3.a) && qo5Var3.d <= -1) {
                            qo5Var3 = qo5Var3.e;
                        }
                    }
                } else if (F == 4) {
                    y3c y3cVar3 = y3cVar;
                    if (this.c) {
                        try {
                            appendable.append(y3cVar3.e);
                        } catch (IOException e5) {
                            prb.c(e5);
                            return;
                        }
                    } else {
                        if (this.d) {
                            CharSequence charSequence6 = (CharSequence) appendable;
                            int length9 = charSequence6.length();
                            if (length9 > 0 && '\n' != charSequence6.charAt(length9 - 1)) {
                                j2e.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        String str5 = y3cVar3.e;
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
                                    j2e.a(appendable, ' ');
                                }
                                j2e.a(appendable, charAt);
                                z2 = false;
                            }
                        }
                        if (z2 && length10 < charSequence7.length()) {
                            j2e.a(appendable, ' ');
                        }
                    }
                }
                y3cVar.s();
            } else {
                k4cVar.c.c(k4cVar, k4cVar.a);
            }
        }
    }
}
