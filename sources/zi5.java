// default package

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zi5 implements v18 {
    public final wi5 a;
    public final si5 b;
    public static final Pattern c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    public static final Pattern d = Pattern.compile("VIDEO=\"((?:.|\f)+?)\"");
    public static final Pattern e = Pattern.compile("AUDIO=\"((?:.|\f)+?)\"");
    public static final Pattern f = Pattern.compile("SUBTITLES=\"((?:.|\f)+?)\"");
    public static final Pattern h = Pattern.compile("CLOSED-CAPTIONS=\"((?:.|\f)+?)\"");
    public static final Pattern n = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    public static final Pattern r = Pattern.compile("CHANNELS=\"((?:.|\f)+?)\"");
    public static final Pattern s = Pattern.compile("SAMPLE-RATE=(\\d+)\\b");
    public static final Pattern w = Pattern.compile("VIDEO-RANGE=(SDR|PQ|HLG)");
    public static final Pattern x = Pattern.compile("CODECS=\"((?:.|\f)+?)\"");
    public static final Pattern y = Pattern.compile("SUPPLEMENTAL-CODECS=\"((?:.|\f)+?)\"");
    public static final Pattern H = Pattern.compile("MIME=\"(.+?)\"");
    public static final Pattern I = Pattern.compile("CACHED=\"(.+?)\"");
    public static final Pattern J = Pattern.compile("DOCID=\"(.+?)\"");
    public static final Pattern K = Pattern.compile("DOCFILENAME=\"(.+?)\"");
    public static final Pattern L = Pattern.compile("ACCOUNT=\"(.+?)\"");
    public static final Pattern M = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    public static final Pattern N = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    public static final Pattern O = Pattern.compile("SCORE=([\\d\\.]+)\\b");
    public static final Pattern P = Pattern.compile("SERVER-URI=\"((?:.|\f)+?)\"");
    public static final Pattern Q = Pattern.compile("PATHWAY-ID=\"((?:.|\f)+?)\"");
    public static final Pattern R = Pattern.compile("STABLE-VARIANT-ID=\"((?:.|\f)+?)\"");
    public static final Pattern S = Pattern.compile("STABLE-RENDITION-ID=\"((?:.|\f)+?)\"");
    public static final Pattern T = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    public static final Pattern U = Pattern.compile("DURATION=([\\d\\.]+)\\b");
    public static final Pattern V = Pattern.compile("[:,]DURATION=([\\d\\.]+)\\b");
    public static final Pattern W = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");
    public static final Pattern X = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    public static final Pattern Y = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    public static final Pattern Z = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");
    public static final Pattern a0 = a("CAN-SKIP-DATERANGES");
    public static final Pattern b0 = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");
    public static final Pattern c0 = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");
    public static final Pattern d0 = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");
    public static final Pattern e0 = a("CAN-BLOCK-RELOAD");
    public static final Pattern f0 = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    public static final Pattern g0 = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    public static final Pattern h0 = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    public static final Pattern i0 = Pattern.compile("LAST-MSN=(\\d+)\\b");
    public static final Pattern j0 = Pattern.compile("LAST-PART=(\\d+)\\b");
    public static final Pattern k0 = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern l0 = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    public static final Pattern m0 = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    public static final Pattern n0 = Pattern.compile("BYTERANGE-START=(\\d+)\\b");
    public static final Pattern o0 = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");
    public static final Pattern p0 = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    public static final Pattern q0 = Pattern.compile("KEYFORMAT=\"((?:.|\f)+?)\"");
    public static final Pattern r0 = Pattern.compile("KEYFORMATVERSIONS=\"((?:.|\f)+?)\"");
    public static final Pattern s0 = Pattern.compile("URI=\"((?:.|\f)+?)\"");
    public static final Pattern t0 = Pattern.compile("IV=([^,.*]+)");
    public static final Pattern u0 = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    public static final Pattern v0 = Pattern.compile("TYPE=(PART|MAP)");
    public static final Pattern w0 = Pattern.compile("LANGUAGE=\"((?:.|\f)+?)\"");
    public static final Pattern x0 = Pattern.compile("NAME=\"((?:.|\f)+?)\"");
    public static final Pattern y0 = Pattern.compile("QUERYPARAM=\"((?:.|\f)+?)\"");
    public static final Pattern z0 = Pattern.compile("GROUP-ID=\"((?:.|\f)+?)\"");
    public static final Pattern A0 = Pattern.compile("CHARACTERISTICS=\"((?:.|\f)+?)\"");
    public static final Pattern B0 = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    public static final Pattern C0 = a("AUTOSELECT");
    public static final Pattern D0 = a("DEFAULT");
    public static final Pattern E0 = a("FORCED");
    public static final Pattern F0 = a("INDEPENDENT");
    public static final Pattern G0 = a("GAP");
    public static final Pattern H0 = a("PRECISE");
    public static final Pattern I0 = Pattern.compile("VALUE=\"((?:.|\f)+?)\"");
    public static final Pattern J0 = Pattern.compile("IMPORT=\"((?:.|\f)+?)\"");
    public static final Pattern K0 = Pattern.compile("[:,]ID=\"((?:.|\f)+?)\"");
    public static final Pattern L0 = Pattern.compile("CLASS=\"((?:.|\f)+?)\"");
    public static final Pattern M0 = Pattern.compile("START-DATE=\"((?:.|\f)+?)\"");
    public static final Pattern N0 = Pattern.compile("CUE=\"((?:.|\f)+?)\"");
    public static final Pattern O0 = Pattern.compile("END-DATE=\"((?:.|\f)+?)\"");
    public static final Pattern P0 = Pattern.compile("PLANNED-DURATION=([\\d\\.]+)\\b");
    public static final Pattern Q0 = a("END-ON-NEXT");
    public static final Pattern R0 = Pattern.compile("X-ASSET-URI=\"((?:.|\f)+?)\"");
    public static final Pattern S0 = Pattern.compile("X-ASSET-LIST=\"((?:.|\f)+?)\"");
    public static final Pattern T0 = Pattern.compile("X-RESUME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern U0 = Pattern.compile("X-PLAYOUT-LIMIT=([\\d\\.]+)\\b");
    public static final Pattern V0 = Pattern.compile("X-SNAP=\"((?:.|\f)+?)\"");
    public static final Pattern W0 = Pattern.compile("X-RESTRICT=\"((?:.|\f)+?)\"");
    public static final Pattern X0 = Pattern.compile("X-CONTENT-MAY-VARY=\"((?:.|\f)+?)\"");
    public static final Pattern Y0 = Pattern.compile("X-TIMELINE-OCCUPIES=\"((?:.|\f)+?)\"");
    public static final Pattern Z0 = Pattern.compile("X-TIMELINE-STYLE=\"((?:.|\f)+?)\"");
    public static final Pattern a1 = Pattern.compile("X-SKIP-CONTROL-OFFSET=([\\d\\.]+)\\b");
    public static final Pattern b1 = Pattern.compile("X-SKIP-CONTROL-DURATION=([\\d\\.]+)\\b");
    public static final Pattern c1 = Pattern.compile("X-SKIP-CONTROL-LABEL-ID=\"((?:.|\f)+?)\"");
    public static final Pattern d1 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");
    public static final Pattern e1 = Pattern.compile("\\b(X-[A-Z0-9-]+)=");

    public zi5(wi5 wi5Var, si5 si5Var) {
        this.a = wi5Var;
        this.b = si5Var;
    }

    public static Pattern a(String str) {
        return Pattern.compile(str.concat("=(NO|YES)"));
    }

    public static xr3 b(String str, wr3[] wr3VarArr) {
        wr3[] wr3VarArr2 = new wr3[wr3VarArr.length];
        for (int i = 0; i < wr3VarArr.length; i++) {
            wr3 wr3Var = wr3VarArr[i];
            wr3VarArr2[i] = new wr3(wr3Var.b, wr3Var.c, wr3Var.d, null);
        }
        return new xr3(str, true, wr3VarArr2);
    }

    public static wr3 c(String str, String str2, HashMap hashMap, ks4 ks4Var) {
        String k = k(str, r0, "1", hashMap, ks4Var);
        boolean equals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = s0;
        if (equals) {
            String l = l(str, pattern, hashMap, ks4Var);
            return new wr3(q61.e, null, "video/mp4", Base64.decode(l.substring(l.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            UUID uuid = q61.e;
            String str3 = ojf.a;
            return new wr3(uuid, null, "hls", str.getBytes(StandardCharsets.UTF_8));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(k)) {
            return null;
        }
        String l2 = l(str, pattern, hashMap, ks4Var);
        byte[] decode = Base64.decode(l2.substring(l2.indexOf(44)), 0);
        UUID uuid2 = q61.f;
        return new wr3(uuid2, null, "video/mp4", o7i.a(uuid2, null, decode));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0a0f, code lost:
    
        if (r5.equals(r13) == false) goto L356;
     */
    /* JADX WARN: Code restructure failed: missing block: B:505:0x09f5, code lost:
    
        if (r13.equals("POINT") == false) goto L349;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x07e3  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0a01  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0a22  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0a37  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0a65  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0ba3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0a3d  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0a28  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:777:0x1191  */
    /* JADX WARN: Removed duplicated region for block: B:780:0x1194 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static si5 d(wi5 wi5Var, si5 si5Var, qg2 qg2Var, Uri uri, ks4 ks4Var) {
        HashMap hashMap;
        Iterator it;
        mi5 mi5Var;
        ArrayList arrayList;
        LinkedHashMap linkedHashMap;
        String str;
        int i;
        String str2;
        int i2;
        long j;
        int i3;
        ni5 ni5Var;
        String str3;
        long j2;
        String str4;
        HashMap hashMap2;
        LinkedHashMap linkedHashMap2;
        ArrayList arrayList2;
        String str5;
        TreeMap treeMap;
        ArrayList arrayList3;
        String str6;
        xr3 xr3Var;
        xr3 xr3Var2;
        String str7;
        int i4;
        String str8;
        ArrayList arrayList4;
        ArrayList arrayList5;
        long j3;
        String str9;
        int i5;
        xr3 xr3Var3;
        String k;
        String str10;
        String str11;
        Matcher b;
        String str12;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        char c2;
        ArrayList arrayList10;
        Matcher matcher;
        boolean z;
        ArrayList arrayList11;
        ki5 ki5Var;
        int i6;
        char c3;
        String str13;
        long j4;
        xr3 xr3Var4;
        xr3 xr3Var5;
        wi5 wi5Var2 = wi5Var;
        si5 si5Var2 = si5Var;
        String uri2 = uri.toString();
        boolean z2 = wi5Var2.c;
        pi5 pi5Var = si5Var2 != null ? si5Var2.x : null;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        ri5 ri5Var = new ri5(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap2 = new TreeMap();
        String str14 = "";
        int i7 = 0;
        String str15 = "";
        pi5 pi5Var2 = pi5Var;
        long j5 = -1;
        boolean z3 = z2;
        long j6 = -9223372036854775807L;
        long j7 = -9223372036854775807L;
        long j8 = -9223372036854775807L;
        long j9 = 0;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        long j13 = 0;
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        int i8 = 0;
        int i9 = 0;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int i10 = 0;
        int i11 = 0;
        boolean z7 = false;
        int i12 = 1;
        xr3 xr3Var6 = null;
        xr3 xr3Var7 = null;
        String str16 = null;
        String str17 = null;
        ni5 ni5Var2 = null;
        String str18 = null;
        while (true) {
            int i13 = i8;
            String str19 = "POINT";
            ri5 ri5Var2 = ri5Var;
            if (!qg2Var.y()) {
                ArrayList arrayList16 = arrayList12;
                ArrayList arrayList17 = arrayList13;
                ArrayList arrayList18 = arrayList14;
                ArrayList arrayList19 = arrayList15;
                LinkedHashMap linkedHashMap4 = linkedHashMap3;
                ni5 ni5Var3 = ni5Var2;
                HashMap hashMap5 = new HashMap();
                int i14 = i7;
                while (i14 < arrayList18.size()) {
                    ArrayList arrayList20 = arrayList18;
                    oi5 oi5Var = (oi5) arrayList20.get(i14);
                    long j17 = oi5Var.b;
                    if (j17 == -1) {
                        j17 = (j9 + arrayList16.size()) - (arrayList17.isEmpty() ? 1L : 0L);
                    }
                    int i15 = oi5Var.c;
                    if (i15 == -1 && j6 != -9223372036854775807L) {
                        i15 = (arrayList17.isEmpty() ? ((pi5) p1i.c(arrayList16)).y : arrayList17).size() - 1;
                    }
                    Uri uri3 = oi5Var.a;
                    hashMap5.put(uri3, new oi5(uri3, j17, i15));
                    i14++;
                    arrayList18 = arrayList20;
                }
                if (ni5Var3 != null) {
                    arrayList17.add(ni5Var3);
                }
                ArrayList arrayList21 = new ArrayList();
                Iterator it2 = linkedHashMap4.values().iterator();
                while (it2.hasNext()) {
                    li5 li5Var = (li5) it2.next();
                    Uri uri4 = li5Var.d;
                    Uri uri5 = li5Var.c;
                    if (uri4 != null ? uri5 == null : uri5 != null) {
                        long j18 = li5Var.e;
                        if (j18 != -9223372036854775807L) {
                            String str20 = li5Var.a;
                            long j19 = li5Var.f;
                            hashMap = hashMap5;
                            it = it2;
                            long j20 = li5Var.g;
                            long j21 = li5Var.h;
                            ArrayList arrayList22 = li5Var.i;
                            boolean z8 = li5Var.j;
                            long j22 = li5Var.k;
                            long j23 = li5Var.l;
                            ArrayList arrayList23 = li5Var.m;
                            ArrayList arrayList24 = li5Var.n;
                            ArrayList arrayList25 = new ArrayList(li5Var.b.values());
                            Boolean bool = li5Var.o;
                            boolean z9 = bool == null || bool.booleanValue();
                            String str21 = li5Var.p;
                            String str22 = str21 != null ? str21 : "POINT";
                            String str23 = li5Var.q;
                            mi5Var = new mi5(str20, uri5, uri4, j18, j19, j20, j21, arrayList22, z8, j22, j23, arrayList23, arrayList24, arrayList25, z9, str22, str23 != null ? str23 : "HIGHLIGHT", li5Var.r, li5Var.s, li5Var.t);
                            if (mi5Var == null) {
                                arrayList21.add(mi5Var);
                            }
                            it2 = it;
                            hashMap5 = hashMap;
                        }
                    }
                    hashMap = hashMap5;
                    it = it2;
                    mi5Var = null;
                    if (mi5Var == null) {
                    }
                    it2 = it;
                    hashMap5 = hashMap;
                }
                HashMap hashMap6 = hashMap5;
                if (j11 == 0 && si5Var != null && si5Var.p) {
                    j11 = si5Var.h;
                }
                return new si5(i11, uri.toString(), arrayList19, j7, z5, j11, z4, i9, j9, i12, j8, j6, z3, z6, j11 != 0, xr3Var6, arrayList16, arrayList17, ri5Var2, hashMap6, arrayList21, pi5Var2);
            }
            String E = qg2Var.E();
            HashMap hashMap7 = hashMap4;
            if (E.startsWith("#EXT")) {
                arrayList15.add(E);
            }
            if (E.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String l = l(E, Y, hashMap3, ks4Var);
                if ("VOD".equals(l)) {
                    i11 = 1;
                } else if ("EVENT".equals(l)) {
                    i11 = 2;
                }
                i8 = i13;
                ri5Var = ri5Var2;
            } else if (E.equals("#EXT-X-I-FRAMES-ONLY")) {
                i8 = i13;
                ri5Var = ri5Var2;
                hashMap4 = hashMap7;
                z7 = true;
            } else {
                if (E.startsWith("#EXT-X-START")) {
                    arrayList = arrayList15;
                    linkedHashMap = linkedHashMap3;
                    long parseDouble = (long) (Double.parseDouble(l(E, k0, Collections.EMPTY_MAP, ks4Var)) * 1000000.0d);
                    z5 = f(E, H0, ks4Var);
                    j7 = parseDouble;
                } else {
                    arrayList = arrayList15;
                    linkedHashMap = linkedHashMap3;
                    if (E.startsWith("#EXT-X-SERVER-CONTROL")) {
                        double g = g(E, Z, -9.223372036854776E18d, ks4Var);
                        long j24 = g == -9.223372036854776E18d ? -9223372036854775807L : (long) (g * 1000000.0d);
                        boolean f2 = f(E, a0, ks4Var);
                        double g2 = g(E, c0, -9.223372036854776E18d, ks4Var);
                        long j25 = g2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (g2 * 1000000.0d);
                        double g3 = g(E, d0, -9.223372036854776E18d, ks4Var);
                        arrayList15 = arrayList;
                        i8 = i13;
                        hashMap4 = hashMap7;
                        linkedHashMap3 = linkedHashMap;
                        ri5Var = new ri5(j24, f2, j25, g3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (g3 * 1000000.0d), f(E, e0, ks4Var));
                    } else if (E.startsWith("#EXT-X-PART-INF")) {
                        j6 = (long) (Double.parseDouble(l(E, W, Collections.EMPTY_MAP, ks4Var)) * 1000000.0d);
                    } else {
                        boolean startsWith = E.startsWith("#EXT-X-MAP");
                        Pattern pattern = m0;
                        Pattern pattern2 = s0;
                        if (startsWith) {
                            String l2 = l(E, pattern2, hashMap3, ks4Var);
                            String k2 = k(E, pattern, null, hashMap3, ks4Var);
                            if (k2 != null) {
                                String str24 = ojf.a;
                                String[] split = k2.split("@", -1);
                                j5 = Long.parseLong(split[i7]);
                                if (split.length > 1) {
                                    j13 = Long.parseLong(split[1]);
                                }
                            }
                            long j26 = j5;
                            long j27 = j26 == -1 ? 0L : j13;
                            if (str16 != null && str17 == null) {
                                throw u18.b("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null);
                            }
                            pi5 pi5Var3 = new pi5(l2, j27, j26, str16, str17);
                            String str25 = str17;
                            if (j26 != -1) {
                                j27 += j26;
                            }
                            j13 = j27;
                            pi5Var2 = pi5Var3;
                            i8 = i13;
                            j5 = -1;
                            ri5Var = ri5Var2;
                            hashMap4 = hashMap7;
                            linkedHashMap3 = linkedHashMap;
                            arrayList15 = arrayList;
                            str17 = str25;
                        } else {
                            String str26 = str17;
                            ArrayList arrayList26 = arrayList13;
                            ArrayList arrayList27 = arrayList14;
                            if (E.startsWith("#EXT-X-TARGETDURATION")) {
                                j8 = Integer.parseInt(l(E, T, Collections.EMPTY_MAP, ks4Var)) * 1000000;
                            } else if (E.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                                j12 = Long.parseLong(l(E, f0, Collections.EMPTY_MAP, ks4Var));
                                i8 = i13;
                                j9 = j12;
                                ri5Var = ri5Var2;
                                hashMap4 = hashMap7;
                                linkedHashMap3 = linkedHashMap;
                                arrayList15 = arrayList;
                                str17 = str26;
                                arrayList14 = arrayList27;
                                arrayList13 = arrayList26;
                            } else if (E.startsWith("#EXT-X-VERSION")) {
                                i12 = Integer.parseInt(l(E, X, Collections.EMPTY_MAP, ks4Var));
                            } else {
                                if (E.startsWith("#EXT-X-DEFINE")) {
                                    String k3 = k(E, x0, null, hashMap3, ks4Var);
                                    String k4 = k(E, y0, null, hashMap3, ks4Var);
                                    if (k3 != null) {
                                        n(k3, hashMap3);
                                        hashMap3.put(k3, l(E, I0, hashMap3, ks4Var));
                                    } else if (k4 != null) {
                                        n(k4, hashMap3);
                                        String queryParameter = uri.getQueryParameter(k4);
                                        if (queryParameter == null) {
                                            throw u18.b("QUERYPARAM \"" + k4 + "\" not found in playlist URI", null);
                                        }
                                        hashMap3.put(k4, queryParameter);
                                    } else {
                                        String l3 = l(E, J0, hashMap3, ks4Var);
                                        n(l3, hashMap3);
                                        String str27 = (String) wi5Var2.l.get(l3);
                                        if (str27 != null) {
                                            hashMap3.put(l3, str27);
                                        }
                                    }
                                    str = str16;
                                    i = i13;
                                    str2 = str14;
                                    i2 = i7;
                                    j = j5;
                                    i3 = i10;
                                    ni5Var = ni5Var2;
                                    str3 = str18;
                                    j2 = j15;
                                    str4 = str15;
                                    hashMap2 = hashMap7;
                                    linkedHashMap2 = linkedHashMap;
                                    arrayList2 = arrayList26;
                                    str5 = uri2;
                                    treeMap = treeMap2;
                                } else if (E.startsWith("#EXTINF")) {
                                    j15 = new BigDecimal(l(E, g0, Collections.EMPTY_MAP, ks4Var)).multiply(new BigDecimal(1000000L)).longValue();
                                    str15 = k(E, h0, str14, hashMap3, ks4Var);
                                } else if (E.startsWith("#EXT-X-SKIP")) {
                                    int parseInt = Integer.parseInt(l(E, b0, Collections.EMPTY_MAP, ks4Var));
                                    d7i.q((si5Var2 == null || !arrayList12.isEmpty()) ? i7 : 1);
                                    String str28 = ojf.a;
                                    long j28 = si5Var2.k;
                                    xp5 xp5Var = si5Var2.r;
                                    int i16 = (int) (j9 - j28);
                                    int i17 = parseInt + i16;
                                    if (i16 >= 0 && i17 <= xp5Var.size()) {
                                        long j29 = j14;
                                        str17 = str26;
                                        while (i16 < i17) {
                                            pi5 pi5Var4 = (pi5) xp5Var.get(i16);
                                            if (j9 != si5Var2.k) {
                                                int i18 = (si5Var2.j - i9) + pi5Var4.d;
                                                xp5 xp5Var2 = pi5Var4.y;
                                                ArrayList arrayList28 = new ArrayList();
                                                int i19 = i7;
                                                long j30 = j29;
                                                while (i19 < xp5Var2.size()) {
                                                    ni5 ni5Var4 = (ni5) xp5Var2.get(i19);
                                                    arrayList28.add(new ni5(ni5Var4.a, ni5Var4.b, ni5Var4.c, i18, j30, ni5Var4.f, ni5Var4.h, ni5Var4.n, ni5Var4.r, ni5Var4.s, ni5Var4.w, ni5Var4.x, ni5Var4.y));
                                                    j30 += ni5Var4.c;
                                                    i19++;
                                                    str14 = str14;
                                                }
                                                str6 = str14;
                                                pi5Var4 = new pi5(pi5Var4.a, pi5Var4.b, pi5Var4.x, pi5Var4.c, i18, j29, pi5Var4.f, pi5Var4.h, pi5Var4.n, pi5Var4.r, pi5Var4.s, pi5Var4.w, arrayList28);
                                            } else {
                                                str6 = str14;
                                            }
                                            arrayList12.add(pi5Var4);
                                            long j31 = pi5Var4.c;
                                            String str29 = pi5Var4.n;
                                            j29 += j31;
                                            long j32 = pi5Var4.s;
                                            if (j32 != -1) {
                                                j13 = pi5Var4.r + j32;
                                            }
                                            int i20 = pi5Var4.d;
                                            pi5 pi5Var5 = pi5Var4.b;
                                            xr3 xr3Var8 = pi5Var4.f;
                                            String str30 = pi5Var4.h;
                                            if (str29 == null || !str29.equals(Long.toHexString(j12))) {
                                                str17 = str29;
                                            }
                                            j12++;
                                            i16++;
                                            i13 = i20;
                                            pi5Var2 = pi5Var5;
                                            str16 = str30;
                                            xr3Var7 = xr3Var8;
                                            j10 = j29;
                                            str14 = str6;
                                        }
                                        wi5Var2 = wi5Var;
                                        i8 = i13;
                                        ri5Var = ri5Var2;
                                        hashMap4 = hashMap7;
                                        linkedHashMap3 = linkedHashMap;
                                        arrayList15 = arrayList;
                                        arrayList14 = arrayList27;
                                        arrayList13 = arrayList26;
                                        j14 = j29;
                                    }
                                } else {
                                    str2 = str14;
                                    if (E.startsWith("#EXT-X-KEY")) {
                                        String l4 = l(E, p0, hashMap3, ks4Var);
                                        String k5 = k(E, q0, "identity", hashMap3, ks4Var);
                                        if ("NONE".equals(l4)) {
                                            treeMap2.clear();
                                            xr3Var7 = null;
                                            str16 = null;
                                            str17 = null;
                                        } else {
                                            String k6 = k(E, t0, null, hashMap3, ks4Var);
                                            if (!"identity".equals(k5)) {
                                                String str31 = str18;
                                                if (str31 == null) {
                                                    str18 = ("SAMPLE-AES-CENC".equals(l4) || "SAMPLE-AES-CTR".equals(l4)) ? "cenc" : "cbcs";
                                                } else {
                                                    str18 = str31;
                                                }
                                                wr3 c4 = c(E, k5, hashMap3, ks4Var);
                                                if (c4 != null) {
                                                    treeMap2.put(k5, c4);
                                                    str17 = k6;
                                                    xr3Var7 = null;
                                                    str16 = null;
                                                }
                                            } else if ("AES-128".equals(l4)) {
                                                str16 = l(E, pattern2, hashMap3, ks4Var);
                                                str17 = k6;
                                            }
                                            str17 = k6;
                                            str16 = null;
                                        }
                                        wi5Var2 = wi5Var;
                                        i8 = i13;
                                        ri5Var = ri5Var2;
                                        hashMap4 = hashMap7;
                                        linkedHashMap3 = linkedHashMap;
                                        arrayList15 = arrayList;
                                    } else {
                                        String str32 = str18;
                                        if (E.startsWith("#EXT-X-BYTERANGE")) {
                                            String l5 = l(E, l0, hashMap3, ks4Var);
                                            String str33 = ojf.a;
                                            String[] split2 = l5.split("@", -1);
                                            j5 = Long.parseLong(split2[i7]);
                                            if (split2.length > 1) {
                                                j13 = Long.parseLong(split2[1]);
                                            }
                                        } else if (E.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                            i9 = Integer.parseInt(E.substring(E.indexOf(58) + 1));
                                            wi5Var2 = wi5Var;
                                            str18 = str32;
                                            i8 = i13;
                                            ri5Var = ri5Var2;
                                            hashMap4 = hashMap7;
                                            linkedHashMap3 = linkedHashMap;
                                            arrayList15 = arrayList;
                                            str17 = str26;
                                            arrayList14 = arrayList27;
                                            arrayList13 = arrayList26;
                                            str14 = str2;
                                            z4 = true;
                                        } else if (E.equals("#EXT-X-DISCONTINUITY")) {
                                            i8 = i13 + 1;
                                            wi5Var2 = wi5Var;
                                            str18 = str32;
                                            ri5Var = ri5Var2;
                                            hashMap4 = hashMap7;
                                            linkedHashMap3 = linkedHashMap;
                                            arrayList15 = arrayList;
                                            str17 = str26;
                                        } else {
                                            if (E.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                                if (j11 == 0) {
                                                    j11 = ojf.X(ojf.a0(E.substring(E.indexOf(58) + 1))) - j14;
                                                }
                                            } else if (E.equals("#EXT-X-GAP")) {
                                                wi5Var2 = wi5Var;
                                                str18 = str32;
                                                i8 = i13;
                                                ri5Var = ri5Var2;
                                                hashMap4 = hashMap7;
                                                linkedHashMap3 = linkedHashMap;
                                                arrayList15 = arrayList;
                                                str17 = str26;
                                                arrayList14 = arrayList27;
                                                arrayList13 = arrayList26;
                                                str14 = str2;
                                                i10 = 1;
                                            } else if (E.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                                wi5Var2 = wi5Var;
                                                str18 = str32;
                                                i8 = i13;
                                                ri5Var = ri5Var2;
                                                hashMap4 = hashMap7;
                                                linkedHashMap3 = linkedHashMap;
                                                arrayList15 = arrayList;
                                                str17 = str26;
                                                arrayList14 = arrayList27;
                                                arrayList13 = arrayList26;
                                                str14 = str2;
                                                z3 = true;
                                            } else if (E.equals("#EXT-X-ENDLIST")) {
                                                wi5Var2 = wi5Var;
                                                str18 = str32;
                                                i8 = i13;
                                                ri5Var = ri5Var2;
                                                hashMap4 = hashMap7;
                                                linkedHashMap3 = linkedHashMap;
                                                arrayList15 = arrayList;
                                                str17 = str26;
                                                arrayList14 = arrayList27;
                                                arrayList13 = arrayList26;
                                                str14 = str2;
                                                z6 = true;
                                            } else if (E.startsWith("#EXT-X-RENDITION-REPORT")) {
                                                arrayList27.add(new oi5(Uri.parse(yei.c(uri2, l(E, pattern2, hashMap3, ks4Var))), i(E, i0, ks4Var), h(E, j0, ks4Var)));
                                            } else if (E.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                ni5 ni5Var5 = ni5Var2;
                                                if (ni5Var5 == null && "PART".equals(l(E, v0, hashMap3, ks4Var))) {
                                                    xr3 xr3Var9 = xr3Var7;
                                                    String l6 = l(E, pattern2, hashMap3, ks4Var);
                                                    long i21 = i(E, n0, ks4Var);
                                                    long i22 = i(E, o0, ks4Var);
                                                    String hexString = str16 == null ? null : str26 != null ? str26 : Long.toHexString(j12);
                                                    if (xr3Var9 != null || treeMap2.isEmpty()) {
                                                        xr3Var = xr3Var9;
                                                    } else {
                                                        wr3[] wr3VarArr = (wr3[]) treeMap2.values().toArray(new wr3[i7]);
                                                        xr3 xr3Var10 = new xr3(str32, true, wr3VarArr);
                                                        if (xr3Var6 == null) {
                                                            xr3Var2 = b(str32, wr3VarArr);
                                                            xr3Var = xr3Var10;
                                                            if (i21 == -1 && i22 == -1) {
                                                                str7 = str16;
                                                                i4 = i13;
                                                                ni5Var2 = ni5Var5;
                                                            } else {
                                                                if (i21 == -1) {
                                                                    i21 = 0;
                                                                }
                                                                long j33 = j10;
                                                                ni5 ni5Var6 = new ni5(l6, pi5Var2, 0L, i13, j33, xr3Var, str16, hexString, i21, i22, false, false, true);
                                                                j10 = j33;
                                                                str7 = str16;
                                                                i4 = i13;
                                                                ni5Var2 = ni5Var6;
                                                            }
                                                            arrayList14 = arrayList27;
                                                            str18 = str32;
                                                            xr3Var6 = xr3Var2;
                                                            xr3Var7 = xr3Var;
                                                            i8 = i4;
                                                            str16 = str7;
                                                            ri5Var = ri5Var2;
                                                            hashMap4 = hashMap7;
                                                            linkedHashMap3 = linkedHashMap;
                                                            arrayList15 = arrayList;
                                                            str17 = str26;
                                                            arrayList13 = arrayList26;
                                                            str14 = str2;
                                                            i7 = 0;
                                                            wi5Var2 = wi5Var;
                                                        } else {
                                                            xr3Var = xr3Var10;
                                                        }
                                                    }
                                                    xr3Var2 = xr3Var6;
                                                    if (i21 == -1) {
                                                    }
                                                    if (i21 == -1) {
                                                    }
                                                    long j332 = j10;
                                                    ni5 ni5Var62 = new ni5(l6, pi5Var2, 0L, i13, j332, xr3Var, str16, hexString, i21, i22, false, false, true);
                                                    j10 = j332;
                                                    str7 = str16;
                                                    i4 = i13;
                                                    ni5Var2 = ni5Var62;
                                                    arrayList14 = arrayList27;
                                                    str18 = str32;
                                                    xr3Var6 = xr3Var2;
                                                    xr3Var7 = xr3Var;
                                                    i8 = i4;
                                                    str16 = str7;
                                                    ri5Var = ri5Var2;
                                                    hashMap4 = hashMap7;
                                                    linkedHashMap3 = linkedHashMap;
                                                    arrayList15 = arrayList;
                                                    str17 = str26;
                                                    arrayList13 = arrayList26;
                                                    str14 = str2;
                                                    i7 = 0;
                                                    wi5Var2 = wi5Var;
                                                } else {
                                                    str = str16;
                                                    i = i13;
                                                    arrayList27 = arrayList27;
                                                    str5 = uri2;
                                                    ni5Var = ni5Var5;
                                                    str3 = str32;
                                                    treeMap = treeMap2;
                                                    i2 = i7;
                                                    j = j5;
                                                    i3 = i10;
                                                    j2 = j15;
                                                    str4 = str15;
                                                    hashMap2 = hashMap7;
                                                    linkedHashMap2 = linkedHashMap;
                                                    arrayList2 = arrayList26;
                                                }
                                            } else {
                                                str = str16;
                                                i = i13;
                                                xr3 xr3Var11 = xr3Var7;
                                                ni5 ni5Var7 = ni5Var2;
                                                if (E.startsWith("#EXT-X-PART")) {
                                                    String hexString2 = str == null ? null : str26 != null ? str26 : Long.toHexString(j12);
                                                    String l7 = l(E, pattern2, hashMap3, ks4Var);
                                                    long parseDouble2 = (long) (Double.parseDouble(l(E, U, Collections.EMPTY_MAP, ks4Var)) * 1000000.0d);
                                                    boolean f3 = f(E, F0, ks4Var) | (z3 && arrayList26.isEmpty());
                                                    boolean f4 = f(E, G0, ks4Var);
                                                    String k7 = k(E, pattern, null, hashMap3, ks4Var);
                                                    if (k7 != null) {
                                                        String str34 = ojf.a;
                                                        String[] split3 = k7.split("@", -1);
                                                        j4 = Long.parseLong(split3[0]);
                                                        str13 = uri2;
                                                        if (split3.length > 1) {
                                                            j16 = Long.parseLong(split3[1]);
                                                        }
                                                    } else {
                                                        str13 = uri2;
                                                        j4 = -1;
                                                    }
                                                    if (j4 == -1) {
                                                        j16 = 0;
                                                    }
                                                    if (xr3Var11 != null || treeMap2.isEmpty()) {
                                                        xr3Var4 = xr3Var11;
                                                    } else {
                                                        wr3[] wr3VarArr2 = (wr3[]) treeMap2.values().toArray(new wr3[0]);
                                                        xr3 xr3Var12 = new xr3(str32, true, wr3VarArr2);
                                                        if (xr3Var6 == null) {
                                                            xr3Var5 = b(str32, wr3VarArr2);
                                                            xr3Var4 = xr3Var12;
                                                            long j34 = j10;
                                                            arrayList26.add(new ni5(l7, pi5Var2, parseDouble2, i, j34, xr3Var4, str, hexString2, j16, j4, f4, f3, false));
                                                            j10 = j34 + parseDouble2;
                                                            if (j4 != -1) {
                                                                j16 += j4;
                                                            }
                                                            arrayList14 = arrayList27;
                                                            str18 = str32;
                                                            xr3Var6 = xr3Var5;
                                                            arrayList13 = arrayList26;
                                                            xr3Var7 = xr3Var4;
                                                            i8 = i;
                                                            str16 = str;
                                                            uri2 = str13;
                                                            ri5Var = ri5Var2;
                                                            hashMap4 = hashMap7;
                                                            linkedHashMap3 = linkedHashMap;
                                                            arrayList15 = arrayList;
                                                            str17 = str26;
                                                            str14 = str2;
                                                            i7 = 0;
                                                            wi5Var2 = wi5Var;
                                                            ni5Var2 = ni5Var7;
                                                        } else {
                                                            xr3Var4 = xr3Var12;
                                                        }
                                                    }
                                                    xr3Var5 = xr3Var6;
                                                    long j342 = j10;
                                                    arrayList26.add(new ni5(l7, pi5Var2, parseDouble2, i, j342, xr3Var4, str, hexString2, j16, j4, f4, f3, false));
                                                    j10 = j342 + parseDouble2;
                                                    if (j4 != -1) {
                                                    }
                                                    arrayList14 = arrayList27;
                                                    str18 = str32;
                                                    xr3Var6 = xr3Var5;
                                                    arrayList13 = arrayList26;
                                                    xr3Var7 = xr3Var4;
                                                    i8 = i;
                                                    str16 = str;
                                                    uri2 = str13;
                                                    ri5Var = ri5Var2;
                                                    hashMap4 = hashMap7;
                                                    linkedHashMap3 = linkedHashMap;
                                                    arrayList15 = arrayList;
                                                    str17 = str26;
                                                    str14 = str2;
                                                    i7 = 0;
                                                    wi5Var2 = wi5Var;
                                                    ni5Var2 = ni5Var7;
                                                } else {
                                                    str5 = uri2;
                                                    if (E.startsWith("#EXT-X-DATERANGE")) {
                                                        if (k(E, L0, str2, hashMap3, ks4Var).equals("com.apple.hls.interstitial")) {
                                                            String l8 = l(E, K0, hashMap3, ks4Var);
                                                            String k8 = k(E, R0, null, hashMap3, ks4Var);
                                                            Uri parse = k8 != null ? Uri.parse(k8) : null;
                                                            arrayList4 = arrayList26;
                                                            String k9 = k(E, S0, null, hashMap3, ks4Var);
                                                            Uri parse2 = k9 != null ? Uri.parse(k9) : null;
                                                            xr3Var7 = xr3Var11;
                                                            String k10 = k(E, M0, null, hashMap3, ks4Var);
                                                            long X2 = k10 != null ? ojf.X(ojf.a0(k10)) : -9223372036854775807L;
                                                            String k11 = k(E, O0, null, hashMap3, ks4Var);
                                                            long X3 = k11 != null ? ojf.X(ojf.a0(k11)) : -9223372036854775807L;
                                                            ArrayList arrayList29 = new ArrayList();
                                                            str2 = str2;
                                                            String k12 = k(E, N0, null, hashMap3, ks4Var);
                                                            if (k12 != null) {
                                                                String str35 = ojf.a;
                                                                treeMap = treeMap2;
                                                                String[] split4 = k12.split(",", -1);
                                                                int length = split4.length;
                                                                int i23 = 0;
                                                                while (i23 < length) {
                                                                    int i24 = i23;
                                                                    String trim = split4[i23].trim();
                                                                    trim.getClass();
                                                                    switch (trim.hashCode()) {
                                                                        case 79491:
                                                                            i6 = length;
                                                                            if (trim.equals("PRE")) {
                                                                                c3 = 0;
                                                                                break;
                                                                            }
                                                                            c3 = 65535;
                                                                            break;
                                                                        case 2430593:
                                                                            i6 = length;
                                                                            if (trim.equals("ONCE")) {
                                                                                c3 = 1;
                                                                                break;
                                                                            }
                                                                            c3 = 65535;
                                                                            break;
                                                                        case 2461856:
                                                                            i6 = length;
                                                                            if (trim.equals("POST")) {
                                                                                c3 = 2;
                                                                                break;
                                                                            }
                                                                            c3 = 65535;
                                                                            break;
                                                                        default:
                                                                            i6 = length;
                                                                            c3 = 65535;
                                                                            break;
                                                                    }
                                                                    switch (c3) {
                                                                        case 0:
                                                                        case 1:
                                                                        case 2:
                                                                            arrayList29.add(trim);
                                                                            break;
                                                                    }
                                                                    i23 = i24 + 1;
                                                                    length = i6;
                                                                }
                                                            } else {
                                                                treeMap = treeMap2;
                                                            }
                                                            arrayList27 = arrayList27;
                                                            double g4 = g(E, V, -1.0d, ks4Var);
                                                            long j35 = g4 >= 0.0d ? (long) (g4 * 1000000.0d) : -9223372036854775807L;
                                                            ni5 ni5Var8 = ni5Var7;
                                                            double g5 = g(E, P0, -1.0d, ks4Var);
                                                            long j36 = g5 >= 0.0d ? (long) (g5 * 1000000.0d) : -9223372036854775807L;
                                                            boolean f5 = f(E, Q0, ks4Var);
                                                            double g6 = g(E, T0, Double.MIN_VALUE, ks4Var);
                                                            long j37 = g6 != Double.MIN_VALUE ? (long) (g6 * 1000000.0d) : -9223372036854775807L;
                                                            double g7 = g(E, U0, -1.0d, ks4Var);
                                                            long j38 = g7 >= 0.0d ? (long) (g7 * 1000000.0d) : -9223372036854775807L;
                                                            ArrayList arrayList30 = new ArrayList();
                                                            String k13 = k(E, V0, null, hashMap3, ks4Var);
                                                            if (k13 != null) {
                                                                String str36 = ojf.a;
                                                                String[] split5 = k13.split(",", -1);
                                                                int length2 = split5.length;
                                                                str8 = str32;
                                                                int i25 = 0;
                                                                while (i25 < length2) {
                                                                    int i26 = i25;
                                                                    String trim2 = split5[i25].trim();
                                                                    trim2.getClass();
                                                                    String[] strArr = split5;
                                                                    if (trim2.equals("IN") || trim2.equals("OUT")) {
                                                                        arrayList30.add(trim2);
                                                                    }
                                                                    i25 = i26 + 1;
                                                                    split5 = strArr;
                                                                }
                                                            } else {
                                                                str8 = str32;
                                                            }
                                                            ArrayList arrayList31 = new ArrayList();
                                                            String k14 = k(E, W0, null, hashMap3, ks4Var);
                                                            if (k14 != null) {
                                                                String str37 = ojf.a;
                                                                String[] split6 = k14.split(",", -1);
                                                                int length3 = split6.length;
                                                                int i27 = 0;
                                                                while (i27 < length3) {
                                                                    String[] strArr2 = split6;
                                                                    String trim3 = split6[i27].trim();
                                                                    trim3.getClass();
                                                                    int i28 = length3;
                                                                    if (trim3.equals("JUMP") || trim3.equals("SKIP")) {
                                                                        arrayList31.add(trim3);
                                                                    }
                                                                    i27++;
                                                                    length3 = i28;
                                                                    split6 = strArr2;
                                                                }
                                                            }
                                                            Boolean valueOf = k(E, X0, null, hashMap3, ks4Var) != null ? Boolean.valueOf(!r4.equals("NO")) : null;
                                                            String k15 = k(E, Y0, null, hashMap3, ks4Var);
                                                            if (k15 != null) {
                                                                if (k15.equals("RANGE")) {
                                                                    str19 = "RANGE";
                                                                }
                                                                k = k(E, Z0, null, hashMap3, ks4Var);
                                                                if (k != null) {
                                                                    str10 = "PRIMARY";
                                                                    if (!k.equals("PRIMARY")) {
                                                                        str10 = "HIGHLIGHT";
                                                                    }
                                                                    double g8 = g(E, a1, -1.0d, ks4Var);
                                                                    long j39 = g8 >= 0.0d ? (long) (g8 * 1000000.0d) : -9223372036854775807L;
                                                                    str11 = str19;
                                                                    double g9 = g(E, b1, -1.0d, ks4Var);
                                                                    long j40 = g9 >= 0.0d ? (long) (g9 * 1000000.0d) : -9223372036854775807L;
                                                                    String k16 = k(E, c1, null, hashMap3, ks4Var);
                                                                    ArrayList arrayList32 = new ArrayList();
                                                                    String substring = E.substring(17);
                                                                    int i29 = ks4.b;
                                                                    b = ks4Var.b(e1, substring);
                                                                    while (true) {
                                                                        str12 = str11;
                                                                        if (b.find()) {
                                                                            String group = b.group();
                                                                            group.getClass();
                                                                            ni5 ni5Var9 = ni5Var8;
                                                                            switch (group.hashCode()) {
                                                                                case -2136701954:
                                                                                    if (group.equals("X-SNAP=")) {
                                                                                        c2 = 0;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case -1843050726:
                                                                                    if (group.equals("X-CONTENT-MAY-VARY=")) {
                                                                                        c2 = 1;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case -148960310:
                                                                                    if (group.equals("X-PLAYOUT-LIMIT=")) {
                                                                                        c2 = 2;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case -36345757:
                                                                                    if (group.equals("X-TIMELINE-STYLE=")) {
                                                                                        c2 = 3;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 397239341:
                                                                                    if (group.equals("X-ASSET-LIST=")) {
                                                                                        c2 = 4;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 850193465:
                                                                                    if (group.equals("X-TIMELINE-OCCUPIES=")) {
                                                                                        c2 = 5;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 1065650400:
                                                                                    if (group.equals("X-SKIP-CONTROL-DURATION=")) {
                                                                                        c2 = 6;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 1274498945:
                                                                                    if (group.equals("X-SKIP-CONTROL-OFFSET=")) {
                                                                                        c2 = 7;
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 1472528844:
                                                                                    if (group.equals("X-RESTRICT=")) {
                                                                                        c2 = '\b';
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 1748487807:
                                                                                    if (group.equals("X-RESUME-OFFSET=")) {
                                                                                        c2 = '\t';
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 1814205923:
                                                                                    if (group.equals("X-ASSET-URI=")) {
                                                                                        c2 = '\n';
                                                                                        break;
                                                                                    }
                                                                                    c2 = 65535;
                                                                                    break;
                                                                                case 2080546752:
                                                                                    if (group.equals("X-SKIP-CONTROL-LABEL-ID=")) {
                                                                                        c2 = 11;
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
                                                                                case 7:
                                                                                case '\b':
                                                                                case '\t':
                                                                                case '\n':
                                                                                case 11:
                                                                                    arrayList10 = arrayList29;
                                                                                    matcher = b;
                                                                                    z = f5;
                                                                                    arrayList11 = arrayList12;
                                                                                    break;
                                                                                default:
                                                                                    matcher = b;
                                                                                    String n2 = sr2.n(1, 0, group);
                                                                                    String concat = n2.concat("=");
                                                                                    int length4 = concat.length() + substring.indexOf(concat);
                                                                                    z = f5;
                                                                                    String substring2 = substring.substring(length4, (substring.length() == length4 + 1 ? 1 : 2) + length4);
                                                                                    if (substring2.startsWith("\"")) {
                                                                                        ki5Var = new ki5(0, n2, l(substring, Pattern.compile(n2.concat("=\"((?:.|\f)+?)\"")), hashMap3, ks4Var));
                                                                                        arrayList11 = arrayList12;
                                                                                        arrayList10 = arrayList29;
                                                                                    } else if (substring2.equals("0x") || substring2.equals("0X")) {
                                                                                        arrayList11 = arrayList12;
                                                                                        arrayList10 = arrayList29;
                                                                                        ki5Var = new ki5(1, n2, l(substring, Pattern.compile(n2.concat("=(0[xX][A-F0-9]+)")), hashMap3, ks4Var));
                                                                                    } else {
                                                                                        arrayList11 = arrayList12;
                                                                                        arrayList10 = arrayList29;
                                                                                        ki5Var = new ki5(n2, Double.parseDouble(l(substring, Pattern.compile(n2.concat("=([\\d\\.]+)\\b")), Collections.EMPTY_MAP, ks4Var)));
                                                                                    }
                                                                                    arrayList32.add(ki5Var);
                                                                                    break;
                                                                            }
                                                                            arrayList12 = arrayList11;
                                                                            str11 = str12;
                                                                            b = matcher;
                                                                            f5 = z;
                                                                            arrayList29 = arrayList10;
                                                                            ni5Var8 = ni5Var9;
                                                                        } else {
                                                                            ArrayList arrayList33 = arrayList29;
                                                                            ni5Var = ni5Var8;
                                                                            boolean z10 = f5;
                                                                            linkedHashMap2 = linkedHashMap;
                                                                            ArrayList arrayList34 = arrayList12;
                                                                            li5 li5Var2 = linkedHashMap2.containsKey(l8) ? (li5) linkedHashMap2.get(l8) : new li5(l8);
                                                                            if (parse == null) {
                                                                                li5Var2.getClass();
                                                                            } else {
                                                                                Uri uri6 = li5Var2.c;
                                                                                if (uri6 != null) {
                                                                                    d7i.i(uri6.equals(parse), "Can't change assetUri from %s to %s", li5Var2.c, parse);
                                                                                }
                                                                                li5Var2.c = parse;
                                                                            }
                                                                            if (parse2 != null) {
                                                                                Uri uri7 = li5Var2.d;
                                                                                if (uri7 != null) {
                                                                                    d7i.i(uri7.equals(parse2), "Can't change assetListUri from %s to %s", li5Var2.d, parse2);
                                                                                }
                                                                                li5Var2.d = parse2;
                                                                            }
                                                                            if (X2 != -9223372036854775807L) {
                                                                                long j41 = li5Var2.e;
                                                                                if (j41 != -9223372036854775807L) {
                                                                                    d7i.g(j41 == X2, "Can't change startDateUnixUs from %s to %s", j41, X2);
                                                                                }
                                                                                li5Var2.e = X2;
                                                                            }
                                                                            if (X3 != -9223372036854775807L) {
                                                                                long j42 = li5Var2.f;
                                                                                if (j42 != -9223372036854775807L) {
                                                                                    d7i.g(j42 == X3, "Can't change endDateUnixUs from %s to %s", j42, X3);
                                                                                }
                                                                                li5Var2.f = X3;
                                                                            }
                                                                            if (j35 != -9223372036854775807L) {
                                                                                long j43 = li5Var2.g;
                                                                                if (j43 != -9223372036854775807L) {
                                                                                    d7i.g(j43 == j35, "Can't change durationUs from %s to %s", j43, j35);
                                                                                }
                                                                                li5Var2.g = j35;
                                                                            }
                                                                            if (j36 != -9223372036854775807L) {
                                                                                long j44 = li5Var2.h;
                                                                                if (j44 != -9223372036854775807L) {
                                                                                    d7i.g(j44 == j36, "Can't change plannedDurationUs from %s to %s", j44, j36);
                                                                                }
                                                                                li5Var2.h = j36;
                                                                            }
                                                                            if (arrayList33.isEmpty()) {
                                                                                arrayList5 = arrayList34;
                                                                            } else {
                                                                                if (li5Var2.i.isEmpty()) {
                                                                                    arrayList5 = arrayList34;
                                                                                    arrayList6 = arrayList33;
                                                                                } else {
                                                                                    arrayList6 = arrayList33;
                                                                                    boolean equals = li5Var2.i.equals(arrayList6);
                                                                                    StringBuilder sb = new StringBuilder("Can't change cue from ");
                                                                                    ArrayList arrayList35 = li5Var2.i;
                                                                                    StringBuilder sb2 = new StringBuilder();
                                                                                    Iterator it3 = arrayList35.iterator();
                                                                                    if (it3.hasNext()) {
                                                                                        arrayList5 = arrayList34;
                                                                                        Object next = it3.next();
                                                                                        while (true) {
                                                                                            sb2.append((CharSequence) next);
                                                                                            if (it3.hasNext()) {
                                                                                                sb2.append((CharSequence) ", ");
                                                                                                next = it3.next();
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        arrayList5 = arrayList34;
                                                                                    }
                                                                                    sb.append(sb2.toString());
                                                                                    sb.append(" to ");
                                                                                    StringBuilder sb3 = new StringBuilder();
                                                                                    Iterator it4 = arrayList6.iterator();
                                                                                    if (it4.hasNext()) {
                                                                                        Object next2 = it4.next();
                                                                                        while (true) {
                                                                                            sb3.append((CharSequence) next2);
                                                                                            if (it4.hasNext()) {
                                                                                                sb3.append((CharSequence) ", ");
                                                                                                next2 = it4.next();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    sb.append(sb3.toString());
                                                                                    d7i.e(sb.toString(), equals);
                                                                                }
                                                                                li5Var2.i = arrayList6;
                                                                            }
                                                                            if (z10) {
                                                                                li5Var2.j = true;
                                                                            }
                                                                            if (j37 != -9223372036854775807L) {
                                                                                long j45 = li5Var2.k;
                                                                                if (j45 != -9223372036854775807L) {
                                                                                    d7i.g(j45 == j37, "Can't change resumeOffsetUs from %s to %s", j45, j37);
                                                                                }
                                                                                li5Var2.k = j37;
                                                                            }
                                                                            if (j38 != -9223372036854775807L) {
                                                                                long j46 = li5Var2.l;
                                                                                if (j46 != -9223372036854775807L) {
                                                                                    d7i.g(j46 == j38, "Can't change playoutLimitUs from %s to %s", j46, j38);
                                                                                }
                                                                                li5Var2.l = j38;
                                                                            }
                                                                            if (!arrayList30.isEmpty()) {
                                                                                if (li5Var2.m.isEmpty()) {
                                                                                    arrayList9 = arrayList30;
                                                                                } else {
                                                                                    arrayList9 = arrayList30;
                                                                                    boolean equals2 = li5Var2.m.equals(arrayList9);
                                                                                    StringBuilder sb4 = new StringBuilder("Can't change snapTypes from ");
                                                                                    ArrayList arrayList36 = li5Var2.m;
                                                                                    StringBuilder sb5 = new StringBuilder();
                                                                                    Iterator it5 = arrayList36.iterator();
                                                                                    if (it5.hasNext()) {
                                                                                        Object next3 = it5.next();
                                                                                        while (true) {
                                                                                            sb5.append((CharSequence) next3);
                                                                                            if (it5.hasNext()) {
                                                                                                sb5.append((CharSequence) ", ");
                                                                                                next3 = it5.next();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    sb4.append(sb5.toString());
                                                                                    sb4.append(" to ");
                                                                                    StringBuilder sb6 = new StringBuilder();
                                                                                    Iterator it6 = arrayList9.iterator();
                                                                                    if (it6.hasNext()) {
                                                                                        Object next4 = it6.next();
                                                                                        while (true) {
                                                                                            sb6.append((CharSequence) next4);
                                                                                            if (it6.hasNext()) {
                                                                                                sb6.append((CharSequence) ", ");
                                                                                                next4 = it6.next();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    sb4.append(sb6.toString());
                                                                                    d7i.e(sb4.toString(), equals2);
                                                                                }
                                                                                li5Var2.m = arrayList9;
                                                                            }
                                                                            if (!arrayList31.isEmpty()) {
                                                                                if (li5Var2.n.isEmpty()) {
                                                                                    arrayList8 = arrayList31;
                                                                                } else {
                                                                                    arrayList8 = arrayList31;
                                                                                    boolean equals3 = li5Var2.n.equals(arrayList8);
                                                                                    StringBuilder sb7 = new StringBuilder("Can't change restrictions from ");
                                                                                    ArrayList arrayList37 = li5Var2.n;
                                                                                    StringBuilder sb8 = new StringBuilder();
                                                                                    Iterator it7 = arrayList37.iterator();
                                                                                    if (it7.hasNext()) {
                                                                                        Object next5 = it7.next();
                                                                                        while (true) {
                                                                                            sb8.append((CharSequence) next5);
                                                                                            if (it7.hasNext()) {
                                                                                                sb8.append((CharSequence) ", ");
                                                                                                next5 = it7.next();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    sb7.append(sb8.toString());
                                                                                    sb7.append(" to ");
                                                                                    StringBuilder sb9 = new StringBuilder();
                                                                                    Iterator it8 = arrayList8.iterator();
                                                                                    if (it8.hasNext()) {
                                                                                        while (true) {
                                                                                            sb9.append((CharSequence) it8.next());
                                                                                            if (it8.hasNext()) {
                                                                                                sb9.append((CharSequence) ", ");
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    sb7.append(sb9.toString());
                                                                                    d7i.e(sb7.toString(), equals3);
                                                                                }
                                                                                li5Var2.n = arrayList8;
                                                                            }
                                                                            HashMap hashMap8 = li5Var2.b;
                                                                            if (!arrayList32.isEmpty()) {
                                                                                int i30 = 0;
                                                                                while (i30 < arrayList32.size()) {
                                                                                    ki5 ki5Var2 = (ki5) arrayList32.get(i30);
                                                                                    String str38 = ki5Var2.a;
                                                                                    ki5 ki5Var3 = (ki5) hashMap8.get(str38);
                                                                                    if (ki5Var3 != null) {
                                                                                        boolean equals4 = ki5Var3.equals(ki5Var2);
                                                                                        arrayList7 = arrayList32;
                                                                                        Object[] objArr = {str38, ki5Var3.d, Double.valueOf(ki5Var3.c), ki5Var2.d, Double.valueOf(ki5Var2.c)};
                                                                                        if (!equals4) {
                                                                                            ld6.l(nbi.a("Can't change %s from %s %s to %s %s", objArr));
                                                                                            return null;
                                                                                        }
                                                                                    } else {
                                                                                        arrayList7 = arrayList32;
                                                                                    }
                                                                                    hashMap8.put(str38, ki5Var2);
                                                                                    i30++;
                                                                                    arrayList32 = arrayList7;
                                                                                }
                                                                            }
                                                                            if (valueOf != null) {
                                                                                Boolean bool2 = li5Var2.o;
                                                                                if (bool2 != null) {
                                                                                    d7i.i(bool2.equals(valueOf), "Can't change contentMayVary from %s to %s", li5Var2.o, valueOf);
                                                                                }
                                                                                li5Var2.o = valueOf;
                                                                            }
                                                                            if (str12 != null) {
                                                                                String str39 = li5Var2.p;
                                                                                if (str39 != null) {
                                                                                    d7i.i(str39.equals(str12), "Can't change timelineOccupies from %s to %s", li5Var2.p, str12);
                                                                                }
                                                                                li5Var2.p = str12;
                                                                            }
                                                                            if (str10 != null) {
                                                                                String str40 = li5Var2.q;
                                                                                if (str40 != null) {
                                                                                    d7i.i(str40.equals(str10), "Can't change timelineStyle from %s to %s", li5Var2.q, str10);
                                                                                }
                                                                                li5Var2.q = str10;
                                                                            }
                                                                            if (j39 != -9223372036854775807L) {
                                                                                long j47 = li5Var2.r;
                                                                                if (j47 != -9223372036854775807L) {
                                                                                    d7i.g(j47 == j39, "Can't change skipControlOffsetUs from %s to %s", j47, j39);
                                                                                }
                                                                                li5Var2.r = j39;
                                                                            }
                                                                            if (j40 != -9223372036854775807L) {
                                                                                long j48 = li5Var2.s;
                                                                                if (j48 != -9223372036854775807L) {
                                                                                    d7i.g(j48 == j40, "Can't change skipControlDurationUs from %s to %s", j48, j40);
                                                                                }
                                                                                li5Var2.s = j40;
                                                                            }
                                                                            if (k16 != null) {
                                                                                String str41 = li5Var2.t;
                                                                                if (str41 != null) {
                                                                                    d7i.i(str41.equals(k16), "Can't change skipControlLabelId from %s to %s", li5Var2.t, k16);
                                                                                }
                                                                                li5Var2.t = k16;
                                                                            }
                                                                            linkedHashMap2.put(l8, li5Var2);
                                                                            str3 = str8;
                                                                            j = j5;
                                                                            i3 = i10;
                                                                            j2 = j15;
                                                                            str4 = str15;
                                                                            hashMap2 = hashMap7;
                                                                            arrayList3 = arrayList5;
                                                                            arrayList2 = arrayList4;
                                                                            i2 = 0;
                                                                            wi5Var2 = wi5Var;
                                                                            linkedHashMap3 = linkedHashMap2;
                                                                            arrayList13 = arrayList2;
                                                                            i7 = i2;
                                                                            arrayList12 = arrayList3;
                                                                            str15 = str4;
                                                                            j15 = j2;
                                                                            i8 = i;
                                                                            str16 = str;
                                                                            i10 = i3;
                                                                            uri2 = str5;
                                                                            treeMap2 = treeMap;
                                                                            ri5Var = ri5Var2;
                                                                            str17 = str26;
                                                                            arrayList14 = arrayList27;
                                                                            ni5Var2 = ni5Var;
                                                                            si5Var2 = si5Var;
                                                                            hashMap4 = hashMap2;
                                                                            str18 = str3;
                                                                            j5 = j;
                                                                            arrayList15 = arrayList;
                                                                            str14 = str2;
                                                                        }
                                                                    }
                                                                }
                                                                str10 = null;
                                                                double g82 = g(E, a1, -1.0d, ks4Var);
                                                                if (g82 >= 0.0d) {
                                                                }
                                                                str11 = str19;
                                                                double g92 = g(E, b1, -1.0d, ks4Var);
                                                                if (g92 >= 0.0d) {
                                                                }
                                                                String k162 = k(E, c1, null, hashMap3, ks4Var);
                                                                ArrayList arrayList322 = new ArrayList();
                                                                String substring3 = E.substring(17);
                                                                int i292 = ks4.b;
                                                                b = ks4Var.b(e1, substring3);
                                                                while (true) {
                                                                    str12 = str11;
                                                                    if (b.find()) {
                                                                    }
                                                                    arrayList12 = arrayList11;
                                                                    str11 = str12;
                                                                    b = matcher;
                                                                    f5 = z;
                                                                    arrayList29 = arrayList10;
                                                                    ni5Var8 = ni5Var9;
                                                                }
                                                            }
                                                            str19 = null;
                                                            k = k(E, Z0, null, hashMap3, ks4Var);
                                                            if (k != null) {
                                                            }
                                                            str10 = null;
                                                            double g822 = g(E, a1, -1.0d, ks4Var);
                                                            if (g822 >= 0.0d) {
                                                            }
                                                            str11 = str19;
                                                            double g922 = g(E, b1, -1.0d, ks4Var);
                                                            if (g922 >= 0.0d) {
                                                            }
                                                            String k1622 = k(E, c1, null, hashMap3, ks4Var);
                                                            ArrayList arrayList3222 = new ArrayList();
                                                            String substring32 = E.substring(17);
                                                            int i2922 = ks4.b;
                                                            b = ks4Var.b(e1, substring32);
                                                            while (true) {
                                                                str12 = str11;
                                                                if (b.find()) {
                                                                }
                                                                arrayList12 = arrayList11;
                                                                str11 = str12;
                                                                b = matcher;
                                                                f5 = z;
                                                                arrayList29 = arrayList10;
                                                                ni5Var8 = ni5Var9;
                                                            }
                                                        } else {
                                                            str2 = str2;
                                                        }
                                                    }
                                                    arrayList27 = arrayList27;
                                                    ni5Var = ni5Var7;
                                                    str8 = str32;
                                                    arrayList4 = arrayList26;
                                                    xr3Var7 = xr3Var11;
                                                    treeMap = treeMap2;
                                                    linkedHashMap2 = linkedHashMap;
                                                    arrayList5 = arrayList12;
                                                    if (E.startsWith("#")) {
                                                        str3 = str8;
                                                        j = j5;
                                                        i3 = i10;
                                                        j2 = j15;
                                                        str4 = str15;
                                                        hashMap2 = hashMap7;
                                                        arrayList3 = arrayList5;
                                                        arrayList2 = arrayList4;
                                                        i2 = 0;
                                                        wi5Var2 = wi5Var;
                                                        linkedHashMap3 = linkedHashMap2;
                                                        arrayList13 = arrayList2;
                                                        i7 = i2;
                                                        arrayList12 = arrayList3;
                                                        str15 = str4;
                                                        j15 = j2;
                                                        i8 = i;
                                                        str16 = str;
                                                        i10 = i3;
                                                        uri2 = str5;
                                                        treeMap2 = treeMap;
                                                        ri5Var = ri5Var2;
                                                        str17 = str26;
                                                        arrayList14 = arrayList27;
                                                        ni5Var2 = ni5Var;
                                                        si5Var2 = si5Var;
                                                        hashMap4 = hashMap2;
                                                        str18 = str3;
                                                        j5 = j;
                                                        arrayList15 = arrayList;
                                                        str14 = str2;
                                                    } else {
                                                        String hexString3 = str == null ? null : str26 != null ? str26 : Long.toHexString(j12);
                                                        long j49 = j12 + 1;
                                                        String m = m(E, hashMap3, ks4Var);
                                                        pi5 pi5Var6 = (pi5) hashMap7.get(m);
                                                        if (j5 == -1) {
                                                            j3 = 0;
                                                        } else {
                                                            if (z7 && pi5Var2 == null && pi5Var6 == null) {
                                                                pi5Var6 = new pi5(m, 0L, j13, null, null);
                                                                hashMap7.put(m, pi5Var6);
                                                            }
                                                            j3 = j13;
                                                        }
                                                        if (xr3Var7 != null || treeMap.isEmpty()) {
                                                            str9 = str8;
                                                            i5 = 0;
                                                            xr3Var3 = xr3Var7;
                                                        } else {
                                                            i5 = 0;
                                                            wr3[] wr3VarArr3 = (wr3[]) treeMap.values().toArray(new wr3[0]);
                                                            str9 = str8;
                                                            xr3 xr3Var13 = new xr3(str9, true, wr3VarArr3);
                                                            if (xr3Var6 == null) {
                                                                xr3Var6 = b(str9, wr3VarArr3);
                                                            }
                                                            xr3Var3 = xr3Var13;
                                                        }
                                                        String str42 = hexString3;
                                                        long j50 = j5;
                                                        long j51 = j14;
                                                        long j52 = j15;
                                                        arrayList5.add(new pi5(m, pi5Var2 != null ? pi5Var2 : pi5Var6, str15, j52, i, j51, xr3Var3, str, str42, j3, j50, i10, arrayList4));
                                                        long j53 = j51 + j52;
                                                        ArrayList arrayList38 = new ArrayList();
                                                        if (j5 != -1) {
                                                            j3 += j50;
                                                        }
                                                        j13 = j3;
                                                        linkedHashMap3 = linkedHashMap2;
                                                        j12 = j49;
                                                        hashMap4 = hashMap7;
                                                        j14 = j53;
                                                        i7 = i5;
                                                        i10 = i7;
                                                        i8 = i;
                                                        xr3Var7 = xr3Var3;
                                                        str16 = str;
                                                        uri2 = str5;
                                                        j5 = -1;
                                                        j15 = 0;
                                                        ri5Var = ri5Var2;
                                                        str17 = str26;
                                                        arrayList14 = arrayList27;
                                                        ni5Var2 = ni5Var;
                                                        str14 = str2;
                                                        str15 = str14;
                                                        si5Var2 = si5Var;
                                                        arrayList13 = arrayList38;
                                                        j10 = j14;
                                                        arrayList12 = arrayList5;
                                                        treeMap2 = treeMap;
                                                        wi5Var2 = wi5Var;
                                                        str18 = str9;
                                                        arrayList15 = arrayList;
                                                    }
                                                }
                                            }
                                            str = str16;
                                            i = i13;
                                            str3 = str32;
                                            treeMap = treeMap2;
                                            i2 = i7;
                                            j = j5;
                                            i3 = i10;
                                            ni5Var = ni5Var2;
                                            j2 = j15;
                                            str4 = str15;
                                            hashMap2 = hashMap7;
                                            linkedHashMap2 = linkedHashMap;
                                            arrayList2 = arrayList26;
                                            str5 = uri2;
                                        }
                                        wi5Var2 = wi5Var;
                                        str18 = str32;
                                        i8 = i13;
                                        ri5Var = ri5Var2;
                                        hashMap4 = hashMap7;
                                        linkedHashMap3 = linkedHashMap;
                                        arrayList15 = arrayList;
                                        str17 = str26;
                                    }
                                    arrayList14 = arrayList27;
                                    arrayList13 = arrayList26;
                                    str14 = str2;
                                }
                                arrayList3 = arrayList12;
                                wi5Var2 = wi5Var;
                                linkedHashMap3 = linkedHashMap2;
                                arrayList13 = arrayList2;
                                i7 = i2;
                                arrayList12 = arrayList3;
                                str15 = str4;
                                j15 = j2;
                                i8 = i;
                                str16 = str;
                                i10 = i3;
                                uri2 = str5;
                                treeMap2 = treeMap;
                                ri5Var = ri5Var2;
                                str17 = str26;
                                arrayList14 = arrayList27;
                                ni5Var2 = ni5Var;
                                si5Var2 = si5Var;
                                hashMap4 = hashMap2;
                                str18 = str3;
                                j5 = j;
                                arrayList15 = arrayList;
                                str14 = str2;
                            }
                            i8 = i13;
                            ri5Var = ri5Var2;
                            hashMap4 = hashMap7;
                            linkedHashMap3 = linkedHashMap;
                            arrayList15 = arrayList;
                            str17 = str26;
                            arrayList14 = arrayList27;
                            arrayList13 = arrayList26;
                        }
                    }
                }
                i8 = i13;
                ri5Var = ri5Var2;
                linkedHashMap3 = linkedHashMap;
                arrayList15 = arrayList;
            }
            hashMap4 = hashMap7;
        }
        throw new yi5();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(31:52|(1:54)(1:147)|55|(2:57|(26:59|60|(1:143)(7:77|(1:79)|80|(1:82)(4:127|(2:128|(3:130|(1:138)(4:132|(1:134)|135|136)|137)(1:139))|140|(3:142|(1:85)(1:126)|86))|83|(0)(0)|86)|87|(2:89|(0))(1:125)|124|92|(1:94)(1:123)|95|96|(1:98)|99|(1:101)(2:117|(1:119)(3:120|121|122))|102|103|104|105|106|107|108|109|(1:111)|112|14|15|16)(1:144))(1:146)|145|60|(0)|143|87|(0)(0)|124|92|(0)(0)|95|96|(0)|99|(0)(0)|102|103|104|105|106|107|108|109|(0)|112|14|15|16) */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02c9, code lost:
    
        if (r6 > 0) goto L109;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02ef  */
    /* JADX WARN: Type inference failed for: r29v1 */
    /* JADX WARN: Type inference failed for: r29v13 */
    /* JADX WARN: Type inference failed for: r29v5 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static wi5 e(qg2 qg2Var, Uri uri, ks4 ks4Var) {
        int i;
        char c2;
        ArrayList arrayList;
        ArrayList arrayList2;
        vi5 vi5Var;
        String str;
        int parseInt;
        String str2;
        vi5 vi5Var2;
        String str3;
        vi5 vi5Var3;
        HashMap hashMap;
        HashSet hashSet;
        int i2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        int i3;
        String str4;
        String str5;
        String y2;
        nl2 nl2Var;
        String k;
        String str6;
        int i4;
        int i5;
        Uri d2;
        ArrayList arrayList8;
        HashMap hashMap2;
        ArrayList arrayList9;
        nl2 nl2Var2;
        String sb;
        String uri2 = uri.toString();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        boolean z = false;
        boolean z2 = false;
        cu3 cu3Var = null;
        while (true) {
            boolean y3 = qg2Var.y();
            boolean z3 = false;
            Pattern pattern = s0;
            ArrayList arrayList18 = arrayList14;
            Pattern pattern2 = x0;
            boolean z4 = z;
            boolean z5 = z2;
            if (!y3) {
                ArrayList arrayList19 = arrayList10;
                HashMap hashMap5 = hashMap3;
                ArrayList arrayList20 = arrayList15;
                ArrayList arrayList21 = arrayList17;
                ArrayList arrayList22 = arrayList11;
                ArrayList arrayList23 = arrayList12;
                ArrayList arrayList24 = arrayList13;
                ArrayList arrayList25 = arrayList16;
                ArrayList arrayList26 = new ArrayList();
                HashSet hashSet2 = new HashSet();
                int i6 = 0;
                while (i6 < arrayList19.size()) {
                    vi5 vi5Var4 = (vi5) arrayList19.get(i6);
                    Uri uri3 = vi5Var4.a;
                    wo4 wo4Var = vi5Var4.b;
                    if (hashSet2.add(uri3)) {
                        d7i.q(wo4Var.m == null);
                        ArrayList arrayList27 = (ArrayList) hashMap5.get(vi5Var4.a);
                        arrayList27.getClass();
                        hashMap = hashMap5;
                        hashSet = hashSet2;
                        tg7 tg7Var = new tg7(new kj5(null, null, arrayList27));
                        vo4 a = wo4Var.a();
                        a.l = tg7Var;
                        arrayList26.add(new vi5(vi5Var4.a, new wo4(a), vi5Var4.c, vi5Var4.d, vi5Var4.e, vi5Var4.f, vi5Var4.g, vi5Var4.h));
                    } else {
                        hashMap = hashMap5;
                        hashSet = hashSet2;
                    }
                    i6++;
                    hashSet2 = hashSet;
                    hashMap5 = hashMap;
                }
                ArrayList arrayList28 = null;
                wo4 wo4Var2 = null;
                int i7 = 0;
                while (i7 < arrayList20.size()) {
                    ArrayList arrayList29 = arrayList20;
                    String str7 = (String) arrayList29.get(i7);
                    String l = l(str7, z0, hashMap4, ks4Var);
                    String l2 = l(str7, pattern2, hashMap4, ks4Var);
                    ArrayList arrayList30 = arrayList28;
                    ArrayList arrayList31 = arrayList26;
                    String k2 = k(str7, S, null, hashMap4, ks4Var);
                    vo4 vo4Var = new vo4();
                    vo4Var.a = tm6.p(l, ":", l2);
                    vo4Var.b = l2;
                    vo4Var.r = ch7.n("application/x-mpegURL");
                    boolean f2 = f(str7, D0, ks4Var);
                    ?? r29 = f2;
                    if (f(str7, E0, ks4Var)) {
                        r29 = (f2 ? 1 : 0) | 2;
                    }
                    vo4Var.e = f(str7, C0, ks4Var) ? r29 | 4 : r29;
                    wo4 wo4Var3 = wo4Var2;
                    String k3 = k(str7, A0, null, hashMap4, ks4Var);
                    if (TextUtils.isEmpty(k3)) {
                        arrayList20 = arrayList29;
                        i = 0;
                    } else {
                        String str8 = ojf.a;
                        String[] split = k3.split(",", -1);
                        int i8 = ojf.m(split, "public.accessibility.describes-video") ? 512 : 0;
                        arrayList20 = arrayList29;
                        if (ojf.m(split, "public.accessibility.transcribes-spoken-dialog")) {
                            i8 |= TLObject.FLAG_12;
                        }
                        if (ojf.m(split, "public.accessibility.describes-music-and-sound")) {
                            i8 |= 1024;
                        }
                        i = ojf.m(split, "public.easy-to-read") ? i8 | TLObject.FLAG_13 : i8;
                    }
                    vo4Var.f = i;
                    vo4Var.d = k(str7, w0, null, hashMap4, ks4Var);
                    String k4 = k(str7, pattern, null, hashMap4, ks4Var);
                    Uri d3 = k4 == null ? null : yei.d(uri2, k4);
                    String str9 = uri2;
                    tg7 tg7Var2 = new tg7(new kj5(l, l2, Collections.EMPTY_LIST));
                    String l3 = l(str7, u0, hashMap4, ks4Var);
                    switch (l3.hashCode()) {
                        case -959297733:
                            if (l3.equals("SUBTITLES")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -333210994:
                            if (l3.equals("CLOSED-CAPTIONS")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 62628790:
                            if (l3.equals("AUDIO")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 81665115:
                            if (l3.equals("VIDEO")) {
                                c2 = 3;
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
                            arrayList2 = arrayList23;
                            int i9 = 0;
                            while (true) {
                                if (i9 < arrayList19.size()) {
                                    vi5Var = (vi5) arrayList19.get(i9);
                                    if (!l.equals(vi5Var.e)) {
                                        i9++;
                                    }
                                } else {
                                    vi5Var = null;
                                }
                            }
                            if (vi5Var != null) {
                                String y4 = ojf.y(3, vi5Var.b.l);
                                vo4Var.k = y4;
                                str = ch7.d(y4);
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                str = "text/vtt";
                            }
                            vo4Var.s = ch7.n(str);
                            vo4Var.l = tg7Var2;
                            if (d3 != null) {
                                ui5 ui5Var = new ui5(d3, new wo4(vo4Var), l, l2, k2);
                                arrayList = arrayList24;
                                arrayList.add(ui5Var);
                            } else {
                                arrayList = arrayList24;
                                dog.g("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                            }
                            arrayList28 = arrayList30;
                            wo4Var2 = wo4Var3;
                            break;
                        case 1:
                            arrayList2 = arrayList23;
                            String l4 = l(str7, B0, hashMap4, ks4Var);
                            if (l4.startsWith("CC")) {
                                parseInt = Integer.parseInt(l4.substring(2));
                                str2 = "application/cea-608";
                            } else {
                                parseInt = Integer.parseInt(l4.substring(7));
                                str2 = "application/cea-708";
                            }
                            ArrayList arrayList32 = arrayList30 == null ? new ArrayList() : arrayList30;
                            vo4Var.s = ch7.n(str2);
                            vo4Var.S = parseInt;
                            arrayList32.add(new wo4(vo4Var));
                            arrayList28 = arrayList32;
                            arrayList = arrayList24;
                            wo4Var2 = wo4Var3;
                            break;
                        case 2:
                            ArrayList arrayList33 = arrayList22;
                            int i10 = 0;
                            while (true) {
                                if (i10 < arrayList19.size()) {
                                    vi5Var2 = (vi5) arrayList19.get(i10);
                                    if (!l.equals(vi5Var2.d)) {
                                        i10++;
                                    }
                                } else {
                                    vi5Var2 = null;
                                }
                            }
                            if (vi5Var2 != null) {
                                String y5 = ojf.y(1, vi5Var2.b.l);
                                vo4Var.k = y5;
                                str3 = ch7.d(y5);
                            } else {
                                str3 = null;
                            }
                            arrayList22 = arrayList33;
                            String k5 = k(str7, r, null, hashMap4, ks4Var);
                            if (k5 != null) {
                                String str10 = ojf.a;
                                vo4Var.M = Integer.parseInt(k5.split("/", 2)[0]);
                                if ("audio/eac3".equals(str3) && k5.endsWith("/JOC")) {
                                    vo4Var.k = "ec+3";
                                    str3 = "audio/eac3-joc";
                                }
                            }
                            int h2 = h(str7, s, ks4Var);
                            if (h2 != -1) {
                                vo4Var.O = h2;
                            }
                            vo4Var.s = ch7.n(str3);
                            if (d3 == null) {
                                arrayList2 = arrayList23;
                                if (vi5Var2 != null) {
                                    wo4 wo4Var4 = new wo4(vo4Var);
                                    arrayList28 = arrayList30;
                                    wo4Var2 = wo4Var4;
                                    arrayList = arrayList24;
                                    break;
                                }
                            } else {
                                vo4Var.l = tg7Var2;
                                arrayList2 = arrayList23;
                                arrayList2.add(new ui5(d3, new wo4(vo4Var), l, l2, k2));
                            }
                            arrayList = arrayList24;
                            arrayList28 = arrayList30;
                            wo4Var2 = wo4Var3;
                            break;
                        case 3:
                            int i11 = 0;
                            while (true) {
                                if (i11 < arrayList19.size()) {
                                    vi5Var3 = (vi5) arrayList19.get(i11);
                                    if (!l.equals(vi5Var3.c)) {
                                        i11++;
                                    }
                                } else {
                                    vi5Var3 = null;
                                }
                            }
                            if (vi5Var3 != null) {
                                wo4 wo4Var5 = vi5Var3.b;
                                String y6 = ojf.y(2, wo4Var5.l);
                                vo4Var.k = y6;
                                vo4Var.s = ch7.n(ch7.d(y6));
                                vo4Var.z = wo4Var5.A;
                                vo4Var.A = wo4Var5.B;
                                vo4Var.a(wo4Var5.F);
                            }
                            if (d3 != null) {
                                vo4Var.l = tg7Var2;
                                arrayList22.add(new ui5(d3, new wo4(vo4Var), l, l2, k2));
                            }
                        default:
                            arrayList = arrayList24;
                            arrayList2 = arrayList23;
                            arrayList28 = arrayList30;
                            wo4Var2 = wo4Var3;
                            break;
                    }
                    i7++;
                    arrayList23 = arrayList2;
                    arrayList24 = arrayList;
                    arrayList26 = arrayList31;
                    uri2 = str9;
                }
                return new wi5(uri.toString(), arrayList21, arrayList26, arrayList22, arrayList23, arrayList24, arrayList18, wo4Var2, z4 ? Collections.EMPTY_LIST : arrayList28, z5, hashMap4, arrayList25, cu3Var);
            }
            String E = qg2Var.E();
            ArrayList arrayList34 = arrayList13;
            if (E.startsWith("#EXT")) {
                arrayList17.add(E);
            }
            boolean startsWith = E.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            ArrayList arrayList35 = arrayList17;
            if (E.startsWith("#EXT-X-DEFINE")) {
                String k6 = k(E, pattern2, null, hashMap4, ks4Var);
                if (k6 != null) {
                    n(k6, hashMap4);
                    hashMap4.put(k6, l(E, I0, hashMap4, ks4Var));
                } else {
                    String l5 = l(E, y0, hashMap4, ks4Var);
                    n(l5, hashMap4);
                    String queryParameter = uri.getQueryParameter(l5);
                    if (queryParameter == null) {
                        throw u18.b("QUERYPARAM \"" + l5 + "\" not found in playlist URI", null);
                    }
                    hashMap4.put(l5, queryParameter);
                }
            } else if (E.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                ArrayList arrayList36 = arrayList10;
                hashMap2 = hashMap3;
                arrayList8 = arrayList36;
                arrayList6 = arrayList15;
                arrayList5 = arrayList11;
                arrayList4 = arrayList12;
                arrayList3 = arrayList16;
                z = z4;
                z2 = true;
                HashMap hashMap6 = hashMap2;
                arrayList10 = arrayList8;
                hashMap3 = hashMap6;
                arrayList14 = arrayList18;
                arrayList13 = arrayList34;
                arrayList17 = arrayList35;
                arrayList16 = arrayList3;
                arrayList12 = arrayList4;
                arrayList11 = arrayList5;
                arrayList15 = arrayList6;
            } else if (E.startsWith("#EXT-X-MEDIA")) {
                arrayList15.add(E);
            } else if (E.startsWith("#EXT-X-SESSION-KEY")) {
                wr3 c3 = c(E, k(E, q0, "identity", hashMap4, ks4Var), hashMap4, ks4Var);
                if (c3 != null) {
                    String l6 = l(E, p0, hashMap4, ks4Var);
                    arrayList16.add(new xr3(("SAMPLE-AES-CENC".equals(l6) || "SAMPLE-AES-CTR".equals(l6)) ? "cenc" : "cbcs", true, c3));
                }
            } else {
                boolean startsWith2 = E.startsWith("#EXT-X-CONTENT-STEERING");
                Pattern pattern3 = Q;
                if (startsWith2) {
                    if (cu3Var != null) {
                        throw u18.b("The #EXT-X-CONTENT-STEERING tag must not appear more than once in a multivariant playlist", null);
                    }
                    ArrayList arrayList37 = arrayList10;
                    hashMap2 = hashMap3;
                    arrayList8 = arrayList37;
                    arrayList6 = arrayList15;
                    arrayList5 = arrayList11;
                    arrayList4 = arrayList12;
                    cu3Var = new cu3(yei.d(uri2, l(E, P, hashMap4, ks4Var)), k(E, pattern3, null, hashMap4, ks4Var), z3, (byte) 13);
                    arrayList3 = arrayList16;
                    z = z4;
                    z2 = z5;
                    HashMap hashMap62 = hashMap2;
                    arrayList10 = arrayList8;
                    hashMap3 = hashMap62;
                    arrayList14 = arrayList18;
                    arrayList13 = arrayList34;
                    arrayList17 = arrayList35;
                    arrayList16 = arrayList3;
                    arrayList12 = arrayList4;
                    arrayList11 = arrayList5;
                    arrayList15 = arrayList6;
                } else if (E.startsWith("#EXT-X-STREAM-INF") || startsWith) {
                    boolean contains = z4 | E.contains("CLOSED-CAPTIONS=NONE");
                    if (startsWith) {
                        z4 = contains;
                        i2 = 16384;
                    } else {
                        z4 = contains;
                        i2 = 0;
                    }
                    arrayList3 = arrayList16;
                    int parseInt2 = Integer.parseInt(l(E, n, Collections.EMPTY_MAP, ks4Var));
                    int h3 = h(E, c, ks4Var);
                    arrayList4 = arrayList12;
                    arrayList5 = arrayList11;
                    String k7 = k(E, w, null, hashMap4, ks4Var);
                    arrayList6 = arrayList15;
                    String k8 = k(E, x, null, hashMap4, ks4Var);
                    HashMap hashMap7 = hashMap3;
                    String k9 = k(E, y, null, hashMap4, ks4Var);
                    if (k9 != null) {
                        String str11 = ojf.a;
                        String[] split2 = k9.split(",", 2)[0].split("/", -1);
                        str4 = split2[0];
                        if (split2.length > 1) {
                            str5 = split2[1];
                            arrayList7 = arrayList10;
                            i3 = 2;
                            y2 = ojf.y(i3, k8);
                            if (ch7.j(y2, str4) || (str4 != null && (k7 == null || str5 == null || ((k7.equals("PQ") && !str5.equals("db1p")) || ((k7.equals("SDR") && !str5.equals("db2g")) || (k7.equals("HLG") && !str5.startsWith("db4"))))))) {
                                nl2Var = null;
                            } else {
                                nl2 z6 = ojf.z(k8, str4, str5);
                                if (str4 == null) {
                                    str4 = y2;
                                }
                                String[] j02 = ojf.j0(k8);
                                if (j02.length == 0) {
                                    nl2Var2 = z6;
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    int length = j02.length;
                                    int i12 = 0;
                                    while (true) {
                                        nl2Var2 = z6;
                                        if (i12 >= length) {
                                            break;
                                        }
                                        String str12 = j02[i12];
                                        String[] strArr = j02;
                                        int i13 = length;
                                        if (2 != ch7.h(ch7.d(str12))) {
                                            if (sb2.length() > 0) {
                                                sb2.append(",");
                                            }
                                            sb2.append(str12);
                                        }
                                        i12++;
                                        z6 = nl2Var2;
                                        length = i13;
                                        j02 = strArr;
                                    }
                                    if (sb2.length() > 0) {
                                        sb = sb2.toString();
                                        k8 = sb == null ? vd4.s(str4, ",", sb) : str4;
                                        nl2Var = nl2Var2;
                                    }
                                }
                                sb = null;
                                if (sb == null) {
                                }
                                nl2Var = nl2Var2;
                            }
                            boolean equals = TextUtils.equals(k(E, I, null, hashMap4, ks4Var), "true");
                            String k10 = k(E, H, null, hashMap4, ks4Var);
                            String k11 = k(E, J, null, hashMap4, ks4Var);
                            String k12 = k(E, K, null, hashMap4, ks4Var);
                            String k13 = k(E, L, null, hashMap4, ks4Var);
                            k = k(E, M, null, hashMap4, ks4Var);
                            if (k == null) {
                                str6 = k11;
                                String[] split3 = k.split("x", -1);
                                i5 = Integer.parseInt(split3[0]);
                                i4 = Integer.parseInt(split3[1]);
                                if (i5 > 0) {
                                }
                            } else {
                                str6 = k11;
                            }
                            i4 = -1;
                            i5 = -1;
                            String k14 = k(E, N, null, hashMap4, ks4Var);
                            float parseFloat = k14 == null ? Float.parseFloat(k14) : -1.0f;
                            String k15 = k(E, O, null, hashMap4, ks4Var);
                            float parseFloat2 = k15 != null ? Float.parseFloat(k15) : -1.0f;
                            String k16 = k(E, pattern3, null, hashMap4, ks4Var);
                            String k17 = k(E, d, null, hashMap4, ks4Var);
                            String k18 = k(E, e, null, hashMap4, ks4Var);
                            String k19 = k(E, f, null, hashMap4, ks4Var);
                            String k20 = k(E, h, null, hashMap4, ks4Var);
                            String k21 = k(E, R, null, hashMap4, ks4Var);
                            if (!startsWith) {
                                d2 = yei.d(uri2, l(E, pattern, hashMap4, ks4Var));
                            } else {
                                if (!qg2Var.y()) {
                                    throw u18.b("#EXT-X-STREAM-INF must be followed by another line", null);
                                }
                                d2 = yei.d(uri2, m(qg2Var.E(), hashMap4, ks4Var));
                            }
                            Uri uri4 = d2;
                            vo4 vo4Var2 = new vo4();
                            vo4Var2.a = Integer.toString(arrayList7.size());
                            vo4Var2.r = ch7.n("application/x-mpegURL");
                            vo4Var2.k = k8;
                            vo4Var2.i = h3;
                            vo4Var2.j = parseInt2;
                            vo4Var2.z = i5;
                            vo4Var2.A = i4;
                            vo4Var2.a(parseFloat);
                            vo4Var2.g = parseFloat2;
                            vo4Var2.f = i2;
                            vo4Var2.K = nl2Var;
                            vo4Var2.n = equals;
                            vo4Var2.s = ch7.n(k10);
                            vo4Var2.o = Long.parseLong(str6);
                            vo4Var2.p = k12;
                            vo4Var2.q = Integer.parseInt(k13);
                            arrayList8 = arrayList7;
                            arrayList8.add(new vi5(uri4, new wo4(vo4Var2), k17, k18, k19, k20, k16, k21));
                            hashMap2 = hashMap7;
                            arrayList9 = (ArrayList) hashMap2.get(uri4);
                            if (arrayList9 == null) {
                                arrayList9 = new ArrayList();
                                hashMap2.put(uri4, arrayList9);
                            }
                            arrayList9.add(new jj5(h3, k17, parseInt2, k18, k19, k20));
                            z = z4;
                            z2 = z5;
                            HashMap hashMap622 = hashMap2;
                            arrayList10 = arrayList8;
                            hashMap3 = hashMap622;
                            arrayList14 = arrayList18;
                            arrayList13 = arrayList34;
                            arrayList17 = arrayList35;
                            arrayList16 = arrayList3;
                            arrayList12 = arrayList4;
                            arrayList11 = arrayList5;
                            arrayList15 = arrayList6;
                        } else {
                            arrayList7 = arrayList10;
                            i3 = 2;
                        }
                    } else {
                        arrayList7 = arrayList10;
                        i3 = 2;
                        str4 = null;
                    }
                    str5 = null;
                    y2 = ojf.y(i3, k8);
                    if (ch7.j(y2, str4)) {
                    }
                    nl2Var = null;
                    boolean equals2 = TextUtils.equals(k(E, I, null, hashMap4, ks4Var), "true");
                    String k102 = k(E, H, null, hashMap4, ks4Var);
                    String k112 = k(E, J, null, hashMap4, ks4Var);
                    String k122 = k(E, K, null, hashMap4, ks4Var);
                    String k132 = k(E, L, null, hashMap4, ks4Var);
                    k = k(E, M, null, hashMap4, ks4Var);
                    if (k == null) {
                    }
                    i4 = -1;
                    i5 = -1;
                    String k142 = k(E, N, null, hashMap4, ks4Var);
                    if (k142 == null) {
                    }
                    String k152 = k(E, O, null, hashMap4, ks4Var);
                    float parseFloat22 = k152 != null ? Float.parseFloat(k152) : -1.0f;
                    String k162 = k(E, pattern3, null, hashMap4, ks4Var);
                    String k172 = k(E, d, null, hashMap4, ks4Var);
                    String k182 = k(E, e, null, hashMap4, ks4Var);
                    String k192 = k(E, f, null, hashMap4, ks4Var);
                    String k202 = k(E, h, null, hashMap4, ks4Var);
                    String k212 = k(E, R, null, hashMap4, ks4Var);
                    if (!startsWith) {
                    }
                    Uri uri42 = d2;
                    vo4 vo4Var22 = new vo4();
                    vo4Var22.a = Integer.toString(arrayList7.size());
                    vo4Var22.r = ch7.n("application/x-mpegURL");
                    vo4Var22.k = k8;
                    vo4Var22.i = h3;
                    vo4Var22.j = parseInt2;
                    vo4Var22.z = i5;
                    vo4Var22.A = i4;
                    vo4Var22.a(parseFloat);
                    vo4Var22.g = parseFloat22;
                    vo4Var22.f = i2;
                    vo4Var22.K = nl2Var;
                    vo4Var22.n = equals2;
                    vo4Var22.s = ch7.n(k102);
                    vo4Var22.o = Long.parseLong(str6);
                    vo4Var22.p = k122;
                    vo4Var22.q = Integer.parseInt(k132);
                    arrayList8 = arrayList7;
                    arrayList8.add(new vi5(uri42, new wo4(vo4Var22), k172, k182, k192, k202, k162, k212));
                    hashMap2 = hashMap7;
                    arrayList9 = (ArrayList) hashMap2.get(uri42);
                    if (arrayList9 == null) {
                    }
                    arrayList9.add(new jj5(h3, k172, parseInt2, k182, k192, k202));
                    z = z4;
                    z2 = z5;
                    HashMap hashMap6222 = hashMap2;
                    arrayList10 = arrayList8;
                    hashMap3 = hashMap6222;
                    arrayList14 = arrayList18;
                    arrayList13 = arrayList34;
                    arrayList17 = arrayList35;
                    arrayList16 = arrayList3;
                    arrayList12 = arrayList4;
                    arrayList11 = arrayList5;
                    arrayList15 = arrayList6;
                }
            }
            ArrayList arrayList38 = arrayList10;
            hashMap2 = hashMap3;
            arrayList8 = arrayList38;
            arrayList6 = arrayList15;
            arrayList5 = arrayList11;
            arrayList4 = arrayList12;
            arrayList3 = arrayList16;
            z = z4;
            z2 = z5;
            HashMap hashMap62222 = hashMap2;
            arrayList10 = arrayList8;
            hashMap3 = hashMap62222;
            arrayList14 = arrayList18;
            arrayList13 = arrayList34;
            arrayList17 = arrayList35;
            arrayList16 = arrayList3;
            arrayList12 = arrayList4;
            arrayList11 = arrayList5;
            arrayList15 = arrayList6;
        }
    }

    public static boolean f(String str, Pattern pattern, ks4 ks4Var) {
        int i = ks4.b;
        Matcher b = ks4Var.b(pattern, str);
        if (b.find()) {
            return "YES".equals(b.group(1));
        }
        return false;
    }

    public static double g(String str, Pattern pattern, double d2, ks4 ks4Var) {
        int i = ks4.b;
        Matcher b = ks4Var.b(pattern, str);
        if (!b.find()) {
            return d2;
        }
        String group = b.group(1);
        group.getClass();
        return Double.parseDouble(group);
    }

    public static int h(String str, Pattern pattern, ks4 ks4Var) {
        int i = ks4.b;
        Matcher b = ks4Var.b(pattern, str);
        if (!b.find()) {
            return -1;
        }
        String group = b.group(1);
        group.getClass();
        return Integer.parseInt(group);
    }

    public static long i(String str, Pattern pattern, ks4 ks4Var) {
        int i = ks4.b;
        Matcher b = ks4Var.b(pattern, str);
        if (!b.find()) {
            return -1L;
        }
        String group = b.group(1);
        group.getClass();
        return Long.parseLong(group);
    }

    public static String k(String str, Pattern pattern, String str2, Map map, ks4 ks4Var) {
        int i = ks4.b;
        Matcher b = ks4Var.b(pattern, str);
        if (b.find()) {
            str2 = b.group(1);
            str2.getClass();
        }
        return (map.isEmpty() || str2 == null) ? str2 : m(str2, map, ks4Var);
    }

    public static String l(String str, Pattern pattern, Map map, ks4 ks4Var) {
        String k = k(str, pattern, null, map, ks4Var);
        if (k != null) {
            return k;
        }
        throw u18.b("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    public static String m(String str, Map map, ks4 ks4Var) {
        int i = ks4.b;
        Matcher b = ks4Var.b(d1, str);
        StringBuffer stringBuffer = new StringBuffer();
        while (b.find()) {
            String group = b.group(1);
            if (map.containsKey(group)) {
                b.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(group)));
            }
        }
        b.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static void n(String str, HashMap hashMap) {
        if (hashMap.containsKey(str)) {
            throw u18.b("duplicate variable name \"" + str + "\"", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0071 A[Catch: all -> 0x00ff, LOOP:0: B:12:0x0071->B:37:0x0071, LOOP_START, TryCatch #0 {all -> 0x00ff, blocks: (B:3:0x0019, B:5:0x0022, B:7:0x002a, B:9:0x0032, B:12:0x0071, B:14:0x0077, B:17:0x0081, B:51:0x0089, B:19:0x0096, B:21:0x009e, B:23:0x00a6, B:25:0x00ae, B:27:0x00b6, B:29:0x00be, B:31:0x00c6, B:33:0x00ce, B:35:0x00d6, B:39:0x00da, B:56:0x00f8, B:57:0x00fe, B:61:0x0039, B:63:0x003f, B:68:0x0048, B:70:0x0050, B:74:0x0059, B:76:0x005f, B:78:0x0065, B:80:0x006a), top: B:2:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f8 A[Catch: all -> 0x00ff, TRY_ENTER, TryCatch #0 {all -> 0x00ff, blocks: (B:3:0x0019, B:5:0x0022, B:7:0x002a, B:9:0x0032, B:12:0x0071, B:14:0x0077, B:17:0x0081, B:51:0x0089, B:19:0x0096, B:21:0x009e, B:23:0x00a6, B:25:0x00ae, B:27:0x00b6, B:29:0x00be, B:31:0x00c6, B:33:0x00ce, B:35:0x00d6, B:39:0x00da, B:56:0x00f8, B:57:0x00fe, B:61:0x0039, B:63:0x003f, B:68:0x0048, B:70:0x0050, B:74:0x0059, B:76:0x005f, B:78:0x0065, B:80:0x006a), top: B:2:0x0019 }] */
    @Override // v18
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Uri uri, t63 t63Var) {
        String trim;
        Object e2;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(t63Var));
        ArrayDeque arrayDeque = new ArrayDeque();
        ks4 ks4Var = new ks4(16, 0.75f, true, (byte) 1);
        try {
            int read = bufferedReader.read();
            boolean z = false;
            if (read == 239) {
                if (bufferedReader.read() == 187 && bufferedReader.read() == 191) {
                    read = bufferedReader.read();
                }
                if (z) {
                    throw u18.b("Input does not start with the #EXTM3U header.", null);
                }
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        ojf.h(bufferedReader);
                        throw u18.b("Failed to parse the playlist, could not identify any tags.", null);
                    }
                    trim = readLine.trim();
                    if (!trim.isEmpty()) {
                        if (trim.startsWith("#EXT-X-STREAM-INF")) {
                            arrayDeque.add(trim);
                            e2 = e(new qg2(arrayDeque, bufferedReader), uri, ks4Var);
                            break;
                        }
                        if (trim.startsWith("#EXT-X-TARGETDURATION") || trim.startsWith("#EXT-X-MEDIA-SEQUENCE") || trim.startsWith("#EXTINF") || trim.startsWith("#EXT-X-KEY") || trim.startsWith("#EXT-X-BYTERANGE") || trim.equals("#EXT-X-DISCONTINUITY") || trim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") || trim.equals("#EXT-X-ENDLIST")) {
                            break;
                        }
                        arrayDeque.add(trim);
                    }
                }
                arrayDeque.add(trim);
                e2 = d(this.a, this.b, new qg2(arrayDeque, bufferedReader), uri, ks4Var);
                return e2;
            }
            while (read != -1 && Character.isWhitespace(read)) {
                read = bufferedReader.read();
            }
            int i = 0;
            while (true) {
                if (i >= 7) {
                    while (read != -1 && Character.isWhitespace(read) && !ojf.R(read)) {
                        read = bufferedReader.read();
                    }
                    z = ojf.R(read);
                } else {
                    if (read != "#EXTM3U".charAt(i)) {
                        break;
                    }
                    read = bufferedReader.read();
                    i++;
                }
            }
            if (z) {
            }
        } finally {
            ojf.h(bufferedReader);
        }
    }
}
