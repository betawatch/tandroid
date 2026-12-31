// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class x6g {
    public static final HashMap e = new HashMap();
    public static HashMap f;
    public String a;
    public sca b;
    public edd c;
    public final HashMap d = new HashMap();

    public static void a(urc urcVar) {
        ssc sscVar;
        String str;
        if (urcVar != null) {
            urc urcVar2 = urcVar.text;
            if (urcVar2 != null) {
                a(urcVar2);
                return;
            }
            if (!urcVar.texts.isEmpty()) {
                a((urc) c50.g(1, urcVar.texts));
                return;
            }
            if (!(urcVar instanceof ssc) || (str = (sscVar = (ssc) urcVar).text_plain) == null || str.endsWith(" ")) {
                return;
            }
            sscVar.text_plain += ' ';
        }
    }

    public static void b(urc urcVar) {
        if (urcVar != null) {
            urc urcVar2 = urcVar.text;
            if (urcVar2 != null) {
                b(urcVar2);
                return;
            }
            if (!urcVar.texts.isEmpty()) {
                b((urc) c50.g(1, urcVar.texts));
                return;
            }
            if (urcVar instanceof ssc) {
                StringBuilder sb = new StringBuilder();
                ssc sscVar = (ssc) urcVar;
                sb.append(sscVar.text_plain);
                sb.append('\n');
                sscVar.text_plain = sb.toString();
            }
        }
    }

    public static urc c(urc urcVar, JSONObject jSONObject) {
        String optString = jSONObject.optString("id");
        if (TextUtils.isEmpty(optString)) {
            return urcVar;
        }
        vrc vrcVar = new vrc();
        vrcVar.text = urcVar;
        vrcVar.name = optString;
        return vrcVar;
    }

    public static urc d(urc urcVar, String str, String str2) {
        zsc zscVar;
        String str3;
        if (urcVar == null) {
            return urcVar;
        }
        if (urcVar instanceof dsc) {
            dsc dscVar = (dsc) urcVar;
            dsc dscVar2 = new dsc();
            for (int i = 0; i < dscVar.texts.size(); i++) {
                urc d = d(dscVar.texts.get(i), str, str2);
                if (d != null) {
                    dscVar2.texts.add(d);
                }
            }
            return dscVar2;
        }
        if (!(urcVar instanceof zsc) || (str3 = (zscVar = (zsc) urcVar).url) == null) {
            return urcVar;
        }
        if (!str3.toLowerCase().equals("#" + str2)) {
            if (!TextUtils.equals(zscVar.url.toLowerCase(), str + "#" + str2)) {
                return urcVar;
            }
        }
        return null;
    }

    public static an1 e(sw0 sw0Var, yjf yjfVar) {
        boolean[] zArr = {false};
        x6g x6gVar = new x6g();
        x6gVar.a = sw0Var.getUrl();
        uze uzeVar = !n21.a ? null : new uze("WebInstantView");
        a aVar = new a(uze.d(uzeVar, "getHTML"), zArr, uzeVar, x6gVar, yjfVar);
        System.currentTimeMillis();
        sw0Var.evaluateJavascript(pm.z2(null, R.raw.open_collapsed).replace("$OPEN$", "true"), new q6g(x6gVar, sw0Var, new File(pm.F0(), "archive.mht"), aVar, (byte) 0));
        return new an1(zArr, (byte) 9);
    }

    public static boolean f(JSONArray jSONArray) {
        List asList = Arrays.asList("b", "strong", "span", "img", "i", "s", "a", "code", "mark", "sub", "sup");
        for (int i = 0; i < jSONArray.length(); i++) {
            Object obj = jSONArray.get(i);
            if (!(obj instanceof String)) {
                if (obj instanceof JSONObject) {
                    JSONObject jSONObject = (JSONObject) obj;
                    String optString = jSONObject.optString("tag");
                    if (!asList.contains(optString)) {
                        if ("div".equalsIgnoreCase(optString) || "span".equalsIgnoreCase(optString)) {
                            f(jSONObject.optJSONArray("content"));
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    public static void g(w6g w6gVar, ImageReceiver imageReceiver, Runnable runnable) {
        x6g x6gVar;
        pm6 pm6Var;
        Bitmap decodeStream;
        if (w6gVar == null || (x6gVar = w6gVar.a) == null) {
            return;
        }
        HashMap hashMap = x6gVar.d;
        try {
            if (x6gVar.b != null) {
                Iterator it = w6gVar.c.iterator();
                pm6Var = null;
                while (it.hasNext()) {
                    pm6Var = (pm6) ((HashMap) x6gVar.b.d).get((String) it.next());
                    if (pm6Var != null) {
                        break;
                    }
                }
            } else {
                pm6Var = null;
            }
            if (pm6Var == null) {
                if (hashMap.containsKey(w6gVar.b)) {
                    imageReceiver.d0((Bitmap) hashMap.get(w6gVar.b));
                    return;
                }
                HashMap hashMap2 = f;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    f = hashMap2;
                }
                ArrayList arrayList = (ArrayList) hashMap2.get(w6gVar.b);
                if (arrayList == null) {
                    f.put(w6gVar.b, new ArrayList());
                    new zl5(new b2g(x6gVar, w6gVar, (byte) 5)).execute(w6gVar.b);
                    return;
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    if (((Pair) arrayList.get(i)).first == imageReceiver) {
                        return;
                    }
                }
                arrayList.add(new Pair(imageReceiver, runnable));
                return;
            }
            qm6 qm6Var = (qm6) pm6Var.a.get("content-type");
            boolean contains = (qm6Var == null ? null : qm6Var.a).contains("svg");
            int i2 = w6gVar.d;
            if (!contains) {
                if (i2 <= 0 || w6gVar.e <= 0) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeStream(pm6Var.a(), null, options);
                    int i3 = w6gVar.d;
                    int i4 = w6gVar.e;
                    if (i3 == 0) {
                        int i5 = options.outWidth;
                        if (i4 == 0) {
                            w6gVar.d = i5;
                            w6gVar.e = options.outHeight;
                        } else {
                            w6gVar.d = (int) ((i5 / options.outHeight) * i4);
                        }
                    } else if (i4 == 0) {
                        w6gVar.e = (int) ((options.outHeight / options.outWidth) * i3);
                    }
                    runnable.run();
                }
                decodeStream = BitmapFactory.decodeStream(pm6Var.a());
            } else if (i2 <= 0 || w6gVar.e <= 0) {
                return;
            } else {
                decodeStream = jjb.f(pm6Var.a(), pm.M(w6gVar.d), pm.M(w6gVar.e));
            }
            imageReceiver.d0(decodeStream);
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    public static ssc m(String str) {
        ssc sscVar = new ssc();
        sscVar.text_plain = str;
        return sscVar;
    }

    public static void o(tcd tcdVar) {
        vjc vjcVar;
        ArrayList<TLRPC.Photo> arrayList;
        HashMap hashMap = e;
        x6g x6gVar = (x6g) hashMap.remove(tcdVar);
        if (x6gVar != null) {
            hashMap.remove(x6gVar.c);
            HashMap hashMap2 = x6gVar.d;
            Iterator it = hashMap2.entrySet().iterator();
            while (it.hasNext()) {
                pm.A2((Bitmap) ((Map.Entry) it.next()).getValue());
            }
            hashMap2.clear();
            edd eddVar = x6gVar.c;
            if (eddVar == null || (vjcVar = eddVar.cached_page) == null || (arrayList = vjcVar.photos) == null) {
                return;
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Photo photo = arrayList.get(i);
                i++;
                TLRPC.Photo photo2 = photo;
                if (photo2 instanceof w6g) {
                    w6g w6gVar = (w6g) photo2;
                    HashMap hashMap3 = f;
                    if (hashMap3 != null) {
                        hashMap3.remove(w6gVar.b);
                    }
                }
            }
        }
    }

    public static urc p(urc urcVar) {
        ssc sscVar;
        String str;
        if (urcVar == null) {
            return urcVar;
        }
        urc urcVar2 = urcVar.text;
        if (urcVar2 != null) {
            p(urcVar2);
            return urcVar;
        }
        int size = urcVar.texts.size();
        ArrayList<urc> arrayList = urcVar.texts;
        if (size == 1) {
            p(arrayList.get(0));
            return urcVar;
        }
        if (!arrayList.isEmpty()) {
            r(urcVar.texts.get(0));
            q((urc) c50.g(1, urcVar.texts));
            return urcVar;
        }
        if ((urcVar instanceof ssc) && (str = (sscVar = (ssc) urcVar).text_plain) != null) {
            sscVar.text_plain = str.trim();
        }
        return urcVar;
    }

    public static void q(urc urcVar) {
        ssc sscVar;
        String str;
        if (urcVar != null) {
            urc urcVar2 = urcVar.text;
            if (urcVar2 != null) {
                q(urcVar2);
                return;
            }
            if (!urcVar.texts.isEmpty()) {
                q((urc) c50.g(1, urcVar.texts));
            } else {
                if (!(urcVar instanceof ssc) || (str = (sscVar = (ssc) urcVar).text_plain) == null) {
                    return;
                }
                sscVar.text_plain = str.replaceAll("\\s+$", "");
            }
        }
    }

    public static void r(urc urcVar) {
        ssc sscVar;
        String str;
        if (urcVar != null) {
            urc urcVar2 = urcVar.text;
            if (urcVar2 != null) {
                r(urcVar2);
                return;
            }
            if (!urcVar.texts.isEmpty()) {
                r(urcVar.texts.get(0));
            } else {
                if (!(urcVar instanceof ssc) || (str = (sscVar = (ssc) urcVar).text_plain) == null) {
                    return;
                }
                sscVar.text_plain = str.replaceAll("^\\s+", "");
            }
        }
    }

    public final jlc h(JSONObject jSONObject, mmc mmcVar) {
        jlc jlcVar = new jlc();
        jlcVar.caption = new ylc();
        String optString = jSONObject.optString("alt");
        if (optString != null) {
            jlcVar.caption.text = p(m(optString));
            jlcVar.caption.credit = p(m(""));
        }
        String optString2 = jSONObject.optString("src");
        if (optString2 == null) {
            return null;
        }
        w6g w6gVar = new w6g();
        w6gVar.a = this;
        w6gVar.id = (-1) - mmcVar.photos.size();
        w6gVar.b = optString2;
        w6gVar.c.add(optString2);
        try {
            w6gVar.d = Integer.parseInt(jSONObject.optString("width"));
        } catch (Exception unused) {
        }
        try {
            w6gVar.e = Integer.parseInt(jSONObject.optString("height"));
        } catch (Exception unused2) {
        }
        int i = w6gVar.d;
        if (i == 0) {
            i = w6gVar.e;
            w6gVar.d = i;
        }
        if (w6gVar.e == 0) {
            w6gVar.e = i;
        }
        jlcVar.photo_id = w6gVar.id;
        jlcVar.url = optString2;
        mmcVar.photos.add(w6gVar);
        return jlcVar;
    }

    public final edd i(String str, JSONObject jSONObject) {
        edd eddVar = new edd();
        eddVar.id = 0L;
        eddVar.url = str;
        eddVar.display_url = str;
        String string = jSONObject.getString("siteName");
        if (string != null && !"null".equals(string)) {
            eddVar.flags |= 2;
            eddVar.site_name = string;
        }
        String optString = jSONObject.optString("title");
        if (optString != null && !"null".equals(optString)) {
            eddVar.flags |= 4;
            eddVar.title = optString;
        }
        String optString2 = jSONObject.optString("byline");
        if (optString2 != null && !"null".equals(optString2) && !"by".equalsIgnoreCase(optString2)) {
            eddVar.flags |= 256;
            eddVar.author = optString2;
        }
        String optString3 = jSONObject.optString("excerpt");
        if (optString3 != null && !"null".equals(optString3)) {
            eddVar.flags |= 8;
            eddVar.description = optString3;
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("content");
        if (optJSONArray != null && !"null".equals(optJSONArray)) {
            eddVar.flags |= 1024;
            String optString4 = jSONObject.optString("title");
            if ("null".equals(optString4)) {
                optString4 = null;
            }
            "null".equals(jSONObject.optString("publishedTime"));
            JSONArray optJSONArray2 = jSONObject.optJSONArray("content");
            mmc mmcVar = new mmc();
            mmcVar.web = true;
            mmcVar.url = str;
            mmcVar.blocks.addAll(j(optJSONArray2, mmcVar));
            if (mmcVar.blocks.isEmpty() || !(mmcVar.blocks.get(0) instanceof vkc)) {
                ulc ulcVar = new ulc();
                ulcVar.text = p(m(optString4));
                mmcVar.blocks.add(0, ulcVar);
            }
            eddVar.cached_page = mmcVar;
        }
        return eddVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [x6g] */
    /* JADX WARN: Type inference failed for: r8v5, types: [dlc] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [glc] */
    public final ArrayList j(JSONArray jSONArray, mmc mmcVar) {
        w6g w6gVar;
        jlc jlcVar;
        ?? dlcVar;
        mkc mkcVar;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof String) {
                ilc ilcVar = new ilc();
                ilcVar.text = m((String) obj);
                arrayList.add(ilcVar);
            } else if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                String optString = jSONObject.optString("tag");
                JSONArray optJSONArray = jSONObject.optJSONArray("content");
                optString.getClass();
                char c = 65535;
                switch (optString.hashCode()) {
                    case -1274639644:
                        if (optString.equals("figure")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -891980137:
                        if (optString.equals("strong")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -577741570:
                        if (optString.equals("picture")) {
                            c = 2;
                            break;
                        }
                        break;
                    case ws7.h1 /* 97 */:
                        if (optString.equals("a")) {
                            c = 3;
                            break;
                        }
                        break;
                    case ws7.i1 /* 98 */:
                        if (optString.equals("b")) {
                            c = 4;
                            break;
                        }
                        break;
                    case ws7.p1 /* 105 */:
                        if (optString.equals("i")) {
                            c = 5;
                            break;
                        }
                        break;
                    case ws7.w1 /* 112 */:
                        if (optString.equals("p")) {
                            c = 6;
                            break;
                        }
                        break;
                    case ws7.z1 /* 115 */:
                        if (optString.equals("s")) {
                            c = 7;
                            break;
                        }
                        break;
                    case 3273:
                        if (optString.equals("h1")) {
                            c = '\b';
                            break;
                        }
                        break;
                    case 3274:
                        if (optString.equals("h2")) {
                            c = '\t';
                            break;
                        }
                        break;
                    case 3275:
                        if (optString.equals("h3")) {
                            c = '\n';
                            break;
                        }
                        break;
                    case 3276:
                        if (optString.equals("h4")) {
                            c = 11;
                            break;
                        }
                        break;
                    case 3277:
                        if (optString.equals("h5")) {
                            c = '\f';
                            break;
                        }
                        break;
                    case 3278:
                        if (optString.equals("h6")) {
                            c = '\r';
                            break;
                        }
                        break;
                    case 3338:
                        if (optString.equals("hr")) {
                            c = 14;
                            break;
                        }
                        break;
                    case 3549:
                        if (optString.equals("ol")) {
                            c = 15;
                            break;
                        }
                        break;
                    case 3735:
                        if (optString.equals("ul")) {
                            c = 16;
                            break;
                        }
                        break;
                    case 104387:
                        if (optString.equals("img")) {
                            c = 17;
                            break;
                        }
                        break;
                    case 111267:
                        if (optString.equals("pre")) {
                            c = 18;
                            break;
                        }
                        break;
                    case 114240:
                        if (optString.equals("sub")) {
                            c = 19;
                            break;
                        }
                        break;
                    case 114254:
                        if (optString.equals("sup")) {
                            c = 20;
                            break;
                        }
                        break;
                    case 3059181:
                        if (optString.equals("code")) {
                            c = 21;
                            break;
                        }
                        break;
                    case 3344077:
                        if (optString.equals("mark")) {
                            c = 22;
                            break;
                        }
                        break;
                    case 3536714:
                        if (optString.equals("span")) {
                            c = 23;
                            break;
                        }
                        break;
                    case 110115790:
                        if (optString.equals("table")) {
                            c = 24;
                            break;
                        }
                        break;
                    case 1303202319:
                        if (optString.equals("blockquote")) {
                            c = 25;
                            break;
                        }
                        break;
                    case 1557721666:
                        if (optString.equals("details")) {
                            c = 26;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                    case 2:
                        JSONArray optJSONArray2 = jSONObject.optJSONArray("content");
                        ArrayList arrayList2 = new ArrayList();
                        jlc jlcVar2 = null;
                        urc urcVar = null;
                        for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                            Object obj2 = optJSONArray2.get(i2);
                            if (obj2 instanceof JSONObject) {
                                JSONObject jSONObject2 = (JSONObject) obj2;
                                String optString2 = jSONObject2.optString("tag");
                                if ("figurecaption".equalsIgnoreCase(optString2) || "caption".equalsIgnoreCase(optString2)) {
                                    urcVar = p(l(jSONObject2, mmcVar));
                                } else if ("img".equalsIgnoreCase(optString2)) {
                                    jlcVar2 = h(jSONObject2, mmcVar);
                                } else if ("source".equalsIgnoreCase(optString2)) {
                                    String optString3 = jSONObject2.optString("src");
                                    if (TextUtils.isEmpty(optString3)) {
                                        String optString4 = jSONObject2.optString("srcset");
                                        if (!TextUtils.isEmpty(optString4)) {
                                            for (String str : optString4.split(",")) {
                                                arrayList2.add(str.trim().split(" ")[0].trim());
                                            }
                                        }
                                    } else {
                                        arrayList2.add(optString3);
                                    }
                                }
                            }
                        }
                        if (jlcVar2 == null) {
                            jlcVar = null;
                        } else {
                            if (urcVar != null) {
                                ylc ylcVar = new ylc();
                                jlcVar2.caption = ylcVar;
                                ylcVar.text = urcVar;
                                ylcVar.credit = new isc();
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 >= mmcVar.photos.size()) {
                                    w6gVar = null;
                                } else if ((mmcVar.photos.get(i3) instanceof w6g) && mmcVar.photos.get(i3).id == jlcVar2.photo_id) {
                                    w6gVar = (w6g) mmcVar.photos.get(i3);
                                } else {
                                    i3++;
                                }
                            }
                            if (w6gVar != null) {
                                w6gVar.c.addAll(arrayList2);
                            }
                            jlcVar = jlcVar2;
                        }
                        if (jlcVar != null) {
                            arrayList.add(jlcVar);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                    case 3:
                    case 4:
                    case 5:
                    case 7:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(jSONObject);
                        ilc ilcVar2 = new ilc();
                        ilcVar2.text = k(jSONArray2, mmcVar);
                        arrayList.add(ilcVar2);
                        break;
                    case 6:
                        ilc ilcVar3 = new ilc();
                        ilcVar3.text = p(l(jSONObject, mmcVar));
                        arrayList.add(ilcVar3);
                        break;
                    case '\b':
                        wkc wkcVar = new wkc();
                        wkcVar.text = p(l(jSONObject, mmcVar));
                        arrayList.add(wkcVar);
                        break;
                    case '\t':
                        xkc xkcVar = new xkc();
                        xkcVar.text = p(l(jSONObject, mmcVar));
                        arrayList.add(xkcVar);
                        break;
                    case '\n':
                        ykc ykcVar = new ykc();
                        ykcVar.text = p(l(jSONObject, mmcVar));
                        arrayList.add(ykcVar);
                        break;
                    case 11:
                        zkc zkcVar = new zkc();
                        zkcVar.text = p(l(jSONObject, mmcVar));
                        arrayList.add(zkcVar);
                        break;
                    case '\f':
                        alc alcVar = new alc();
                        alcVar.text = p(l(jSONObject, mmcVar));
                        arrayList.add(alcVar);
                        break;
                    case '\r':
                        blc blcVar = new blc();
                        blcVar.text = p(l(jSONObject, mmcVar));
                        arrayList.add(blcVar);
                        break;
                    case 14:
                        arrayList.add(new nkc());
                        break;
                    case 15:
                    case 16:
                        if ("ol".equals(jSONObject.optString("tag"))) {
                            dlcVar = new glc();
                            JSONArray jSONArray3 = jSONObject.getJSONArray("content");
                            for (int i4 = 0; i4 < jSONArray3.length(); i4++) {
                                Object obj3 = jSONArray3.get(i4);
                                if (obj3 instanceof JSONObject) {
                                    JSONObject jSONObject3 = (JSONObject) obj3;
                                    if ("li".equals(jSONObject3.optString("tag"))) {
                                        JSONArray optJSONArray3 = jSONObject3.optJSONArray("content");
                                        if (f(optJSONArray3)) {
                                            hmc hmcVar = new hmc();
                                            hmcVar.text = k(optJSONArray3, mmcVar);
                                            dlcVar.items.add(hmcVar);
                                        } else {
                                            fmc fmcVar = new fmc();
                                            fmcVar.blocks.addAll(j(optJSONArray3, mmcVar));
                                            dlcVar.items.add(fmcVar);
                                        }
                                    }
                                }
                            }
                        } else {
                            dlcVar = new dlc();
                            JSONArray jSONArray4 = jSONObject.getJSONArray("content");
                            for (int i5 = 0; i5 < jSONArray4.length(); i5++) {
                                Object obj4 = jSONArray4.get(i5);
                                if (obj4 instanceof JSONObject) {
                                    JSONObject jSONObject4 = (JSONObject) obj4;
                                    if ("li".equals(jSONObject4.optString("tag"))) {
                                        JSONArray optJSONArray4 = jSONObject4.optJSONArray("content");
                                        if (f(optJSONArray4)) {
                                            cmc cmcVar = new cmc();
                                            cmcVar.text = k(optJSONArray4, mmcVar);
                                            dlcVar.items.add(cmcVar);
                                        } else {
                                            amc amcVar = new amc();
                                            amcVar.blocks.addAll(j(optJSONArray4, mmcVar));
                                            dlcVar.items.add(amcVar);
                                        }
                                    }
                                }
                            }
                        }
                        arrayList.add(dlcVar);
                        break;
                    case 17:
                        jlc h = h(jSONObject, mmcVar);
                        if (h != null) {
                            arrayList.add(h);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        llc llcVar = new llc();
                        jsc jscVar = new jsc();
                        jscVar.text = p(l(jSONObject, mmcVar));
                        llcVar.text = jscVar;
                        llcVar.language = "";
                        arrayList.add(llcVar);
                        break;
                    case 24:
                        slc slcVar = new slc();
                        slcVar.bordered = true;
                        slcVar.striped = true;
                        String optString5 = jSONObject.optString("title");
                        slcVar.title = p(c(m(optString5 != null ? optString5 : ""), jSONObject));
                        slcVar.rows.addAll(n(jSONObject.getJSONArray("content"), mmcVar));
                        arrayList.add(slcVar);
                        break;
                    case 25:
                        dkc dkcVar = new dkc();
                        dkcVar.text = p(l(jSONObject, mmcVar));
                        msc mscVar = new msc();
                        mscVar.text = dkcVar.text;
                        dkcVar.text = mscVar;
                        arrayList.add(dkcVar);
                        break;
                    case 26:
                        mkc mkcVar2 = new mkc();
                        JSONArray optJSONArray5 = jSONObject.optJSONArray("content");
                        if (optJSONArray5 == null) {
                            mkcVar = null;
                        } else {
                            int i6 = 0;
                            while (true) {
                                if (i6 < optJSONArray5.length()) {
                                    Object obj5 = optJSONArray5.get(i6);
                                    if (obj5 instanceof JSONObject) {
                                        JSONObject jSONObject5 = (JSONObject) obj5;
                                        if ("summary".equals(jSONObject5.optString("tag"))) {
                                            mkcVar2.title = p(l(jSONObject5, mmcVar));
                                            optJSONArray5.remove(i6);
                                        }
                                    }
                                    i6++;
                                }
                            }
                            mkcVar2.blocks.addAll(j(optJSONArray5, mmcVar));
                            mkcVar2.open = jSONObject.has("open");
                            mkcVar = mkcVar2;
                        }
                        if (mkcVar != null) {
                            arrayList.add(mkcVar);
                            break;
                        } else {
                            break;
                        }
                    default:
                        if (optJSONArray != null) {
                            arrayList.addAll(j(optJSONArray, mmcVar));
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final urc k(JSONArray jSONArray, mmc mmcVar) {
        char c;
        ArrayList<urc> arrayList = new ArrayList<>();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof String) {
                arrayList.add(m((String) obj));
            } else {
                JSONObject jSONObject = (JSONObject) obj;
                String optString = jSONObject.optString("tag");
                optString.getClass();
                switch (optString.hashCode()) {
                    case -891980137:
                        if (optString.equals("strong")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case ws7.h1 /* 97 */:
                        if (optString.equals("a")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case ws7.i1 /* 98 */:
                        if (optString.equals("b")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case ws7.p1 /* 105 */:
                        if (optString.equals("i")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case ws7.w1 /* 112 */:
                        if (optString.equals("p")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case ws7.z1 /* 115 */:
                        if (optString.equals("s")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3152:
                        if (optString.equals("br")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case 104387:
                        if (optString.equals("img")) {
                            c = 7;
                            break;
                        }
                        c = 65535;
                        break;
                    case 111267:
                        if (optString.equals("pre")) {
                            c = '\b';
                            break;
                        }
                        c = 65535;
                        break;
                    case 114240:
                        if (optString.equals("sub")) {
                            c = '\t';
                            break;
                        }
                        c = 65535;
                        break;
                    case 114254:
                        if (optString.equals("sup")) {
                            c = '\n';
                            break;
                        }
                        c = 65535;
                        break;
                    case 3059181:
                        if (optString.equals("code")) {
                            c = 11;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3344077:
                        if (optString.equals("mark")) {
                            c = '\f';
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                urc urcVar = null;
                urcVar = null;
                urcVar = null;
                switch (c) {
                    case 0:
                    case 2:
                        asc ascVar = new asc();
                        ascVar.text = l(jSONObject, mmcVar);
                        urcVar = ascVar;
                        break;
                    case 1:
                        String optString2 = jSONObject.optString("href");
                        if (optString2 == null) {
                            urcVar = l(jSONObject, mmcVar);
                            break;
                        } else if (optString2.startsWith("tel:")) {
                            rsc rscVar = new rsc();
                            rscVar.phone = optString2.substring(4);
                            rscVar.text = l(jSONObject, mmcVar);
                            urcVar = rscVar;
                            break;
                        } else if (optString2.startsWith("mailto:")) {
                            hsc hscVar = new hsc();
                            hscVar.email = optString2.substring(7);
                            hscVar.text = l(jSONObject, mmcVar);
                            urcVar = hscVar;
                            break;
                        } else {
                            zsc zscVar = new zsc();
                            zscVar.url = optString2;
                            zscVar.text = l(jSONObject, mmcVar);
                            urcVar = zscVar;
                            break;
                        }
                    case 3:
                        msc mscVar = new msc();
                        mscVar.text = l(jSONObject, mmcVar);
                        urcVar = mscVar;
                        break;
                    case 4:
                        if (!arrayList.isEmpty()) {
                            b((urc) c50.g(1, arrayList));
                        }
                        urcVar = l(jSONObject, mmcVar);
                        break;
                    case 5:
                        usc uscVar = new usc();
                        uscVar.text = l(jSONObject, mmcVar);
                        urcVar = uscVar;
                        break;
                    case 6:
                        if (!arrayList.isEmpty()) {
                            b((urc) c50.g(1, arrayList));
                            break;
                        }
                        break;
                    case 7:
                        if (!arrayList.isEmpty()) {
                            a((urc) c50.g(1, arrayList));
                        }
                        lsc lscVar = new lsc();
                        String optString3 = jSONObject.optString("src");
                        if (optString3 != null) {
                            w6g w6gVar = new w6g();
                            w6gVar.a = this;
                            w6gVar.id = (-1) - mmcVar.photos.size();
                            w6gVar.b = optString3;
                            w6gVar.c.add(optString3);
                            try {
                                w6gVar.d = Integer.parseInt(jSONObject.optString("width"));
                            } catch (Exception unused) {
                            }
                            try {
                                w6gVar.e = Integer.parseInt(jSONObject.optString("height"));
                            } catch (Exception unused2) {
                            }
                            lscVar.url = optString3;
                            mmcVar.photos.add(w6gVar);
                            int i2 = w6gVar.d;
                            if (i2 == 0) {
                                i2 = w6gVar.e;
                                w6gVar.d = i2;
                            }
                            if (w6gVar.e == 0) {
                                w6gVar.e = i2;
                            }
                            try {
                                lscVar.w = Integer.parseInt(jSONObject.optString("width"));
                            } catch (Exception unused3) {
                            }
                            try {
                                lscVar.h = Integer.parseInt(jSONObject.optString("height"));
                            } catch (Exception unused4) {
                            }
                            int i3 = lscVar.w;
                            if (i3 == 0) {
                                i3 = lscVar.h;
                                lscVar.w = i3;
                            }
                            if (lscVar.h == 0) {
                                lscVar.h = i3;
                            }
                            lscVar.photo_id = w6gVar.id;
                            urcVar = lscVar;
                            break;
                        }
                        break;
                    case '\b':
                    case 11:
                        jsc jscVar = new jsc();
                        jscVar.text = l(jSONObject, mmcVar);
                        urcVar = jscVar;
                        break;
                    case '\t':
                        vsc vscVar = new vsc();
                        vscVar.text = l(jSONObject, mmcVar);
                        urcVar = vscVar;
                        break;
                    case '\n':
                        wsc wscVar = new wsc();
                        wscVar.text = l(jSONObject, mmcVar);
                        urcVar = wscVar;
                        break;
                    case '\f':
                        nsc nscVar = new nsc();
                        nscVar.text = l(jSONObject, mmcVar);
                        urcVar = nscVar;
                        break;
                    default:
                        urcVar = l(jSONObject, mmcVar);
                        break;
                }
                if (urcVar != null) {
                    arrayList.add(c(urcVar, jSONObject));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return new isc();
        }
        if (arrayList.size() == 1) {
            return arrayList.get(0);
        }
        dsc dscVar = new dsc();
        dscVar.texts = arrayList;
        return dscVar;
    }

    public final urc l(JSONObject jSONObject, mmc mmcVar) {
        urc c = c(k(jSONObject.getJSONArray("content"), mmcVar), jSONObject);
        if (jSONObject.has("bold")) {
            asc ascVar = new asc();
            ascVar.text = c;
            c = ascVar;
        }
        if (!jSONObject.has("italic")) {
            return c;
        }
        msc mscVar = new msc();
        mscVar.text = c;
        return mscVar;
    }

    public final ArrayList n(JSONArray jSONArray, mmc mmcVar) {
        JSONObject jSONObject;
        String optString;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof JSONObject) {
                JSONObject jSONObject2 = (JSONObject) obj;
                if ("tr".equals(jSONObject2.optString("tag"))) {
                    lmc lmcVar = new lmc();
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("content");
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        Object obj2 = jSONArray2.get(i2);
                        if ((obj2 instanceof JSONObject) && (optString = (jSONObject = (JSONObject) obj2).optString("tag")) != null && ("td".equals(optString) || "th".equals(optString))) {
                            kmc kmcVar = new kmc();
                            kmcVar.header = "th".equals(optString);
                            try {
                                kmcVar.colspan = Integer.parseInt(jSONObject.optString("colspan"));
                                kmcVar.flags |= 2;
                            } catch (Exception unused) {
                            }
                            try {
                                kmcVar.rowspan = Integer.parseInt(jSONObject.optString("rowspan"));
                                kmcVar.flags |= 4;
                            } catch (Exception unused2) {
                            }
                            kmcVar.text = p(k(jSONObject.getJSONArray("content"), mmcVar));
                            if (jSONObject.has("bold") || kmcVar.header) {
                                asc ascVar = new asc();
                                ascVar.text = kmcVar.text;
                                kmcVar.text = ascVar;
                            }
                            if (jSONObject.has("italic")) {
                                msc mscVar = new msc();
                                mscVar.text = kmcVar.text;
                                kmcVar.text = mscVar;
                            }
                            kmcVar.align_center = jSONObject.has("xcenter");
                            lmcVar.cells.add(kmcVar);
                        }
                    }
                    arrayList.add(lmcVar);
                } else {
                    JSONArray optJSONArray = jSONObject2.optJSONArray("content");
                    if (optJSONArray != null) {
                        arrayList.addAll(n(optJSONArray, mmcVar));
                    }
                }
            }
        }
        return arrayList;
    }
}
