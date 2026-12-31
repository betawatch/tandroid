// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.HashMap;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class vm9 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x052c, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A(ArrayList arrayList, ArrayList arrayList2, HashMap hashMap) {
        int i;
        int i2;
        int i3;
        int i4;
        TL_keyboard.InlineButtonType v;
        String str;
        int i5;
        CharSequence w;
        String str2;
        int i6;
        um9 um9Var;
        CharSequence w2;
        int size = arrayList.size();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            SpannableStringBuilder spannableStringBuilder = null;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                um9 um9Var2 = (um9) obj;
                boolean z = um9Var2.b;
                ArrayList arrayList3 = um9Var2.e;
                if (!z) {
                    String str3 = um9Var2.a;
                    str3.getClass();
                    switch (str3.hashCode()) {
                        case -1999048254:
                            if (str3.equals("spoiler")) {
                                i = i7;
                                break;
                            }
                            i = -1;
                            break;
                        case -1377687758:
                            if (str3.equals("button")) {
                                i = 1;
                                break;
                            }
                            i = -1;
                            break;
                        case -891985998:
                            if (str3.equals("strike")) {
                                i = 2;
                                break;
                            }
                            i = -1;
                            break;
                        case -891980137:
                            if (str3.equals("strong")) {
                                i = 3;
                                break;
                            }
                            i = -1;
                            break;
                        case ws7.h1 /* 97 */:
                            if (str3.equals("a")) {
                                i = 4;
                                break;
                            }
                            i = -1;
                            break;
                        case ws7.i1 /* 98 */:
                            if (str3.equals("b")) {
                                i = 5;
                                break;
                            }
                            i = -1;
                            break;
                        case ws7.p1 /* 105 */:
                            if (str3.equals("i")) {
                                i = 6;
                                break;
                            }
                            i = -1;
                            break;
                        case ws7.z1 /* 115 */:
                            if (str3.equals("s")) {
                                i = 7;
                                break;
                            }
                            i = -1;
                            break;
                        case ws7.B1 /* 117 */:
                            if (str3.equals("u")) {
                                i = 8;
                                break;
                            }
                            i = -1;
                            break;
                        case 3152:
                            if (str3.equals("br")) {
                                i = 9;
                                break;
                            }
                            i = -1;
                            break;
                        case 3240:
                            if (str3.equals("em")) {
                                i = 10;
                                break;
                            }
                            i = -1;
                            break;
                        case 3712:
                            if (str3.equals("tt")) {
                                i = 11;
                                break;
                            }
                            i = -1;
                            break;
                        case 99339:
                            if (str3.equals(TeXSymbolParser.DELIMITER_ATTR)) {
                                i = 12;
                                break;
                            }
                            i = -1;
                            break;
                        case 114240:
                            if (str3.equals("sub")) {
                                i = 13;
                                break;
                            }
                            i = -1;
                            break;
                        case 114254:
                            if (str3.equals("sup")) {
                                i = 14;
                                break;
                            }
                            i = -1;
                            break;
                        case 3059181:
                            if (str3.equals("code")) {
                                i = 15;
                                break;
                            }
                            i = -1;
                            break;
                        case 3148879:
                            if (str3.equals("font")) {
                                i = 16;
                                break;
                            }
                            i = -1;
                            break;
                        case 3536714:
                            if (str3.equals("span")) {
                                i = 17;
                                break;
                            }
                            i = -1;
                            break;
                        case 1438365596:
                            if (str3.equals("animated-emoji")) {
                                i = 18;
                                break;
                            }
                            i = -1;
                            break;
                        default:
                            i = -1;
                            break;
                    }
                    switch (i) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                            int i9 = i7;
                            if (spannableStringBuilder == null) {
                                spannableStringBuilder = new SpannableStringBuilder();
                            }
                            SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
                            h(spannableStringBuilder2, um9Var2, 0, null, 0L);
                            i7 = i9;
                            spannableStringBuilder = spannableStringBuilder2;
                            break;
                        default:
                            t(arrayList2, spannableStringBuilder);
                            switch (str3.hashCode()) {
                                case -1857640538:
                                    if (str3.equals("summary")) {
                                        i2 = i7;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case -1274639644:
                                    if (str3.equals("figure")) {
                                        i2 = 1;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case -1268861541:
                                    if (str3.equals("footer")) {
                                        i2 = 2;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case ws7.w1 /* 112 */:
                                    if (str3.equals("p")) {
                                        i2 = 3;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 3273:
                                    if (str3.equals("h1")) {
                                        i2 = 4;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 3274:
                                    if (str3.equals("h2")) {
                                        i2 = 5;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 3275:
                                    if (str3.equals("h3")) {
                                        i2 = 6;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 3276:
                                    if (str3.equals("h4")) {
                                        i2 = 7;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 3277:
                                    if (str3.equals("h5")) {
                                        i2 = 8;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 3278:
                                    if (str3.equals("h6")) {
                                        i2 = 9;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 3338:
                                    if (str3.equals("hr")) {
                                        i2 = 10;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 3549:
                                    if (str3.equals("ol")) {
                                        i2 = 11;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 3696:
                                    if (str3.equals("td")) {
                                        i2 = 12;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 3700:
                                    if (str3.equals("th")) {
                                        i2 = 13;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 3710:
                                    if (str3.equals("tr")) {
                                        i2 = 14;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 3735:
                                    if (str3.equals("ul")) {
                                        i2 = 15;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 99473:
                                    if (str3.equals("div")) {
                                        i2 = 16;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 104387:
                                    if (str3.equals("img")) {
                                        i2 = 17;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 111267:
                                    if (str3.equals("pre")) {
                                        i2 = 18;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 93166550:
                                    if (str3.equals(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                        i2 = 19;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 110115790:
                                    if (str3.equals("table")) {
                                        i2 = 20;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 110157846:
                                    if (str3.equals("tbody")) {
                                        i2 = 21;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 110326868:
                                    if (str3.equals("thead")) {
                                        i2 = 22;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 112202875:
                                    if (str3.equals(MediaStreamTrack.VIDEO_TRACK_KIND)) {
                                        i2 = 23;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 1303202319:
                                    if (str3.equals("blockquote")) {
                                        i2 = 24;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 1557721666:
                                    if (str3.equals("details")) {
                                        i2 = 25;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                case 1901043637:
                                    if (str3.equals("location")) {
                                        i2 = 26;
                                        break;
                                    }
                                    i2 = -1;
                                    break;
                                default:
                                    i2 = -1;
                                    break;
                            }
                            switch (i2) {
                                case 0:
                                    i3 = i7;
                                    b(arrayList2, new ilc(), um9Var2);
                                    break;
                                case 1:
                                    int size2 = arrayList3.size();
                                    int i10 = 0;
                                    hm0 hm0Var = null;
                                    CharSequence charSequence = null;
                                    while (i10 < size2) {
                                        Object obj2 = arrayList3.get(i10);
                                        i10++;
                                        um9 um9Var3 = (um9) obj2;
                                        if (!um9Var3.b) {
                                            if ("figcaption".equals(um9Var3.a)) {
                                                charSequence = w(um9Var3);
                                            } else if (hm0Var == null) {
                                                hm0Var = m(um9Var3);
                                            }
                                        }
                                    }
                                    if (hm0Var == null) {
                                        if (charSequence != null && charSequence.length() > 0) {
                                            ilc ilcVar = new ilc();
                                            ilcVar.text = eq9.f(charSequence);
                                            i3 = 0;
                                            arrayList2.add(new hm0(ilcVar, 0, 0));
                                            break;
                                        }
                                    } else {
                                        if (charSequence != null && charSequence.length() > 0) {
                                            I(hm0Var.b, charSequence);
                                        }
                                        arrayList2.add(hm0Var);
                                    }
                                    i3 = 0;
                                    break;
                                case 2:
                                    b(arrayList2, new tkc(), um9Var2);
                                    i3 = 0;
                                    break;
                                case 3:
                                    b(arrayList2, new ilc(), um9Var2);
                                    i3 = 0;
                                    break;
                                case 4:
                                    b(arrayList2, new wkc(), um9Var2);
                                    i3 = 0;
                                    break;
                                case 5:
                                    b(arrayList2, new xkc(), um9Var2);
                                    i3 = 0;
                                    break;
                                case 6:
                                    b(arrayList2, new ykc(), um9Var2);
                                    i3 = 0;
                                    break;
                                case 7:
                                    b(arrayList2, new zkc(), um9Var2);
                                    i3 = 0;
                                    break;
                                case 8:
                                    b(arrayList2, new alc(), um9Var2);
                                    i3 = 0;
                                    break;
                                case 9:
                                    b(arrayList2, new blc(), um9Var2);
                                    i3 = 0;
                                    break;
                                case 10:
                                    int i11 = i7;
                                    arrayList2.add(new hm0(new nkc(), i11, i11));
                                    i3 = 0;
                                    break;
                                case 11:
                                case 15:
                                    i4 = 0;
                                    D(um9Var2, arrayList2, 0, "ol".equals(str3));
                                    i3 = i4;
                                    break;
                                case 12:
                                case 13:
                                case 14:
                                case 21:
                                case 22:
                                    A(arrayList3, arrayList2, hashMap);
                                    i3 = 0;
                                    break;
                                case 16:
                                    String a = um9Var2.a("class");
                                    String lowerCase = a == null ? "" : a.toLowerCase();
                                    if (!lowerCase.contains("button-row")) {
                                        if (lowerCase.contains("collage")) {
                                            a(B(um9Var2, false), arrayList2);
                                        } else if (lowerCase.contains("slideshow")) {
                                            a(B(um9Var2, true), arrayList2);
                                        } else {
                                            b(arrayList2, new ilc(), um9Var2);
                                        }
                                        i3 = 0;
                                        break;
                                    } else {
                                        hkc hkcVar = new hkc();
                                        String a2 = um9Var2.a("data-align");
                                        hkcVar.align_left = "left".equalsIgnoreCase(a2);
                                        hkcVar.align_center = "center".equalsIgnoreCase(a2);
                                        hkcVar.align_right = "right".equalsIgnoreCase(a2);
                                        int size3 = arrayList3.size();
                                        int i12 = 0;
                                        while (i12 < size3) {
                                            Object obj3 = arrayList3.get(i12);
                                            i12++;
                                            um9 um9Var4 = (um9) obj3;
                                            if (hkcVar.buttons.size() >= 8) {
                                                i4 = 0;
                                                arrayList2.add(new hm0(hkcVar, 0, 0));
                                                i3 = i4;
                                                break;
                                            } else if (!um9Var4.b && "button".equals(um9Var4.a) && (v = v(um9Var4)) != null) {
                                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                e(spannableStringBuilder3, um9Var4, 0, null, 0L);
                                                CharSequence L = L(spannableStringBuilder3);
                                                if (L.length() != 0) {
                                                    TL_keyboard.PageButton pageButton = new TL_keyboard.PageButton();
                                                    pageButton.text = eq9.f(L);
                                                    pageButton.type = v;
                                                    pageButton.style = u(um9Var4);
                                                    hkcVar.buttons.add(pageButton);
                                                }
                                            }
                                        }
                                        i4 = 0;
                                        arrayList2.add(new hm0(hkcVar, 0, 0));
                                        i3 = i4;
                                    }
                                    break;
                                case 17:
                                    a(m(um9Var2), arrayList2);
                                    i3 = 0;
                                    break;
                                case 18:
                                    llc llcVar = new llc();
                                    String[] strArr = {"language", "lang", "lng"};
                                    int i13 = 0;
                                    while (true) {
                                        if (i13 >= 3) {
                                            str = null;
                                        } else {
                                            str = um9Var2.a(strArr[i13]);
                                            if (str == null) {
                                                i13++;
                                            }
                                        }
                                    }
                                    llcVar.language = str;
                                    b(arrayList2, llcVar, um9Var2);
                                    i3 = 0;
                                    break;
                                case 19:
                                    a(m(um9Var2), arrayList2);
                                    i3 = 0;
                                    break;
                                case 20:
                                    slc slcVar = new slc();
                                    slcVar.title = new isc();
                                    slcVar.rows = new ArrayList<>();
                                    slcVar.bordered = um9Var2.b("border");
                                    String a3 = um9Var2.a("class");
                                    slcVar.striped = a3 != null && a3.toLowerCase().contains("striped");
                                    slcVar.compact = a3 != null && a3.toLowerCase().contains("compact");
                                    p(um9Var2, slcVar);
                                    if (slcVar.rows.isEmpty()) {
                                        lmc lmcVar = new lmc();
                                        ArrayList<kmc> arrayList4 = new ArrayList<>();
                                        lmcVar.cells = arrayList4;
                                        arrayList4.add(gqe.f());
                                        slcVar.rows.add(lmcVar);
                                    }
                                    arrayList2.add(new hm0(slcVar, 0, 0));
                                    i3 = 0;
                                    break;
                                case 23:
                                    a(m(um9Var2), arrayList2);
                                    i3 = 0;
                                    break;
                                case 24:
                                    String a4 = um9Var2.a("class");
                                    if (a4 != null && a4.toLowerCase().contains("pull")) {
                                        int size4 = arrayList3.size();
                                        int i14 = i7;
                                        while (true) {
                                            if (i14 < size4) {
                                                Object obj4 = arrayList3.get(i14);
                                                i14++;
                                                um9Var = (um9) obj4;
                                                if (um9Var.b || !"cite".equals(um9Var.a)) {
                                                }
                                            } else {
                                                um9Var = null;
                                            }
                                        }
                                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                                        f(spannableStringBuilder4, um9Var2);
                                        mlc mlcVar = new mlc();
                                        cq9.b(mlcVar, L(spannableStringBuilder4));
                                        urc f = (um9Var == null || (w2 = w(um9Var)) == null || w2.length() == 0) ? null : eq9.f(w2);
                                        if (f != null) {
                                            mlcVar.caption_text = f;
                                        }
                                        arrayList2.add(new hm0(mlcVar, i7, i7));
                                        i3 = i7;
                                        break;
                                    } else {
                                        int size5 = arrayList3.size();
                                        int i15 = i7;
                                        int i16 = i15;
                                        um9 um9Var5 = null;
                                        while (i15 < size5) {
                                            Object obj5 = arrayList3.get(i15);
                                            i15++;
                                            um9 um9Var6 = (um9) obj5;
                                            if (!um9Var6.b && (str2 = um9Var6.a) != null) {
                                                if (!"cite".equals(str2)) {
                                                    String str4 = um9Var6.a;
                                                    str4.getClass();
                                                    switch (str4.hashCode()) {
                                                        case -1999048254:
                                                            if (str4.equals("spoiler")) {
                                                                i6 = i7;
                                                                break;
                                                            }
                                                            i6 = -1;
                                                            break;
                                                        case -1377687758:
                                                            if (str4.equals("button")) {
                                                                i6 = 1;
                                                                break;
                                                            }
                                                            i6 = -1;
                                                            break;
                                                        case -891985998:
                                                            if (str4.equals("strike")) {
                                                                i6 = 2;
                                                                break;
                                                            }
                                                            i6 = -1;
                                                            break;
                                                        case -891980137:
                                                            if (str4.equals("strong")) {
                                                                i6 = 3;
                                                                break;
                                                            }
                                                            i6 = -1;
                                                            break;
                                                        case ws7.h1 /* 97 */:
                                                            if (str4.equals("a")) {
                                                                i6 = 4;
                                                                break;
                                                            }
                                                            i6 = -1;
                                                            break;
                                                        case ws7.i1 /* 98 */:
                                                            if (str4.equals("b")) {
                                                                i6 = 5;
                                                                break;
                                                            }
                                                            i6 = -1;
                                                            break;
                                                        case ws7.p1 /* 105 */:
                                                            if (str4.equals("i")) {
                                                                i6 = 6;
                                                                break;
                                                            }
                                                            i6 = -1;
                                                            break;
                                                        case ws7.z1 /* 115 */:
                                                            if (str4.equals("s")) {
                                                                i6 = 7;
                                                                break;
                                                            }
                                                            i6 = -1;
                                                            break;
                                                        case ws7.B1 /* 117 */:
                                                            if (str4.equals("u")) {
                                                                i6 = 8;
                                                                break;
                                                            }
                                                            i6 = -1;
                                                            break;
                                                        case 3152:
                                                            if (str4.equals("br")) {
                                                                i6 = 9;
                                                                break;
                                                            }
                                                            i6 = -1;
                                                            break;
                                                        case 3240:
                                                            if (str4.equals("em")) {
                                                                i6 = 10;
                                                                break;
                                                            }
                                                            i6 = -1;
                                                            break;
                                                        case 3712:
                                                            if (str4.equals("tt")) {
                                                                i6 = 11;
                                                                break;
                                                            }
                                                            i6 = -1;
                                                            break;
                                                        case 99339:
                                                            if (str4.equals(TeXSymbolParser.DELIMITER_ATTR)) {
                                                                i6 = 12;
                                                                break;
                                                            }
                                                            i6 = -1;
                                                            break;
                                                        case 114240:
                                                            if (str4.equals("sub")) {
                                                                i6 = 13;
                                                                break;
                                                            }
                                                            i6 = -1;
                                                            break;
                                                        case 114254:
                                                            if (str4.equals("sup")) {
                                                                i6 = 14;
                                                                break;
                                                            }
                                                            i6 = -1;
                                                            break;
                                                        case 3059181:
                                                            if (str4.equals("code")) {
                                                                i6 = 15;
                                                                break;
                                                            }
                                                            i6 = -1;
                                                            break;
                                                        case 3148879:
                                                            if (str4.equals("font")) {
                                                                i6 = 16;
                                                                break;
                                                            }
                                                            i6 = -1;
                                                            break;
                                                        case 3536714:
                                                            if (str4.equals("span")) {
                                                                i6 = 17;
                                                                break;
                                                            }
                                                            i6 = -1;
                                                            break;
                                                        case 1438365596:
                                                            if (str4.equals("animated-emoji")) {
                                                                i6 = 18;
                                                                break;
                                                            }
                                                            i6 = -1;
                                                            break;
                                                        default:
                                                            i6 = -1;
                                                            break;
                                                    }
                                                    switch (i6) {
                                                        case 0:
                                                        case 1:
                                                        case 2:
                                                        case 3:
                                                        case 4:
                                                        case 5:
                                                        case 6:
                                                        case 7:
                                                        case 8:
                                                        case 9:
                                                        case 10:
                                                        case 11:
                                                        case 12:
                                                        case 13:
                                                        case 14:
                                                        case 15:
                                                        case 16:
                                                        case 17:
                                                        case 18:
                                                            break;
                                                        default:
                                                            i16 = 1;
                                                            break;
                                                    }
                                                } else if (um9Var5 == null) {
                                                    um9Var5 = um9Var6;
                                                }
                                            }
                                        }
                                        urc f2 = (um9Var5 == null || (w = w(um9Var5)) == null || w.length() == 0) ? null : eq9.f(w);
                                        if (i16 == 0) {
                                            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                                            f(spannableStringBuilder5, um9Var2);
                                            dkc dkcVar = new dkc();
                                            dkcVar.collapsed = (um9Var2.b("data-collapsed") || um9Var2.b("collapsed")) ? 1 : i7;
                                            cq9.b(dkcVar, L(spannableStringBuilder5));
                                            if (f2 != null) {
                                                dkcVar.caption_text = f2;
                                            }
                                            arrayList2.add(new hm0(dkcVar, i7, i7));
                                        } else {
                                            long a5 = tj9.a();
                                            int size6 = arrayList2.size();
                                            ArrayList arrayList5 = new ArrayList();
                                            int size7 = arrayList3.size();
                                            int i17 = i7;
                                            while (i17 < size7) {
                                                Object obj6 = arrayList3.get(i17);
                                                i17++;
                                                um9 um9Var7 = (um9) obj6;
                                                if (um9Var7.b || !"cite".equals(um9Var7.a)) {
                                                    arrayList5.add(um9Var7);
                                                }
                                            }
                                            A(arrayList5, arrayList2, hashMap);
                                            if (arrayList2.size() == size6) {
                                                i5 = 0;
                                                arrayList2.add(new hm0(new ilc(), 0, 0));
                                                while (size6 < arrayList2.size()) {
                                                    ((hm0) arrayList2.get(size6)).k.add(i5, Long.valueOf(a5));
                                                    size6++;
                                                }
                                                if (f2 != null && hashMap != null) {
                                                    hashMap.put(Long.valueOf(a5), f2);
                                                }
                                            }
                                            i5 = 0;
                                        }
                                        i3 = 0;
                                        break;
                                    }
                                    break;
                                case 25:
                                    mkc mkcVar = new mkc();
                                    mkcVar.open = um9Var2.b("open");
                                    mkcVar.blocks = new ArrayList<>();
                                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
                                    ArrayList arrayList6 = new ArrayList();
                                    int size8 = arrayList3.size();
                                    int i18 = i7;
                                    while (i18 < size8) {
                                        Object obj7 = arrayList3.get(i18);
                                        i18++;
                                        um9 um9Var8 = (um9) obj7;
                                        if (um9Var8.b || !"summary".equals(um9Var8.a)) {
                                            arrayList6.add(um9Var8);
                                        } else {
                                            e(spannableStringBuilder6, um9Var8, 0, null, 0L);
                                        }
                                    }
                                    mkcVar.title = eq9.f(L(spannableStringBuilder6));
                                    arrayList2.add(new hm0(mkcVar, i7, i7));
                                    int size9 = arrayList2.size();
                                    A(arrayList6, arrayList2, hashMap);
                                    if (arrayList2.size() == size9) {
                                        arrayList2.add(new hm0(new ilc(), i7, i7));
                                    }
                                    hm0 hm0Var2 = new hm0(new ilc(), i7, i7);
                                    hm0Var2.i = true;
                                    arrayList2.add(hm0Var2);
                                    i3 = i7;
                                    break;
                                case 26:
                                    a(m(um9Var2), arrayList2);
                                    i3 = i7;
                                    break;
                                default:
                                    if (!arrayList3.isEmpty()) {
                                        A(arrayList3, arrayList2, hashMap);
                                    }
                                    i3 = i7;
                                    break;
                            }
                            i7 = i3;
                            break;
                    }
                } else if (!x(um9Var2.c)) {
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    spannableStringBuilder.append((CharSequence) q(um9Var2.c));
                }
            }
            t(arrayList2, spannableStringBuilder);
            return;
        }
    }

    public static hm0 B(um9 um9Var, boolean z) {
        wjc olcVar = z ? new olc() : new jkc();
        ArrayList l3 = om9.l3(olcVar);
        ArrayList arrayList = um9Var.e;
        int size = arrayList.size();
        CharSequence charSequence = null;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            um9 um9Var2 = (um9) obj;
            if (!um9Var2.b) {
                if ("figcaption".equals(um9Var2.a)) {
                    charSequence = w(um9Var2);
                } else {
                    boolean equals = MediaStreamTrack.VIDEO_TRACK_KIND.equals(um9Var2.a);
                    if (equals || "img".equals(um9Var2.a)) {
                        long E = E(um9Var2.a("src"));
                        if (E > 0) {
                            wjc y = y(E, equals, um9Var2.b("data-spoiler"));
                            J(y);
                            l3.add(y);
                        }
                    }
                }
            }
        }
        if (l3.isEmpty()) {
            return null;
        }
        if (l3.size() == 1) {
            wjc wjcVar = (wjc) l3.get(0);
            if (charSequence != null && charSequence.length() > 0) {
                I(wjcVar, charSequence);
            }
            return new hm0(wjcVar, 0, 0);
        }
        J(olcVar);
        if (charSequence != null && charSequence.length() > 0) {
            I(olcVar, charSequence);
        }
        return new hm0(olcVar, 0, 0);
    }

    public static int C(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            return Integer.parseInt(str.trim());
        } catch (Exception unused) {
            return i;
        }
    }

    public static void D(um9 um9Var, ArrayList arrayList, int i, boolean z) {
        String a;
        ArrayList arrayList2;
        int i2;
        int i3 = i + 1;
        ArrayList arrayList3 = um9Var.e;
        int size = arrayList3.size();
        int i4 = 1;
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList3.get(i5);
            i5++;
            um9 um9Var2 = (um9) obj;
            if (!um9Var2.b && "li".equals(um9Var2.a)) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = um9Var2.e;
                int size2 = arrayList5.size();
                int i6 = 0;
                while (i6 < size2) {
                    int i7 = i6 + 1;
                    um9 um9Var3 = (um9) arrayList5.get(i6);
                    if (!um9Var3.b && ("ul".equals(um9Var3.a) || "ol".equals(um9Var3.a))) {
                        arrayList4.add(um9Var3);
                    } else if (um9Var3.b) {
                        spannableStringBuilder.append((CharSequence) q(um9Var3.c));
                    } else {
                        arrayList2 = arrayList5;
                        i2 = size2;
                        h(spannableStringBuilder, um9Var3, 0, null, 0L);
                        arrayList5 = arrayList2;
                        i6 = i7;
                        size2 = i2;
                    }
                    arrayList2 = arrayList5;
                    i2 = size2;
                    arrayList5 = arrayList2;
                    i6 = i7;
                    size2 = i2;
                }
                ilc ilcVar = new ilc();
                ilcVar.text = eq9.f(L(spannableStringBuilder));
                hm0 hm0Var = new hm0(ilcVar, i3, z ? i4 : 0);
                hm0Var.e = um9Var2.b("data-checkbox") || ((a = um9Var2.a("class")) != null && a.toLowerCase().contains("checkbox"));
                hm0Var.f = um9Var2.b("data-checked");
                arrayList.add(hm0Var);
                int size3 = arrayList4.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj2 = arrayList4.get(i8);
                    i8++;
                    um9 um9Var4 = (um9) obj2;
                    D(um9Var4, arrayList, i3, "ol".equals(um9Var4.a));
                }
                i4++;
            }
        }
    }

    public static long E(String str) {
        if (str == null) {
            return 0L;
        }
        try {
            return Long.parseLong(str.trim());
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static void F(StringBuilder sb, ArrayList arrayList, int[] iArr, int i, int i2, int i3, int i4, int i5, wc4 wc4Var, boolean z, int i6, HashMap hashMap) {
        int i7;
        ArrayList arrayList2;
        boolean z2;
        String str;
        String str2;
        StringBuilder sb2 = sb;
        ArrayList arrayList3 = arrayList;
        int i8 = i;
        wc4 wc4Var2 = wc4Var;
        int i9 = i6;
        ArrayList arrayList4 = wc4Var2.a;
        while (true) {
            int i10 = iArr[0];
            if (i10 > i8) {
                return;
            }
            hm0 hm0Var = (hm0) arrayList3.get(i10);
            if (!hm0Var.i) {
                if (hm0Var.k.size() > i9) {
                    wc4Var2.d(sb2);
                    Long l = (Long) ((hm0) arrayList3.get(iArr[0])).k.get(i9);
                    long longValue = l.longValue();
                    int i11 = iArr[0];
                    while (true) {
                        int i12 = i11 + 1;
                        if (i12 > i8) {
                            break;
                        }
                        hm0 hm0Var2 = (hm0) arrayList3.get(i12);
                        if (hm0Var2.k.size() <= i9 || ((Long) hm0Var2.k.get(i9)).longValue() != longValue) {
                            break;
                        } else {
                            i11 = i12;
                        }
                    }
                    sb2.append("<blockquote>");
                    int i13 = i11;
                    wc4 wc4Var3 = new wc4((byte) 2);
                    F(sb2, arrayList3, iArr, i13, i2, i3, i4, i5, wc4Var3, z, i9 + 1, hashMap);
                    wc4Var3.d(sb2);
                    c(sb2, hashMap != null ? k((urc) hashMap.get(l)) : null);
                    sb2.append("</blockquote>");
                    i8 = i;
                    i9 = i6;
                } else {
                    if (om9.C3(hm0Var)) {
                        wc4Var2.d(sb2);
                        hm0 hm0Var3 = (hm0) arrayList3.get(iArr[0]);
                        sb2.append(((mkc) hm0Var3.b).open ? "<details open>" : "<details>");
                        sb2.append("<summary>");
                        g(sb2, K(hm0Var3, iArr[0], i2, i3, i4, i5));
                        sb2.append("</summary>");
                        iArr[0] = iArr[0] + 1;
                        wc4 wc4Var4 = new wc4((byte) 2);
                        F(sb2, arrayList3, iArr, i, i2, i3, i4, i5, wc4Var4, true, i6, hashMap);
                        arrayList2 = arrayList3;
                        i7 = i;
                        wc4Var4.d(sb2);
                        int i14 = iArr[0];
                        if (i14 <= i7 && i14 < arrayList2.size() && ((hm0) arrayList2.get(iArr[0])).i) {
                            iArr[0] = iArr[0] + 1;
                        }
                        sb2.append("</details>");
                    } else {
                        i7 = i;
                        arrayList2 = arrayList3;
                        boolean z3 = true;
                        if (hm0Var.c <= 0 || l(hm0Var.b) == null) {
                            wc4Var2.d(sb2);
                            int i15 = iArr[0];
                            wjc wjcVar = hm0Var.b;
                            if (wjcVar instanceof nkc) {
                                sb2.append("<hr>");
                            } else if (wjcVar instanceof hkc) {
                                hkc hkcVar = (hkc) wjcVar;
                                sb2.append("<div class=\"button-row\"");
                                if (hkcVar.align_left) {
                                    sb2.append(" data-align=\"left\"");
                                } else if (hkcVar.align_center) {
                                    sb2.append(" data-align=\"center\"");
                                } else if (hkcVar.align_right) {
                                    sb2.append(" data-align=\"right\"");
                                } else {
                                    sb2.append(" data-align=\"fill\"");
                                }
                                sb2.append(">");
                                ArrayList<TL_keyboard.PageButton> arrayList5 = hkcVar.buttons;
                                if (arrayList5 != null) {
                                    int size = arrayList5.size();
                                    int i16 = 0;
                                    while (i16 < size) {
                                        TL_keyboard.PageButton pageButton = arrayList5.get(i16);
                                        i16++;
                                        TL_keyboard.PageButton pageButton2 = pageButton;
                                        if (pageButton2 != null) {
                                            d(sb2, pageButton2.text, pageButton2.type, pageButton2.style);
                                        }
                                    }
                                }
                                sb2.append("</div>");
                            } else if (wjcVar instanceof slc) {
                                H(sb2, (slc) wjcVar);
                            } else if (wjcVar instanceof jlc) {
                                G(sb2, "img", ((jlc) wjcVar).photo_id, hm0Var.g, wjcVar);
                                sb2 = sb;
                            } else if (wjcVar instanceof wlc) {
                                sb2 = sb;
                                G(sb2, MediaStreamTrack.VIDEO_TRACK_KIND, ((wlc) wjcVar).video_id, hm0Var.g, wjcVar);
                            } else if (wjcVar instanceof zjc) {
                                sb2 = sb;
                                G(sb2, MediaStreamTrack.AUDIO_TRACK_KIND, ((zjc) wjcVar).audio_id, hm0Var.g, wjcVar);
                            } else if (wjcVar instanceof okc) {
                                sb2 = sb;
                                G(sb2, "document", ((okc) wjcVar).document_id, hm0Var.g, wjcVar);
                            } else {
                                sb2 = sb;
                                String str3 = "<figcaption>";
                                if (om9.G3(wjcVar)) {
                                    String str4 = wjcVar instanceof olc ? "slideshow" : "collage";
                                    sb2.append("<div class=\"");
                                    sb2.append(str4);
                                    sb2.append("\">");
                                    ArrayList l3 = om9.l3(wjcVar);
                                    if (l3 != null) {
                                        int i17 = 0;
                                        while (i17 < l3.size()) {
                                            wjc wjcVar2 = (wjc) l3.get(i17);
                                            ArrayList arrayList6 = hm0Var.h;
                                            f47 f47Var = (arrayList6 == null || i17 >= arrayList6.size()) ? null : (f47) hm0Var.h.get(i17);
                                            if (wjcVar2 instanceof wlc) {
                                                z2 = z3;
                                                long j = ((wlc) wjcVar2).video_id;
                                                if (j != 0) {
                                                    str = str3;
                                                    i(sb2, MediaStreamTrack.VIDEO_TRACK_KIND, j, f47Var, wjcVar2);
                                                } else {
                                                    str = str3;
                                                }
                                            } else {
                                                z2 = z3;
                                                str = str3;
                                                if (wjcVar2 instanceof jlc) {
                                                    long j2 = ((jlc) wjcVar2).photo_id;
                                                    if (j2 != 0) {
                                                        sb2 = sb;
                                                        i(sb2, "img", j2, f47Var, wjcVar2);
                                                        i17++;
                                                        str3 = str;
                                                        z3 = z2;
                                                    }
                                                }
                                            }
                                            sb2 = sb;
                                            i17++;
                                            str3 = str;
                                            z3 = z2;
                                        }
                                    }
                                    String str5 = str3;
                                    SpannableStringBuilder o = o(wjcVar);
                                    if (o != null && o.length() > 0) {
                                        sb2.append(str5);
                                        g(sb2, o);
                                        sb2.append("</figcaption>");
                                    }
                                    sb2.append("</div>");
                                } else if (wjcVar instanceof elc) {
                                    elc elcVar = (elc) wjcVar;
                                    SpannableStringBuilder o2 = o(elcVar);
                                    boolean z4 = o2 != null && o2.length() > 0;
                                    if (z4) {
                                        sb2.append("<figure>");
                                    }
                                    sb2.append("<location");
                                    if (elcVar.geo != null) {
                                        sb2.append(" lat=\"");
                                        sb2.append(elcVar.geo.lat);
                                        sb2.append('\"');
                                        sb2.append(" long=\"");
                                        sb2.append(elcVar.geo._long);
                                        sb2.append('\"');
                                        if (elcVar.geo.access_hash != 0) {
                                            sb2.append(" access=\"");
                                            sb2.append(elcVar.geo.access_hash);
                                            sb2.append('\"');
                                        }
                                    }
                                    if (elcVar.zoom != 0) {
                                        sb2.append(" zoom=\"");
                                        sb2.append(elcVar.zoom);
                                        sb2.append('\"');
                                    }
                                    if (elcVar.w != 0) {
                                        sb2.append(" w=\"");
                                        sb2.append(elcVar.w);
                                        sb2.append('\"');
                                    }
                                    if (elcVar.h != 0) {
                                        sb2.append(" h=\"");
                                        sb2.append(elcVar.h);
                                        sb2.append('\"');
                                    }
                                    sb2.append(" />");
                                    if (z4) {
                                        sb2.append("<figcaption>");
                                        g(sb2, o2);
                                        sb2.append("</figcaption></figure>");
                                    }
                                } else {
                                    String l2 = l(wjcVar);
                                    if (l2 == null) {
                                        SpannableStringBuilder o3 = o(wjcVar);
                                        if (o3 != null && o3.length() > 0) {
                                            sb2.append("<p>");
                                            g(sb2, o3);
                                            sb2.append("</p>");
                                        }
                                    } else if (wjcVar instanceof llc) {
                                        String str6 = ((llc) wjcVar).language;
                                        if (TextUtils.isEmpty(str6)) {
                                            sb2.append("<pre>");
                                        } else {
                                            sb2.append("<pre language=\"");
                                            sb2.append(s(str6));
                                            sb2.append("\">");
                                        }
                                        g(sb2, K(hm0Var, i15, i2, i3, i4, i5));
                                        sb2.append("</pre>");
                                    } else if (wjcVar instanceof mlc) {
                                        sb2.append("<blockquote class=\"pull\">");
                                        g(sb2, K(hm0Var, i15, i2, i3, i4, i5));
                                        c(sb2, k(((mlc) wjcVar).caption_text));
                                        sb2.append("</blockquote>");
                                    } else if (wjcVar instanceof dkc) {
                                        dkc dkcVar = (dkc) wjcVar;
                                        if (dkcVar.collapsed) {
                                            sb2.append("<blockquote collapsed>");
                                        } else {
                                            sb2.append("<blockquote>");
                                        }
                                        g(sb2, K(hm0Var, i15, i2, i3, i4, i5));
                                        c(sb2, k(dkcVar.caption_text));
                                        sb2.append("</blockquote>");
                                    } else {
                                        sb2.append('<');
                                        sb2.append(l2);
                                        sb2.append('>');
                                        g(sb2, K(hm0Var, i15, i2, i3, i4, i5));
                                        sb2.append("</");
                                        sb2.append(l2);
                                        sb2.append('>');
                                    }
                                }
                                iArr[0] = iArr[0] + 1;
                                wc4Var2 = wc4Var;
                            }
                            iArr[0] = iArr[0] + 1;
                            wc4Var2 = wc4Var;
                        } else {
                            int i18 = hm0Var.c;
                            boolean z5 = hm0Var.d > 0;
                            while (arrayList4.size() > i18) {
                                wc4Var2.c(sb2);
                            }
                            while (true) {
                                str2 = "<ul>";
                                if (arrayList4.size() >= i18) {
                                    break;
                                }
                                if (z5) {
                                    str2 = "<ol>";
                                }
                                sb2.append(str2);
                                arrayList4.add(Boolean.valueOf(z5));
                            }
                            if (!arrayList4.isEmpty() && ((Boolean) c50.g(1, arrayList4)).booleanValue() != z5) {
                                wc4Var2.c(sb2);
                                sb2.append(z5 ? "<ol>" : "<ul>");
                                arrayList4.add(Boolean.valueOf(z5));
                            }
                            sb2.append("<li>");
                            g(sb2, K(hm0Var, iArr[0], i2, i3, i4, i5));
                            sb2.append("</li>");
                            iArr[0] = iArr[0] + 1;
                        }
                    }
                    i9 = i6;
                    arrayList3 = arrayList2;
                    i8 = i7;
                }
            } else if (z) {
                return;
            } else {
                iArr[0] = iArr[0] + 1;
            }
        }
    }

    public static void G(StringBuilder sb, String str, long j, f47 f47Var, wjc wjcVar) {
        if (j != 0) {
            SpannableStringBuilder o = o(wjcVar);
            boolean z = o != null && o.length() > 0;
            if (z) {
                sb.append("<figure>");
            }
            i(sb, str, j, f47Var, wjcVar);
            if (z) {
                sb.append("<figcaption>");
                g(sb, o);
                sb.append("</figcaption></figure>");
            }
        }
    }

    public static void H(StringBuilder sb, slc slcVar) {
        ArrayList<kmc> arrayList;
        sb.append("<table");
        if (slcVar.bordered) {
            sb.append(" border=\"1\"");
        }
        if (slcVar.striped || slcVar.compact) {
            sb.append(" class=\"");
            if (slcVar.striped) {
                sb.append("striped");
            }
            if (slcVar.striped && slcVar.compact) {
                sb.append(' ');
            }
            if (slcVar.compact) {
                sb.append("compact");
            }
            sb.append('\"');
        }
        sb.append('>');
        urc urcVar = slcVar.title;
        SpannableStringBuilder r = urcVar != null ? eq9.r(urcVar, null, true) : null;
        if (r != null && r.length() > 0) {
            sb.append("<caption>");
            g(sb, r);
            sb.append("</caption>");
        }
        ArrayList<lmc> arrayList2 = slcVar.rows;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                lmc lmcVar = arrayList2.get(i);
                i++;
                lmc lmcVar2 = lmcVar;
                sb.append("<tr>");
                if (lmcVar2 != null && (arrayList = lmcVar2.cells) != null) {
                    int size2 = arrayList.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        kmc kmcVar = arrayList.get(i2);
                        i2++;
                        kmc kmcVar2 = kmcVar;
                        if (kmcVar2 != null) {
                            String str = kmcVar2.header ? "th" : "td";
                            sb.append('<');
                            sb.append(str);
                            int i3 = kmcVar2.colspan;
                            if (i3 <= 1) {
                                i3 = 0;
                            }
                            if (i3 > 0) {
                                sb.append(" colspan=\"");
                                sb.append(i3);
                                sb.append('\"');
                            }
                            int i4 = kmcVar2.rowspan;
                            if (i4 <= 1) {
                                i4 = 0;
                            }
                            if (i4 > 0) {
                                sb.append(" rowspan=\"");
                                sb.append(i4);
                                sb.append('\"');
                            }
                            String str2 = kmcVar2.align_right ? "right" : kmcVar2.align_center ? "center" : null;
                            if (str2 != null) {
                                sb.append(" align=\"");
                                sb.append(str2);
                                sb.append('\"');
                            }
                            String str3 = kmcVar2.valign_bottom ? "bottom" : kmcVar2.valign_middle ? "middle" : null;
                            if (str3 != null) {
                                sb.append(" valign=\"");
                                sb.append(str3);
                                sb.append('\"');
                            }
                            sb.append('>');
                            g(sb, gqe.h(kmcVar2));
                            sb.append("</");
                            sb.append(str);
                            sb.append('>');
                        }
                    }
                }
                sb.append("</tr>");
            }
        }
        sb.append("</table>");
    }

    public static void I(wjc wjcVar, CharSequence charSequence) {
        ylc ylcVar = new ylc();
        ylcVar.text = eq9.f(charSequence);
        ylcVar.credit = new isc();
        wjcVar.caption = ylcVar;
    }

    public static void J(wjc wjcVar) {
        ylc ylcVar = new ylc();
        ylcVar.text = new isc();
        ylcVar.credit = new isc();
        wjcVar.caption = ylcVar;
    }

    public static CharSequence K(hm0 hm0Var, int i, int i2, int i3, int i4, int i5) {
        boolean C3 = om9.C3(hm0Var);
        wjc wjcVar = hm0Var.b;
        CharSequence r = C3 ? eq9.r(((mkc) wjcVar).title, null, true) : cq9.z(wjcVar);
        if (r == null) {
            r = "";
        }
        int length = r.length();
        int max = i == i2 ? Math.max(0, Math.min(i4, length)) : 0;
        int max2 = i == i3 ? Math.max(0, Math.min(i5, length)) : length;
        if (max > max2) {
            int i6 = max;
            max = max2;
            max2 = i6;
        }
        return (max == 0 && max2 == length) ? r : r.subSequence(max, max2);
    }

    public static CharSequence L(SpannableStringBuilder spannableStringBuilder) {
        char charAt;
        int length = spannableStringBuilder.length();
        int i = 0;
        while (i < length && ((charAt = spannableStringBuilder.charAt(i)) == ' ' || charAt == '\n' || charAt == '\t' || charAt == '\r')) {
            i++;
        }
        while (length > i) {
            char charAt2 = spannableStringBuilder.charAt(length - 1);
            if (charAt2 != ' ' && charAt2 != '\n' && charAt2 != '\t' && charAt2 != '\r') {
                break;
            }
            length--;
        }
        return (i == 0 && length == spannableStringBuilder.length()) ? spannableStringBuilder : spannableStringBuilder.subSequence(i, length);
    }

    public static void a(hm0 hm0Var, ArrayList arrayList) {
        if (hm0Var != null) {
            arrayList.add(hm0Var);
        }
    }

    public static void b(ArrayList arrayList, wjc wjcVar, um9 um9Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        e(spannableStringBuilder, um9Var, 0, null, 0L);
        cq9.b(wjcVar, L(spannableStringBuilder));
        arrayList.add(new hm0(wjcVar, 0, 0));
    }

    public static void c(StringBuilder sb, SpannableStringBuilder spannableStringBuilder) {
        if (spannableStringBuilder == null || spannableStringBuilder.length() == 0) {
            return;
        }
        sb.append("<cite>");
        g(sb, spannableStringBuilder);
        sb.append("</cite>");
    }

    public static void d(StringBuilder sb, urc urcVar, TL_keyboard.InlineButtonType inlineButtonType, src srcVar) {
        if (cn9.c(inlineButtonType)) {
            sb.append("<button");
            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                sb.append(" data-type=\"url\" data-url=\"");
                sb.append(s(((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url));
                sb.append("\"");
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                sb.append(" data-type=\"copy\" data-copy-text=\"");
                sb.append(s(((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text));
                sb.append("\"");
            } else if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                sb.append(" data-type=\"user-profile\" data-user-id=\"");
                sb.append(((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id);
                sb.append("\"");
            }
            if (srcVar != null) {
                qp8.A(" data-style=\"", srcVar.bg_primary ? "primary" : srcVar.bg_danger ? "danger" : srcVar.bg_success ? "success" : "default", "\"", sb);
            }
            sb.append(">");
            g(sb, eq9.r(urcVar, null, true));
            sb.append("</button>");
        }
    }

    public static void e(SpannableStringBuilder spannableStringBuilder, um9 um9Var, int i, String str, long j) {
        SpannableStringBuilder spannableStringBuilder2;
        int i2;
        String str2;
        long j2;
        ArrayList arrayList = um9Var.e;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            um9 um9Var2 = (um9) obj;
            if (um9Var2.b) {
                spannableStringBuilder2 = spannableStringBuilder;
                i2 = i;
                str2 = str;
                j2 = j;
                j(spannableStringBuilder2, q(um9Var2.c), i2, str2, j2);
            } else {
                spannableStringBuilder2 = spannableStringBuilder;
                i2 = i;
                str2 = str;
                j2 = j;
                h(spannableStringBuilder2, um9Var2, i2, str2, j2);
            }
            spannableStringBuilder = spannableStringBuilder2;
            i = i2;
            str = str2;
            j = j2;
        }
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, um9 um9Var) {
        SpannableStringBuilder spannableStringBuilder2;
        ArrayList arrayList = um9Var.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            um9 um9Var2 = (um9) obj;
            if (um9Var2.b) {
                spannableStringBuilder2 = spannableStringBuilder;
                j(spannableStringBuilder2, q(um9Var2.c), 0, null, 0L);
            } else {
                spannableStringBuilder2 = spannableStringBuilder;
                if (!"cite".equals(um9Var2.a)) {
                    h(spannableStringBuilder2, um9Var2, 0, null, 0L);
                }
            }
            spannableStringBuilder = spannableStringBuilder2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x017a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void g(StringBuilder sb, CharSequence charSequence) {
        int i;
        cn9 cn9Var;
        long j;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        int i11 = 0;
        if (!(charSequence instanceof Spanned)) {
            r(sb, charSequence, 0, charSequence.length());
            return;
        }
        Spanned spanned = (Spanned) charSequence;
        int length = charSequence.length();
        int i12 = 0;
        while (i12 < length) {
            cn9[] cn9VarArr = (cn9[]) spanned.getSpans(i12, Math.min(length, i12 + 1), cn9.class);
            int length2 = cn9VarArr.length;
            int i13 = i11;
            while (true) {
                if (i13 >= length2) {
                    i = -1;
                    cn9Var = null;
                    break;
                }
                cn9Var = cn9VarArr[i13];
                int spanStart = spanned.getSpanStart(cn9Var);
                i = spanned.getSpanEnd(cn9Var);
                if (spanStart <= i12 && i > i12) {
                    break;
                } else {
                    i13++;
                }
            }
            if (cn9Var != null) {
                TL_iv.textButton textbutton = cn9Var.a;
                if (textbutton != null && cn9.c(textbutton.type)) {
                    d(sb, textbutton.text, textbutton.type, textbutton.style);
                }
                i12 = Math.min(length, i);
            } else {
                int nextSpanTransition = spanned.nextSpanTransition(i12, length, CharacterStyle.class);
                rte[] rteVarArr = (rte[]) spanned.getSpans(i12, nextSpanTransition, rte.class);
                int length3 = rteVarArr.length;
                int i14 = i11;
                int i15 = i14;
                while (i14 < length3) {
                    qte qteVar = rteVarArr[i14].b;
                    if (qteVar != null) {
                        i15 |= qteVar.a;
                    }
                    i14++;
                }
                gff[] gffVarArr = (gff[]) spanned.getSpans(i12, nextSpanTransition, gff.class);
                String url = gffVarArr.length > 0 ? gffVarArr[i11].getURL() : null;
                pn[] pnVarArr = (pn[]) spanned.getSpans(i12, nextSpanTransition, pn.class);
                if (pnVarArr.length > 0) {
                    pn pnVar = pnVarArr[i11];
                    if (!pnVar.standard) {
                        j = pnVar.getDocumentId();
                        i2 = i15 & 256;
                        if (i2 != 0) {
                            sb.append("<spoiler>");
                        }
                        i3 = i15 & 1;
                        if (i3 != 0) {
                            sb.append("<b>");
                        }
                        i4 = i15 & 2;
                        if (i4 != 0) {
                            sb.append("<i>");
                        }
                        i5 = i15 & 16;
                        if (i5 != 0) {
                            sb.append("<u>");
                        }
                        i6 = i15 & 8;
                        if (i6 != 0) {
                            sb.append("<s>");
                        }
                        i7 = i15 & 4;
                        Spanned spanned2 = spanned;
                        if (i7 != 0) {
                            sb.append("<code>");
                        }
                        i8 = i15 & TLObject.FLAG_14;
                        if (i8 != 0) {
                            sb.append("<sub>");
                        }
                        i9 = 32768 & i15;
                        if (i9 != 0) {
                            sb.append("<sup>");
                        }
                        i10 = i15 & 65536;
                        if (i10 != 0) {
                            sb.append("<mark>");
                        }
                        if (url != null) {
                            sb.append("<a href=\"");
                            sb.append(s(url));
                            sb.append("\">");
                        }
                        if (j != 0) {
                            sb.append("<animated-emoji data-document-id=\"");
                            sb.append(j);
                            sb.append("\">");
                        }
                        r(sb, charSequence, i12, nextSpanTransition);
                        if (j != 0) {
                            sb.append("</animated-emoji>");
                        }
                        if (url != null) {
                            sb.append("</a>");
                        }
                        if (i10 != 0) {
                            sb.append("</mark>");
                        }
                        if (i9 != 0) {
                            sb.append("</sup>");
                        }
                        if (i8 != 0) {
                            sb.append("</sub>");
                        }
                        if (i7 != 0) {
                            sb.append("</code>");
                        }
                        if (i6 != 0) {
                            sb.append("</s>");
                        }
                        if (i5 != 0) {
                            sb.append("</u>");
                        }
                        if (i4 != 0) {
                            sb.append("</i>");
                        }
                        if (i3 != 0) {
                            sb.append("</b>");
                        }
                        if (i2 != 0) {
                            sb.append("</spoiler>");
                        }
                        i12 = nextSpanTransition;
                        spanned = spanned2;
                        i11 = 0;
                    }
                }
                j = 0;
                i2 = i15 & 256;
                if (i2 != 0) {
                }
                i3 = i15 & 1;
                if (i3 != 0) {
                }
                i4 = i15 & 2;
                if (i4 != 0) {
                }
                i5 = i15 & 16;
                if (i5 != 0) {
                }
                i6 = i15 & 8;
                if (i6 != 0) {
                }
                i7 = i15 & 4;
                Spanned spanned22 = spanned;
                if (i7 != 0) {
                }
                i8 = i15 & TLObject.FLAG_14;
                if (i8 != 0) {
                }
                i9 = 32768 & i15;
                if (i9 != 0) {
                }
                i10 = i15 & 65536;
                if (i10 != 0) {
                }
                if (url != null) {
                }
                if (j != 0) {
                }
                r(sb, charSequence, i12, nextSpanTransition);
                if (j != 0) {
                }
                if (url != null) {
                }
                if (i10 != 0) {
                }
                if (i9 != 0) {
                }
                if (i8 != 0) {
                }
                if (i7 != 0) {
                }
                if (i6 != 0) {
                }
                if (i5 != 0) {
                }
                if (i4 != 0) {
                }
                if (i3 != 0) {
                }
                if (i2 != 0) {
                }
                i12 = nextSpanTransition;
                spanned = spanned22;
                i11 = 0;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void h(SpannableStringBuilder spannableStringBuilder, um9 um9Var, int i, String str, long j) {
        int i2;
        String str2;
        int i3;
        long j2;
        TL_keyboard.InlineButtonType v;
        if ("button".equals(um9Var.a) && (v = v(um9Var)) != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            e(spannableStringBuilder2, um9Var, i, str, j);
            if (spannableStringBuilder2.length() > 0) {
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                TL_iv.textButton textbutton = new TL_iv.textButton();
                textbutton.text = eq9.f(spannableStringBuilder2);
                textbutton.type = v;
                textbutton.style = u(um9Var);
                spannableStringBuilder.setSpan(new cn9(textbutton), length, spannableStringBuilder.length(), 33);
            }
            return;
        }
        String str3 = um9Var.a;
        str3.getClass();
        switch (str3) {
            case "spoiler":
                i2 = i | 256;
                str2 = str;
                j2 = j;
                if (um9Var.e.isEmpty() || um9Var.b) {
                    e(spannableStringBuilder, um9Var, i2, str2, j2);
                    break;
                }
                break;
            case "strike":
            case "s":
            case "del":
                i2 = i | 8;
                str2 = str;
                j2 = j;
                if (um9Var.e.isEmpty()) {
                    break;
                }
                e(spannableStringBuilder, um9Var, i2, str2, j2);
                break;
            case "strong":
            case "b":
                i2 = i | 1;
                str2 = str;
                j2 = j;
                if (um9Var.e.isEmpty()) {
                }
                e(spannableStringBuilder, um9Var, i2, str2, j2);
                break;
            case "a":
                String a = um9Var.a("href");
                if (a != null) {
                    str2 = a;
                    i2 = i;
                    j2 = j;
                    if (um9Var.e.isEmpty()) {
                    }
                    e(spannableStringBuilder, um9Var, i2, str2, j2);
                    break;
                }
                i2 = i;
                str2 = str;
                j2 = j;
                if (um9Var.e.isEmpty()) {
                }
                e(spannableStringBuilder, um9Var, i2, str2, j2);
                break;
            case "i":
            case "em":
                i2 = i | 2;
                str2 = str;
                j2 = j;
                if (um9Var.e.isEmpty()) {
                }
                e(spannableStringBuilder, um9Var, i2, str2, j2);
                break;
            case "u":
                i2 = i | 16;
                str2 = str;
                j2 = j;
                if (um9Var.e.isEmpty()) {
                }
                e(spannableStringBuilder, um9Var, i2, str2, j2);
                break;
            case "br":
                j(spannableStringBuilder, "\n", i, str, j);
                break;
            case "tt":
            case "code":
                i2 = i | 4;
                str2 = str;
                j2 = j;
                if (um9Var.e.isEmpty()) {
                }
                e(spannableStringBuilder, um9Var, i2, str2, j2);
                break;
            case "sub":
                i2 = i | TLObject.FLAG_14;
                str2 = str;
                j2 = j;
                if (um9Var.e.isEmpty()) {
                }
                e(spannableStringBuilder, um9Var, i2, str2, j2);
                break;
            case "sup":
                i3 = 32768;
                i2 = i3 | i;
                str2 = str;
                j2 = j;
                if (um9Var.e.isEmpty()) {
                }
                e(spannableStringBuilder, um9Var, i2, str2, j2);
                break;
            case "mark":
                i3 = 65536;
                i2 = i3 | i;
                str2 = str;
                j2 = j;
                if (um9Var.e.isEmpty()) {
                }
                e(spannableStringBuilder, um9Var, i2, str2, j2);
                break;
            case "animated-emoji":
                String a2 = um9Var.a("data-document-id");
                if (a2 != null) {
                    try {
                        j2 = Long.parseLong(a2.trim());
                        i2 = i;
                        str2 = str;
                    } catch (Exception unused) {
                    }
                    if (um9Var.e.isEmpty()) {
                    }
                    e(spannableStringBuilder, um9Var, i2, str2, j2);
                    break;
                }
                i2 = i;
                str2 = str;
                j2 = j;
                if (um9Var.e.isEmpty()) {
                }
                e(spannableStringBuilder, um9Var, i2, str2, j2);
                break;
            default:
                i2 = i;
                str2 = str;
                j2 = j;
                if (um9Var.e.isEmpty()) {
                }
                e(spannableStringBuilder, um9Var, i2, str2, j2);
                break;
        }
    }

    public static void i(StringBuilder sb, String str, long j, f47 f47Var, wjc wjcVar) {
        sb.append('<');
        sb.append(str);
        sb.append(" src=\"");
        sb.append(j);
        sb.append('\"');
        if (f47Var != null) {
            if (f47Var.j > 0) {
                sb.append(" width=\"");
                sb.append(f47Var.j);
                sb.append('\"');
            }
            if (f47Var.k > 0) {
                sb.append(" height=\"");
                sb.append(f47Var.k);
                sb.append('\"');
            }
        }
        if ((wjcVar instanceof jlc) && ((jlc) wjcVar).spoiler) {
            sb.append(" data-spoiler=\"1\"");
        }
        if ((wjcVar instanceof wlc) && ((wlc) wjcVar).spoiler) {
            sb.append(" data-spoiler=\"1\"");
        }
        sb.append(" />");
    }

    public static void j(SpannableStringBuilder spannableStringBuilder, String str, int i, String str2, long j) {
        if (str.length() != 0) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) str);
            int length2 = spannableStringBuilder.length();
            if (j != 0) {
                spannableStringBuilder.setSpan(new pn(j, (Paint.FontMetricsInt) null), length, length2, 33);
            }
            if (i != 0) {
                qte qteVar = new qte();
                qteVar.a = i & 114975;
                spannableStringBuilder.setSpan(new rte(qteVar, pm.M(oia.S0)), length, length2, 33);
            }
            if (str2 != null) {
                spannableStringBuilder.setSpan(eq9.k(str2), length, length2, 33);
            }
        }
    }

    public static SpannableStringBuilder k(urc urcVar) {
        if (urcVar != null && !(urcVar instanceof isc)) {
            SpannableStringBuilder r = eq9.r(urcVar, null, true);
            if (r.length() > 0) {
                return r;
            }
        }
        return null;
    }

    public static String l(wjc wjcVar) {
        if (wjcVar instanceof wkc) {
            return "h1";
        }
        if (wjcVar instanceof xkc) {
            return "h2";
        }
        if (wjcVar instanceof ykc) {
            return "h3";
        }
        if (wjcVar instanceof zkc) {
            return "h4";
        }
        if (wjcVar instanceof alc) {
            return "h5";
        }
        if (wjcVar instanceof blc) {
            return "h6";
        }
        if ((wjcVar instanceof dkc) || (wjcVar instanceof mlc)) {
            return "blockquote";
        }
        if (wjcVar instanceof llc) {
            return "pre";
        }
        if (wjcVar instanceof tkc) {
            return "footer";
        }
        if (wjcVar instanceof ilc) {
            return "p";
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static hm0 m(um9 um9Var) {
        double parseDouble;
        String a;
        String str = um9Var.a;
        str.getClass();
        switch (str) {
            case "div":
                String a2 = um9Var.a("class");
                String lowerCase = a2 == null ? "" : a2.toLowerCase();
                if (lowerCase.contains("slideshow")) {
                    return B(um9Var, true);
                }
                if (lowerCase.contains("collage")) {
                    return B(um9Var, false);
                }
                return null;
            case "img":
                return n(um9Var, false);
            case "audio":
                long E = E(um9Var.a("src"));
                if (E <= 0) {
                    return null;
                }
                zjc zjcVar = new zjc();
                zjcVar.audio_id = E;
                J(zjcVar);
                return new hm0(zjcVar, 0, 0);
            case "video":
                return n(um9Var, true);
            case "document":
                long E2 = E(um9Var.a("src"));
                if (E2 <= 0) {
                    return null;
                }
                okc okcVar = new okc();
                okcVar.document_id = E2;
                J(okcVar);
                return new hm0(okcVar, 0, 0);
            case "location":
                elc elcVar = new elc();
                nyb nybVar = new nyb();
                String a3 = um9Var.a("lat");
                double d = 0.0d;
                if (a3 != null) {
                    try {
                        parseDouble = Double.parseDouble(a3.trim());
                    } catch (Exception unused) {
                    }
                    nybVar.lat = parseDouble;
                    a = um9Var.a("long");
                    if (a != null) {
                        try {
                            d = Double.parseDouble(a.trim());
                        } catch (Exception unused2) {
                        }
                    }
                    nybVar._long = d;
                    nybVar.access_hash = E(um9Var.a("access"));
                    elcVar.geo = nybVar;
                    elcVar.zoom = C(15, um9Var.a("zoom"));
                    elcVar.w = C(600, um9Var.a("w"));
                    elcVar.h = C(400, um9Var.a("h"));
                    J(elcVar);
                    return new hm0(elcVar, 0, 0);
                }
                parseDouble = 0.0d;
                nybVar.lat = parseDouble;
                a = um9Var.a("long");
                if (a != null) {
                }
                nybVar._long = d;
                nybVar.access_hash = E(um9Var.a("access"));
                elcVar.geo = nybVar;
                elcVar.zoom = C(15, um9Var.a("zoom"));
                elcVar.w = C(600, um9Var.a("w"));
                elcVar.h = C(400, um9Var.a("h"));
                J(elcVar);
                return new hm0(elcVar, 0, 0);
            default:
                return null;
        }
    }

    public static hm0 n(um9 um9Var, boolean z) {
        long E = E(um9Var.a("src"));
        if (E <= 0) {
            return null;
        }
        wjc y = y(E, z, um9Var.b("data-spoiler"));
        J(y);
        return new hm0(y, 0, 0);
    }

    public static SpannableStringBuilder o(wjc wjcVar) {
        ylc ylcVar;
        urc urcVar;
        if (wjcVar != null && (ylcVar = wjcVar.caption) != null && (urcVar = ylcVar.text) != null) {
            SpannableStringBuilder r = eq9.r(urcVar, null, true);
            if (r.length() > 0) {
                return r;
            }
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static void p(um9 um9Var, slc slcVar) {
        String lowerCase;
        int indexOf;
        ArrayList arrayList = um9Var.e;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            um9 um9Var2 = (um9) obj;
            if (!um9Var2.b) {
                String str = um9Var2.a;
                str.getClass();
                int i3 = -1;
                switch (str.hashCode()) {
                    case 3710:
                        if (str.equals("tr")) {
                            i3 = i;
                            break;
                        }
                        break;
                    case 110157846:
                        if (str.equals("tbody")) {
                            i3 = 1;
                            break;
                        }
                        break;
                    case 110277346:
                        if (str.equals("tfoot")) {
                            i3 = 2;
                            break;
                        }
                        break;
                    case 110326868:
                        if (str.equals("thead")) {
                            i3 = 3;
                            break;
                        }
                        break;
                    case 552573414:
                        if (str.equals("caption")) {
                            i3 = 4;
                            break;
                        }
                        break;
                }
                switch (i3) {
                    case 0:
                        ArrayList<lmc> arrayList2 = slcVar.rows;
                        lmc lmcVar = new lmc();
                        lmcVar.cells = new ArrayList<>();
                        ArrayList arrayList3 = um9Var2.e;
                        int size2 = arrayList3.size();
                        int i4 = i;
                        while (i4 < size2) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            um9 um9Var3 = (um9) obj2;
                            if (!um9Var3.b) {
                                if ("td".equals(um9Var3.a) || "th".equals(um9Var3.a)) {
                                    kmc kmcVar = new kmc();
                                    kmcVar.colspan = C(i, um9Var3.a("colspan"));
                                    kmcVar.rowspan = C(i, um9Var3.a("rowspan"));
                                    gqe.d(kmcVar, w(um9Var3));
                                    gqe.l(kmcVar, ("th".equals(um9Var3.a) || um9Var3.b("header")) ? 1 : i);
                                    String a = um9Var3.a("align");
                                    if (a == null) {
                                        String a2 = um9Var3.a("style");
                                        if (a2 != null && (indexOf = (lowerCase = a2.toLowerCase()).indexOf("text-align")) >= 0) {
                                            if (lowerCase.indexOf("center", indexOf) >= 0) {
                                                a = "center";
                                            } else if (lowerCase.indexOf("right", indexOf) >= 0) {
                                                a = "right";
                                            }
                                        }
                                        a = null;
                                    }
                                    if ("center".equalsIgnoreCase(a)) {
                                        gqe.k(kmcVar, 1);
                                    } else if ("right".equalsIgnoreCase(a)) {
                                        gqe.k(kmcVar, 2);
                                    }
                                    String a3 = um9Var3.a("valign");
                                    if ("middle".equalsIgnoreCase(a3)) {
                                        gqe.m(kmcVar, 1);
                                    } else if ("bottom".equalsIgnoreCase(a3)) {
                                        gqe.m(kmcVar, 2);
                                    }
                                    lmcVar.cells.add(kmcVar);
                                }
                            }
                            i = 0;
                        }
                        if (lmcVar.cells.isEmpty()) {
                            lmcVar.cells.add(gqe.f());
                        }
                        arrayList2.add(lmcVar);
                        break;
                    case 1:
                    case 2:
                    case 3:
                        p(um9Var2, slcVar);
                        break;
                    case 4:
                        slcVar.title = eq9.f(w(um9Var2));
                        break;
                }
                i = 0;
            }
        }
    }

    public static String q(String str) {
        String substring;
        String str2;
        if (str == null) {
            return "";
        }
        if (str.indexOf(38) < 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int i = 0;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt != '&') {
                sb.append(charAt);
            } else {
                int i2 = i + 1;
                int indexOf = str.indexOf(59, i2);
                if (indexOf < 0 || indexOf - i > 12) {
                    sb.append(charAt);
                } else {
                    substring = str.substring(i2, indexOf);
                    switch (substring) {
                        case "gt":
                            str2 = ">";
                            break;
                        case "lt":
                            str2 = "<";
                            break;
                        case "amp":
                            str2 = "&";
                            break;
                        case "apos":
                            str2 = "'";
                            break;
                        case "nbsp":
                            str2 = " ";
                            break;
                        case "quot":
                            str2 = "\"";
                            break;
                        default:
                            str2 = null;
                            if (substring.length() > 1 && substring.charAt(0) == '#') {
                                try {
                                    str2 = new String(Character.toChars((substring.charAt(1) == 'x' || substring.charAt(1) == 'X') ? Integer.parseInt(substring.substring(2), 16) : Integer.parseInt(substring.substring(1))));
                                    break;
                                } catch (Exception unused) {
                                    break;
                                }
                            }
                            break;
                    }
                    if (str2 != null) {
                        sb.append(str2);
                        i = indexOf;
                    } else {
                        sb.append(charAt);
                    }
                }
            }
            i++;
        }
        return sb.toString();
    }

    public static void r(StringBuilder sb, CharSequence charSequence, int i, int i2) {
        while (i < i2) {
            char charAt = charSequence.charAt(i);
            if (charAt == '\n') {
                sb.append("<br>");
            } else if (charAt == '<') {
                sb.append("&lt;");
            } else if (charAt == '>') {
                sb.append("&gt;");
            } else if (charAt == '&') {
                sb.append("&amp;");
            } else {
                sb.append(charAt);
            }
            i++;
        }
    }

    public static String s(String str) {
        return str == null ? "" : str.replace("&", "&amp;").replace("\"", "&quot;").replace("<", "&lt;").replace(">", "&gt;");
    }

    public static void t(ArrayList arrayList, SpannableStringBuilder spannableStringBuilder) {
        if (spannableStringBuilder == null || x(spannableStringBuilder.toString())) {
            return;
        }
        ilc ilcVar = new ilc();
        ilcVar.text = eq9.f(L(spannableStringBuilder));
        arrayList.add(new hm0(ilcVar, 0, 0));
    }

    public static src u(um9 um9Var) {
        src srcVar = new src();
        String a = um9Var.a("data-style");
        srcVar.bg_primary = "primary".equals(a);
        srcVar.bg_danger = "danger".equals(a);
        srcVar.bg_success = "success".equals(a);
        return srcVar;
    }

    public static TL_keyboard.InlineButtonType v(um9 um9Var) {
        String a = um9Var.a("data-type");
        if ("url".equals(a)) {
            String a2 = um9Var.a("data-url");
            if (TextUtils.isEmpty(a2)) {
                return null;
            }
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
            tL_inlineButtonTypeUrl.url = a2;
            return tL_inlineButtonTypeUrl;
        }
        if ("copy".equals(a)) {
            String a3 = um9Var.a("data-copy-text");
            if (TextUtils.isEmpty(a3)) {
                return null;
            }
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
            tL_inlineButtonTypeCopy.copy_text = a3;
            return tL_inlineButtonTypeCopy;
        }
        if (!"user-profile".equals(a)) {
            return null;
        }
        long E = E(um9Var.a("data-user-id"));
        if (E <= 0) {
            return null;
        }
        TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
        tL_inlineButtonTypeUserProfile.user_id = E;
        return tL_inlineButtonTypeUserProfile;
    }

    public static CharSequence w(um9 um9Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        e(spannableStringBuilder, um9Var, 0, null, 0L);
        return L(spannableStringBuilder);
    }

    public static boolean x(String str) {
        if (str == null) {
            return true;
        }
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\t' && charAt != '\r' && charAt != 160) {
                return false;
            }
        }
        return true;
    }

    public static wjc y(long j, boolean z, boolean z2) {
        if (z) {
            wlc wlcVar = new wlc();
            if (j <= 0) {
                j = 0;
            }
            wlcVar.video_id = j;
            wlcVar.spoiler = z2;
            return wlcVar;
        }
        jlc jlcVar = new jlc();
        if (j <= 0) {
            j = 0;
        }
        jlcVar.photo_id = j;
        jlcVar.spoiler = z2;
        return jlcVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x029d, code lost:
    
        if (r5.equals("hr") == false) goto L170;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList z(String str, HashMap hashMap) {
        int indexOf;
        char c;
        int i;
        String str2;
        int i2;
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int i3 = 0;
            while (true) {
                if (i3 < str.length()) {
                    char c2 = 1;
                    if (str.charAt(i3) != '<') {
                        indexOf = str.indexOf(60, i3);
                        if (indexOf < 0) {
                            indexOf = str.length();
                        }
                        String substring = str.substring(i3, indexOf);
                        if (!substring.isEmpty()) {
                            um9 um9Var = new um9();
                            um9Var.b = true;
                            um9Var.c = substring;
                            if (arrayList3.isEmpty()) {
                                arrayList2.add(um9Var);
                            } else {
                                ((um9) c50.g(1, arrayList3)).e.add(um9Var);
                            }
                        }
                    } else if (str.startsWith("<!--", i3)) {
                        int indexOf2 = str.indexOf("-->", i3 + 4);
                        i3 = indexOf2 < 0 ? str.length() : indexOf2 + 3;
                    } else if (i3 + 1 < str.length() && str.charAt(i3 + 1) == '!') {
                        int indexOf3 = str.indexOf(62, i3);
                        i3 = indexOf3 < 0 ? str.length() : indexOf3 + 1;
                    } else if (i3 + 1 >= str.length() || str.charAt(i3 + 1) != '/') {
                        int i4 = i3 + 1;
                        boolean z = false;
                        char c3 = 0;
                        while (true) {
                            c = '\'';
                            if (i4 < str.length()) {
                                char charAt = str.charAt(i4);
                                if (z) {
                                    if (charAt == c3) {
                                        z = false;
                                    }
                                } else if (charAt == '\"' || charAt == '\'') {
                                    z = true;
                                    c3 = charAt;
                                } else if (charAt == '>') {
                                }
                                i4++;
                            } else {
                                i4 = -1;
                            }
                        }
                        if (i4 >= 0) {
                            String substring2 = str.substring(i3 + 1, i4);
                            indexOf = i4 + 1;
                            boolean endsWith = substring2.endsWith("/");
                            if (endsWith) {
                                substring2 = os2.n(1, 0, substring2);
                            }
                            String trim = substring2.trim();
                            um9 um9Var2 = null;
                            if (!trim.isEmpty()) {
                                int i5 = 0;
                                while (i5 < trim.length() && !d8i.a(trim.charAt(i5))) {
                                    i5++;
                                }
                                String lowerCase = trim.substring(0, i5).toLowerCase();
                                if (!lowerCase.isEmpty()) {
                                    um9Var2 = new um9();
                                    um9Var2.a = lowerCase;
                                    while (i5 < trim.length()) {
                                        while (i5 < trim.length() && d8i.a(trim.charAt(i5))) {
                                            i5++;
                                        }
                                        if (i5 < trim.length()) {
                                            int i6 = i5;
                                            while (i6 < trim.length() && trim.charAt(i6) != '=' && !d8i.a(trim.charAt(i6))) {
                                                i6++;
                                            }
                                            String lowerCase2 = trim.substring(i5, i6).toLowerCase();
                                            while (i6 < trim.length() && d8i.a(trim.charAt(i6))) {
                                                i6++;
                                            }
                                            if (i6 >= trim.length() || trim.charAt(i6) != '=') {
                                                i = i6;
                                                str2 = "";
                                            } else {
                                                do {
                                                    i6++;
                                                    if (i6 < trim.length()) {
                                                    }
                                                    if (i6 < trim.length() || !(trim.charAt(i6) == '\"' || trim.charAt(i6) == c)) {
                                                        i2 = i6;
                                                        while (i2 < trim.length() && !d8i.a(trim.charAt(i2))) {
                                                            i2++;
                                                        }
                                                        str2 = trim.substring(i6, i2);
                                                        i = i2;
                                                    } else {
                                                        char charAt2 = trim.charAt(i6);
                                                        int i7 = i6 + 1;
                                                        i = i7;
                                                        while (i < trim.length() && trim.charAt(i) != charAt2) {
                                                            i++;
                                                        }
                                                        str2 = trim.substring(i7, Math.min(i, trim.length()));
                                                        if (i < trim.length()) {
                                                            i++;
                                                        }
                                                    }
                                                } while (d8i.a(trim.charAt(i6)));
                                                if (i6 < trim.length()) {
                                                }
                                                i2 = i6;
                                                while (i2 < trim.length()) {
                                                    i2++;
                                                }
                                                str2 = trim.substring(i6, i2);
                                                i = i2;
                                            }
                                            if (!lowerCase2.isEmpty()) {
                                                HashMap hashMap2 = um9Var2.d;
                                                if (hashMap2 == null) {
                                                    hashMap2 = new HashMap();
                                                    um9Var2.d = hashMap2;
                                                }
                                                hashMap2.put(lowerCase2, q(str2));
                                            }
                                            i5 = i;
                                            c = '\'';
                                        }
                                    }
                                }
                            }
                            if (um9Var2 != null) {
                                if (arrayList3.isEmpty()) {
                                    arrayList2.add(um9Var2);
                                } else {
                                    ((um9) c50.g(1, arrayList3)).e.add(um9Var2);
                                }
                                if (!endsWith) {
                                    String str3 = um9Var2.a;
                                    str3.getClass();
                                    switch (str3.hashCode()) {
                                        case 3152:
                                            if (str3.equals("br")) {
                                                c2 = 0;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 3338:
                                            break;
                                        case 104387:
                                            if (str3.equals("img")) {
                                                c2 = 2;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 117511:
                                            if (str3.equals("wbr")) {
                                                c2 = 3;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 3321850:
                                            if (str3.equals("link")) {
                                                c2 = 4;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 3347973:
                                            if (str3.equals("meta")) {
                                                c2 = 5;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        case 100358090:
                                            if (str3.equals("input")) {
                                                c2 = 6;
                                                break;
                                            }
                                            c2 = 65535;
                                            break;
                                        default:
                                            c2 = 65535;
                                            break;
                                    }
                                    switch (c2) {
                                        case 0:
                                        case 1:
                                        case 2:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                            break;
                                        default:
                                            arrayList3.add(um9Var2);
                                            break;
                                    }
                                }
                            }
                        } else {
                            String substring3 = str.substring(i3);
                            if (!substring3.isEmpty()) {
                                um9 um9Var3 = new um9();
                                um9Var3.b = true;
                                um9Var3.c = substring3;
                                if (arrayList3.isEmpty()) {
                                    arrayList2.add(um9Var3);
                                } else {
                                    ((um9) c50.g(1, arrayList3)).e.add(um9Var3);
                                }
                            }
                        }
                    } else {
                        int indexOf4 = str.indexOf(62, i3);
                        String lowerCase3 = str.substring(i3 + 2, indexOf4 < 0 ? str.length() : indexOf4).trim().toLowerCase();
                        indexOf = indexOf4 < 0 ? str.length() : indexOf4 + 1;
                        int size = arrayList3.size() - 1;
                        while (true) {
                            if (size >= 0) {
                                if (((um9) arrayList3.get(size)).a.equals(lowerCase3)) {
                                    while (arrayList3.size() > size) {
                                        of4.w(1, arrayList3);
                                    }
                                } else {
                                    size--;
                                }
                            }
                        }
                    }
                    i3 = indexOf;
                }
            }
            A(arrayList2, arrayList, hashMap);
            if (arrayList.isEmpty()) {
                arrayList.add(new hm0(new ilc(), 0, 0));
            }
        }
        return arrayList;
    }
}
