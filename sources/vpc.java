// default package

import android.content.SharedPreferences;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.exoplayer.dash.DashMediaSource$Factory;
import androidx.media3.exoplayer.hls.HlsMediaSource$Factory;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSourceFactory;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class vpc implements wo8, npc, pk, ov7 {
    public static int m0;
    public static final HashSet n0 = new HashSet();
    public static HashMap o0;
    public boolean E;
    public boolean F;
    public Uri G;
    public boolean H;
    public boolean I;
    public boolean J;
    public tpc K;
    public ppc L;
    public int M;
    public boolean N;
    public ArrayList O;
    public spc P;
    public upc Q;
    public ArrayList R;
    public Uri S;
    public Uri T;
    public String U;
    public String V;
    public boolean W;
    public boolean X;
    public final boolean Y;
    public DashMediaSource$Factory Z;
    public final int a;
    public HlsMediaSource$Factory a0;
    public ur3 b;
    public j59 b0;
    public boolean c;
    public final Handler c0;
    public r94 d;
    public final boolean d0;
    public r94 e;
    public boolean e0;
    public final hg3 f;
    public int f0;
    public boolean g0;
    public final ExtendedDefaultDataSourceFactory h;
    public long h0;
    public long i0;
    public long j0;
    public pi8 k0;
    public final ArrayList l0;
    public TextureView n;
    public SurfaceView r;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public vpc(boolean z, boolean z2) {
        int i = m0;
        m0 = i + 1;
        this.a = i;
        this.c0 = new Handler(Looper.getMainLooper());
        this.e0 = false;
        this.f0 = -1;
        this.i0 = -9223372036854775807L;
        this.j0 = -9223372036854775807L;
        this.l0 = new ArrayList();
        this.d0 = z2;
        this.h = new ExtendedDefaultDataSourceFactory(a.b, "Mozilla/5.0 (X11; Linux x86_64; rv:10.0) Gecko/20150101 Firefox/47.0 (Chrome)");
        hg3 hg3Var = new hg3(a.b, new glf((byte) 13));
        this.f = hg3Var;
        if (z2) {
            cg3 cg3Var = hg3Var.f;
            cg3Var.getClass();
            bg3 bg3Var = new bg3(cg3Var);
            bg3Var.I.add(1);
            hg3Var.m(new cg3(bg3Var));
        }
        this.M = 1;
        this.Y = z;
        if (z) {
            sv7.e().a(this, sv7.M4);
        }
    }

    public static boolean C0(String str) {
        String concat;
        if (str == null) {
            concat = null;
        } else {
            switch (str) {
                case "av1":
                case "av01":
                    concat = "video/av01";
                    break;
                case "avc":
                case "h264":
                    concat = "video/avc";
                    break;
                case "vp8":
                    concat = "video/x-vnd.on2.vp8";
                    break;
                case "vp9":
                    concat = "video/x-vnd.on2.vp9";
                    break;
                case "h265":
                case "hevc":
                    concat = "video/hevc";
                    break;
                default:
                    try {
                        concat = "video/".concat(str);
                        break;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        return false;
                    }
            }
        }
        if (concat != null) {
            HashMap hashMap = o0;
            if (hashMap == null) {
                hashMap = new HashMap();
                o0 = hashMap;
            }
            Boolean bool = (Boolean) hashMap.get(concat);
            if (bool != null) {
                return bool.booleanValue();
            }
            if (!mj7.e1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && pt6.i(codecInfoAt, concat)) {
                        for (String str2 : codecInfoAt.getSupportedTypes()) {
                            if (str2.equalsIgnoreCase(concat)) {
                                o0.put(concat, Boolean.TRUE);
                                return true;
                            }
                        }
                    }
                }
                o0.put(concat, Boolean.FALSE);
                return false;
            }
        }
        return false;
    }

    public static upc O(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((spc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                upc upcVar = (upc) obj2;
                if (upcVar.b()) {
                    return upcVar;
                }
            }
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        spc spcVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!mj7.s1(i).n4.b3.f && arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        LongSparseArray longSparseArray = new LongSparseArray();
        int i3 = 0;
        while (i3 < arrayList2.size()) {
            TLRPC.Document document2 = (TLRPC.Document) arrayList2.get(i3);
            if ("application/x-mpegurl".equalsIgnoreCase(document2.mime_type) && (str = document2.file_name_fixed) != null && str.startsWith("mtproto")) {
                try {
                    longSparseArray.put(Long.parseLong(document2.file_name_fixed.substring(7)), document2);
                    arrayList2.remove(i3);
                    i3--;
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    upc d = upc.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            upc upcVar = (upc) arrayList3.get(i5);
            String str2 = upcVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(upcVar.m) && !"hevc".equals(upcVar.m) && !"h265".equals(upcVar.m) && !"vp9".equals(upcVar.m)) || C0(upcVar.m))) {
                arrayList4.add(upcVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((upc) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            upc upcVar2 = (upc) obj;
            if (upcVar2.b) {
                arrayList6.add(new spc(upcVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size2) {
                        spcVar = null;
                        break;
                    }
                    Object obj2 = arrayList6.get(i8);
                    i8++;
                    spcVar = (spc) obj2;
                    if (!spcVar.a && spcVar.b == upcVar2.i && spcVar.c == upcVar2.j) {
                        break;
                    }
                }
                if (spcVar == null || hoa.N0) {
                    arrayList6.add(new spc(upcVar2));
                } else {
                    spcVar.d.add(upcVar2);
                }
            }
        }
        return arrayList6;
    }

    public static upc a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((spc) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                upc upcVar = (upc) obj2;
                if (upcVar.b && upcVar.b()) {
                    return upcVar;
                }
            }
        }
        int size3 = arrayList.size();
        upc upcVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((spc) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                upc upcVar3 = (upc) obj4;
                if (!upcVar3.b && C0(upcVar3.m) && (upcVar2 == null || (i = upcVar3.i * upcVar3.j) > (i2 = upcVar2.i * upcVar2.j) || (i == i2 && upcVar3.l < upcVar2.l))) {
                    upcVar2 = upcVar3;
                }
            }
        }
        if (upcVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((spc) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    upc upcVar4 = (upc) obj6;
                    if (upcVar2 == null || upcVar2.i * upcVar2.j > upcVar4.i * upcVar4.j || upcVar4.l < upcVar2.l) {
                        upcVar2 = upcVar4;
                    }
                }
            }
        }
        return upcVar2;
    }

    public static upc b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((spc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                upc upcVar = (upc) obj2;
                if (upcVar.b()) {
                    return upcVar;
                }
            }
        }
        int size3 = arrayList.size();
        upc upcVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((spc) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                upc upcVar3 = (upc) obj4;
                if (!upcVar3.b && (upcVar2 == null || upcVar2.i * upcVar2.j > upcVar3.i * upcVar3.j || upcVar3.l < upcVar2.l)) {
                    if (upcVar3.i <= 900 && upcVar3.j <= 900) {
                        upcVar2 = upcVar3;
                    }
                }
            }
        }
        if (upcVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((spc) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    upc upcVar4 = (upc) obj6;
                    if (upcVar2 == null || upcVar2.i * upcVar2.j > upcVar4.i * upcVar4.j || upcVar4.l < upcVar2.l) {
                        upcVar2 = upcVar4;
                    }
                }
            }
        }
        return upcVar2;
    }

    public static void m0(bb7 bb7Var, boolean z) {
        if (bb7Var == null) {
            return;
        }
        a.b.getSharedPreferences("media_saved_pos", 0).edit().putBoolean(bb7.B0(bb7Var.k) + "_" + bb7Var.f1() + "loop", z).apply();
    }

    public static void n0(spc spcVar, bb7 bb7Var) {
        if (bb7Var == null) {
            return;
        }
        long B0 = bb7.B0(bb7Var.k);
        int f1 = bb7Var.f1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (spcVar == null) {
            edit.remove(B0 + "_" + f1 + "q2");
        } else {
            String str = B0 + "_" + f1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(spcVar.b);
            sb.append("x");
            sb.append(spcVar.c);
            sb.append(spcVar.a ? "s" : "");
            edit.putString(str, sb.toString());
        }
        edit.apply();
    }

    public final void A0(float f) {
        r94 r94Var = this.d;
        if (r94Var != null) {
            r94Var.R(f);
        }
        r94 r94Var2 = this.e;
        if (r94Var2 != null) {
            r94Var2.R(f);
        }
    }

    public final void B0(ur3 ur3Var) {
        this.b = ur3Var;
        r94 r94Var = this.d;
        if (ur3Var != null) {
            r94Var.s0 = new wg2(ur3Var, (byte) 7);
        } else {
            r94Var.s0 = null;
        }
    }

    @Override // wo8
    public final void F(d94 d94Var) {
        bm.f3(new flc(this, d94Var, (byte) 11));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r7.b0 != 0.0f) goto L16;
     */
    @Override // wo8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(int i, boolean z) {
        r94 r94Var = this.d;
        if (r94Var != null) {
            boolean s = r94Var.s();
            int h = this.d.h();
            if (this.N != s || this.M != h) {
                this.K.onStateChanged(s, h);
                this.N = s;
                this.M = h;
            }
        }
        if (z && i == 3) {
            r94 r94Var2 = this.d;
            if (r94Var2 != null) {
                r94Var2.y1();
            }
            if (this.Y) {
                sv7.e().k(sv7.M4, this);
            }
        }
        if (!this.H && i == 3) {
            this.H = true;
            if (this.I && this.J) {
                g0();
            }
        }
        if (i != 3) {
            this.c0.removeCallbacksAndMessages(null);
            ppc ppcVar = this.L;
            if (ppcVar != null) {
                ppcVar.v(false, null);
            }
        }
    }

    public final void I() {
        int i;
        int i2;
        HashMap hashMap = new HashMap();
        hashMap.put(dp8.c.a, 144179200);
        lg0 lg0Var = new lg0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        af3.a(i2, 0, "bufferForPlaybackMs", "0");
        af3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        af3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        af3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        af3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        af3.a(0, 0, "backBufferDurationMs", "0");
        af3 af3Var = new af3(lg0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        byte b = 2;
        if (this.d == null) {
            kf3 qpcVar = this.L != null ? new qpc(this, a.b) : new kf3(a.b);
            qpcVar.c = true;
            e94 e94Var = new e94(a.b);
            m7f.p(!e94Var.A);
            e94Var.c = new df3(qpcVar, (byte) 3);
            hg3 hg3Var = this.f;
            m7f.p(!e94Var.A);
            hg3Var.getClass();
            e94Var.e = new df3(hg3Var, b);
            e94Var.b(af3Var);
            m7f.p(!e94Var.A);
            e94Var.C = false;
            r94 a = e94Var.a();
            this.d = a;
            a.i0(new y00(3, 0, 1, 1, false, 0, true), false);
            zc3 zc3Var = this.d.s;
            zc3Var.getClass();
            zc3Var.f.a(this);
            this.d.m.a(this);
            this.d.t0.add(this);
            TextureView textureView = this.n;
            if (textureView != null) {
                this.d.s1(textureView);
            } else {
                Surface surface = this.s;
                if (surface != null) {
                    this.d.r1(surface);
                } else {
                    SurfaceView surfaceView = this.r;
                    if (surfaceView != null) {
                        r94 r94Var = this.d;
                        r94Var.y1();
                        r94Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            this.d.n0(this.X ? 2 : 0);
        }
        if (this.y && this.e == null) {
            e94 e94Var2 = new e94(a.b);
            hg3 hg3Var2 = this.f;
            m7f.p(!e94Var2.A);
            hg3Var2.getClass();
            e94Var2.e = new df3(hg3Var2, b);
            e94Var2.b(af3Var);
            m7f.p(!e94Var2.A);
            e94Var2.C = false;
            r94 a2 = e94Var2.a();
            this.e = a2;
            a2.i0(new y00(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new j40(this, (byte) 4));
            this.e.V(this.x);
        }
    }

    public final long N() {
        r94 r94Var = this.d;
        if (r94Var != null) {
            return this.w ? r94Var.b0() : r94Var.getDuration();
        }
        return 0L;
    }

    public final ak2 Q(String str, String str2, String str3) {
        if (this.O == null) {
            if (this.S == null) {
                return null;
            }
            String concat = "/mtproto_".concat(str);
            String queryParameter = this.S.getQueryParameter("mime");
            yj2 yj2Var = new yj2(TextUtils.isEmpty(queryParameter) ? "video/mp4" : queryParameter, this.S, concat);
            yj2Var.e = str2;
            yj2Var.f = str3;
            return new ak2(new zj2(yj2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.O;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((spc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                upc upcVar = (upc) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(upcVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = upcVar.g;
                String str4 = document != null ? document.mime_type : null;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                yj2 yj2Var2 = new yj2(str4, upcVar.d, sb2);
                yj2Var2.e = str2;
                yj2Var2.f = str3;
                int i4 = upcVar.i;
                int i5 = upcVar.j;
                yj2Var2.a = i4;
                yj2Var2.b = i5;
                arrayList.add(new zj2(yj2Var2));
                size = i3;
            }
        }
        ak2 ak2Var = new ak2();
        ak2Var.a = arrayList;
        return ak2Var;
    }

    public final TLRPC.Document R() {
        ArrayList arrayList;
        upc upcVar;
        TLRPC.Document document;
        r94 r94Var = this.d;
        if (r94Var == null) {
            return null;
        }
        if (!this.g0 && (upcVar = this.Q) != null && (document = upcVar.g) != null) {
            return document;
        }
        r94Var.y1();
        is4 is4Var = r94Var.S;
        long j = is4Var == null ? 0L : is4Var.p;
        if (j == 0 && this.g0) {
            j = this.h0;
        }
        if (j == 0 || (arrayList = this.O) == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((spc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                upc upcVar2 = (upc) obj2;
                if (upcVar2.c == j) {
                    return upcVar2.g;
                }
            }
        }
        return null;
    }

    public final long S() {
        long j = this.j0;
        if (j != -9223372036854775807L) {
            return j;
        }
        r94 r94Var = this.d;
        if (r94Var != null) {
            return r94Var.n();
        }
        return 0L;
    }

    public final int T() {
        if (this.f0 == -1) {
            try {
                if (this.e0) {
                    for (int i = 0; i < Y(); i++) {
                        if (Z(i).a) {
                            return i;
                        }
                    }
                }
                if (this.d != null) {
                    TLRPC.Document R = this.g0 ? R() : null;
                    if (R != null) {
                        for (int i2 = 0; i2 < Y(); i2++) {
                            ArrayList arrayList = Z(i2).d;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((upc) obj).c == R.id) {
                                    return i2;
                                }
                            }
                        }
                    }
                    r94 r94Var = this.d;
                    r94Var.y1();
                    is4 is4Var = r94Var.S;
                    if (is4Var != null) {
                        for (int i4 = 0; i4 < Y(); i4++) {
                            spc Z = Z(i4);
                            if (!Z.a && is4Var.A == Z.b && is4Var.B == Z.c && is4Var.k == ((int) Math.floor(((upc) Z.d.get(0)).l * 8.0d))) {
                                return i4;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                cg4.g(e, true);
                return -1;
            }
        }
        return this.f0;
    }

    public final long U() {
        long j = this.i0;
        if (j != -9223372036854775807L) {
            return j;
        }
        r94 r94Var = this.d;
        if (r94Var != null) {
            return r94Var.getDuration();
        }
        return 0L;
    }

    public final fib V(fib fibVar) {
        if (fibVar == null) {
            fibVar = new fib();
        }
        try {
            r94 r94Var = this.d;
            r94Var.y1();
            MediaFormat mediaFormat = ((kt6) r94Var.g[0]).e0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    fibVar.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    fibVar.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return fibVar;
    }

    public final spc W(Boolean bool) {
        spc spcVar = null;
        for (int i = 0; i < Y(); i++) {
            spc Z = Z(i);
            if (Z.a == bool.booleanValue() && (spcVar == null || spcVar.b * spcVar.c < Z.b * Z.c)) {
                spcVar = Z;
            }
        }
        return spcVar;
    }

    public final int Y() {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final spc Z(int i) {
        ArrayList arrayList = this.O;
        return arrayList == null ? W(Boolean.FALSE) : (i < 0 || i >= arrayList.size()) ? W(Boolean.FALSE) : (spc) this.O.get(i);
    }

    @Override // wo8
    public final void b(sqc sqcVar) {
        if (Objects.equals(sqcVar, sqc.d)) {
            return;
        }
        this.K.onVideoSizeChanged(sqcVar.a, sqcVar.b, 0, sqcVar.c);
    }

    public final boolean c0() {
        if (this.y && this.J) {
            return true;
        }
        r94 r94Var = this.d;
        return r94Var != null && r94Var.s();
    }

    public final Uri d0(ArrayList arrayList) {
        String str;
        StringBuilder sb = new StringBuilder("#EXTM3U\n#EXT-X-VERSION:6\n#EXT-X-INDEPENDENT-SEGMENTS\n\n");
        this.R = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList3 = ((spc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                upc upcVar = (upc) obj2;
                long j = upcVar.c;
                Uri uri = upcVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(upcVar.e, upcVar.f);
                if (upcVar.f != null) {
                    this.R.add(upcVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(upcVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(upcVar.i);
                    sb2.append("x");
                    sb2.append(upcVar.j);
                    String str2 = upcVar.m;
                    if (str2 != null) {
                        switch (str2) {
                            case "av1":
                            case "av01":
                                str = "video/av01";
                                break;
                            case "avc":
                            case "h264":
                                str = "video/avc";
                                break;
                            case "vp8":
                                str = "video/x-vnd.on2.vp8";
                                break;
                            case "vp9":
                                str = "video/x-vnd.on2.vp9";
                                break;
                            case "h265":
                            case "hevc":
                                str = "video/hevc";
                                break;
                            default:
                                str = "video/".concat(str2);
                                break;
                        }
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        dt8.A(",MIME=\"", str, "\"", sb2);
                    }
                    if (upcVar.b() && upcVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(upcVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(upcVar.a);
                    sb2.append("\"\n");
                    if (upcVar.c()) {
                        sb2.append(upcVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(upcVar.e);
                        sb2.append("\n\n");
                    }
                    arrayList2.add(sb2.toString());
                    z = true;
                }
            }
        }
        if (!z) {
            return null;
        }
        Collections.reverse(arrayList2);
        sb.append(TextUtils.join("", arrayList2));
        return Uri.parse("data:application/x-mpegurl;base64," + Base64.encodeToString(sb.toString().getBytes(), 2));
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != sv7.M4 || ((vpc) objArr[0]) == this || !c0() || this.E) {
            return;
        }
        f0();
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.media3.exoplayer.dash.DashMediaSource$Factory] */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.media3.exoplayer.hls.HlsMediaSource$Factory] */
    public final bi0 e0(long j, Uri uri, String str) {
        ez6 ez6Var;
        gz6 gz6Var;
        pu3 x;
        pu3 pu3Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        zy6 zy6Var = new zy6();
        cz6 cz6Var = new cz6();
        List list = Collections.EMPTY_LIST;
        xu5 xu5Var = zu5.b;
        ji9 ji9Var = ji9.e;
        ez6 ez6Var2 = new ez6();
        hz6 hz6Var = hz6.d;
        m7f.p(cz6Var.b == null || cz6Var.a != null);
        if (uri != null) {
            dz6 dz6Var = cz6Var.a != null ? new dz6(cz6Var) : null;
            ez6Var = ez6Var2;
            gz6Var = new gz6(uri, null, dz6Var, null, list, null, ji9Var, -9223372036854775807L);
        } else {
            ez6Var = ez6Var2;
            gz6Var = null;
        }
        lz6 lz6Var = new lz6("", new bz6(zy6Var), gz6Var, new fz6(ez6Var), tz6.M, hz6Var);
        if (j != 0) {
            m12 m12Var = new m12((Object) this, j, (byte) 15);
            y78 y78Var = new y78((Object) new zd3(), (byte) 21);
            Object obj = new Object();
            aif aifVar = new aif((byte) 17);
            lz6Var.b.getClass();
            lz6Var.b.getClass();
            dz6 dz6Var2 = lz6Var.b.c;
            if (dz6Var2 == null) {
                pu3Var = pu3.u;
            } else {
                synchronized (obj) {
                    x = !dz6Var2.equals(null) ? w37.x(dz6Var2) : null;
                    x.getClass();
                }
                pu3Var = x;
            }
            return new k59(lz6Var, m12Var, y78Var, pu3Var, aifVar, TLObject.FLAG_20, null);
        }
        str.getClass();
        if (str.equals("hls")) {
            HlsMediaSource$Factory hlsMediaSource$Factory = this.a0;
            HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
            if (hlsMediaSource$Factory == null) {
                ?? r1 = new z57(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.hls.HlsMediaSource$Factory
                    public final yi9 a;
                    public ee3 b;
                    public wtf c;
                    public final aff f;
                    public final aif j;
                    public final w37 i = new w37();
                    public final yc3 g = ie3.N;
                    public final in7 h = new in7((byte) 17);
                    public final boolean l = true;
                    public final long m = -9223372036854775807L;
                    public final boolean k = true;
                    public byte e = 3;
                    public boolean d = true;

                    {
                        this.a = new yi9(extendedDefaultDataSourceFactory);
                        byte b = 17;
                        this.f = new aff(b);
                        this.j = new aif(b);
                    }

                    @Override // z57
                    public final z57 a() {
                        this.d = true;
                        return this;
                    }

                    @Override // z57
                    public final z57 b() {
                        this.e = (byte) 3;
                        return this;
                    }

                    @Override // z57
                    public final z57 c(wtf wtfVar) {
                        this.c = wtfVar;
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v3, types: [vj2] */
                    @Override // z57
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public final qn5 d(lz6 lz6Var2) {
                        lz6Var2.b.getClass();
                        ee3 ee3Var = this.b;
                        if (ee3Var == null) {
                            ee3Var = new ee3();
                            ee3Var.c = new wtf((byte) 17);
                            ee3Var.b = (byte) 3;
                            this.b = ee3Var;
                        }
                        ee3 ee3Var2 = ee3Var;
                        wtf wtfVar = this.c;
                        if (wtfVar != null) {
                            ee3Var2.c = wtfVar;
                        }
                        ee3Var2.a = this.d;
                        ee3Var2.b = this.e;
                        List list2 = lz6Var2.b.e;
                        boolean isEmpty = list2.isEmpty();
                        aff affVar = this.f;
                        if (!isEmpty) {
                            affVar = new vj2((Object) affVar, (Object) list2, (byte) 28);
                        }
                        pu3 G = this.i.G(lz6Var2);
                        this.g.getClass();
                        yi9 yi9Var = this.a;
                        aif aifVar2 = this.j;
                        return new qn5(lz6Var2, yi9Var, ee3Var2, this.h, G, aifVar2, new ie3(yi9Var, aifVar2, affVar), this.m, this.k, this.l ? 1 : 0);
                    }
                };
                this.a0 = r1;
                hlsMediaSource$Factory2 = r1;
            }
            return hlsMediaSource$Factory2.d(lz6Var);
        }
        if (!str.equals("dash")) {
            j59 j59Var = this.b0;
            if (j59Var == null) {
                j59Var = new j59(extendedDefaultDataSourceFactory, new zd3());
                this.b0 = j59Var;
            }
            return j59Var.d(lz6Var);
        }
        DashMediaSource$Factory dashMediaSource$Factory = this.Z;
        DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
        if (dashMediaSource$Factory == null) {
            ?? r12 = new z57(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.dash.DashMediaSource$Factory
                public final vj2 a;
                public final aa3 b;
                public final w37 c;
                public final in7 d;
                public final aif e;
                public final short f;
                public final int g;

                {
                    vj2 vj2Var = new vj2(extendedDefaultDataSourceFactory);
                    this.a = vj2Var;
                    this.b = extendedDefaultDataSourceFactory;
                    this.c = new w37();
                    this.e = new aif((byte) 17);
                    this.f = (short) 30000;
                    this.g = 5000000;
                    this.d = new in7((byte) 17);
                    ((w41) vj2Var.c).b = true;
                }

                @Override // z57
                public final z57 a() {
                    ((w41) this.a.c).b = true;
                    return this;
                }

                @Override // z57
                public final z57 b() {
                    Object obj2 = this.a.c;
                    return this;
                }

                @Override // z57
                public final z57 c(wtf wtfVar) {
                    ((w41) this.a.c).c = wtfVar;
                    return this;
                }

                @Override // z57
                public final bi0 d(lz6 lz6Var2) {
                    x68 x68Var;
                    lz6Var2.b.getClass();
                    x68 w83Var = new w83();
                    List list2 = lz6Var2.b.e;
                    if (list2.isEmpty()) {
                        x68Var = w83Var;
                    } else {
                        x68Var = new v37(w83Var, list2, false, (byte) 26);
                    }
                    return new d93(lz6Var2, this.b, x68Var, this.a, this.d, this.c.G(lz6Var2), this.e, this.f, this.g);
                }
            };
            this.Z = r12;
            dashMediaSource$Factory2 = r12;
        }
        return dashMediaSource$Factory2.d(lz6Var);
    }

    public void f0() {
        this.J = false;
        r94 r94Var = this.d;
        if (r94Var != null) {
            r94Var.V(false);
        }
        r94 r94Var2 = this.e;
        if (r94Var2 != null) {
            r94Var2.V(false);
        }
        if (this.L != null) {
            this.c0.removeCallbacksAndMessages(null);
            this.L.v(false, null);
        }
    }

    public void g0() {
        this.J = true;
        if (!this.y || (this.I && this.H)) {
            r94 r94Var = this.d;
            if (r94Var != null) {
                r94Var.V(true);
            }
            r94 r94Var2 = this.e;
            if (r94Var2 != null) {
                r94Var2.V(true);
                return;
            }
            return;
        }
        r94 r94Var3 = this.d;
        if (r94Var3 != null) {
            r94Var3.V(false);
        }
        r94 r94Var4 = this.e;
        if (r94Var4 != null) {
            r94Var4.V(false);
        }
    }

    public final void h0(long j, Uri uri, String str) {
        this.O = null;
        this.P = null;
        this.Q = null;
        this.h0 = 0L;
        this.S = uri;
        this.U = str;
        this.T = null;
        this.V = null;
        boolean z = false;
        this.W = false;
        this.e0 = false;
        this.g0 = false;
        this.H = false;
        this.y = false;
        this.G = uri;
        String scheme = uri != null ? uri.getScheme() : null;
        if (scheme != null && !scheme.startsWith("file")) {
            z = true;
        }
        this.w = z;
        I();
        this.d.n1(e0(j, uri, str), true);
        this.d.a();
    }

    public final void i0(Uri uri, String str) {
        h0(0L, uri, str);
    }

    public final void j0(ArrayList arrayList, spc spcVar) {
        ArrayList arrayList2;
        this.O = arrayList;
        this.P = spcVar;
        this.Q = null;
        this.h0 = 0L;
        this.S = null;
        this.U = "hls";
        this.T = null;
        this.V = null;
        this.W = false;
        this.e0 = false;
        this.H = false;
        this.y = false;
        this.G = null;
        this.w = true;
        I();
        this.g0 = false;
        this.f0 = (spcVar == null || (arrayList2 = this.O) == null) ? -1 : arrayList2.indexOf(spcVar);
        v0(true, spcVar);
        if (this.e0) {
            this.f0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        yo6 yo6Var = null;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.h0 = 0L;
        this.S = uri;
        this.T = uri2;
        this.U = str;
        this.V = str2;
        this.W = true;
        this.g0 = false;
        this.y = true;
        this.I = false;
        this.H = false;
        I();
        yo6 yo6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            yo6 yo6Var3 = new yo6(e0(0L, uri3, str3));
            if (i == 0) {
                yo6Var = yo6Var3;
            } else {
                yo6Var2 = yo6Var3;
            }
        }
        this.d.n1(yo6Var, true);
        this.d.a();
        this.e.n1(yo6Var2, true);
        this.e.a();
        n0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        n0.remove(Integer.valueOf(this.a));
        r94 r94Var = this.d;
        if (r94Var != null) {
            r94Var.g1();
            this.d = null;
        }
        r94 r94Var2 = this.e;
        if (r94Var2 != null) {
            r94Var2.g1();
            this.e = null;
        }
        if (this.Y) {
            sv7.e().n(this, sv7.M4);
        }
    }

    @Override // wo8
    public final void m(kcc kccVar) {
        pi8 pi8Var = this.k0;
        if (pi8Var != null) {
            bm.f3(pi8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override // pk
    public final void onRenderedFirstFrame(ok okVar) {
        this.j0 = -9223372036854775807L;
        this.i0 = -9223372036854775807L;
        tpc tpcVar = this.K;
        if (tpcVar != null) {
            tpcVar.onRenderedFirstFrame(okVar);
        }
    }

    @Override // pk
    public final void onSeekStarted(ok okVar) {
        tpc tpcVar = this.K;
        if (tpcVar != null) {
            tpcVar.onSeekStarted(okVar);
        }
    }

    public final void p0(long j, boolean z) {
        r94 r94Var = this.d;
        if (r94Var != null) {
            r94Var.p1(z ? z7a.d : z7a.c);
            this.d.k1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        if (this.d != null) {
            if (runnable != null) {
                this.l0.add(runnable);
            }
            this.d.p1(z ? z7a.d : z7a.c);
            this.d.k1(j);
        }
    }

    public final void r0(boolean z) {
        if (this.X != z) {
            this.X = z;
            r94 r94Var = this.d;
            if (r94Var != null) {
                r94Var.n0(z ? 2 : 0);
            }
        }
    }

    public final void s0(boolean z) {
        r94 r94Var = this.d;
        if (r94Var != null) {
            r94Var.R(z ? 0.0f : 1.0f);
        }
        r94 r94Var2 = this.e;
        if (r94Var2 != null) {
            r94Var2.R(z ? 0.0f : 1.0f);
        }
    }

    public void t0(boolean z) {
        this.J = z;
        if (z && this.y && (!this.I || !this.H)) {
            r94 r94Var = this.d;
            if (r94Var != null) {
                r94Var.V(false);
            }
            r94 r94Var2 = this.e;
            if (r94Var2 != null) {
                r94Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        r94 r94Var3 = this.d;
        if (r94Var3 != null) {
            r94Var3.V(z);
        }
        r94 r94Var4 = this.e;
        if (r94Var4 != null) {
            r94Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            r94 r94Var = this.d;
            if (r94Var != null) {
                r94Var.b(new jo8(f, f > 1.0f ? 0.98f : 1.0f));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(boolean z, spc spcVar) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        int i3;
        hcc hccVar;
        int i4;
        spc spcVar2;
        r94 r94Var = this.d;
        if (r94Var != null) {
            boolean k = r94Var.k();
            long n = this.d.n();
            if (!z) {
                this.j0 = n;
                this.i0 = this.d.getDuration();
            }
            this.P = spcVar;
            hg3 hg3Var = this.f;
            int i5 = 0;
            if (spcVar == null) {
                Uri d0 = d0(this.O);
                int i6 = 0;
                while (true) {
                    if (i6 >= Y()) {
                        spcVar2 = null;
                        break;
                    }
                    spcVar2 = Z(i6);
                    if (spcVar2.a) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (spcVar2 != null) {
                    ArrayList arrayList = spcVar2.d;
                    if (arrayList.size() == 1 && ((upc) arrayList.get(0)).b()) {
                        this.g0 = false;
                        this.e0 = true;
                        this.P = spcVar2;
                        r94 r94Var2 = this.d;
                        upc a = spcVar2.a();
                        this.Q = a;
                        r94Var2.n1(e0(0L, a.d, "other"), false);
                        i5 = 1;
                        z2 = k;
                    }
                }
                if (d0 != null) {
                    this.e0 = false;
                    cg3 cg3Var = hg3Var.f;
                    cg3Var.getClass();
                    bg3 bg3Var = new bg3(cg3Var);
                    bg3Var.c();
                    hg3Var.m(new cg3(bg3Var));
                    if (!this.g0) {
                        this.g0 = true;
                        this.Q = null;
                        this.h0 = 0L;
                        this.d.n1(e0(0L, d0, "hls"), false);
                    }
                    z2 = k;
                } else {
                    spc W = W(Boolean.TRUE);
                    if (W == null) {
                        W = W(Boolean.FALSE);
                    }
                    if (W == null || W.d.isEmpty()) {
                        return;
                    }
                    this.g0 = false;
                    this.P = W;
                    this.e0 = W.a;
                    r94 r94Var3 = this.d;
                    upc a2 = W.a();
                    this.Q = a2;
                    r94Var3.n1(e0(0L, a2.d, "other"), false);
                }
                i5 = 1;
                z2 = k;
            } else {
                ArrayList arrayList2 = spcVar.d;
                this.e0 = false;
                if (arrayList2.isEmpty()) {
                    return;
                }
                Uri d02 = arrayList2.size() > 1 ? d0(this.O) : null;
                if (d02 == null || arrayList2.size() == 1 || hg3Var.c == null) {
                    z2 = k;
                    this.g0 = false;
                    r94 r94Var4 = this.d;
                    upc a3 = spcVar.a();
                    this.Q = a3;
                    r94Var4.n1(e0(0L, a3.d, "other"), false);
                    i5 = 1;
                } else {
                    if (this.g0) {
                        i = 0;
                    } else {
                        this.g0 = true;
                        this.Q = null;
                        this.h0 = 0L;
                        this.d.n1(e0(0L, d02, "hls"), false);
                        i = 1;
                    }
                    cg3 cg3Var2 = hg3Var.f;
                    cg3Var2.getClass();
                    bg3 bg3Var2 = new bg3(cg3Var2);
                    bg3Var2.c();
                    int size = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size) {
                        int i8 = i7 + 1;
                        upc upcVar = (upc) arrayList2.get(i7);
                        try {
                            int indexOf = this.R.indexOf(upcVar);
                            ry4 ry4Var = hg3Var.c;
                            int i9 = i5;
                            while (i9 < ry4Var.a) {
                                ccc cccVar = ((ccc[]) ry4Var.c)[i9];
                                z3 = k;
                                int i10 = 0;
                                while (i10 < cccVar.a) {
                                    try {
                                        bcc a4 = cccVar.a(i10);
                                        i2 = i;
                                        i3 = size;
                                        int i11 = 0;
                                        while (i11 < a4.a) {
                                            try {
                                                is4 is4Var = a4.d[i11];
                                                int i12 = i9;
                                                try {
                                                    i4 = Integer.parseInt(is4Var.a);
                                                } catch (Exception unused) {
                                                    i4 = -1;
                                                }
                                                if (i4 >= 0 && indexOf == i4) {
                                                    hccVar = new hcc(a4, i11);
                                                    break;
                                                }
                                                int i13 = indexOf;
                                                if (is4Var.A == upcVar.i && is4Var.B == upcVar.j) {
                                                    hccVar = new hcc(a4, i11);
                                                    break;
                                                } else {
                                                    i11++;
                                                    i9 = i12;
                                                    indexOf = i13;
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                cg4.g(e, true);
                                                hccVar = null;
                                                if (hccVar != null) {
                                                }
                                                i = i2;
                                                i7 = i8;
                                                k = z3;
                                                size = i3;
                                                i5 = 0;
                                            }
                                        }
                                        i10++;
                                        i = i2;
                                        size = i3;
                                    } catch (Exception e2) {
                                        e = e2;
                                        i2 = i;
                                        i3 = size;
                                        cg4.g(e, true);
                                        hccVar = null;
                                        if (hccVar != null) {
                                        }
                                        i = i2;
                                        i7 = i8;
                                        k = z3;
                                        size = i3;
                                        i5 = 0;
                                    }
                                }
                                i9++;
                                k = z3;
                            }
                            z3 = k;
                            i2 = i;
                            i3 = size;
                        } catch (Exception e3) {
                            e = e3;
                            z3 = k;
                        }
                        hccVar = null;
                        if (hccVar != null) {
                            bg3Var2.H.put(hccVar.a, hccVar);
                        }
                        i = i2;
                        i7 = i8;
                        k = z3;
                        size = i3;
                        i5 = 0;
                    }
                    z2 = k;
                    hg3Var.m(new cg3(bg3Var2));
                    i5 = i;
                }
            }
            if (i5 != 0) {
                this.d.a();
                if (!z) {
                    this.d.k1(n);
                    if (z2) {
                        this.d.V(true);
                    }
                }
                pi8 pi8Var = this.k0;
                if (pi8Var != null) {
                    bm.f3(pi8Var);
                }
                n0.add(Integer.valueOf(this.a));
            }
        }
    }

    @Override // pk
    public final void w(ok okVar, pz6 pz6Var) {
        is4 is4Var;
        int i = pz6Var.b;
        if ((i == 0 || i == 2) && (is4Var = pz6Var.c) != null) {
            long j = is4Var.p;
            if (j == 0 || j == this.h0) {
                return;
            }
            this.h0 = j;
            pi8 pi8Var = this.k0;
            if (pi8Var != null) {
                bm.f3(pi8Var);
            }
        }
    }

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        r94 r94Var = this.d;
        if (r94Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            r94Var.i0(new y00(i5, 0, i4, 1, false, 0, true), false);
        }
        r94 r94Var2 = this.e;
        if (r94Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            r94Var2.i0(new y00(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            r94 r94Var = this.d;
            if (r94Var == null) {
                return;
            }
            r94Var.r1(surface);
        }
    }

    @Override // pk
    public final void y(ok okVar, int i) {
        if (i == 1) {
            tpc tpcVar = this.K;
            if (tpcVar != null) {
                tpcVar.onSeekFinished(okVar);
            }
            ArrayList arrayList = this.l0;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((Runnable) obj).run();
            }
            arrayList.clear();
        }
    }

    public final void y0(SurfaceView surfaceView) {
        if (this.r != surfaceView) {
            this.r = surfaceView;
            r94 r94Var = this.d;
            if (r94Var == null) {
                return;
            }
            r94Var.y1();
            r94Var.Q(surfaceView == null ? null : surfaceView.getHolder());
        }
    }

    @Override // wo8
    public final void z(ncc nccVar) {
        pi8 pi8Var = this.k0;
        if (pi8Var != null) {
            bm.f3(pi8Var);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            r94 r94Var = this.d;
            if (r94Var == null) {
                return;
            }
            r94Var.s1(textureView);
        }
    }

    @Override // wo8
    public void onRenderedFirstFrame() {
        this.K.onRenderedFirstFrame();
    }

    @Override // wo8
    public final void B(tz6 tz6Var) {
    }

    @Override // wo8
    public final void C(tz6 tz6Var) {
    }

    @Override // wo8
    public final void E(d94 d94Var) {
    }

    @Override // wo8
    public final void G(ji9 ji9Var) {
    }

    @Override // wo8
    public final void J(jo8 jo8Var) {
    }

    @Override // wo8
    public final void K(uo8 uo8Var) {
    }

    @Override // wo8
    public final void L(lm7 lm7Var) {
    }

    @Override // wo8
    public final void P(boolean z) {
    }

    @Override // pk
    public final void a(pz6 pz6Var) {
    }

    @Override // wo8
    public final void c(int i) {
    }

    @Override // wo8
    public final void d(vo8 vo8Var) {
    }

    @Override // wo8
    public final void e(int i) {
    }

    @Override // wo8
    public final void f(boolean z) {
    }

    @Override // wo8
    public final void g(int i) {
    }

    @Override // wo8
    public final void h(int i) {
    }

    @Override // pk
    public final void i(kc3 kc3Var) {
    }

    @Override // wo8
    public final void j(boolean z) {
    }

    @Override // wo8
    public final void l(y00 y00Var) {
    }

    @Override // wo8
    public final void o(boolean z) {
    }

    @Override // wo8
    public final void q(float f) {
    }

    @Override // pk
    public final void s(sqc sqcVar) {
    }

    @Override // wo8
    public final void t(int i) {
    }

    @Override // pk
    public final void u(d94 d94Var) {
    }

    @Override // wo8
    public final void v(boolean z) {
    }

    @Override // wo8
    public final void x(i73 i73Var) {
    }

    @Override // wo8
    public final void D(j2c j2cVar, int i) {
    }

    @Override // wo8
    public final void M(int i, int i2) {
    }

    @Override // pk
    public final void k(r94 r94Var, v37 v37Var) {
    }

    @Override // wo8
    public final void p(int i, boolean z) {
    }

    @Override // wo8
    public final void r(int i, lz6 lz6Var) {
    }

    @Override // wo8
    public final void A(int i, xo8 xo8Var, xo8 xo8Var2) {
    }

    @Override // pk
    public final void n(ok okVar, int i, long j) {
    }

    public vpc() {
        this(true, false);
    }
}
