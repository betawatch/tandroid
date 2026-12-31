// default package

import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.URLSpan;
import java.util.ArrayList;
import java.util.Collections;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class ye6 {
    public static void a(TLRPC.TL_textWithEntities tL_textWithEntities) {
        if (TextUtils.isEmpty(tL_textWithEntities.text)) {
            return;
        }
        SpannableString spannableString = new SpannableString(tL_textWithEntities.text);
        try {
            z77.e(false, spannableString, true, false, false);
            URLSpan[] uRLSpanArr = (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class);
            if (uRLSpanArr != null) {
                for (URLSpan uRLSpan : uRLSpanArr) {
                    int spanStart = spannableString.getSpanStart(uRLSpan);
                    int spanEnd = spannableString.getSpanEnd(uRLSpan);
                    if (spanStart >= 0 && spanEnd > spanStart) {
                        ArrayList<fec> arrayList = tL_textWithEntities.entities;
                        int size = arrayList.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                fec fecVar = arrayList.get(i);
                                i++;
                                fec fecVar2 = fecVar;
                                if ((fecVar2 instanceof bfc) || (fecVar2 instanceof mec) || (fecVar2 instanceof yec) || (fecVar2 instanceof nec) || h(fecVar2)) {
                                    int i2 = fecVar2.offset;
                                    if (i2 < spanEnd && spanStart < i2 + fecVar2.length) {
                                        break;
                                    }
                                }
                            } else {
                                String url = uRLSpan.getURL() == null ? "" : uRLSpan.getURL();
                                char charAt = tL_textWithEntities.text.charAt(spanStart);
                                fec tecVar = charAt == '#' ? new tec() : charAt == '@' ? new vec() : charAt == '/' ? new kec() : charAt == '$' ? new lec() : url.startsWith("mailto:") ? new rec() : url.startsWith("tel:") ? new xec() : new ffc();
                                tecVar.offset = spanStart;
                                tecVar.length = spanEnd - spanStart;
                                tL_textWithEntities.entities.add(tecVar);
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void b(StringBuilder sb, ArrayList arrayList, TLRPC.TL_textWithEntities tL_textWithEntities, int i, int i2) {
        int max;
        int min;
        int i3;
        if (i2 > i) {
            int length = sb.length();
            sb.append((CharSequence) tL_textWithEntities.text, i, i2);
            ArrayList<fec> arrayList2 = tL_textWithEntities.entities;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    fec fecVar = arrayList2.get(i4);
                    i4++;
                    fec fecVar2 = fecVar;
                    if (fecVar2 != null && (min = Math.min(fecVar2.offset + fecVar2.length, i2)) > (max = Math.max(fecVar2.offset, i)) && (!(fecVar2 instanceof nec) || (max == (i3 = fecVar2.offset) && min == i3 + fecVar2.length))) {
                        fec f = f(fecVar2);
                        if (f != null) {
                            f.offset = (max - i) + length;
                            f.length = min - max;
                            arrayList.add(f);
                        }
                    }
                }
            }
        }
    }

    public static String c(String str, String str2) {
        int indexOf = str.indexOf(str2.concat("=\""));
        if (indexOf < 0) {
            return null;
        }
        int length = str2.length() + indexOf + 2;
        int indexOf2 = str.indexOf(34, length);
        return indexOf2 < 0 ? str.substring(length) : str.substring(length, indexOf2);
    }

    public static String d(fec fecVar) {
        return fecVar instanceof jec ? "</b>" : fecVar instanceof uec ? "</i>" : fecVar instanceof dfc ? "</u>" : fecVar instanceof afc ? "</s>" : fecVar instanceof zec ? "</spoiler>" : fecVar instanceof iec ? "</blockquote>" : fecVar instanceof bfc ? "</a>" : fecVar instanceof mec ? "</code>" : fecVar instanceof yec ? TextUtils.isEmpty(fecVar.language) ? "</pre>" : "</code></pre>" : fecVar instanceof nec ? "</emoji>" : "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x01e3, code lost:
    
        if (r13 != (r15 + r8.length)) goto L95;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ue6 e(TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, String str, String str2) {
        boolean z;
        float o;
        float o2;
        int i;
        int max;
        int min;
        boolean z2;
        String str3 = tL_textWithEntities.text;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = tL_textWithEntities2.text;
        String str5 = str4 != null ? str4 : "";
        int length = str3.length();
        int i2 = 0;
        while (i2 < length && Character.isWhitespace(str3.charAt(i2))) {
            i2++;
        }
        while (length > i2 && Character.isWhitespace(str3.charAt(length - 1))) {
            length--;
        }
        ArrayList l = l(str3, tL_textWithEntities.entities, i2, length);
        ArrayList arrayList = new ArrayList();
        int size = l.size();
        int i3 = 0;
        while (true) {
            z = true;
            if (i3 >= size) {
                break;
            }
            Object obj = l.get(i3);
            i3++;
            int[] iArr = (int[]) obj;
            arrayList.add(new int[]{i2, iArr[0]});
            i2 = iArr[1];
        }
        arrayList.add(new int[]{i2, length});
        ArrayList l2 = l(str5, tL_textWithEntities2.entities, 0, str5.length());
        int size2 = l2.size();
        int i4 = size2 > 0 ? ((int[]) l2.get(size2 - 1))[1] : 0;
        if (size2 >= arrayList.size()) {
            ue6 ue6Var = new ue6(tL_textWithEntities2, str5.length());
            ue6Var.c = tL_textWithEntities2;
            ue6Var.d = str5.length();
            ue6Var.h = tL_textWithEntities;
            return ue6Var;
        }
        int[] iArr2 = (int[]) arrayList.get(size2);
        int length2 = str5.length() - i4;
        int i5 = 0;
        for (int i6 = 0; i6 < size2; i6++) {
            i5 += ((int[]) arrayList.get(i6))[1] - ((int[]) arrayList.get(i6))[0];
        }
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < size2; i9++) {
            i7 = (((int[]) l2.get(i9))[0] - i8) + i7;
            i8 = ((int[]) l2.get(i9))[1];
        }
        if (i5 <= 40 || i7 <= 0) {
            o = o(str2);
            o2 = o(str);
        } else {
            o = i7;
            o2 = i5;
        }
        float f = o / o2;
        int i10 = iArr2[1];
        int i11 = iArr2[0];
        int i12 = i10 - i11;
        if (length2 <= 0 || i12 <= 0) {
            i = 0;
        } else {
            float f2 = i12;
            i = 0;
            float min2 = Math.min(1.0f, length2 / (Math.max(0.1f, f) * f2));
            int round = Math.round(f2 * min2) + iArr2[0];
            if (str3.indexOf(32, iArr2[0]) >= 0 && str3.indexOf(32, iArr2[0]) < iArr2[1]) {
                while (round < iArr2[1] && !Character.isWhitespace(str3.charAt(round))) {
                    round++;
                }
            }
            i11 = round;
            if (min2 >= 0.98f) {
                i11 = iArr2[1];
            }
        }
        while (i11 < iArr2[1] && Character.isWhitespace(str3.charAt(i11))) {
            i11++;
        }
        StringBuilder sb = new StringBuilder((length - i11) + str5.length() + 1);
        sb.append(str5);
        if (length2 > 0 && i11 < iArr2[1] && !str5.isEmpty() && !Character.isWhitespace(str5.charAt(str5.length() - 1))) {
            sb.append(' ');
        } else if (length2 > 0 && i11 >= iArr2[1] && size2 + 1 < arrayList.size()) {
            i11 = iArr2[1];
        }
        int length3 = sb.length();
        sb.append((CharSequence) str3, i11, length);
        TLRPC.TL_textWithEntities tL_textWithEntities3 = new TLRPC.TL_textWithEntities();
        tL_textWithEntities3.text = sb.toString();
        tL_textWithEntities3.entities = new ArrayList<>(tL_textWithEntities2.entities);
        ArrayList<fec> arrayList2 = tL_textWithEntities.entities;
        if (arrayList2 != null) {
            int size3 = arrayList2.size();
            int i13 = i;
            while (i13 < size3) {
                fec fecVar = arrayList2.get(i13);
                i13++;
                fec fecVar2 = fecVar;
                if (fecVar2 != null && (min = Math.min(fecVar2.offset + fecVar2.length, length)) > (max = Math.max(fecVar2.offset, i11))) {
                    if (fecVar2 instanceof nec) {
                        int i14 = fecVar2.offset;
                        if (max == i14) {
                            z2 = z;
                        }
                    } else {
                        z2 = z;
                    }
                    fec f3 = f(fecVar2);
                    if (f3 != null) {
                        f3.offset = (max - i11) + length3;
                        f3.length = min - max;
                        tL_textWithEntities3.entities.add(f3);
                    }
                    z = z2;
                }
            }
        }
        ue6 ue6Var2 = new ue6(tL_textWithEntities3, length3);
        ue6Var2.c = tL_textWithEntities2;
        ue6Var2.d = i4;
        ue6Var2.e = iArr2[i];
        ue6Var2.f = iArr2[z ? 1 : 0];
        ue6Var2.g = length;
        ue6Var2.h = tL_textWithEntities;
        return ue6Var2;
    }

    public static fec f(fec fecVar) {
        try {
            SerializedData serializedData = new SerializedData(fecVar.getObjectSize());
            fecVar.serializeToStream(serializedData);
            SerializedData serializedData2 = new SerializedData(serializedData.toByteArray());
            serializedData.cleanup();
            fec TLdeserialize = fec.TLdeserialize(serializedData2, serializedData2.readInt32(false), false);
            serializedData2.cleanup();
            if ((TLdeserialize instanceof nec) && (fecVar instanceof nec)) {
                ((nec) TLdeserialize).document = ((nec) fecVar).document;
            }
            return TLdeserialize;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:192:0x02a6, code lost:
    
        if (r6 == null) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:197:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02e2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02dd A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TLRPC.TL_textWithEntities g(String str, boolean z, ArrayList arrayList) {
        int i;
        int i2;
        char c;
        char c2;
        boolean z2;
        ve6 ve6Var;
        int i3;
        fec jecVar;
        String str2;
        boolean z3;
        fec fecVar;
        int i4;
        int parseInt;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        String str3 = str == null ? "" : str;
        char c3 = '&';
        int i5 = 0;
        int i6 = 62;
        char c4 = '<';
        if (z) {
            int lastIndexOf = str3.lastIndexOf(60);
            if (lastIndexOf >= 0 && str3.indexOf(62, lastIndexOf) < 0) {
                str3 = str3.substring(0, lastIndexOf);
            }
            int lastIndexOf2 = str3.lastIndexOf(38);
            if (lastIndexOf2 >= 0 && str3.length() - lastIndexOf2 <= 5 && str3.indexOf(59, lastIndexOf2) < 0) {
                str3 = str3.substring(0, lastIndexOf2);
            }
        }
        StringBuilder sb = new StringBuilder(str3.length());
        ArrayList arrayList2 = new ArrayList();
        ArrayList<fec> arrayList3 = new ArrayList<>();
        int length = str3.length();
        while (i5 < length) {
            char charAt = str3.charAt(i5);
            if (charAt == c4) {
                int indexOf = str3.indexOf(i6, i5);
                if (indexOf > i5) {
                    int i7 = indexOf + 1;
                    String substring = str3.substring(i5, i7);
                    fec fecVar2 = null;
                    if (arrayList != null && substring.startsWith("<a ") && substring.endsWith("/>")) {
                        try {
                            z2 = true;
                            try {
                                parseInt = Integer.parseInt(c(substring, "href"));
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                        }
                        if (parseInt >= 0) {
                            i2 = length;
                            if (parseInt < arrayList.size()) {
                                ve6Var = (ve6) arrayList.get(parseInt);
                                if (ve6Var == null) {
                                    String str4 = ve6Var.a;
                                    fec f = f(ve6Var.b);
                                    if (f != null) {
                                        f.offset = sb.length();
                                        f.length = str4.length();
                                        arrayList3.add(f);
                                    }
                                    sb.append(str4);
                                    i5 = i7;
                                } else {
                                    int length2 = sb.length();
                                    String lowerCase = substring.toLowerCase();
                                    if (!lowerCase.startsWith("<a ") || !lowerCase.endsWith("/>")) {
                                        String str5 = "s";
                                        if (lowerCase.startsWith("</")) {
                                            String trim = lowerCase.substring(2, lowerCase.length() - 1).trim();
                                            if ("strong".equals(trim)) {
                                                trim = "b";
                                            } else if ("em".equals(trim)) {
                                                trim = "i";
                                            } else if (TeXSymbolParser.DELIMITER_ATTR.equals(trim) || "strike".equals(trim)) {
                                                trim = "s";
                                            } else if ("tg-spoiler".equals(trim)) {
                                                trim = "spoiler";
                                            }
                                            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                                                if (((we6) arrayList2.get(size)).a.equals(trim)) {
                                                    for (int size2 = arrayList2.size() - 1; size2 >= size; size2--) {
                                                        we6 we6Var = (we6) arrayList2.remove(size2);
                                                        fec fecVar3 = we6Var.c;
                                                        if (fecVar3 != null && length2 > (i4 = we6Var.b)) {
                                                            fecVar3.offset = i4;
                                                            fecVar3.length = length2 - i4;
                                                            arrayList3.add(fecVar3);
                                                        }
                                                    }
                                                }
                                            }
                                            z3 = i(trim);
                                            i3 = i7;
                                            if (!z3) {
                                                i5 = i3;
                                            }
                                        } else {
                                            if (lowerCase.equals("<b>") || lowerCase.equals("<strong>")) {
                                                i3 = i7;
                                                jecVar = new jec();
                                                str2 = "b";
                                            } else if (lowerCase.equals("<i>") || lowerCase.equals("<em>")) {
                                                i3 = i7;
                                                jecVar = new uec();
                                                str2 = "i";
                                            } else {
                                                if (lowerCase.equals("<u>")) {
                                                    fecVar2 = new dfc();
                                                    str5 = "u";
                                                } else {
                                                    if (lowerCase.equals("<s>") || lowerCase.equals("<del>") || lowerCase.equals("<strike>")) {
                                                        i3 = i7;
                                                        fecVar2 = new afc();
                                                    } else if (lowerCase.equals("<spoiler>") || lowerCase.equals("<tg-spoiler>")) {
                                                        i3 = i7;
                                                        jecVar = new zec();
                                                        str2 = "spoiler";
                                                    } else {
                                                        if (lowerCase.startsWith("<blockquote")) {
                                                            jecVar = new iec();
                                                            jecVar.collapsed = lowerCase.contains("expandable");
                                                            str5 = "blockquote";
                                                            i3 = i7;
                                                        } else if (lowerCase.startsWith("<a ") || lowerCase.equals("<a>")) {
                                                            i3 = i7;
                                                            jecVar = new bfc();
                                                            String c5 = c(substring, "href");
                                                            jecVar.url = c5;
                                                            str5 = "a";
                                                        } else {
                                                            str2 = "pre";
                                                            if (lowerCase.equals("<pre>")) {
                                                                jecVar = new yec();
                                                                jecVar.language = "";
                                                                i3 = i7;
                                                            } else if (lowerCase.startsWith("<code")) {
                                                                we6 we6Var2 = arrayList2.isEmpty() ? null : (we6) c50.g(z2 ? 1 : 0, arrayList2);
                                                                if (we6Var2 != null && we6Var2.a.equals("pre") && we6Var2.b == length2) {
                                                                    String c6 = c(substring, "class");
                                                                    if (c6 != null && c6.startsWith("language-")) {
                                                                        c6 = c6.substring(9);
                                                                    }
                                                                    if (c6 != null && (fecVar = we6Var2.c) != null) {
                                                                        fecVar.language = c6;
                                                                    }
                                                                } else {
                                                                    fecVar2 = new mec();
                                                                }
                                                                str5 = "code";
                                                            } else if (lowerCase.startsWith("<emoji")) {
                                                                String c7 = c(substring, "doc-id");
                                                                try {
                                                                    nec necVar = new nec();
                                                                    i3 = i7;
                                                                    try {
                                                                        necVar.document_id = Long.parseLong(c7);
                                                                        fecVar2 = necVar;
                                                                    } catch (Exception unused3) {
                                                                    }
                                                                } catch (Exception unused4) {
                                                                    i3 = i7;
                                                                }
                                                                str5 = "emoji";
                                                            } else {
                                                                i3 = i7;
                                                                z3 = i(lowerCase.substring(1, lowerCase.length() - 1).trim());
                                                                if (!z3) {
                                                                }
                                                            }
                                                        }
                                                        str2 = str5;
                                                    }
                                                    jecVar = fecVar2;
                                                    str2 = str5;
                                                }
                                                i3 = i7;
                                                jecVar = fecVar2;
                                                str2 = str5;
                                            }
                                            arrayList2.add(new we6(str2, length2, jecVar));
                                            z3 = true;
                                            if (!z3) {
                                            }
                                        }
                                    }
                                    z3 = z2;
                                    i3 = i7;
                                    if (!z3) {
                                    }
                                }
                                length = i2;
                                c3 = '&';
                                i6 = 62;
                                c4 = '<';
                            }
                            ve6Var = null;
                            if (ve6Var == null) {
                            }
                            length = i2;
                            c3 = '&';
                            i6 = 62;
                            c4 = '<';
                        }
                        i2 = length;
                        ve6Var = null;
                        if (ve6Var == null) {
                        }
                        length = i2;
                        c3 = '&';
                        i6 = 62;
                        c4 = '<';
                    }
                    i2 = length;
                    z2 = true;
                    ve6Var = null;
                    if (ve6Var == null) {
                    }
                    length = i2;
                    c3 = '&';
                    i6 = 62;
                    c4 = '<';
                } else {
                    i2 = length;
                }
                c = '<';
                i6 = 62;
                c2 = '&';
                sb.append(charAt);
                i5++;
            } else {
                i2 = length;
                if (charAt != c3) {
                    c2 = c3;
                    c = '<';
                    i6 = 62;
                } else if (str3.startsWith("&lt;", i5)) {
                    sb.append('<');
                    i5 += 4;
                    c4 = '<';
                    length = i2;
                    c3 = '&';
                    i6 = 62;
                } else {
                    c = '<';
                    if (str3.startsWith("&gt;", i5)) {
                        i6 = 62;
                        sb.append('>');
                        i5 += 4;
                        c4 = '<';
                        length = i2;
                        c3 = '&';
                    } else {
                        i6 = 62;
                        if (str3.startsWith("&amp;", i5)) {
                            c2 = '&';
                            sb.append('&');
                            i5 += 5;
                        } else {
                            c2 = '&';
                            if (str3.startsWith("&quot;", i5)) {
                                sb.append('\"');
                                i5 += 6;
                            }
                        }
                    }
                }
                sb.append(charAt);
                i5++;
            }
            char c8 = c2;
            c4 = c;
            c3 = c8;
            length = i2;
        }
        for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
            we6 we6Var3 = (we6) arrayList2.get(size3);
            int length3 = sb.length();
            fec fecVar4 = we6Var3.c;
            if (fecVar4 != null && length3 > (i = we6Var3.b)) {
                fecVar4.offset = i;
                fecVar4.length = length3 - i;
                arrayList3.add(fecVar4);
            }
        }
        tL_textWithEntities.text = sb.toString();
        tL_textWithEntities.entities = arrayList3;
        a(tL_textWithEntities);
        return tL_textWithEntities;
    }

    public static boolean h(fec fecVar) {
        return (fecVar instanceof ffc) || (fecVar instanceof vec) || (fecVar instanceof rec) || (fecVar instanceof kec);
    }

    public static boolean i(String str) {
        if (str.isEmpty()) {
            return false;
        }
        int indexOf = str.indexOf(32);
        if (indexOf > 0) {
            str = str.substring(0, indexOf);
        }
        switch (str) {
            case "spoiler":
            case "strike":
            case "strong":
            case "a":
            case "b":
            case "i":
            case "s":
            case "u":
            case "em":
            case "nl":
            case "bqe":
            case "del":
            case "pre":
            case "code":
            case "emoji":
            case "tg-spoiler":
            case "blockquote":
                return true;
            default:
                return str.length() >= 2 && str.length() <= 4 && Character.isLetter(str.charAt(0)) && TextUtils.isDigitsOnly(str.substring(1));
        }
    }

    public static String j(fec fecVar) {
        if (fecVar instanceof jec) {
            return "<b>";
        }
        if (fecVar instanceof uec) {
            return "<i>";
        }
        if (fecVar instanceof dfc) {
            return "<u>";
        }
        if (fecVar instanceof afc) {
            return "<s>";
        }
        if (fecVar instanceof zec) {
            return "<spoiler>";
        }
        if (fecVar instanceof iec) {
            return fecVar.collapsed ? "<blockquote expandable>" : "<blockquote>";
        }
        if (fecVar instanceof bfc) {
            StringBuilder sb = new StringBuilder("<a href=\"");
            String str = fecVar.url;
            return c50.k(sb, str != null ? str.replace("\"", "%22") : "", "\">");
        }
        if (fecVar instanceof mec) {
            return "<code>";
        }
        if (!(fecVar instanceof yec)) {
            return fecVar instanceof nec ? zo6.r(new StringBuilder("<emoji doc-id=\""), ((nec) fecVar).document_id, "\">") : "";
        }
        if (TextUtils.isEmpty(fecVar.language)) {
            return "<pre>";
        }
        return "<pre><code class=\"language-" + fecVar.language.replace("\"", "") + "\">";
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c5, code lost:
    
        if (r10 <= r15) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static xe6 k(ue6 ue6Var, TextPaint textPaint, int i) {
        String str;
        xe6 xe6Var = new xe6();
        xe6Var.a = ue6Var.a;
        xe6Var.b = ue6Var.b;
        TLRPC.TL_textWithEntities tL_textWithEntities = ue6Var.c;
        TLRPC.TL_textWithEntities tL_textWithEntities2 = ue6Var.h;
        if (tL_textWithEntities != null && tL_textWithEntities2 != null && ue6Var.e >= 0 && (str = tL_textWithEntities2.text) != null) {
            String str2 = tL_textWithEntities.text;
            if (str2 == null) {
                str2 = "";
            }
            int min = Math.min(ue6Var.g, str.length());
            int max = Math.max(0, Math.min(ue6Var.e, min));
            int max2 = Math.max(max, Math.min(ue6Var.f, min));
            int max3 = Math.max(0, Math.min(ue6Var.d, str2.length()));
            String substring = str2.substring(max3);
            boolean z = true;
            StaticLayout build = StaticLayout.Builder.obtain(substring, 0, substring.length(), textPaint, Math.max(1, i)).setBreakStrategy(0).setHyphenationFrequency(0).build();
            String substring2 = str.substring(max, max2);
            StaticLayout build2 = StaticLayout.Builder.obtain(substring2, 0, substring2.length(), textPaint, Math.max(1, i)).setBreakStrategy(0).setHyphenationFrequency(0).build();
            if (build.getLineCount() <= build2.getLineCount()) {
                if (build.getLineCount() == build2.getLineCount()) {
                    float f = 0.0f;
                    float f2 = 0.0f;
                    for (int i2 = 0; i2 < build.getLineCount(); i2++) {
                        f2 = Math.max(f2, build.getLineWidth(i2));
                    }
                    for (int i3 = 0; i3 < build2.getLineCount(); i3++) {
                        f = Math.max(f, build2.getLineWidth(i3));
                    }
                }
                z = false;
            }
            StringBuilder sb = new StringBuilder((str2.length() + min) - max);
            ArrayList<fec> arrayList = new ArrayList<>();
            b(sb, arrayList, tL_textWithEntities, 0, max3);
            if (z) {
                b(sb, arrayList, tL_textWithEntities, max3, str2.length());
                xe6Var.b = sb.length();
            } else {
                xe6Var.b = sb.length();
                b(sb, arrayList, tL_textWithEntities2, max, max2);
            }
            b(sb, arrayList, tL_textWithEntities2, max2, min);
            TLRPC.TL_textWithEntities tL_textWithEntities3 = new TLRPC.TL_textWithEntities();
            xe6Var.a = tL_textWithEntities3;
            tL_textWithEntities3.text = sb.toString();
            xe6Var.a.entities = arrayList;
            xe6Var.c = max3;
            xe6Var.d = Math.max(build.getLineCount(), build2.getLineCount());
        }
        return xe6Var;
    }

    public static ArrayList l(String str, ArrayList arrayList, int i, int i2) {
        int i3;
        ArrayList arrayList2 = new ArrayList();
        while (i < i2) {
            if (str.charAt(i) == '\n') {
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        fec fecVar = (fec) obj;
                        if (fecVar == null || !m(fecVar) || (i3 = fecVar.offset) >= i || i >= i3 + fecVar.length) {
                        }
                    }
                }
                int i5 = i;
                while (i5 < i2 && str.charAt(i5) == '\n') {
                    i5++;
                }
                arrayList2.add(new int[]{i, i5});
                i = i5;
            }
            i++;
        }
        return arrayList2;
    }

    public static boolean m(fec fecVar) {
        return (fecVar instanceof jec) || (fecVar instanceof uec) || (fecVar instanceof dfc) || (fecVar instanceof afc) || (fecVar instanceof zec) || (fecVar instanceof iec) || (fecVar instanceof bfc) || (fecVar instanceof mec) || (fecVar instanceof yec) || (fecVar instanceof nec);
    }

    public static String n(String str, ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        ArrayList<fec> arrayList4;
        int i;
        int i2;
        if (str == null) {
            return "";
        }
        if (arrayList2 == null) {
            arrayList3 = new ArrayList();
        } else {
            TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
            tL_textWithEntities2.text = str;
            tL_textWithEntities2.entities = new ArrayList<>();
            if (arrayList != null) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    fec fecVar = (fec) obj;
                    if (fecVar != null) {
                        tL_textWithEntities2.entities.add(fecVar);
                    }
                }
            }
            a(tL_textWithEntities2);
            ArrayList arrayList5 = new ArrayList();
            ArrayList<fec> arrayList6 = tL_textWithEntities2.entities;
            int size2 = arrayList6.size();
            int i4 = 0;
            while (i4 < size2) {
                fec fecVar2 = arrayList6.get(i4);
                i4++;
                fec fecVar3 = fecVar2;
                int i5 = fecVar3.offset;
                int i6 = fecVar3.length + i5;
                if (h(fecVar3) && i5 >= 0 && i6 > i5 && i6 <= str.length()) {
                    ArrayList<fec> arrayList7 = tL_textWithEntities2.entities;
                    int size3 = arrayList7.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size3) {
                            tL_textWithEntities = tL_textWithEntities2;
                            arrayList4 = arrayList6;
                            arrayList5.add(fecVar3);
                            break;
                        }
                        fec fecVar4 = arrayList7.get(i7);
                        i7++;
                        fec fecVar5 = fecVar4;
                        if (fecVar5 != fecVar3 && (m(fecVar5) || h(fecVar5))) {
                            int i8 = fecVar5.offset;
                            tL_textWithEntities = tL_textWithEntities2;
                            int i9 = fecVar5.length + i8;
                            if (i9 > i5 && i8 < i6) {
                                arrayList4 = arrayList6;
                                if ((fecVar5 instanceof bfc) || (fecVar5 instanceof mec) || (fecVar5 instanceof yec) || (fecVar5 instanceof nec) || ((h(fecVar5) && (i8 < i5 || (i8 == i5 && i9 > i6))) || i8 > i5 || i9 < i6)) {
                                    break;
                                }
                                tL_textWithEntities2 = tL_textWithEntities;
                                arrayList6 = arrayList4;
                            } else {
                                tL_textWithEntities2 = tL_textWithEntities;
                            }
                        }
                    }
                    tL_textWithEntities2 = tL_textWithEntities;
                    arrayList6 = arrayList4;
                }
            }
            Collections.sort(arrayList5, new ic6((byte) 5));
            for (int size4 = arrayList5.size() - 1; size4 > 0; size4--) {
                int i10 = size4 - 1;
                if (((fec) arrayList5.get(size4)).offset < ((fec) arrayList5.get(i10)).offset + ((fec) arrayList5.get(i10)).length) {
                    arrayList5.remove(size4);
                }
            }
            arrayList3 = arrayList5;
        }
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        byte b = 4;
        if (arrayList != null) {
            int size5 = arrayList.size();
            int i11 = 0;
            while (i11 < size5) {
                Object obj2 = arrayList.get(i11);
                i11++;
                fec fecVar6 = (fec) obj2;
                if (fecVar6 != null && m(fecVar6) && fecVar6.length > 0 && (i2 = fecVar6.offset) >= 0 && i2 < str.length()) {
                    arrayList9.add(fecVar6);
                }
            }
            Collections.sort(arrayList9, new ic6(b));
        }
        StringBuilder sb = new StringBuilder(str.length() + (arrayList9.size() << 4));
        ArrayList arrayList10 = new ArrayList();
        int length = str.length();
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 <= length) {
            int size6 = arrayList10.size();
            int i15 = 0;
            while (true) {
                if (i15 >= size6) {
                    i = i14;
                    break;
                }
                Object obj3 = arrayList10.get(i15);
                i15++;
                fec fecVar7 = (fec) obj3;
                if (Math.min(length, fecVar7.offset + fecVar7.length) == i12) {
                    ArrayList arrayList11 = new ArrayList();
                    int size7 = arrayList10.size();
                    int i16 = 0;
                    while (true) {
                        if (i16 >= arrayList10.size()) {
                            break;
                        }
                        fec fecVar8 = (fec) arrayList10.get(i16);
                        if (Math.min(length, fecVar8.offset + fecVar8.length) == i12) {
                            size7 = i16;
                            break;
                        }
                        i16++;
                    }
                    int size8 = arrayList10.size() - 1;
                    while (size8 >= size7) {
                        fec fecVar9 = (fec) arrayList10.remove(size8);
                        sb.append(d(fecVar9));
                        int i17 = i14;
                        if (Math.min(length, fecVar9.offset + fecVar9.length) != i12) {
                            arrayList11.add(0, fecVar9);
                        }
                        size8--;
                        i14 = i17;
                    }
                    i = i14;
                    int size9 = arrayList11.size();
                    int i18 = 0;
                    while (i18 < size9) {
                        Object obj4 = arrayList11.get(i18);
                        i18++;
                        fec fecVar10 = (fec) obj4;
                        sb.append(j(fecVar10));
                        arrayList10.add(fecVar10);
                    }
                }
            }
            if (i12 == length) {
                break;
            }
            int i19 = i;
            while (i19 < arrayList9.size() && ((fec) arrayList9.get(i19)).offset == i12) {
                int i20 = i19 + 1;
                fec fecVar11 = (fec) arrayList9.get(i19);
                sb.append(j(fecVar11));
                arrayList10.add(fecVar11);
                i19 = i20;
            }
            if (i13 < arrayList3.size() && ((fec) arrayList3.get(i13)).offset == i12) {
                int i21 = i13 + 1;
                fec fecVar12 = (fec) arrayList3.get(i13);
                int size10 = arrayList8.size();
                if (size10 < 16 || sb.length() - ((Integer) arrayList8.get(size10 - 16)).intValue() >= 520) {
                    arrayList8.add(Integer.valueOf(sb.length()));
                    sb.append("<a href=\"");
                    sb.append(arrayList2.size());
                    sb.append("\" />");
                    arrayList2.add(new ve6(str.substring(i12, fecVar12.length + i12), fecVar12));
                    i12 += fecVar12.length - 1;
                    i13 = i21;
                    i12++;
                    i14 = i19;
                } else {
                    i13 = i21;
                }
            }
            char charAt = str.charAt(i12);
            if (charAt == '<') {
                sb.append("&lt;");
            } else if (charAt == '>') {
                sb.append("&gt;");
            } else if (charAt == '&') {
                sb.append("&amp;");
            } else {
                sb.append(charAt);
            }
            i12++;
            i14 = i19;
        }
        for (int size11 = arrayList10.size() - 1; size11 >= 0; size11--) {
            sb.append(d((fec) arrayList10.get(size11)));
        }
        return sb.toString();
    }

    public static float o(String str) {
        if ("zh".equals(str)) {
            return 0.33f;
        }
        if ("ko".equals(str)) {
            return 0.55f;
        }
        return ("ar".equals(str) || "fa".equals(str)) ? 0.9f : 1.0f;
    }
}
