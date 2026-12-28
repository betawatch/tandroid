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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zr6 {
    public static final Set e = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("a", "abbr", "acronym", "b", "bdo", "big", "br", "button", "cite", "code", "dfn", "em", "i", "img", "input", "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", "span", "strong", "sub", "sup", "textarea", "time", "tt", "var")));
    public static final Set f = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("area", "base", "br", "col", "embed", "hr", "img", "input", "keygen", "link", "meta", "param", "source", "track", "wbr")));
    public static final Set g = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("address", "article", "aside", "blockquote", "canvas", "dd", "div", "dl", "dt", "fieldset", "figcaption", "figure", "footer", "form", "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", "li", "main", "nav", "noscript", "ol", "output", "p", "pre", "section", "table", "tfoot", "ul", MediaStreamTrack.VIDEO_TRACK_KIND)));
    public final ArrayList a = new ArrayList(0);
    public uo5 b = new uo5("", 0, Collections.EMPTY_MAP, null);
    public boolean c;
    public boolean d;

    public zr6(chi chiVar, gn7 gn7Var) {
    }

    public static Map a(zoe zoeVar) {
        f00 f00Var = zoeVar.m;
        int i = f00Var.a;
        if (i <= 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap hashMap = new HashMap(i);
        int i2 = 0;
        while (true) {
            if (!(i2 < f00Var.a)) {
                return DesugarCollections.unmodifiableMap(hashMap);
            }
            String str = f00Var.c[i2];
            String str2 = f00Var.b[i2];
            if (str == null) {
                str = "";
            }
            e00 e00Var = new e00();
            if (str2 == null) {
                ji6.l("Object must not be null");
                return null;
            }
            e00Var.a = str2.trim();
            if (str2.length() == 0) {
                ji6.l("String must not be empty");
                return null;
            }
            e00Var.b = str;
            e00Var.c = f00Var;
            i2++;
            hashMap.put(e00Var.a.toLowerCase(Locale.US), e00Var.b);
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
    
        wte.l(r0);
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
    
        zpg.a(r17, '\n');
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
    
        r12 = chi.z2(r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r7v1, types: [j16] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Appendable appendable, String str) {
        uoe uoeVar;
        String z2;
        int length;
        fpe fpeVar = new fpe(new xl1(str), new a78(0));
        while (true) {
            if (fpeVar.e) {
                StringBuilder sb = fpeVar.g;
                int length2 = sb.length();
                vo5 vo5Var = null;
                uoe uoeVar2 = fpeVar.l;
                if (length2 > 0) {
                    String sb2 = sb.toString();
                    sb.delete(0, sb.length());
                    fpeVar.f = null;
                    uoeVar2.e = sb2;
                    uoeVar = uoeVar2;
                } else {
                    String str2 = fpeVar.f;
                    if (str2 != null) {
                        uoeVar2.e = str2;
                        fpeVar.f = null;
                        uoeVar = uoeVar2;
                    } else {
                        fpeVar.e = false;
                        uoeVar = fpeVar.d;
                    }
                }
                int i = uoeVar.b;
                if (6 == i) {
                    return;
                }
                int F = vs8.F(i);
                Set set = g;
                ArrayList arrayList = this.a;
                Set set2 = e;
                if (F == 1) {
                    zoe zoeVar = (zoe) uoeVar;
                    boolean contains = set2.contains(zoeVar.f);
                    String str3 = zoeVar.f;
                    Set set3 = f;
                    if (contains) {
                        CharSequence charSequence = (CharSequence) appendable;
                        vo5 vo5Var2 = new vo5(charSequence.length(), str3, a(zoeVar));
                        if (this.d) {
                            int length3 = charSequence.length();
                            if (length3 > 0 && '\n' != charSequence.charAt(length3 - 1)) {
                                zpg.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        if (set3.contains(str3) || zoeVar.l) {
                            String z22 = chi.z2(vo5Var2);
                            if (z22 != null && z22.length() > 0) {
                                try {
                                    appendable.append(z22);
                                } catch (IOException e2) {
                                    wte.l(e2);
                                    return;
                                }
                            }
                            int length4 = charSequence.length();
                            if (vo5Var2.d <= -1) {
                                vo5Var2.d = length4;
                            }
                        }
                        arrayList.add(vo5Var2);
                    } else {
                        if ("p".equals(this.b.a)) {
                            this.b.b(((CharSequence) appendable).length());
                            zpg.a(appendable, '\n');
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
                                zpg.a(appendable, '\n');
                            }
                        } else if (this.d) {
                            CharSequence charSequence3 = (CharSequence) appendable;
                            int length6 = charSequence3.length();
                            if (length6 > 0 && '\n' != charSequence3.charAt(length6 - 1)) {
                                zpg.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        CharSequence charSequence4 = (CharSequence) appendable;
                        int length7 = charSequence4.length();
                        Map a = a(zoeVar);
                        uo5 uo5Var = this.b;
                        uo5 uo5Var2 = new uo5(str3, length7, a, uo5Var);
                        boolean z = set3.contains(str3) || zoeVar.l;
                        if (z) {
                            String z23 = chi.z2(uo5Var2);
                            if (z23 != null && z23.length() > 0) {
                                try {
                                    appendable.append(z23);
                                } catch (IOException e3) {
                                    wte.l(e3);
                                    return;
                                }
                            }
                            uo5Var2.b(charSequence4.length());
                        }
                        ArrayList arrayList2 = uo5Var.f;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList(2);
                            uo5Var.f = arrayList2;
                        }
                        arrayList2.add(uo5Var2);
                        if (!z) {
                            this.b = uo5Var2;
                        }
                    }
                } else if (F == 2) {
                    yoe yoeVar = (yoe) uoeVar;
                    boolean contains2 = set2.contains(yoeVar.f);
                    String str4 = yoeVar.f;
                    if (contains2) {
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size <= -1) {
                                break;
                            }
                            vo5 vo5Var3 = (vo5) arrayList.get(size);
                            if (str4.equals(vo5Var3.a) && vo5Var3.d < 0) {
                                vo5Var = vo5Var3;
                                break;
                            }
                            size--;
                        }
                        if (vo5Var != null) {
                            CharSequence charSequence5 = (CharSequence) appendable;
                            if (vo5Var.b == charSequence5.length() && (z2 = chi.z2(vo5Var)) != null) {
                                try {
                                    appendable.append(z2);
                                } catch (IOException e4) {
                                    wte.l(e4);
                                    return;
                                }
                            }
                            int length8 = charSequence5.length();
                            if (vo5Var.d <= -1) {
                                vo5Var.d = length8;
                            }
                        }
                    } else {
                        uo5 uo5Var3 = this.b;
                        while (uo5Var3 != null && !str4.equals(uo5Var3.a) && uo5Var3.d <= -1) {
                            uo5Var3 = uo5Var3.e;
                        }
                    }
                } else if (F == 4) {
                    uoe uoeVar3 = uoeVar;
                    if (this.c) {
                        try {
                            appendable.append(uoeVar3.e);
                        } catch (IOException e5) {
                            wte.l(e5);
                            return;
                        }
                    } else {
                        if (this.d) {
                            CharSequence charSequence6 = (CharSequence) appendable;
                            int length9 = charSequence6.length();
                            if (length9 > 0 && '\n' != charSequence6.charAt(length9 - 1)) {
                                zpg.a(appendable, '\n');
                            }
                            this.d = false;
                        }
                        String str5 = uoeVar3.e;
                        CharSequence charSequence7 = (CharSequence) appendable;
                        int length10 = charSequence7.length();
                        int length11 = str5.length();
                        boolean z3 = false;
                        for (int i2 = 0; i2 < length11; i2++) {
                            char charAt = str5.charAt(i2);
                            if (Character.isWhitespace(charAt)) {
                                z3 = true;
                            } else {
                                if (z3 && (length = charSequence7.length()) > 0 && !Character.isWhitespace(charSequence7.charAt(length - 1))) {
                                    zpg.a(appendable, ' ');
                                }
                                zpg.a(appendable, charAt);
                                z3 = false;
                            }
                        }
                        if (z3 && length10 < charSequence7.length()) {
                            zpg.a(appendable, ' ');
                        }
                    }
                }
                uoeVar.s();
            } else {
                fpeVar.c.c(fpeVar, fpeVar.a);
            }
        }
    }
}
