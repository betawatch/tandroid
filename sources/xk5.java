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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xk5 implements l48 {
    public final uk5 a;
    public final qk5 b;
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

    public xk5(uk5 uk5Var, qk5 qk5Var) {
        this.a = uk5Var;
        this.b = qk5Var;
    }

    public static Pattern a(String str) {
        return Pattern.compile(str.concat("=(NO|YES)"));
    }

    public static ht3 b(String str, gt3[] gt3VarArr) {
        gt3[] gt3VarArr2 = new gt3[gt3VarArr.length];
        for (int i = 0; i < gt3VarArr.length; i++) {
            gt3 gt3Var = gt3VarArr[i];
            gt3VarArr2[i] = new gt3(gt3Var.b, gt3Var.c, gt3Var.d, null);
        }
        return new ht3(str, true, gt3VarArr2);
    }

    public static gt3 c(String str, String str2, HashMap hashMap, eu4 eu4Var) {
        String j = j(str, r0, "1", hashMap, eu4Var);
        boolean equals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = s0;
        if (equals) {
            String l = l(str, pattern, hashMap, eu4Var);
            return new gt3(w61.e, null, "video/mp4", Base64.decode(l.substring(l.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            UUID uuid = w61.e;
            String str3 = pjf.a;
            return new gt3(uuid, null, "hls", str.getBytes(StandardCharsets.UTF_8));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(j)) {
            return null;
        }
        String l2 = l(str, pattern, hashMap, eu4Var);
        byte[] decode = Base64.decode(l2.substring(l2.indexOf(44)), 0);
        UUID uuid2 = w61.f;
        return new gt3(uuid2, null, "video/mp4", k7i.a(uuid2, null, decode));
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
    public static qk5 d(uk5 uk5Var, qk5 qk5Var, oh2 oh2Var, Uri uri, eu4 eu4Var) {
        HashMap hashMap;
        Iterator it;
        kk5 kk5Var;
        ArrayList arrayList;
        LinkedHashMap linkedHashMap;
        String str;
        int i;
        String str2;
        int i2;
        long j;
        int i3;
        lk5 lk5Var;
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
        ht3 ht3Var;
        ht3 ht3Var2;
        String str7;
        int i4;
        String str8;
        ArrayList arrayList4;
        ArrayList arrayList5;
        long j3;
        String str9;
        int i5;
        ht3 ht3Var3;
        String j4;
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
        ik5 ik5Var;
        int i6;
        char c3;
        String str13;
        long j5;
        ht3 ht3Var4;
        ht3 ht3Var5;
        uk5 uk5Var2 = uk5Var;
        qk5 qk5Var2 = qk5Var;
        String uri2 = uri.toString();
        boolean z2 = uk5Var2.c;
        nk5 nk5Var = qk5Var2 != null ? qk5Var2.x : null;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        pk5 pk5Var = new pk5(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap2 = new TreeMap();
        String str14 = "";
        int i7 = 0;
        String str15 = "";
        nk5 nk5Var2 = nk5Var;
        long j6 = -1;
        boolean z3 = z2;
        long j7 = -9223372036854775807L;
        long j8 = -9223372036854775807L;
        long j9 = -9223372036854775807L;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        long j13 = 0;
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        long j17 = 0;
        int i8 = 0;
        int i9 = 0;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int i10 = 0;
        int i11 = 0;
        boolean z7 = false;
        int i12 = 1;
        ht3 ht3Var6 = null;
        ht3 ht3Var7 = null;
        String str16 = null;
        String str17 = null;
        lk5 lk5Var2 = null;
        String str18 = null;
        while (true) {
            int i13 = i8;
            String str19 = "POINT";
            pk5 pk5Var2 = pk5Var;
            if (!oh2Var.z()) {
                ArrayList arrayList16 = arrayList12;
                ArrayList arrayList17 = arrayList13;
                ArrayList arrayList18 = arrayList14;
                ArrayList arrayList19 = arrayList15;
                LinkedHashMap linkedHashMap4 = linkedHashMap3;
                lk5 lk5Var3 = lk5Var2;
                HashMap hashMap5 = new HashMap();
                int i14 = i7;
                while (i14 < arrayList18.size()) {
                    ArrayList arrayList20 = arrayList18;
                    mk5 mk5Var = (mk5) arrayList20.get(i14);
                    long j18 = mk5Var.b;
                    if (j18 == -1) {
                        j18 = (j10 + arrayList16.size()) - (arrayList17.isEmpty() ? 1L : 0L);
                    }
                    int i15 = mk5Var.c;
                    if (i15 == -1 && j7 != -9223372036854775807L) {
                        i15 = (arrayList17.isEmpty() ? ((nk5) m1i.c(arrayList16)).y : arrayList17).size() - 1;
                    }
                    Uri uri3 = mk5Var.a;
                    hashMap5.put(uri3, new mk5(uri3, j18, i15));
                    i14++;
                    arrayList18 = arrayList20;
                }
                if (lk5Var3 != null) {
                    arrayList17.add(lk5Var3);
                }
                ArrayList arrayList21 = new ArrayList();
                Iterator it2 = linkedHashMap4.values().iterator();
                while (it2.hasNext()) {
                    jk5 jk5Var = (jk5) it2.next();
                    Uri uri4 = jk5Var.d;
                    Uri uri5 = jk5Var.c;
                    if (uri4 != null ? uri5 == null : uri5 != null) {
                        long j19 = jk5Var.e;
                        if (j19 != -9223372036854775807L) {
                            String str20 = jk5Var.a;
                            long j20 = jk5Var.f;
                            hashMap = hashMap5;
                            it = it2;
                            long j21 = jk5Var.g;
                            long j22 = jk5Var.h;
                            ArrayList arrayList22 = jk5Var.i;
                            boolean z8 = jk5Var.j;
                            long j23 = jk5Var.k;
                            long j24 = jk5Var.l;
                            ArrayList arrayList23 = jk5Var.m;
                            ArrayList arrayList24 = jk5Var.n;
                            ArrayList arrayList25 = new ArrayList(jk5Var.b.values());
                            Boolean bool = jk5Var.o;
                            boolean z9 = bool == null || bool.booleanValue();
                            String str21 = jk5Var.p;
                            String str22 = str21 != null ? str21 : "POINT";
                            String str23 = jk5Var.q;
                            kk5Var = new kk5(str20, uri5, uri4, j19, j20, j21, j22, arrayList22, z8, j23, j24, arrayList23, arrayList24, arrayList25, z9, str22, str23 != null ? str23 : "HIGHLIGHT", jk5Var.r, jk5Var.s, jk5Var.t);
                            if (kk5Var == null) {
                                arrayList21.add(kk5Var);
                            }
                            it2 = it;
                            hashMap5 = hashMap;
                        }
                    }
                    hashMap = hashMap5;
                    it = it2;
                    kk5Var = null;
                    if (kk5Var == null) {
                    }
                    it2 = it;
                    hashMap5 = hashMap;
                }
                HashMap hashMap6 = hashMap5;
                if (j12 == 0 && qk5Var != null && qk5Var.p) {
                    j12 = qk5Var.h;
                }
                return new qk5(i11, uri.toString(), arrayList19, j8, z5, j12, z4, i9, j10, i12, j9, j7, z3, z6, j12 != 0, ht3Var6, arrayList16, arrayList17, pk5Var2, hashMap6, arrayList21, nk5Var2);
            }
            String F = oh2Var.F();
            HashMap hashMap7 = hashMap4;
            if (F.startsWith("#EXT")) {
                arrayList15.add(F);
            }
            if (F.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String l = l(F, Y, hashMap3, eu4Var);
                if ("VOD".equals(l)) {
                    i11 = 1;
                } else if ("EVENT".equals(l)) {
                    i11 = 2;
                }
                i8 = i13;
                pk5Var = pk5Var2;
            } else if (F.equals("#EXT-X-I-FRAMES-ONLY")) {
                i8 = i13;
                pk5Var = pk5Var2;
                hashMap4 = hashMap7;
                z7 = true;
            } else {
                if (F.startsWith("#EXT-X-START")) {
                    arrayList = arrayList15;
                    linkedHashMap = linkedHashMap3;
                    long parseDouble = (long) (Double.parseDouble(l(F, k0, Collections.EMPTY_MAP, eu4Var)) * 1000000.0d);
                    z5 = f(F, H0, eu4Var);
                    j8 = parseDouble;
                } else {
                    arrayList = arrayList15;
                    linkedHashMap = linkedHashMap3;
                    if (F.startsWith("#EXT-X-SERVER-CONTROL")) {
                        double g = g(F, Z, -9.223372036854776E18d, eu4Var);
                        long j25 = g == -9.223372036854776E18d ? -9223372036854775807L : (long) (g * 1000000.0d);
                        boolean f2 = f(F, a0, eu4Var);
                        double g2 = g(F, c0, -9.223372036854776E18d, eu4Var);
                        long j26 = g2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (g2 * 1000000.0d);
                        double g3 = g(F, d0, -9.223372036854776E18d, eu4Var);
                        arrayList15 = arrayList;
                        i8 = i13;
                        hashMap4 = hashMap7;
                        linkedHashMap3 = linkedHashMap;
                        pk5Var = new pk5(j25, f2, j26, g3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (g3 * 1000000.0d), f(F, e0, eu4Var));
                    } else if (F.startsWith("#EXT-X-PART-INF")) {
                        j7 = (long) (Double.parseDouble(l(F, W, Collections.EMPTY_MAP, eu4Var)) * 1000000.0d);
                    } else {
                        boolean startsWith = F.startsWith("#EXT-X-MAP");
                        Pattern pattern = m0;
                        Pattern pattern2 = s0;
                        if (startsWith) {
                            String l2 = l(F, pattern2, hashMap3, eu4Var);
                            String j27 = j(F, pattern, null, hashMap3, eu4Var);
                            if (j27 != null) {
                                String str24 = pjf.a;
                                String[] split = j27.split("@", -1);
                                j6 = Long.parseLong(split[i7]);
                                if (split.length > 1) {
                                    j14 = Long.parseLong(split[1]);
                                }
                            }
                            long j28 = j6;
                            long j29 = j28 == -1 ? 0L : j14;
                            if (str16 != null && str17 == null) {
                                throw k48.b("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null);
                            }
                            nk5 nk5Var3 = new nk5(l2, j29, j28, str16, str17);
                            String str25 = str17;
                            if (j28 != -1) {
                                j29 += j28;
                            }
                            j14 = j29;
                            nk5Var2 = nk5Var3;
                            i8 = i13;
                            j6 = -1;
                            pk5Var = pk5Var2;
                            hashMap4 = hashMap7;
                            linkedHashMap3 = linkedHashMap;
                            arrayList15 = arrayList;
                            str17 = str25;
                        } else {
                            String str26 = str17;
                            ArrayList arrayList26 = arrayList13;
                            ArrayList arrayList27 = arrayList14;
                            if (F.startsWith("#EXT-X-TARGETDURATION")) {
                                j9 = Integer.parseInt(l(F, T, Collections.EMPTY_MAP, eu4Var)) * 1000000;
                            } else if (F.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                                j13 = Long.parseLong(l(F, f0, Collections.EMPTY_MAP, eu4Var));
                                i8 = i13;
                                j10 = j13;
                                pk5Var = pk5Var2;
                                hashMap4 = hashMap7;
                                linkedHashMap3 = linkedHashMap;
                                arrayList15 = arrayList;
                                str17 = str26;
                                arrayList14 = arrayList27;
                                arrayList13 = arrayList26;
                            } else if (F.startsWith("#EXT-X-VERSION")) {
                                i12 = Integer.parseInt(l(F, X, Collections.EMPTY_MAP, eu4Var));
                            } else {
                                if (F.startsWith("#EXT-X-DEFINE")) {
                                    String j30 = j(F, x0, null, hashMap3, eu4Var);
                                    String j31 = j(F, y0, null, hashMap3, eu4Var);
                                    if (j30 != null) {
                                        n(j30, hashMap3);
                                        hashMap3.put(j30, l(F, I0, hashMap3, eu4Var));
                                    } else if (j31 != null) {
                                        n(j31, hashMap3);
                                        String queryParameter = uri.getQueryParameter(j31);
                                        if (queryParameter == null) {
                                            throw k48.b("QUERYPARAM \"" + j31 + "\" not found in playlist URI", null);
                                        }
                                        hashMap3.put(j31, queryParameter);
                                    } else {
                                        String l3 = l(F, J0, hashMap3, eu4Var);
                                        n(l3, hashMap3);
                                        String str27 = (String) uk5Var2.l.get(l3);
                                        if (str27 != null) {
                                            hashMap3.put(l3, str27);
                                        }
                                    }
                                    str = str16;
                                    i = i13;
                                    str2 = str14;
                                    i2 = i7;
                                    j = j6;
                                    i3 = i10;
                                    lk5Var = lk5Var2;
                                    str3 = str18;
                                    j2 = j16;
                                    str4 = str15;
                                    hashMap2 = hashMap7;
                                    linkedHashMap2 = linkedHashMap;
                                    arrayList2 = arrayList26;
                                    str5 = uri2;
                                    treeMap = treeMap2;
                                } else if (F.startsWith("#EXTINF")) {
                                    j16 = new BigDecimal(l(F, g0, Collections.EMPTY_MAP, eu4Var)).multiply(new BigDecimal(1000000L)).longValue();
                                    str15 = j(F, h0, str14, hashMap3, eu4Var);
                                } else if (F.startsWith("#EXT-X-SKIP")) {
                                    int parseInt = Integer.parseInt(l(F, b0, Collections.EMPTY_MAP, eu4Var));
                                    a7i.q((qk5Var2 == null || !arrayList12.isEmpty()) ? i7 : 1);
                                    String str28 = pjf.a;
                                    long j32 = qk5Var2.k;
                                    vr5 vr5Var = qk5Var2.r;
                                    int i16 = (int) (j10 - j32);
                                    int i17 = parseInt + i16;
                                    if (i16 >= 0 && i17 <= vr5Var.size()) {
                                        long j33 = j15;
                                        str17 = str26;
                                        while (i16 < i17) {
                                            nk5 nk5Var4 = (nk5) vr5Var.get(i16);
                                            if (j10 != qk5Var2.k) {
                                                int i18 = (qk5Var2.j - i9) + nk5Var4.d;
                                                vr5 vr5Var2 = nk5Var4.y;
                                                ArrayList arrayList28 = new ArrayList();
                                                int i19 = i7;
                                                long j34 = j33;
                                                while (i19 < vr5Var2.size()) {
                                                    lk5 lk5Var4 = (lk5) vr5Var2.get(i19);
                                                    arrayList28.add(new lk5(lk5Var4.a, lk5Var4.b, lk5Var4.c, i18, j34, lk5Var4.f, lk5Var4.h, lk5Var4.n, lk5Var4.r, lk5Var4.s, lk5Var4.w, lk5Var4.x, lk5Var4.y));
                                                    j34 += lk5Var4.c;
                                                    i19++;
                                                    str14 = str14;
                                                }
                                                str6 = str14;
                                                nk5Var4 = new nk5(nk5Var4.a, nk5Var4.b, nk5Var4.x, nk5Var4.c, i18, j33, nk5Var4.f, nk5Var4.h, nk5Var4.n, nk5Var4.r, nk5Var4.s, nk5Var4.w, arrayList28);
                                            } else {
                                                str6 = str14;
                                            }
                                            arrayList12.add(nk5Var4);
                                            long j35 = nk5Var4.c;
                                            String str29 = nk5Var4.n;
                                            j33 += j35;
                                            long j36 = nk5Var4.s;
                                            if (j36 != -1) {
                                                j14 = nk5Var4.r + j36;
                                            }
                                            int i20 = nk5Var4.d;
                                            nk5 nk5Var5 = nk5Var4.b;
                                            ht3 ht3Var8 = nk5Var4.f;
                                            String str30 = nk5Var4.h;
                                            if (str29 == null || !str29.equals(Long.toHexString(j13))) {
                                                str17 = str29;
                                            }
                                            j13++;
                                            i16++;
                                            i13 = i20;
                                            nk5Var2 = nk5Var5;
                                            str16 = str30;
                                            ht3Var7 = ht3Var8;
                                            j11 = j33;
                                            str14 = str6;
                                        }
                                        uk5Var2 = uk5Var;
                                        i8 = i13;
                                        pk5Var = pk5Var2;
                                        hashMap4 = hashMap7;
                                        linkedHashMap3 = linkedHashMap;
                                        arrayList15 = arrayList;
                                        arrayList14 = arrayList27;
                                        arrayList13 = arrayList26;
                                        j15 = j33;
                                    }
                                } else {
                                    str2 = str14;
                                    if (F.startsWith("#EXT-X-KEY")) {
                                        String l4 = l(F, p0, hashMap3, eu4Var);
                                        String j37 = j(F, q0, "identity", hashMap3, eu4Var);
                                        if ("NONE".equals(l4)) {
                                            treeMap2.clear();
                                            ht3Var7 = null;
                                            str16 = null;
                                            str17 = null;
                                        } else {
                                            String j38 = j(F, t0, null, hashMap3, eu4Var);
                                            if (!"identity".equals(j37)) {
                                                String str31 = str18;
                                                if (str31 == null) {
                                                    str18 = ("SAMPLE-AES-CENC".equals(l4) || "SAMPLE-AES-CTR".equals(l4)) ? "cenc" : "cbcs";
                                                } else {
                                                    str18 = str31;
                                                }
                                                gt3 c4 = c(F, j37, hashMap3, eu4Var);
                                                if (c4 != null) {
                                                    treeMap2.put(j37, c4);
                                                    str17 = j38;
                                                    ht3Var7 = null;
                                                    str16 = null;
                                                }
                                            } else if ("AES-128".equals(l4)) {
                                                str16 = l(F, pattern2, hashMap3, eu4Var);
                                                str17 = j38;
                                            }
                                            str17 = j38;
                                            str16 = null;
                                        }
                                        uk5Var2 = uk5Var;
                                        i8 = i13;
                                        pk5Var = pk5Var2;
                                        hashMap4 = hashMap7;
                                        linkedHashMap3 = linkedHashMap;
                                        arrayList15 = arrayList;
                                    } else {
                                        String str32 = str18;
                                        if (F.startsWith("#EXT-X-BYTERANGE")) {
                                            String l5 = l(F, l0, hashMap3, eu4Var);
                                            String str33 = pjf.a;
                                            String[] split2 = l5.split("@", -1);
                                            j6 = Long.parseLong(split2[i7]);
                                            if (split2.length > 1) {
                                                j14 = Long.parseLong(split2[1]);
                                            }
                                        } else if (F.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                            i9 = Integer.parseInt(F.substring(F.indexOf(58) + 1));
                                            uk5Var2 = uk5Var;
                                            str18 = str32;
                                            i8 = i13;
                                            pk5Var = pk5Var2;
                                            hashMap4 = hashMap7;
                                            linkedHashMap3 = linkedHashMap;
                                            arrayList15 = arrayList;
                                            str17 = str26;
                                            arrayList14 = arrayList27;
                                            arrayList13 = arrayList26;
                                            str14 = str2;
                                            z4 = true;
                                        } else if (F.equals("#EXT-X-DISCONTINUITY")) {
                                            i8 = i13 + 1;
                                            uk5Var2 = uk5Var;
                                            str18 = str32;
                                            pk5Var = pk5Var2;
                                            hashMap4 = hashMap7;
                                            linkedHashMap3 = linkedHashMap;
                                            arrayList15 = arrayList;
                                            str17 = str26;
                                        } else {
                                            if (F.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                                if (j12 == 0) {
                                                    j12 = pjf.X(pjf.a0(F.substring(F.indexOf(58) + 1))) - j15;
                                                }
                                            } else if (F.equals("#EXT-X-GAP")) {
                                                uk5Var2 = uk5Var;
                                                str18 = str32;
                                                i8 = i13;
                                                pk5Var = pk5Var2;
                                                hashMap4 = hashMap7;
                                                linkedHashMap3 = linkedHashMap;
                                                arrayList15 = arrayList;
                                                str17 = str26;
                                                arrayList14 = arrayList27;
                                                arrayList13 = arrayList26;
                                                str14 = str2;
                                                i10 = 1;
                                            } else if (F.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                                uk5Var2 = uk5Var;
                                                str18 = str32;
                                                i8 = i13;
                                                pk5Var = pk5Var2;
                                                hashMap4 = hashMap7;
                                                linkedHashMap3 = linkedHashMap;
                                                arrayList15 = arrayList;
                                                str17 = str26;
                                                arrayList14 = arrayList27;
                                                arrayList13 = arrayList26;
                                                str14 = str2;
                                                z3 = true;
                                            } else if (F.equals("#EXT-X-ENDLIST")) {
                                                uk5Var2 = uk5Var;
                                                str18 = str32;
                                                i8 = i13;
                                                pk5Var = pk5Var2;
                                                hashMap4 = hashMap7;
                                                linkedHashMap3 = linkedHashMap;
                                                arrayList15 = arrayList;
                                                str17 = str26;
                                                arrayList14 = arrayList27;
                                                arrayList13 = arrayList26;
                                                str14 = str2;
                                                z6 = true;
                                            } else if (F.startsWith("#EXT-X-RENDITION-REPORT")) {
                                                arrayList27.add(new mk5(Uri.parse(eei.c(uri2, l(F, pattern2, hashMap3, eu4Var))), i(F, i0, eu4Var), h(F, j0, eu4Var)));
                                            } else if (F.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                lk5 lk5Var5 = lk5Var2;
                                                if (lk5Var5 == null && "PART".equals(l(F, v0, hashMap3, eu4Var))) {
                                                    ht3 ht3Var9 = ht3Var7;
                                                    String l6 = l(F, pattern2, hashMap3, eu4Var);
                                                    long i21 = i(F, n0, eu4Var);
                                                    long i22 = i(F, o0, eu4Var);
                                                    String hexString = str16 == null ? null : str26 != null ? str26 : Long.toHexString(j13);
                                                    if (ht3Var9 != null || treeMap2.isEmpty()) {
                                                        ht3Var = ht3Var9;
                                                    } else {
                                                        gt3[] gt3VarArr = (gt3[]) treeMap2.values().toArray(new gt3[i7]);
                                                        ht3 ht3Var10 = new ht3(str32, true, gt3VarArr);
                                                        if (ht3Var6 == null) {
                                                            ht3Var2 = b(str32, gt3VarArr);
                                                            ht3Var = ht3Var10;
                                                            if (i21 == -1 && i22 == -1) {
                                                                str7 = str16;
                                                                i4 = i13;
                                                                lk5Var2 = lk5Var5;
                                                            } else {
                                                                if (i21 == -1) {
                                                                    i21 = 0;
                                                                }
                                                                long j39 = j11;
                                                                lk5 lk5Var6 = new lk5(l6, nk5Var2, 0L, i13, j39, ht3Var, str16, hexString, i21, i22, false, false, true);
                                                                j11 = j39;
                                                                str7 = str16;
                                                                i4 = i13;
                                                                lk5Var2 = lk5Var6;
                                                            }
                                                            arrayList14 = arrayList27;
                                                            str18 = str32;
                                                            ht3Var6 = ht3Var2;
                                                            ht3Var7 = ht3Var;
                                                            i8 = i4;
                                                            str16 = str7;
                                                            pk5Var = pk5Var2;
                                                            hashMap4 = hashMap7;
                                                            linkedHashMap3 = linkedHashMap;
                                                            arrayList15 = arrayList;
                                                            str17 = str26;
                                                            arrayList13 = arrayList26;
                                                            str14 = str2;
                                                            i7 = 0;
                                                            uk5Var2 = uk5Var;
                                                        } else {
                                                            ht3Var = ht3Var10;
                                                        }
                                                    }
                                                    ht3Var2 = ht3Var6;
                                                    if (i21 == -1) {
                                                    }
                                                    if (i21 == -1) {
                                                    }
                                                    long j392 = j11;
                                                    lk5 lk5Var62 = new lk5(l6, nk5Var2, 0L, i13, j392, ht3Var, str16, hexString, i21, i22, false, false, true);
                                                    j11 = j392;
                                                    str7 = str16;
                                                    i4 = i13;
                                                    lk5Var2 = lk5Var62;
                                                    arrayList14 = arrayList27;
                                                    str18 = str32;
                                                    ht3Var6 = ht3Var2;
                                                    ht3Var7 = ht3Var;
                                                    i8 = i4;
                                                    str16 = str7;
                                                    pk5Var = pk5Var2;
                                                    hashMap4 = hashMap7;
                                                    linkedHashMap3 = linkedHashMap;
                                                    arrayList15 = arrayList;
                                                    str17 = str26;
                                                    arrayList13 = arrayList26;
                                                    str14 = str2;
                                                    i7 = 0;
                                                    uk5Var2 = uk5Var;
                                                } else {
                                                    str = str16;
                                                    i = i13;
                                                    arrayList27 = arrayList27;
                                                    str5 = uri2;
                                                    lk5Var = lk5Var5;
                                                    str3 = str32;
                                                    treeMap = treeMap2;
                                                    i2 = i7;
                                                    j = j6;
                                                    i3 = i10;
                                                    j2 = j16;
                                                    str4 = str15;
                                                    hashMap2 = hashMap7;
                                                    linkedHashMap2 = linkedHashMap;
                                                    arrayList2 = arrayList26;
                                                }
                                            } else {
                                                str = str16;
                                                i = i13;
                                                ht3 ht3Var11 = ht3Var7;
                                                lk5 lk5Var7 = lk5Var2;
                                                if (F.startsWith("#EXT-X-PART")) {
                                                    String hexString2 = str == null ? null : str26 != null ? str26 : Long.toHexString(j13);
                                                    String l7 = l(F, pattern2, hashMap3, eu4Var);
                                                    long parseDouble2 = (long) (Double.parseDouble(l(F, U, Collections.EMPTY_MAP, eu4Var)) * 1000000.0d);
                                                    boolean f3 = f(F, F0, eu4Var) | (z3 && arrayList26.isEmpty());
                                                    boolean f4 = f(F, G0, eu4Var);
                                                    String j40 = j(F, pattern, null, hashMap3, eu4Var);
                                                    if (j40 != null) {
                                                        String str34 = pjf.a;
                                                        String[] split3 = j40.split("@", -1);
                                                        j5 = Long.parseLong(split3[0]);
                                                        str13 = uri2;
                                                        if (split3.length > 1) {
                                                            j17 = Long.parseLong(split3[1]);
                                                        }
                                                    } else {
                                                        str13 = uri2;
                                                        j5 = -1;
                                                    }
                                                    if (j5 == -1) {
                                                        j17 = 0;
                                                    }
                                                    if (ht3Var11 != null || treeMap2.isEmpty()) {
                                                        ht3Var4 = ht3Var11;
                                                    } else {
                                                        gt3[] gt3VarArr2 = (gt3[]) treeMap2.values().toArray(new gt3[0]);
                                                        ht3 ht3Var12 = new ht3(str32, true, gt3VarArr2);
                                                        if (ht3Var6 == null) {
                                                            ht3Var5 = b(str32, gt3VarArr2);
                                                            ht3Var4 = ht3Var12;
                                                            long j41 = j11;
                                                            arrayList26.add(new lk5(l7, nk5Var2, parseDouble2, i, j41, ht3Var4, str, hexString2, j17, j5, f4, f3, false));
                                                            j11 = j41 + parseDouble2;
                                                            if (j5 != -1) {
                                                                j17 += j5;
                                                            }
                                                            arrayList14 = arrayList27;
                                                            str18 = str32;
                                                            ht3Var6 = ht3Var5;
                                                            arrayList13 = arrayList26;
                                                            ht3Var7 = ht3Var4;
                                                            i8 = i;
                                                            str16 = str;
                                                            uri2 = str13;
                                                            pk5Var = pk5Var2;
                                                            hashMap4 = hashMap7;
                                                            linkedHashMap3 = linkedHashMap;
                                                            arrayList15 = arrayList;
                                                            str17 = str26;
                                                            str14 = str2;
                                                            i7 = 0;
                                                            uk5Var2 = uk5Var;
                                                            lk5Var2 = lk5Var7;
                                                        } else {
                                                            ht3Var4 = ht3Var12;
                                                        }
                                                    }
                                                    ht3Var5 = ht3Var6;
                                                    long j412 = j11;
                                                    arrayList26.add(new lk5(l7, nk5Var2, parseDouble2, i, j412, ht3Var4, str, hexString2, j17, j5, f4, f3, false));
                                                    j11 = j412 + parseDouble2;
                                                    if (j5 != -1) {
                                                    }
                                                    arrayList14 = arrayList27;
                                                    str18 = str32;
                                                    ht3Var6 = ht3Var5;
                                                    arrayList13 = arrayList26;
                                                    ht3Var7 = ht3Var4;
                                                    i8 = i;
                                                    str16 = str;
                                                    uri2 = str13;
                                                    pk5Var = pk5Var2;
                                                    hashMap4 = hashMap7;
                                                    linkedHashMap3 = linkedHashMap;
                                                    arrayList15 = arrayList;
                                                    str17 = str26;
                                                    str14 = str2;
                                                    i7 = 0;
                                                    uk5Var2 = uk5Var;
                                                    lk5Var2 = lk5Var7;
                                                } else {
                                                    str5 = uri2;
                                                    if (F.startsWith("#EXT-X-DATERANGE")) {
                                                        if (j(F, L0, str2, hashMap3, eu4Var).equals("com.apple.hls.interstitial")) {
                                                            String l8 = l(F, K0, hashMap3, eu4Var);
                                                            String j42 = j(F, R0, null, hashMap3, eu4Var);
                                                            Uri parse = j42 != null ? Uri.parse(j42) : null;
                                                            arrayList4 = arrayList26;
                                                            String j43 = j(F, S0, null, hashMap3, eu4Var);
                                                            Uri parse2 = j43 != null ? Uri.parse(j43) : null;
                                                            ht3Var7 = ht3Var11;
                                                            String j44 = j(F, M0, null, hashMap3, eu4Var);
                                                            long X2 = j44 != null ? pjf.X(pjf.a0(j44)) : -9223372036854775807L;
                                                            String j45 = j(F, O0, null, hashMap3, eu4Var);
                                                            long X3 = j45 != null ? pjf.X(pjf.a0(j45)) : -9223372036854775807L;
                                                            ArrayList arrayList29 = new ArrayList();
                                                            str2 = str2;
                                                            String j46 = j(F, N0, null, hashMap3, eu4Var);
                                                            if (j46 != null) {
                                                                String str35 = pjf.a;
                                                                treeMap = treeMap2;
                                                                String[] split4 = j46.split(",", -1);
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
                                                            double g4 = g(F, V, -1.0d, eu4Var);
                                                            long j47 = g4 >= 0.0d ? (long) (g4 * 1000000.0d) : -9223372036854775807L;
                                                            lk5 lk5Var8 = lk5Var7;
                                                            double g5 = g(F, P0, -1.0d, eu4Var);
                                                            long j48 = g5 >= 0.0d ? (long) (g5 * 1000000.0d) : -9223372036854775807L;
                                                            boolean f5 = f(F, Q0, eu4Var);
                                                            double g6 = g(F, T0, Double.MIN_VALUE, eu4Var);
                                                            long j49 = g6 != Double.MIN_VALUE ? (long) (g6 * 1000000.0d) : -9223372036854775807L;
                                                            double g7 = g(F, U0, -1.0d, eu4Var);
                                                            long j50 = g7 >= 0.0d ? (long) (g7 * 1000000.0d) : -9223372036854775807L;
                                                            ArrayList arrayList30 = new ArrayList();
                                                            String j51 = j(F, V0, null, hashMap3, eu4Var);
                                                            if (j51 != null) {
                                                                String str36 = pjf.a;
                                                                String[] split5 = j51.split(",", -1);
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
                                                            String j52 = j(F, W0, null, hashMap3, eu4Var);
                                                            if (j52 != null) {
                                                                String str37 = pjf.a;
                                                                String[] split6 = j52.split(",", -1);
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
                                                            Boolean valueOf = j(F, X0, null, hashMap3, eu4Var) != null ? Boolean.valueOf(!r4.equals("NO")) : null;
                                                            String j53 = j(F, Y0, null, hashMap3, eu4Var);
                                                            if (j53 != null) {
                                                                if (j53.equals("RANGE")) {
                                                                    str19 = "RANGE";
                                                                }
                                                                j4 = j(F, Z0, null, hashMap3, eu4Var);
                                                                if (j4 != null) {
                                                                    str10 = "PRIMARY";
                                                                    if (!j4.equals("PRIMARY")) {
                                                                        str10 = "HIGHLIGHT";
                                                                    }
                                                                    double g8 = g(F, a1, -1.0d, eu4Var);
                                                                    long j54 = g8 >= 0.0d ? (long) (g8 * 1000000.0d) : -9223372036854775807L;
                                                                    str11 = str19;
                                                                    double g9 = g(F, b1, -1.0d, eu4Var);
                                                                    long j55 = g9 >= 0.0d ? (long) (g9 * 1000000.0d) : -9223372036854775807L;
                                                                    String j56 = j(F, c1, null, hashMap3, eu4Var);
                                                                    ArrayList arrayList32 = new ArrayList();
                                                                    String substring = F.substring(17);
                                                                    int i29 = eu4.b;
                                                                    b = eu4Var.b(e1, substring);
                                                                    while (true) {
                                                                        str12 = str11;
                                                                        if (b.find()) {
                                                                            String group = b.group();
                                                                            group.getClass();
                                                                            lk5 lk5Var9 = lk5Var8;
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
                                                                                    String n2 = os2.n(1, 0, group);
                                                                                    String concat = n2.concat("=");
                                                                                    int length4 = concat.length() + substring.indexOf(concat);
                                                                                    z = f5;
                                                                                    String substring2 = substring.substring(length4, (substring.length() == length4 + 1 ? 1 : 2) + length4);
                                                                                    if (substring2.startsWith("\"")) {
                                                                                        ik5Var = new ik5(0, n2, l(substring, Pattern.compile(n2.concat("=\"((?:.|\f)+?)\"")), hashMap3, eu4Var));
                                                                                        arrayList11 = arrayList12;
                                                                                        arrayList10 = arrayList29;
                                                                                    } else if (substring2.equals("0x") || substring2.equals("0X")) {
                                                                                        arrayList11 = arrayList12;
                                                                                        arrayList10 = arrayList29;
                                                                                        ik5Var = new ik5(1, n2, l(substring, Pattern.compile(n2.concat("=(0[xX][A-F0-9]+)")), hashMap3, eu4Var));
                                                                                    } else {
                                                                                        arrayList11 = arrayList12;
                                                                                        arrayList10 = arrayList29;
                                                                                        ik5Var = new ik5(n2, Double.parseDouble(l(substring, Pattern.compile(n2.concat("=([\\d\\.]+)\\b")), Collections.EMPTY_MAP, eu4Var)));
                                                                                    }
                                                                                    arrayList32.add(ik5Var);
                                                                                    break;
                                                                            }
                                                                            arrayList12 = arrayList11;
                                                                            str11 = str12;
                                                                            b = matcher;
                                                                            f5 = z;
                                                                            arrayList29 = arrayList10;
                                                                            lk5Var8 = lk5Var9;
                                                                        } else {
                                                                            ArrayList arrayList33 = arrayList29;
                                                                            lk5Var = lk5Var8;
                                                                            boolean z10 = f5;
                                                                            linkedHashMap2 = linkedHashMap;
                                                                            ArrayList arrayList34 = arrayList12;
                                                                            jk5 jk5Var2 = linkedHashMap2.containsKey(l8) ? (jk5) linkedHashMap2.get(l8) : new jk5(l8);
                                                                            if (parse == null) {
                                                                                jk5Var2.getClass();
                                                                            } else {
                                                                                Uri uri6 = jk5Var2.c;
                                                                                if (uri6 != null) {
                                                                                    a7i.i(uri6.equals(parse), "Can't change assetUri from %s to %s", jk5Var2.c, parse);
                                                                                }
                                                                                jk5Var2.c = parse;
                                                                            }
                                                                            if (parse2 != null) {
                                                                                Uri uri7 = jk5Var2.d;
                                                                                if (uri7 != null) {
                                                                                    a7i.i(uri7.equals(parse2), "Can't change assetListUri from %s to %s", jk5Var2.d, parse2);
                                                                                }
                                                                                jk5Var2.d = parse2;
                                                                            }
                                                                            if (X2 != -9223372036854775807L) {
                                                                                long j57 = jk5Var2.e;
                                                                                if (j57 != -9223372036854775807L) {
                                                                                    a7i.g(j57 == X2, "Can't change startDateUnixUs from %s to %s", j57, X2);
                                                                                }
                                                                                jk5Var2.e = X2;
                                                                            }
                                                                            if (X3 != -9223372036854775807L) {
                                                                                long j58 = jk5Var2.f;
                                                                                if (j58 != -9223372036854775807L) {
                                                                                    a7i.g(j58 == X3, "Can't change endDateUnixUs from %s to %s", j58, X3);
                                                                                }
                                                                                jk5Var2.f = X3;
                                                                            }
                                                                            if (j47 != -9223372036854775807L) {
                                                                                long j59 = jk5Var2.g;
                                                                                if (j59 != -9223372036854775807L) {
                                                                                    a7i.g(j59 == j47, "Can't change durationUs from %s to %s", j59, j47);
                                                                                }
                                                                                jk5Var2.g = j47;
                                                                            }
                                                                            if (j48 != -9223372036854775807L) {
                                                                                long j60 = jk5Var2.h;
                                                                                if (j60 != -9223372036854775807L) {
                                                                                    a7i.g(j60 == j48, "Can't change plannedDurationUs from %s to %s", j60, j48);
                                                                                }
                                                                                jk5Var2.h = j48;
                                                                            }
                                                                            if (arrayList33.isEmpty()) {
                                                                                arrayList5 = arrayList34;
                                                                            } else {
                                                                                if (jk5Var2.i.isEmpty()) {
                                                                                    arrayList5 = arrayList34;
                                                                                    arrayList6 = arrayList33;
                                                                                } else {
                                                                                    arrayList6 = arrayList33;
                                                                                    boolean equals = jk5Var2.i.equals(arrayList6);
                                                                                    StringBuilder sb = new StringBuilder("Can't change cue from ");
                                                                                    ArrayList arrayList35 = jk5Var2.i;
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
                                                                                    a7i.e(sb.toString(), equals);
                                                                                }
                                                                                jk5Var2.i = arrayList6;
                                                                            }
                                                                            if (z10) {
                                                                                jk5Var2.j = true;
                                                                            }
                                                                            if (j49 != -9223372036854775807L) {
                                                                                long j61 = jk5Var2.k;
                                                                                if (j61 != -9223372036854775807L) {
                                                                                    a7i.g(j61 == j49, "Can't change resumeOffsetUs from %s to %s", j61, j49);
                                                                                }
                                                                                jk5Var2.k = j49;
                                                                            }
                                                                            if (j50 != -9223372036854775807L) {
                                                                                long j62 = jk5Var2.l;
                                                                                if (j62 != -9223372036854775807L) {
                                                                                    a7i.g(j62 == j50, "Can't change playoutLimitUs from %s to %s", j62, j50);
                                                                                }
                                                                                jk5Var2.l = j50;
                                                                            }
                                                                            if (!arrayList30.isEmpty()) {
                                                                                if (jk5Var2.m.isEmpty()) {
                                                                                    arrayList9 = arrayList30;
                                                                                } else {
                                                                                    arrayList9 = arrayList30;
                                                                                    boolean equals2 = jk5Var2.m.equals(arrayList9);
                                                                                    StringBuilder sb4 = new StringBuilder("Can't change snapTypes from ");
                                                                                    ArrayList arrayList36 = jk5Var2.m;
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
                                                                                    a7i.e(sb4.toString(), equals2);
                                                                                }
                                                                                jk5Var2.m = arrayList9;
                                                                            }
                                                                            if (!arrayList31.isEmpty()) {
                                                                                if (jk5Var2.n.isEmpty()) {
                                                                                    arrayList8 = arrayList31;
                                                                                } else {
                                                                                    arrayList8 = arrayList31;
                                                                                    boolean equals3 = jk5Var2.n.equals(arrayList8);
                                                                                    StringBuilder sb7 = new StringBuilder("Can't change restrictions from ");
                                                                                    ArrayList arrayList37 = jk5Var2.n;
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
                                                                                    a7i.e(sb7.toString(), equals3);
                                                                                }
                                                                                jk5Var2.n = arrayList8;
                                                                            }
                                                                            HashMap hashMap8 = jk5Var2.b;
                                                                            if (!arrayList32.isEmpty()) {
                                                                                int i30 = 0;
                                                                                while (i30 < arrayList32.size()) {
                                                                                    ik5 ik5Var2 = (ik5) arrayList32.get(i30);
                                                                                    String str38 = ik5Var2.a;
                                                                                    ik5 ik5Var3 = (ik5) hashMap8.get(str38);
                                                                                    if (ik5Var3 != null) {
                                                                                        boolean equals4 = ik5Var3.equals(ik5Var2);
                                                                                        arrayList7 = arrayList32;
                                                                                        Object[] objArr = {str38, ik5Var3.d, Double.valueOf(ik5Var3.c), ik5Var2.d, Double.valueOf(ik5Var2.c)};
                                                                                        if (!equals4) {
                                                                                            qf6.j(pai.a("Can't change %s from %s %s to %s %s", objArr));
                                                                                            return null;
                                                                                        }
                                                                                    } else {
                                                                                        arrayList7 = arrayList32;
                                                                                    }
                                                                                    hashMap8.put(str38, ik5Var2);
                                                                                    i30++;
                                                                                    arrayList32 = arrayList7;
                                                                                }
                                                                            }
                                                                            if (valueOf != null) {
                                                                                Boolean bool2 = jk5Var2.o;
                                                                                if (bool2 != null) {
                                                                                    a7i.i(bool2.equals(valueOf), "Can't change contentMayVary from %s to %s", jk5Var2.o, valueOf);
                                                                                }
                                                                                jk5Var2.o = valueOf;
                                                                            }
                                                                            if (str12 != null) {
                                                                                String str39 = jk5Var2.p;
                                                                                if (str39 != null) {
                                                                                    a7i.i(str39.equals(str12), "Can't change timelineOccupies from %s to %s", jk5Var2.p, str12);
                                                                                }
                                                                                jk5Var2.p = str12;
                                                                            }
                                                                            if (str10 != null) {
                                                                                String str40 = jk5Var2.q;
                                                                                if (str40 != null) {
                                                                                    a7i.i(str40.equals(str10), "Can't change timelineStyle from %s to %s", jk5Var2.q, str10);
                                                                                }
                                                                                jk5Var2.q = str10;
                                                                            }
                                                                            if (j54 != -9223372036854775807L) {
                                                                                long j63 = jk5Var2.r;
                                                                                if (j63 != -9223372036854775807L) {
                                                                                    a7i.g(j63 == j54, "Can't change skipControlOffsetUs from %s to %s", j63, j54);
                                                                                }
                                                                                jk5Var2.r = j54;
                                                                            }
                                                                            if (j55 != -9223372036854775807L) {
                                                                                long j64 = jk5Var2.s;
                                                                                if (j64 != -9223372036854775807L) {
                                                                                    a7i.g(j64 == j55, "Can't change skipControlDurationUs from %s to %s", j64, j55);
                                                                                }
                                                                                jk5Var2.s = j55;
                                                                            }
                                                                            if (j56 != null) {
                                                                                String str41 = jk5Var2.t;
                                                                                if (str41 != null) {
                                                                                    a7i.i(str41.equals(j56), "Can't change skipControlLabelId from %s to %s", jk5Var2.t, j56);
                                                                                }
                                                                                jk5Var2.t = j56;
                                                                            }
                                                                            linkedHashMap2.put(l8, jk5Var2);
                                                                            str3 = str8;
                                                                            j = j6;
                                                                            i3 = i10;
                                                                            j2 = j16;
                                                                            str4 = str15;
                                                                            hashMap2 = hashMap7;
                                                                            arrayList3 = arrayList5;
                                                                            arrayList2 = arrayList4;
                                                                            i2 = 0;
                                                                            uk5Var2 = uk5Var;
                                                                            linkedHashMap3 = linkedHashMap2;
                                                                            arrayList13 = arrayList2;
                                                                            i7 = i2;
                                                                            arrayList12 = arrayList3;
                                                                            str15 = str4;
                                                                            j16 = j2;
                                                                            i8 = i;
                                                                            str16 = str;
                                                                            i10 = i3;
                                                                            uri2 = str5;
                                                                            treeMap2 = treeMap;
                                                                            pk5Var = pk5Var2;
                                                                            str17 = str26;
                                                                            arrayList14 = arrayList27;
                                                                            lk5Var2 = lk5Var;
                                                                            qk5Var2 = qk5Var;
                                                                            hashMap4 = hashMap2;
                                                                            str18 = str3;
                                                                            j6 = j;
                                                                            arrayList15 = arrayList;
                                                                            str14 = str2;
                                                                        }
                                                                    }
                                                                }
                                                                str10 = null;
                                                                double g82 = g(F, a1, -1.0d, eu4Var);
                                                                if (g82 >= 0.0d) {
                                                                }
                                                                str11 = str19;
                                                                double g92 = g(F, b1, -1.0d, eu4Var);
                                                                if (g92 >= 0.0d) {
                                                                }
                                                                String j562 = j(F, c1, null, hashMap3, eu4Var);
                                                                ArrayList arrayList322 = new ArrayList();
                                                                String substring3 = F.substring(17);
                                                                int i292 = eu4.b;
                                                                b = eu4Var.b(e1, substring3);
                                                                while (true) {
                                                                    str12 = str11;
                                                                    if (b.find()) {
                                                                    }
                                                                    arrayList12 = arrayList11;
                                                                    str11 = str12;
                                                                    b = matcher;
                                                                    f5 = z;
                                                                    arrayList29 = arrayList10;
                                                                    lk5Var8 = lk5Var9;
                                                                }
                                                            }
                                                            str19 = null;
                                                            j4 = j(F, Z0, null, hashMap3, eu4Var);
                                                            if (j4 != null) {
                                                            }
                                                            str10 = null;
                                                            double g822 = g(F, a1, -1.0d, eu4Var);
                                                            if (g822 >= 0.0d) {
                                                            }
                                                            str11 = str19;
                                                            double g922 = g(F, b1, -1.0d, eu4Var);
                                                            if (g922 >= 0.0d) {
                                                            }
                                                            String j5622 = j(F, c1, null, hashMap3, eu4Var);
                                                            ArrayList arrayList3222 = new ArrayList();
                                                            String substring32 = F.substring(17);
                                                            int i2922 = eu4.b;
                                                            b = eu4Var.b(e1, substring32);
                                                            while (true) {
                                                                str12 = str11;
                                                                if (b.find()) {
                                                                }
                                                                arrayList12 = arrayList11;
                                                                str11 = str12;
                                                                b = matcher;
                                                                f5 = z;
                                                                arrayList29 = arrayList10;
                                                                lk5Var8 = lk5Var9;
                                                            }
                                                        } else {
                                                            str2 = str2;
                                                        }
                                                    }
                                                    arrayList27 = arrayList27;
                                                    lk5Var = lk5Var7;
                                                    str8 = str32;
                                                    arrayList4 = arrayList26;
                                                    ht3Var7 = ht3Var11;
                                                    treeMap = treeMap2;
                                                    linkedHashMap2 = linkedHashMap;
                                                    arrayList5 = arrayList12;
                                                    if (F.startsWith("#")) {
                                                        str3 = str8;
                                                        j = j6;
                                                        i3 = i10;
                                                        j2 = j16;
                                                        str4 = str15;
                                                        hashMap2 = hashMap7;
                                                        arrayList3 = arrayList5;
                                                        arrayList2 = arrayList4;
                                                        i2 = 0;
                                                        uk5Var2 = uk5Var;
                                                        linkedHashMap3 = linkedHashMap2;
                                                        arrayList13 = arrayList2;
                                                        i7 = i2;
                                                        arrayList12 = arrayList3;
                                                        str15 = str4;
                                                        j16 = j2;
                                                        i8 = i;
                                                        str16 = str;
                                                        i10 = i3;
                                                        uri2 = str5;
                                                        treeMap2 = treeMap;
                                                        pk5Var = pk5Var2;
                                                        str17 = str26;
                                                        arrayList14 = arrayList27;
                                                        lk5Var2 = lk5Var;
                                                        qk5Var2 = qk5Var;
                                                        hashMap4 = hashMap2;
                                                        str18 = str3;
                                                        j6 = j;
                                                        arrayList15 = arrayList;
                                                        str14 = str2;
                                                    } else {
                                                        String hexString3 = str == null ? null : str26 != null ? str26 : Long.toHexString(j13);
                                                        long j65 = j13 + 1;
                                                        String m = m(F, hashMap3, eu4Var);
                                                        nk5 nk5Var6 = (nk5) hashMap7.get(m);
                                                        if (j6 == -1) {
                                                            j3 = 0;
                                                        } else {
                                                            if (z7 && nk5Var2 == null && nk5Var6 == null) {
                                                                nk5Var6 = new nk5(m, 0L, j14, null, null);
                                                                hashMap7.put(m, nk5Var6);
                                                            }
                                                            j3 = j14;
                                                        }
                                                        if (ht3Var7 != null || treeMap.isEmpty()) {
                                                            str9 = str8;
                                                            i5 = 0;
                                                            ht3Var3 = ht3Var7;
                                                        } else {
                                                            i5 = 0;
                                                            gt3[] gt3VarArr3 = (gt3[]) treeMap.values().toArray(new gt3[0]);
                                                            str9 = str8;
                                                            ht3 ht3Var13 = new ht3(str9, true, gt3VarArr3);
                                                            if (ht3Var6 == null) {
                                                                ht3Var6 = b(str9, gt3VarArr3);
                                                            }
                                                            ht3Var3 = ht3Var13;
                                                        }
                                                        String str42 = hexString3;
                                                        long j66 = j6;
                                                        long j67 = j15;
                                                        long j68 = j16;
                                                        arrayList5.add(new nk5(m, nk5Var2 != null ? nk5Var2 : nk5Var6, str15, j68, i, j67, ht3Var3, str, str42, j3, j66, i10, arrayList4));
                                                        long j69 = j67 + j68;
                                                        ArrayList arrayList38 = new ArrayList();
                                                        if (j6 != -1) {
                                                            j3 += j66;
                                                        }
                                                        j14 = j3;
                                                        linkedHashMap3 = linkedHashMap2;
                                                        j13 = j65;
                                                        hashMap4 = hashMap7;
                                                        j15 = j69;
                                                        i7 = i5;
                                                        i10 = i7;
                                                        i8 = i;
                                                        ht3Var7 = ht3Var3;
                                                        str16 = str;
                                                        uri2 = str5;
                                                        j6 = -1;
                                                        j16 = 0;
                                                        pk5Var = pk5Var2;
                                                        str17 = str26;
                                                        arrayList14 = arrayList27;
                                                        lk5Var2 = lk5Var;
                                                        str14 = str2;
                                                        str15 = str14;
                                                        qk5Var2 = qk5Var;
                                                        arrayList13 = arrayList38;
                                                        j11 = j15;
                                                        arrayList12 = arrayList5;
                                                        treeMap2 = treeMap;
                                                        uk5Var2 = uk5Var;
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
                                            j = j6;
                                            i3 = i10;
                                            lk5Var = lk5Var2;
                                            j2 = j16;
                                            str4 = str15;
                                            hashMap2 = hashMap7;
                                            linkedHashMap2 = linkedHashMap;
                                            arrayList2 = arrayList26;
                                            str5 = uri2;
                                        }
                                        uk5Var2 = uk5Var;
                                        str18 = str32;
                                        i8 = i13;
                                        pk5Var = pk5Var2;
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
                                uk5Var2 = uk5Var;
                                linkedHashMap3 = linkedHashMap2;
                                arrayList13 = arrayList2;
                                i7 = i2;
                                arrayList12 = arrayList3;
                                str15 = str4;
                                j16 = j2;
                                i8 = i;
                                str16 = str;
                                i10 = i3;
                                uri2 = str5;
                                treeMap2 = treeMap;
                                pk5Var = pk5Var2;
                                str17 = str26;
                                arrayList14 = arrayList27;
                                lk5Var2 = lk5Var;
                                qk5Var2 = qk5Var;
                                hashMap4 = hashMap2;
                                str18 = str3;
                                j6 = j;
                                arrayList15 = arrayList;
                                str14 = str2;
                            }
                            i8 = i13;
                            pk5Var = pk5Var2;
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
                pk5Var = pk5Var2;
                linkedHashMap3 = linkedHashMap;
                arrayList15 = arrayList;
            }
            hashMap4 = hashMap7;
        }
        throw new wk5();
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
    public static uk5 e(oh2 oh2Var, Uri uri, eu4 eu4Var) {
        int i;
        char c2;
        ArrayList arrayList;
        ArrayList arrayList2;
        tk5 tk5Var;
        String str;
        int parseInt;
        String str2;
        tk5 tk5Var2;
        String str3;
        tk5 tk5Var3;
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
        jm2 jm2Var;
        String j;
        String str6;
        int i4;
        int i5;
        Uri d2;
        ArrayList arrayList8;
        HashMap hashMap2;
        ArrayList arrayList9;
        jm2 jm2Var2;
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
        oj3 oj3Var = null;
        while (true) {
            boolean z3 = oh2Var.z();
            boolean z4 = false;
            Pattern pattern = s0;
            ArrayList arrayList18 = arrayList14;
            Pattern pattern2 = x0;
            boolean z5 = z;
            boolean z6 = z2;
            if (!z3) {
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
                    tk5 tk5Var4 = (tk5) arrayList19.get(i6);
                    Uri uri3 = tk5Var4.a;
                    qq4 qq4Var = tk5Var4.b;
                    if (hashSet2.add(uri3)) {
                        a7i.q(qq4Var.m == null);
                        ArrayList arrayList27 = (ArrayList) hashMap5.get(tk5Var4.a);
                        arrayList27.getClass();
                        hashMap = hashMap5;
                        hashSet = hashSet2;
                        ij7 ij7Var = new ij7(new il5(null, null, arrayList27));
                        pq4 a = qq4Var.a();
                        a.l = ij7Var;
                        arrayList26.add(new tk5(tk5Var4.a, new qq4(a), tk5Var4.c, tk5Var4.d, tk5Var4.e, tk5Var4.f, tk5Var4.g, tk5Var4.h));
                    } else {
                        hashMap = hashMap5;
                        hashSet = hashSet2;
                    }
                    i6++;
                    hashSet2 = hashSet;
                    hashMap5 = hashMap;
                }
                ArrayList arrayList28 = null;
                qq4 qq4Var2 = null;
                int i7 = 0;
                while (i7 < arrayList20.size()) {
                    ArrayList arrayList29 = arrayList20;
                    String str7 = (String) arrayList29.get(i7);
                    String l = l(str7, z0, hashMap4, eu4Var);
                    String l2 = l(str7, pattern2, hashMap4, eu4Var);
                    ArrayList arrayList30 = arrayList28;
                    ArrayList arrayList31 = arrayList26;
                    String j2 = j(str7, S, null, hashMap4, eu4Var);
                    pq4 pq4Var = new pq4();
                    pq4Var.a = zo6.o(l, ":", l2);
                    pq4Var.b = l2;
                    pq4Var.r = rj7.n("application/x-mpegURL");
                    boolean f2 = f(str7, D0, eu4Var);
                    ?? r29 = f2;
                    if (f(str7, E0, eu4Var)) {
                        r29 = (f2 ? 1 : 0) | 2;
                    }
                    pq4Var.e = f(str7, C0, eu4Var) ? r29 | 4 : r29;
                    qq4 qq4Var3 = qq4Var2;
                    String j3 = j(str7, A0, null, hashMap4, eu4Var);
                    if (TextUtils.isEmpty(j3)) {
                        arrayList20 = arrayList29;
                        i = 0;
                    } else {
                        String str8 = pjf.a;
                        String[] split = j3.split(",", -1);
                        int i8 = pjf.m(split, "public.accessibility.describes-video") ? 512 : 0;
                        arrayList20 = arrayList29;
                        if (pjf.m(split, "public.accessibility.transcribes-spoken-dialog")) {
                            i8 |= TLObject.FLAG_12;
                        }
                        if (pjf.m(split, "public.accessibility.describes-music-and-sound")) {
                            i8 |= 1024;
                        }
                        i = pjf.m(split, "public.easy-to-read") ? i8 | TLObject.FLAG_13 : i8;
                    }
                    pq4Var.f = i;
                    pq4Var.d = j(str7, w0, null, hashMap4, eu4Var);
                    String j4 = j(str7, pattern, null, hashMap4, eu4Var);
                    Uri d3 = j4 == null ? null : eei.d(uri2, j4);
                    String str9 = uri2;
                    ij7 ij7Var2 = new ij7(new il5(l, l2, Collections.EMPTY_LIST));
                    String l3 = l(str7, u0, hashMap4, eu4Var);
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
                                    tk5Var = (tk5) arrayList19.get(i9);
                                    if (!l.equals(tk5Var.e)) {
                                        i9++;
                                    }
                                } else {
                                    tk5Var = null;
                                }
                            }
                            if (tk5Var != null) {
                                String y3 = pjf.y(3, tk5Var.b.l);
                                pq4Var.k = y3;
                                str = rj7.d(y3);
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                str = "text/vtt";
                            }
                            pq4Var.s = rj7.n(str);
                            pq4Var.l = ij7Var2;
                            if (d3 != null) {
                                sk5 sk5Var = new sk5(d3, new qq4(pq4Var), l, l2, j2);
                                arrayList = arrayList24;
                                arrayList.add(sk5Var);
                            } else {
                                arrayList = arrayList24;
                                log.g("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                            }
                            arrayList28 = arrayList30;
                            qq4Var2 = qq4Var3;
                            break;
                        case 1:
                            arrayList2 = arrayList23;
                            String l4 = l(str7, B0, hashMap4, eu4Var);
                            if (l4.startsWith("CC")) {
                                parseInt = Integer.parseInt(l4.substring(2));
                                str2 = "application/cea-608";
                            } else {
                                parseInt = Integer.parseInt(l4.substring(7));
                                str2 = "application/cea-708";
                            }
                            ArrayList arrayList32 = arrayList30 == null ? new ArrayList() : arrayList30;
                            pq4Var.s = rj7.n(str2);
                            pq4Var.S = parseInt;
                            arrayList32.add(new qq4(pq4Var));
                            arrayList28 = arrayList32;
                            arrayList = arrayList24;
                            qq4Var2 = qq4Var3;
                            break;
                        case 2:
                            ArrayList arrayList33 = arrayList22;
                            int i10 = 0;
                            while (true) {
                                if (i10 < arrayList19.size()) {
                                    tk5Var2 = (tk5) arrayList19.get(i10);
                                    if (!l.equals(tk5Var2.d)) {
                                        i10++;
                                    }
                                } else {
                                    tk5Var2 = null;
                                }
                            }
                            if (tk5Var2 != null) {
                                String y4 = pjf.y(1, tk5Var2.b.l);
                                pq4Var.k = y4;
                                str3 = rj7.d(y4);
                            } else {
                                str3 = null;
                            }
                            arrayList22 = arrayList33;
                            String j5 = j(str7, r, null, hashMap4, eu4Var);
                            if (j5 != null) {
                                String str10 = pjf.a;
                                pq4Var.M = Integer.parseInt(j5.split("/", 2)[0]);
                                if ("audio/eac3".equals(str3) && j5.endsWith("/JOC")) {
                                    pq4Var.k = "ec+3";
                                    str3 = "audio/eac3-joc";
                                }
                            }
                            int h2 = h(str7, s, eu4Var);
                            if (h2 != -1) {
                                pq4Var.O = h2;
                            }
                            pq4Var.s = rj7.n(str3);
                            if (d3 == null) {
                                arrayList2 = arrayList23;
                                if (tk5Var2 != null) {
                                    qq4 qq4Var4 = new qq4(pq4Var);
                                    arrayList28 = arrayList30;
                                    qq4Var2 = qq4Var4;
                                    arrayList = arrayList24;
                                    break;
                                }
                            } else {
                                pq4Var.l = ij7Var2;
                                arrayList2 = arrayList23;
                                arrayList2.add(new sk5(d3, new qq4(pq4Var), l, l2, j2));
                            }
                            arrayList = arrayList24;
                            arrayList28 = arrayList30;
                            qq4Var2 = qq4Var3;
                            break;
                        case 3:
                            int i11 = 0;
                            while (true) {
                                if (i11 < arrayList19.size()) {
                                    tk5Var3 = (tk5) arrayList19.get(i11);
                                    if (!l.equals(tk5Var3.c)) {
                                        i11++;
                                    }
                                } else {
                                    tk5Var3 = null;
                                }
                            }
                            if (tk5Var3 != null) {
                                qq4 qq4Var5 = tk5Var3.b;
                                String y5 = pjf.y(2, qq4Var5.l);
                                pq4Var.k = y5;
                                pq4Var.s = rj7.n(rj7.d(y5));
                                pq4Var.z = qq4Var5.A;
                                pq4Var.A = qq4Var5.B;
                                pq4Var.a(qq4Var5.F);
                            }
                            if (d3 != null) {
                                pq4Var.l = ij7Var2;
                                arrayList22.add(new sk5(d3, new qq4(pq4Var), l, l2, j2));
                            }
                        default:
                            arrayList = arrayList24;
                            arrayList2 = arrayList23;
                            arrayList28 = arrayList30;
                            qq4Var2 = qq4Var3;
                            break;
                    }
                    i7++;
                    arrayList23 = arrayList2;
                    arrayList24 = arrayList;
                    arrayList26 = arrayList31;
                    uri2 = str9;
                }
                return new uk5(uri.toString(), arrayList21, arrayList26, arrayList22, arrayList23, arrayList24, arrayList18, qq4Var2, z5 ? Collections.EMPTY_LIST : arrayList28, z6, hashMap4, arrayList25, oj3Var);
            }
            String F = oh2Var.F();
            ArrayList arrayList34 = arrayList13;
            if (F.startsWith("#EXT")) {
                arrayList17.add(F);
            }
            boolean startsWith = F.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            ArrayList arrayList35 = arrayList17;
            if (F.startsWith("#EXT-X-DEFINE")) {
                String j6 = j(F, pattern2, null, hashMap4, eu4Var);
                if (j6 != null) {
                    n(j6, hashMap4);
                    hashMap4.put(j6, l(F, I0, hashMap4, eu4Var));
                } else {
                    String l5 = l(F, y0, hashMap4, eu4Var);
                    n(l5, hashMap4);
                    String queryParameter = uri.getQueryParameter(l5);
                    if (queryParameter == null) {
                        throw k48.b("QUERYPARAM \"" + l5 + "\" not found in playlist URI", null);
                    }
                    hashMap4.put(l5, queryParameter);
                }
            } else if (F.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                ArrayList arrayList36 = arrayList10;
                hashMap2 = hashMap3;
                arrayList8 = arrayList36;
                arrayList6 = arrayList15;
                arrayList5 = arrayList11;
                arrayList4 = arrayList12;
                arrayList3 = arrayList16;
                z = z5;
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
            } else if (F.startsWith("#EXT-X-MEDIA")) {
                arrayList15.add(F);
            } else if (F.startsWith("#EXT-X-SESSION-KEY")) {
                gt3 c3 = c(F, j(F, q0, "identity", hashMap4, eu4Var), hashMap4, eu4Var);
                if (c3 != null) {
                    String l6 = l(F, p0, hashMap4, eu4Var);
                    arrayList16.add(new ht3(("SAMPLE-AES-CENC".equals(l6) || "SAMPLE-AES-CTR".equals(l6)) ? "cenc" : "cbcs", true, c3));
                }
            } else {
                boolean startsWith2 = F.startsWith("#EXT-X-CONTENT-STEERING");
                Pattern pattern3 = Q;
                if (startsWith2) {
                    if (oj3Var != null) {
                        throw k48.b("The #EXT-X-CONTENT-STEERING tag must not appear more than once in a multivariant playlist", null);
                    }
                    ArrayList arrayList37 = arrayList10;
                    hashMap2 = hashMap3;
                    arrayList8 = arrayList37;
                    arrayList6 = arrayList15;
                    arrayList5 = arrayList11;
                    arrayList4 = arrayList12;
                    oj3Var = new oj3(eei.d(uri2, l(F, P, hashMap4, eu4Var)), j(F, pattern3, null, hashMap4, eu4Var), z4, (byte) 13);
                    arrayList3 = arrayList16;
                    z = z5;
                    z2 = z6;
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
                } else if (F.startsWith("#EXT-X-STREAM-INF") || startsWith) {
                    boolean contains = z5 | F.contains("CLOSED-CAPTIONS=NONE");
                    if (startsWith) {
                        z5 = contains;
                        i2 = 16384;
                    } else {
                        z5 = contains;
                        i2 = 0;
                    }
                    arrayList3 = arrayList16;
                    int parseInt2 = Integer.parseInt(l(F, n, Collections.EMPTY_MAP, eu4Var));
                    int h3 = h(F, c, eu4Var);
                    arrayList4 = arrayList12;
                    arrayList5 = arrayList11;
                    String j7 = j(F, w, null, hashMap4, eu4Var);
                    arrayList6 = arrayList15;
                    String j8 = j(F, x, null, hashMap4, eu4Var);
                    HashMap hashMap7 = hashMap3;
                    String j9 = j(F, y, null, hashMap4, eu4Var);
                    if (j9 != null) {
                        String str11 = pjf.a;
                        String[] split2 = j9.split(",", 2)[0].split("/", -1);
                        str4 = split2[0];
                        if (split2.length > 1) {
                            str5 = split2[1];
                            arrayList7 = arrayList10;
                            i3 = 2;
                            y2 = pjf.y(i3, j8);
                            if (rj7.j(y2, str4) || (str4 != null && (j7 == null || str5 == null || ((j7.equals("PQ") && !str5.equals("db1p")) || ((j7.equals("SDR") && !str5.equals("db2g")) || (j7.equals("HLG") && !str5.startsWith("db4"))))))) {
                                jm2Var = null;
                            } else {
                                jm2 z7 = pjf.z(j8, str4, str5);
                                if (str4 == null) {
                                    str4 = y2;
                                }
                                String[] j02 = pjf.j0(j8);
                                if (j02.length == 0) {
                                    jm2Var2 = z7;
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    int length = j02.length;
                                    int i12 = 0;
                                    while (true) {
                                        jm2Var2 = z7;
                                        if (i12 >= length) {
                                            break;
                                        }
                                        String str12 = j02[i12];
                                        String[] strArr = j02;
                                        int i13 = length;
                                        if (2 != rj7.h(rj7.d(str12))) {
                                            if (sb2.length() > 0) {
                                                sb2.append(",");
                                            }
                                            sb2.append(str12);
                                        }
                                        i12++;
                                        z7 = jm2Var2;
                                        length = i13;
                                        j02 = strArr;
                                    }
                                    if (sb2.length() > 0) {
                                        sb = sb2.toString();
                                        j8 = sb == null ? of4.s(str4, ",", sb) : str4;
                                        jm2Var = jm2Var2;
                                    }
                                }
                                sb = null;
                                if (sb == null) {
                                }
                                jm2Var = jm2Var2;
                            }
                            boolean equals = TextUtils.equals(j(F, I, null, hashMap4, eu4Var), "true");
                            String j10 = j(F, H, null, hashMap4, eu4Var);
                            String j11 = j(F, J, null, hashMap4, eu4Var);
                            String j12 = j(F, K, null, hashMap4, eu4Var);
                            String j13 = j(F, L, null, hashMap4, eu4Var);
                            j = j(F, M, null, hashMap4, eu4Var);
                            if (j == null) {
                                str6 = j11;
                                String[] split3 = j.split("x", -1);
                                i5 = Integer.parseInt(split3[0]);
                                i4 = Integer.parseInt(split3[1]);
                                if (i5 > 0) {
                                }
                            } else {
                                str6 = j11;
                            }
                            i4 = -1;
                            i5 = -1;
                            String j14 = j(F, N, null, hashMap4, eu4Var);
                            float parseFloat = j14 == null ? Float.parseFloat(j14) : -1.0f;
                            String j15 = j(F, O, null, hashMap4, eu4Var);
                            float parseFloat2 = j15 != null ? Float.parseFloat(j15) : -1.0f;
                            String j16 = j(F, pattern3, null, hashMap4, eu4Var);
                            String j17 = j(F, d, null, hashMap4, eu4Var);
                            String j18 = j(F, e, null, hashMap4, eu4Var);
                            String j19 = j(F, f, null, hashMap4, eu4Var);
                            String j20 = j(F, h, null, hashMap4, eu4Var);
                            String j21 = j(F, R, null, hashMap4, eu4Var);
                            if (!startsWith) {
                                d2 = eei.d(uri2, l(F, pattern, hashMap4, eu4Var));
                            } else {
                                if (!oh2Var.z()) {
                                    throw k48.b("#EXT-X-STREAM-INF must be followed by another line", null);
                                }
                                d2 = eei.d(uri2, m(oh2Var.F(), hashMap4, eu4Var));
                            }
                            Uri uri4 = d2;
                            pq4 pq4Var2 = new pq4();
                            pq4Var2.a = Integer.toString(arrayList7.size());
                            pq4Var2.r = rj7.n("application/x-mpegURL");
                            pq4Var2.k = j8;
                            pq4Var2.i = h3;
                            pq4Var2.j = parseInt2;
                            pq4Var2.z = i5;
                            pq4Var2.A = i4;
                            pq4Var2.a(parseFloat);
                            pq4Var2.g = parseFloat2;
                            pq4Var2.f = i2;
                            pq4Var2.K = jm2Var;
                            pq4Var2.n = equals;
                            pq4Var2.s = rj7.n(j10);
                            pq4Var2.o = Long.parseLong(str6);
                            pq4Var2.p = j12;
                            pq4Var2.q = Integer.parseInt(j13);
                            arrayList8 = arrayList7;
                            arrayList8.add(new tk5(uri4, new qq4(pq4Var2), j17, j18, j19, j20, j16, j21));
                            hashMap2 = hashMap7;
                            arrayList9 = (ArrayList) hashMap2.get(uri4);
                            if (arrayList9 == null) {
                                arrayList9 = new ArrayList();
                                hashMap2.put(uri4, arrayList9);
                            }
                            arrayList9.add(new hl5(h3, j17, parseInt2, j18, j19, j20));
                            z = z5;
                            z2 = z6;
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
                    y2 = pjf.y(i3, j8);
                    if (rj7.j(y2, str4)) {
                    }
                    jm2Var = null;
                    boolean equals2 = TextUtils.equals(j(F, I, null, hashMap4, eu4Var), "true");
                    String j102 = j(F, H, null, hashMap4, eu4Var);
                    String j112 = j(F, J, null, hashMap4, eu4Var);
                    String j122 = j(F, K, null, hashMap4, eu4Var);
                    String j132 = j(F, L, null, hashMap4, eu4Var);
                    j = j(F, M, null, hashMap4, eu4Var);
                    if (j == null) {
                    }
                    i4 = -1;
                    i5 = -1;
                    String j142 = j(F, N, null, hashMap4, eu4Var);
                    if (j142 == null) {
                    }
                    String j152 = j(F, O, null, hashMap4, eu4Var);
                    float parseFloat22 = j152 != null ? Float.parseFloat(j152) : -1.0f;
                    String j162 = j(F, pattern3, null, hashMap4, eu4Var);
                    String j172 = j(F, d, null, hashMap4, eu4Var);
                    String j182 = j(F, e, null, hashMap4, eu4Var);
                    String j192 = j(F, f, null, hashMap4, eu4Var);
                    String j202 = j(F, h, null, hashMap4, eu4Var);
                    String j212 = j(F, R, null, hashMap4, eu4Var);
                    if (!startsWith) {
                    }
                    Uri uri42 = d2;
                    pq4 pq4Var22 = new pq4();
                    pq4Var22.a = Integer.toString(arrayList7.size());
                    pq4Var22.r = rj7.n("application/x-mpegURL");
                    pq4Var22.k = j8;
                    pq4Var22.i = h3;
                    pq4Var22.j = parseInt2;
                    pq4Var22.z = i5;
                    pq4Var22.A = i4;
                    pq4Var22.a(parseFloat);
                    pq4Var22.g = parseFloat22;
                    pq4Var22.f = i2;
                    pq4Var22.K = jm2Var;
                    pq4Var22.n = equals2;
                    pq4Var22.s = rj7.n(j102);
                    pq4Var22.o = Long.parseLong(str6);
                    pq4Var22.p = j122;
                    pq4Var22.q = Integer.parseInt(j132);
                    arrayList8 = arrayList7;
                    arrayList8.add(new tk5(uri42, new qq4(pq4Var22), j172, j182, j192, j202, j162, j212));
                    hashMap2 = hashMap7;
                    arrayList9 = (ArrayList) hashMap2.get(uri42);
                    if (arrayList9 == null) {
                    }
                    arrayList9.add(new hl5(h3, j172, parseInt2, j182, j192, j202));
                    z = z5;
                    z2 = z6;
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
            z = z5;
            z2 = z6;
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

    public static boolean f(String str, Pattern pattern, eu4 eu4Var) {
        int i = eu4.b;
        Matcher b = eu4Var.b(pattern, str);
        if (b.find()) {
            return "YES".equals(b.group(1));
        }
        return false;
    }

    public static double g(String str, Pattern pattern, double d2, eu4 eu4Var) {
        int i = eu4.b;
        Matcher b = eu4Var.b(pattern, str);
        if (!b.find()) {
            return d2;
        }
        String group = b.group(1);
        group.getClass();
        return Double.parseDouble(group);
    }

    public static int h(String str, Pattern pattern, eu4 eu4Var) {
        int i = eu4.b;
        Matcher b = eu4Var.b(pattern, str);
        if (!b.find()) {
            return -1;
        }
        String group = b.group(1);
        group.getClass();
        return Integer.parseInt(group);
    }

    public static long i(String str, Pattern pattern, eu4 eu4Var) {
        int i = eu4.b;
        Matcher b = eu4Var.b(pattern, str);
        if (!b.find()) {
            return -1L;
        }
        String group = b.group(1);
        group.getClass();
        return Long.parseLong(group);
    }

    public static String j(String str, Pattern pattern, String str2, Map map, eu4 eu4Var) {
        int i = eu4.b;
        Matcher b = eu4Var.b(pattern, str);
        if (b.find()) {
            str2 = b.group(1);
            str2.getClass();
        }
        return (map.isEmpty() || str2 == null) ? str2 : m(str2, map, eu4Var);
    }

    public static String l(String str, Pattern pattern, Map map, eu4 eu4Var) {
        String j = j(str, pattern, null, map, eu4Var);
        if (j != null) {
            return j;
        }
        throw k48.b("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    public static String m(String str, Map map, eu4 eu4Var) {
        int i = eu4.b;
        Matcher b = eu4Var.b(d1, str);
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
            throw k48.b("duplicate variable name \"" + str + "\"", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0071 A[Catch: all -> 0x00ff, LOOP:0: B:12:0x0071->B:37:0x0071, LOOP_START, TryCatch #0 {all -> 0x00ff, blocks: (B:3:0x0019, B:5:0x0022, B:7:0x002a, B:9:0x0032, B:12:0x0071, B:14:0x0077, B:17:0x0081, B:51:0x0089, B:19:0x0096, B:21:0x009e, B:23:0x00a6, B:25:0x00ae, B:27:0x00b6, B:29:0x00be, B:31:0x00c6, B:33:0x00ce, B:35:0x00d6, B:39:0x00da, B:56:0x00f8, B:57:0x00fe, B:61:0x0039, B:63:0x003f, B:68:0x0048, B:70:0x0050, B:74:0x0059, B:76:0x005f, B:78:0x0065, B:80:0x006a), top: B:2:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f8 A[Catch: all -> 0x00ff, TRY_ENTER, TryCatch #0 {all -> 0x00ff, blocks: (B:3:0x0019, B:5:0x0022, B:7:0x002a, B:9:0x0032, B:12:0x0071, B:14:0x0077, B:17:0x0081, B:51:0x0089, B:19:0x0096, B:21:0x009e, B:23:0x00a6, B:25:0x00ae, B:27:0x00b6, B:29:0x00be, B:31:0x00c6, B:33:0x00ce, B:35:0x00d6, B:39:0x00da, B:56:0x00f8, B:57:0x00fe, B:61:0x0039, B:63:0x003f, B:68:0x0048, B:70:0x0050, B:74:0x0059, B:76:0x005f, B:78:0x0065, B:80:0x006a), top: B:2:0x0019 }] */
    @Override // l48
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(Uri uri, x73 x73Var) {
        String trim;
        Object e2;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(x73Var));
        ArrayDeque arrayDeque = new ArrayDeque();
        eu4 eu4Var = new eu4(16, 0.75f, true, (byte) 1);
        try {
            int read = bufferedReader.read();
            boolean z = false;
            if (read == 239) {
                if (bufferedReader.read() == 187 && bufferedReader.read() == 191) {
                    read = bufferedReader.read();
                }
                if (z) {
                    throw k48.b("Input does not start with the #EXTM3U header.", null);
                }
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        pjf.h(bufferedReader);
                        throw k48.b("Failed to parse the playlist, could not identify any tags.", null);
                    }
                    trim = readLine.trim();
                    if (!trim.isEmpty()) {
                        if (trim.startsWith("#EXT-X-STREAM-INF")) {
                            arrayDeque.add(trim);
                            e2 = e(new oh2(arrayDeque, bufferedReader), uri, eu4Var);
                            break;
                        }
                        if (trim.startsWith("#EXT-X-TARGETDURATION") || trim.startsWith("#EXT-X-MEDIA-SEQUENCE") || trim.startsWith("#EXTINF") || trim.startsWith("#EXT-X-KEY") || trim.startsWith("#EXT-X-BYTERANGE") || trim.equals("#EXT-X-DISCONTINUITY") || trim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") || trim.equals("#EXT-X-ENDLIST")) {
                            break;
                        }
                        arrayDeque.add(trim);
                    }
                }
                arrayDeque.add(trim);
                e2 = d(this.a, this.b, new oh2(arrayDeque, bufferedReader), uri, eu4Var);
                return e2;
            }
            while (read != -1 && Character.isWhitespace(read)) {
                read = bufferedReader.read();
            }
            int i = 0;
            while (true) {
                if (i >= 7) {
                    while (read != -1 && Character.isWhitespace(read) && !pjf.R(read)) {
                        read = bufferedReader.read();
                    }
                    z = pjf.R(read);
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
            pjf.h(bufferedReader);
        }
    }
}
