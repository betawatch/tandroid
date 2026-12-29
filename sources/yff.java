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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class yff implements fq8, cff, bl, ax7 {
    public static int s0;
    public static final HashSet t0 = new HashSet();
    public static HashMap u0;
    public boolean H;
    public boolean I;
    public Uri J;
    public boolean K;
    public boolean L;
    public boolean M;
    public wff N;
    public sff O;
    public d59 P;
    public int Q;
    public boolean R;
    public ArrayList S;
    public vff T;
    public xff U;
    public ArrayList V;
    public Uri W;
    public Uri X;
    public String Y;
    public String Z;
    public final int a;
    public boolean a0;
    public ks3 b;
    public boolean b0;
    public boolean c;
    public final boolean c0;
    public fa4 d;
    public DashMediaSource$Factory d0;
    public fa4 e;
    public HlsMediaSource$Factory e0;
    public final hg3 f;
    public m69 f0;
    public final Handler g0;
    public final ExtendedDefaultDataSourceFactory h;
    public final boolean h0;
    public List i0;
    public wta j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public TextureView n;
    public long n0;
    public long o0;
    public long p0;
    public pk8 q0;
    public SurfaceView r;
    public final ArrayList r0;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public yff(boolean z, boolean z2) {
        int i = s0;
        s0 = i + 1;
        this.a = i;
        this.g0 = new Handler(Looper.getMainLooper());
        this.k0 = false;
        this.l0 = -1;
        this.o0 = -9223372036854775807L;
        this.p0 = -9223372036854775807L;
        this.r0 = new ArrayList();
        this.h0 = z2;
        this.h = new ExtendedDefaultDataSourceFactory(a.b, "Mozilla/5.0 (X11; Linux x86_64; rv:10.0) Gecko/20150101 Firefox/47.0 (Chrome)");
        hg3 hg3Var = new hg3(a.b, new wki((byte) 13));
        this.f = hg3Var;
        if (z2) {
            cg3 cg3Var = hg3Var.f;
            cg3Var.getClass();
            bg3 bg3Var = new bg3(cg3Var);
            bg3Var.I.add(1);
            hg3Var.m(new cg3(bg3Var));
        }
        this.Q = 1;
        this.c0 = z;
        if (z) {
            ex7.e().a(this, ex7.Q4);
        }
    }

    public static boolean D0(String str) {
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
                        ug4.g(e, true);
                        return false;
                    }
            }
        }
        if (concat != null) {
            HashMap hashMap = u0;
            if (hashMap == null) {
                hashMap = new HashMap();
                u0 = hashMap;
            }
            Boolean bool = (Boolean) hashMap.get(concat);
            if (bool != null) {
                return bool.booleanValue();
            }
            if (!mk7.g1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && yu6.i(codecInfoAt, concat)) {
                        for (String str2 : codecInfoAt.getSupportedTypes()) {
                            if (str2.equalsIgnoreCase(concat)) {
                                u0.put(concat, Boolean.TRUE);
                                return true;
                            }
                        }
                    }
                }
                u0.put(concat, Boolean.FALSE);
                return false;
            }
        }
        return false;
    }

    public static xff O(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((vff) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                xff xffVar = (xff) obj2;
                if (xffVar.b()) {
                    return xffVar;
                }
            }
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        vff vffVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!mk7.w1(i).r4.k3.f && arrayList != null) {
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
                    ug4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    xff d = xff.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            xff xffVar = (xff) arrayList3.get(i5);
            String str2 = xffVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(xffVar.m) && !"hevc".equals(xffVar.m) && !"h265".equals(xffVar.m) && !"vp9".equals(xffVar.m)) || D0(xffVar.m))) {
                arrayList4.add(xffVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((xff) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            xff xffVar2 = (xff) obj;
            if (xffVar2.b) {
                arrayList6.add(new vff(xffVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size2) {
                        vffVar = null;
                        break;
                    }
                    Object obj2 = arrayList6.get(i8);
                    i8++;
                    vffVar = (vff) obj2;
                    if (!vffVar.a && vffVar.b == xffVar2.i && vffVar.c == xffVar2.j) {
                        break;
                    }
                }
                if (vffVar == null || apa.N0) {
                    arrayList6.add(new vff(xffVar2));
                } else {
                    vffVar.d.add(xffVar2);
                }
            }
        }
        return arrayList6;
    }

    public static xff a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((vff) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                xff xffVar = (xff) obj2;
                if (xffVar.b && xffVar.b()) {
                    return xffVar;
                }
            }
        }
        int size3 = arrayList.size();
        xff xffVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((vff) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                xff xffVar3 = (xff) obj4;
                if (!xffVar3.b && D0(xffVar3.m) && (xffVar2 == null || (i = xffVar3.i * xffVar3.j) > (i2 = xffVar2.i * xffVar2.j) || (i == i2 && xffVar3.l < xffVar2.l))) {
                    xffVar2 = xffVar3;
                }
            }
        }
        if (xffVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((vff) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    xff xffVar4 = (xff) obj6;
                    if (xffVar2 == null || xffVar2.i * xffVar2.j > xffVar4.i * xffVar4.j || xffVar4.l < xffVar2.l) {
                        xffVar2 = xffVar4;
                    }
                }
            }
        }
        return xffVar2;
    }

    public static xff b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((vff) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                xff xffVar = (xff) obj2;
                if (xffVar.b()) {
                    return xffVar;
                }
            }
        }
        int size3 = arrayList.size();
        xff xffVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((vff) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                xff xffVar3 = (xff) obj4;
                if (!xffVar3.b && (xffVar2 == null || xffVar2.i * xffVar2.j > xffVar3.i * xffVar3.j || xffVar3.l < xffVar2.l)) {
                    if (xffVar3.i <= 900 && xffVar3.j <= 900) {
                        xffVar2 = xffVar3;
                    }
                }
            }
        }
        if (xffVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((vff) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    xff xffVar4 = (xff) obj6;
                    if (xffVar2 == null || xffVar2.i * xffVar2.j > xffVar4.i * xffVar4.j || xffVar4.l < xffVar2.l) {
                        xffVar2 = xffVar4;
                    }
                }
            }
        }
        return xffVar2;
    }

    public static void m0(dc7 dc7Var, boolean z) {
        if (dc7Var == null) {
            return;
        }
        a.b.getSharedPreferences("media_saved_pos", 0).edit().putBoolean(dc7.E0(dc7Var.k) + "_" + dc7Var.j1() + "loop", z).apply();
    }

    public static void n0(vff vffVar, dc7 dc7Var) {
        if (dc7Var == null) {
            return;
        }
        long E0 = dc7.E0(dc7Var.k);
        int j1 = dc7Var.j1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (vffVar == null) {
            edit.remove(E0 + "_" + j1 + "q2");
        } else {
            String str = E0 + "_" + j1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(vffVar.b);
            sb.append("x");
            sb.append(vffVar.c);
            sb.append(vffVar.a ? "s" : "");
            edit.putString(str, sb.toString());
        }
        edit.apply();
    }

    @Override // fq8
    public final void A(l0f l0fVar) {
        pk8 pk8Var = this.q0;
        if (pk8Var != null) {
            nm.h3(pk8Var);
        }
    }

    public final void A0(List list) {
        this.i0 = list;
        if (this.j0 == null && list != null && !list.isEmpty()) {
            this.j0 = new wta();
        }
        fa4 fa4Var = this.d;
        if (fa4Var != null) {
            fa4Var.r1(list);
            wta wtaVar = this.j0;
            if (wtaVar != null) {
                this.d.s1(wtaVar);
            }
        }
    }

    public final void B0(float f) {
        fa4 fa4Var = this.d;
        if (fa4Var != null) {
            fa4Var.R(f);
        }
        fa4 fa4Var2 = this.e;
        if (fa4Var2 != null) {
            fa4Var2.R(f);
        }
    }

    public final void C0(ks3 ks3Var) {
        this.b = ks3Var;
        fa4 fa4Var = this.d;
        if (ks3Var != null) {
            fa4Var.s0 = new jg2(ks3Var, (byte) 6);
        } else {
            fa4Var.s0 = null;
        }
    }

    @Override // fq8
    public final void G(o94 o94Var) {
        nm.h3(new jaf(this, o94Var, (byte) 16));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r7.b0 != 0.0f) goto L16;
     */
    @Override // fq8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(int i, boolean z) {
        fa4 fa4Var = this.d;
        if (fa4Var != null) {
            boolean s = fa4Var.s();
            int h = this.d.h();
            if (this.R != s || this.Q != h) {
                this.N.onStateChanged(s, h);
                this.R = s;
                this.Q = h;
            }
        }
        if (z && i == 3) {
            fa4 fa4Var2 = this.d;
            if (fa4Var2 != null) {
                fa4Var2.B1();
            }
            if (this.c0) {
                ex7.e().k(ex7.Q4, this);
            }
        }
        if (!this.K && i == 3) {
            this.K = true;
            if (this.L && this.M) {
                g0();
            }
        }
        if (i != 3) {
            this.g0.removeCallbacksAndMessages(null);
            sff sffVar = this.O;
            if (sffVar != null) {
                sffVar.M0(false, null);
            }
        }
    }

    public final long J() {
        fa4 fa4Var = this.d;
        if (fa4Var != null) {
            return this.w ? fa4Var.b0() : fa4Var.getDuration();
        }
        return 0L;
    }

    public final lj2 Q(String str, String str2, String str3) {
        if (this.S == null) {
            if (this.W == null) {
                return null;
            }
            String concat = "/mtproto_".concat(str);
            String queryParameter = this.W.getQueryParameter("mime");
            jj2 jj2Var = new jj2(TextUtils.isEmpty(queryParameter) ? "video/mp4" : queryParameter, this.W, concat);
            jj2Var.e = str2;
            jj2Var.f = str3;
            return new lj2(new kj2(jj2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.S;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((vff) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                xff xffVar = (xff) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(xffVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = xffVar.g;
                String str4 = document != null ? document.mime_type : null;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                jj2 jj2Var2 = new jj2(str4, xffVar.d, sb2);
                jj2Var2.e = str2;
                jj2Var2.f = str3;
                int i4 = xffVar.i;
                int i5 = xffVar.j;
                jj2Var2.a = i4;
                jj2Var2.b = i5;
                arrayList.add(new kj2(jj2Var2));
                size = i3;
            }
        }
        return new lj2(arrayList);
    }

    public final TLRPC.Document R() {
        ArrayList arrayList;
        xff xffVar;
        TLRPC.Document document;
        fa4 fa4Var = this.d;
        if (fa4Var == null) {
            return null;
        }
        if (!this.m0 && (xffVar = this.U) != null && (document = xffVar.g) != null) {
            return document;
        }
        fa4Var.B1();
        et4 et4Var = fa4Var.S;
        long j = et4Var == null ? 0L : et4Var.p;
        if (j == 0 && this.m0) {
            j = this.n0;
        }
        if (j == 0 || (arrayList = this.S) == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((vff) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                xff xffVar2 = (xff) obj2;
                if (xffVar2.c == j) {
                    return xffVar2.g;
                }
            }
        }
        return null;
    }

    public final long S() {
        long j = this.p0;
        if (j != -9223372036854775807L) {
            return j;
        }
        fa4 fa4Var = this.d;
        if (fa4Var != null) {
            return fa4Var.k();
        }
        return 0L;
    }

    public final int T() {
        if (this.l0 == -1) {
            try {
                if (this.k0) {
                    for (int i = 0; i < Y(); i++) {
                        if (Z(i).a) {
                            return i;
                        }
                    }
                }
                if (this.d != null) {
                    TLRPC.Document R = this.m0 ? R() : null;
                    if (R != null) {
                        for (int i2 = 0; i2 < Y(); i2++) {
                            ArrayList arrayList = Z(i2).d;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((xff) obj).c == R.id) {
                                    return i2;
                                }
                            }
                        }
                    }
                    fa4 fa4Var = this.d;
                    fa4Var.B1();
                    et4 et4Var = fa4Var.S;
                    if (et4Var != null) {
                        for (int i4 = 0; i4 < Y(); i4++) {
                            vff Z = Z(i4);
                            if (!Z.a && et4Var.A == Z.b && et4Var.B == Z.c && et4Var.k == ((int) Math.floor(((xff) Z.d.get(0)).l * 8.0d))) {
                                return i4;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                ug4.g(e, true);
                return -1;
            }
        }
        return this.l0;
    }

    public final long U() {
        long j = this.o0;
        if (j != -9223372036854775807L) {
            return j;
        }
        fa4 fa4Var = this.d;
        if (fa4Var != null) {
            return fa4Var.getDuration();
        }
        return 0L;
    }

    public final eib V(eib eibVar) {
        if (eibVar == null) {
            eibVar = new eib();
        }
        try {
            fa4 fa4Var = this.d;
            fa4Var.B1();
            MediaFormat mediaFormat = ((su6) fa4Var.g[0]).h0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    eibVar.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    eibVar.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return eibVar;
    }

    public final vff W(Boolean bool) {
        vff vffVar = null;
        for (int i = 0; i < Y(); i++) {
            vff Z = Z(i);
            if (Z.a == bool.booleanValue() && (vffVar == null || vffVar.b * vffVar.c < Z.b * Z.c)) {
                vffVar = Z;
            }
        }
        return vffVar;
    }

    public final int Y() {
        ArrayList arrayList = this.S;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final vff Z(int i) {
        ArrayList arrayList = this.S;
        return arrayList == null ? W(Boolean.FALSE) : (i < 0 || i >= arrayList.size()) ? W(Boolean.FALSE) : (vff) this.S.get(i);
    }

    public final boolean c0() {
        if (this.y && this.M) {
            return true;
        }
        fa4 fa4Var = this.d;
        return fa4Var != null && fa4Var.s();
    }

    public final Uri d0(ArrayList arrayList) {
        String str;
        StringBuilder sb = new StringBuilder("#EXTM3U\n#EXT-X-VERSION:6\n#EXT-X-INDEPENDENT-SEGMENTS\n\n");
        this.V = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList3 = ((vff) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                xff xffVar = (xff) obj2;
                long j = xffVar.c;
                Uri uri = xffVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(xffVar.e, xffVar.f);
                if (xffVar.f != null) {
                    this.V.add(xffVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(xffVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(xffVar.i);
                    sb2.append("x");
                    sb2.append(xffVar.j);
                    String str2 = xffVar.m;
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
                        nu8.A(",MIME=\"", str, "\"", sb2);
                    }
                    if (xffVar.b() && xffVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(xffVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(xffVar.a);
                    sb2.append("\"\n");
                    if (xffVar.c()) {
                        sb2.append(xffVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(xffVar.e);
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

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ex7.Q4 || ((yff) objArr[0]) == this || !c0() || this.H) {
            return;
        }
        f0();
    }

    @Override // fq8
    public final void e(ahf ahfVar) {
        if (Objects.equals(ahfVar, ahf.d)) {
            return;
        }
        this.N.onVideoSizeChanged(ahfVar.a, ahfVar.b, 0, ahfVar.c);
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.media3.exoplayer.dash.DashMediaSource$Factory] */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.media3.exoplayer.hls.HlsMediaSource$Factory] */
    public final ri0 e0(long j, Uri uri, String str) {
        n07 n07Var;
        p07 p07Var;
        fv3 j2;
        fv3 fv3Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        i07 i07Var = new i07();
        l07 l07Var = new l07();
        List list = Collections.EMPTY_LIST;
        yr4 yr4Var = fv5.b;
        gj9 gj9Var = gj9.e;
        n07 n07Var2 = new n07();
        q07 q07Var = q07.d;
        wyh.q(l07Var.b == null || l07Var.a != null);
        if (uri != null) {
            m07 m07Var = l07Var.a != null ? new m07(l07Var) : null;
            n07Var = n07Var2;
            p07Var = new p07(uri, null, m07Var, null, list, null, gj9Var, -9223372036854775807L);
        } else {
            n07Var = n07Var2;
            p07Var = null;
        }
        u07 u07Var = new u07("", new k07(i07Var), p07Var, new o07(n07Var), c17.M, q07Var);
        if (j != 0) {
            k12 k12Var = new k12((Object) this, j, (byte) 17);
            c18 c18Var = new c18(new ud3(), (byte) 29);
            Object obj = new Object();
            d8i d8iVar = new d8i((byte) 18);
            u07Var.b.getClass();
            u07Var.b.getClass();
            m07 m07Var2 = u07Var.b.c;
            if (m07Var2 == null) {
                fv3Var = fv3.u;
            } else {
                synchronized (obj) {
                    j2 = !m07Var2.equals(null) ? cl2.j(m07Var2) : null;
                    j2.getClass();
                }
                fv3Var = j2;
            }
            return new n69(u07Var, k12Var, c18Var, fv3Var, d8iVar, TLObject.FLAG_20, null);
        }
        str.getClass();
        if (str.equals("hls")) {
            HlsMediaSource$Factory hlsMediaSource$Factory = this.e0;
            HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
            if (hlsMediaSource$Factory == null) {
                ?? r1 = new g77(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.hls.HlsMediaSource$Factory
                    public final zd3 a;
                    public ae3 b;
                    public yji c;
                    public final cl2 i = new cl2((byte) 6);
                    public final d5i f = new d5i((byte) 18);
                    public final ic3 g = fe3.Q;
                    public final d8i j = new d8i((byte) 18);
                    public final lo7 h = new lo7();
                    public final boolean l = true;
                    public final long m = -9223372036854775807L;
                    public final boolean k = true;
                    public byte e = 3;
                    public boolean d = true;

                    {
                        this.a = new zd3((Object) extendedDefaultDataSourceFactory, (byte) 0);
                    }

                    @Override // g77
                    public final g77 a() {
                        this.d = true;
                        return this;
                    }

                    @Override // g77
                    public final g77 b() {
                        this.e = (byte) 3;
                        return this;
                    }

                    @Override // g77
                    public final g77 c(yji yjiVar) {
                        this.c = yjiVar;
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v3, types: [ey3] */
                    @Override // g77
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public final vn5 d(u07 u07Var2) {
                        u07Var2.b.getClass();
                        ae3 ae3Var = this.b;
                        if (ae3Var == null) {
                            ae3Var = new ae3();
                            ae3Var.c = new yji((byte) 18);
                            ae3Var.b = (byte) 3;
                            this.b = ae3Var;
                        }
                        ae3 ae3Var2 = ae3Var;
                        yji yjiVar = this.c;
                        if (yjiVar != null) {
                            ae3Var2.c = yjiVar;
                        }
                        ae3Var2.a = this.d;
                        ae3Var2.b = this.e;
                        List list2 = u07Var2.b.e;
                        boolean isEmpty = list2.isEmpty();
                        d5i d5iVar = this.f;
                        if (!isEmpty) {
                            d5iVar = new ey3(d5iVar, list2, (byte) 5);
                        }
                        fv3 s = this.i.s(u07Var2);
                        this.g.getClass();
                        zd3 zd3Var = this.a;
                        d8i d8iVar2 = this.j;
                        return new vn5(u07Var2, zd3Var, ae3Var2, this.h, s, d8iVar2, new fe3(zd3Var, d8iVar2, d5iVar), this.m, this.k, this.l ? 1 : 0);
                    }
                };
                this.e0 = r1;
                hlsMediaSource$Factory2 = r1;
            }
            return hlsMediaSource$Factory2.d(u07Var);
        }
        if (!str.equals("dash")) {
            m69 m69Var = this.f0;
            if (m69Var == null) {
                m69Var = new m69(extendedDefaultDataSourceFactory, new ud3());
                this.f0 = m69Var;
            }
            return m69Var.d(u07Var);
        }
        DashMediaSource$Factory dashMediaSource$Factory = this.d0;
        DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
        if (dashMediaSource$Factory == null) {
            ?? r12 = new g77(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.dash.DashMediaSource$Factory
                public final c57 a;
                public final g93 b;
                public final cl2 c;
                public final lo7 d;
                public final d8i e;
                public final short f;
                public final int g;

                {
                    c57 c57Var = new c57(extendedDefaultDataSourceFactory);
                    this.a = c57Var;
                    this.b = extendedDefaultDataSourceFactory;
                    this.c = new cl2((byte) 6);
                    this.e = new d8i((byte) 18);
                    this.f = (short) 30000;
                    this.g = 5000000;
                    this.d = new lo7();
                    ((f51) c57Var.c).b = true;
                }

                @Override // g77
                public final g77 a() {
                    ((f51) this.a.c).b = true;
                    return this;
                }

                @Override // g77
                public final g77 b() {
                    Object obj2 = this.a.c;
                    return this;
                }

                @Override // g77
                public final g77 c(yji yjiVar) {
                    ((f51) this.a.c).c = yjiVar;
                    return this;
                }

                @Override // g77
                public final ri0 d(u07 u07Var2) {
                    u07Var2.b.getClass();
                    v88 c83Var = new c83();
                    List list2 = u07Var2.b.e;
                    return new j83(u07Var2, this.b, !list2.isEmpty() ? new kf4(c83Var, list2, (byte) 1) : c83Var, this.a, this.d, this.c.s(u07Var2), this.e, this.f, this.g);
                }
            };
            this.d0 = r12;
            dashMediaSource$Factory2 = r12;
        }
        return dashMediaSource$Factory2.d(u07Var);
    }

    public void f0() {
        this.M = false;
        fa4 fa4Var = this.d;
        if (fa4Var != null) {
            fa4Var.V(false);
        }
        fa4 fa4Var2 = this.e;
        if (fa4Var2 != null) {
            fa4Var2.V(false);
        }
        if (this.O != null) {
            this.g0.removeCallbacksAndMessages(null);
            this.O.M0(false, null);
        }
    }

    public void g0() {
        this.M = true;
        if (!this.y || (this.L && this.K)) {
            fa4 fa4Var = this.d;
            if (fa4Var != null) {
                fa4Var.V(true);
            }
            fa4 fa4Var2 = this.e;
            if (fa4Var2 != null) {
                fa4Var2.V(true);
                return;
            }
            return;
        }
        fa4 fa4Var3 = this.d;
        if (fa4Var3 != null) {
            fa4Var3.V(false);
        }
        fa4 fa4Var4 = this.e;
        if (fa4Var4 != null) {
            fa4Var4.V(false);
        }
    }

    public final void h0(long j, Uri uri, String str) {
        this.S = null;
        this.T = null;
        this.U = null;
        this.n0 = 0L;
        this.W = uri;
        this.Y = str;
        this.X = null;
        this.Z = null;
        boolean z = false;
        this.a0 = false;
        this.k0 = false;
        this.m0 = false;
        this.K = false;
        this.y = false;
        this.J = uri;
        String scheme = uri != null ? uri.getScheme() : null;
        if (scheme != null && !scheme.startsWith("file")) {
            z = true;
        }
        this.w = z;
        z();
        this.d.o1(e0(j, uri, str), true);
        this.d.a();
    }

    public final void i0(Uri uri, String str) {
        h0(0L, uri, str);
    }

    public final void j0(ArrayList arrayList, vff vffVar) {
        ArrayList arrayList2;
        this.S = arrayList;
        this.T = vffVar;
        this.U = null;
        this.n0 = 0L;
        this.W = null;
        this.Y = "hls";
        this.X = null;
        this.Z = null;
        this.a0 = false;
        this.k0 = false;
        this.K = false;
        this.y = false;
        this.J = null;
        this.w = true;
        z();
        this.m0 = false;
        this.l0 = (vffVar == null || (arrayList2 = this.S) == null) ? -1 : arrayList2.indexOf(vffVar);
        v0(true, vffVar);
        if (this.k0) {
            this.l0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        wp6 wp6Var = null;
        this.S = null;
        this.T = null;
        this.U = null;
        this.n0 = 0L;
        this.W = uri;
        this.X = uri2;
        this.Y = str;
        this.Z = str2;
        this.a0 = true;
        this.m0 = false;
        this.y = true;
        this.L = false;
        this.K = false;
        z();
        wp6 wp6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            wp6 wp6Var3 = new wp6(e0(0L, uri3, str3));
            if (i == 0) {
                wp6Var = wp6Var3;
            } else {
                wp6Var2 = wp6Var3;
            }
        }
        this.d.o1(wp6Var, true);
        this.d.a();
        this.e.o1(wp6Var2, true);
        this.e.a();
        t0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        t0.remove(Integer.valueOf(this.a));
        fa4 fa4Var = this.d;
        if (fa4Var != null) {
            fa4Var.h1();
            this.d = null;
        }
        fa4 fa4Var2 = this.e;
        if (fa4Var2 != null) {
            fa4Var2.h1();
            this.e = null;
        }
        if (this.c0) {
            ex7.e().n(this, ex7.Q4);
        }
    }

    @Override // fq8
    public final void m(j0f j0fVar) {
        pk8 pk8Var = this.q0;
        if (pk8Var != null) {
            nm.h3(pk8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override // bl
    public final void onRenderedFirstFrame(al alVar) {
        this.p0 = -9223372036854775807L;
        this.o0 = -9223372036854775807L;
        wff wffVar = this.N;
        if (wffVar != null) {
            wffVar.onRenderedFirstFrame(alVar);
        }
    }

    @Override // bl
    public final void onSeekStarted(al alVar) {
        wff wffVar = this.N;
        if (wffVar != null) {
            wffVar.onSeekStarted(alVar);
        }
    }

    public final void p0(long j, boolean z) {
        fa4 fa4Var = this.d;
        if (fa4Var != null) {
            fa4Var.q1(z ? c9a.d : c9a.c);
            this.d.l1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        if (this.d != null) {
            if (runnable != null) {
                this.r0.add(runnable);
            }
            this.d.q1(z ? c9a.d : c9a.c);
            this.d.l1(j);
        }
    }

    public final void r0(boolean z) {
        if (this.b0 != z) {
            this.b0 = z;
            fa4 fa4Var = this.d;
            if (fa4Var != null) {
                fa4Var.n0(z ? 2 : 0);
            }
        }
    }

    public final void s0(boolean z) {
        fa4 fa4Var = this.d;
        if (fa4Var != null) {
            fa4Var.R(z ? 0.0f : 1.0f);
        }
        fa4 fa4Var2 = this.e;
        if (fa4Var2 != null) {
            fa4Var2.R(z ? 0.0f : 1.0f);
        }
    }

    public void t0(boolean z) {
        this.M = z;
        if (z && this.y && (!this.L || !this.K)) {
            fa4 fa4Var = this.d;
            if (fa4Var != null) {
                fa4Var.V(false);
            }
            fa4 fa4Var2 = this.e;
            if (fa4Var2 != null) {
                fa4Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        fa4 fa4Var3 = this.d;
        if (fa4Var3 != null) {
            fa4Var3.V(z);
        }
        fa4 fa4Var4 = this.e;
        if (fa4Var4 != null) {
            fa4Var4.V(z);
        }
    }

    @Override // bl
    public final void u(al alVar, y07 y07Var) {
        et4 et4Var;
        int i = y07Var.b;
        if ((i == 0 || i == 2) && (et4Var = y07Var.c) != null) {
            long j = et4Var.p;
            if (j == 0 || j == this.n0) {
                return;
            }
            this.n0 = j;
            pk8 pk8Var = this.q0;
            if (pk8Var != null) {
                nm.h3(pk8Var);
            }
        }
    }

    public void u0(float f) {
        try {
            fa4 fa4Var = this.d;
            if (fa4Var != null) {
                fa4Var.c(new rp8(f, f > 1.0f ? 0.98f : 1.0f));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(boolean z, vff vffVar) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        int i3;
        g0f g0fVar;
        int i4;
        vff vffVar2;
        fa4 fa4Var = this.d;
        if (fa4Var != null) {
            boolean g = fa4Var.g();
            long k = this.d.k();
            if (!z) {
                this.p0 = k;
                this.o0 = this.d.getDuration();
            }
            this.T = vffVar;
            hg3 hg3Var = this.f;
            int i5 = 0;
            if (vffVar == null) {
                Uri d0 = d0(this.S);
                int i6 = 0;
                while (true) {
                    if (i6 >= Y()) {
                        vffVar2 = null;
                        break;
                    }
                    vffVar2 = Z(i6);
                    if (vffVar2.a) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (vffVar2 != null) {
                    ArrayList arrayList = vffVar2.d;
                    if (arrayList.size() == 1 && ((xff) arrayList.get(0)).b()) {
                        this.m0 = false;
                        this.k0 = true;
                        this.T = vffVar2;
                        fa4 fa4Var2 = this.d;
                        xff a = vffVar2.a();
                        this.U = a;
                        fa4Var2.o1(e0(0L, a.d, "other"), false);
                        i5 = 1;
                        z2 = g;
                    }
                }
                if (d0 != null) {
                    this.k0 = false;
                    cg3 cg3Var = hg3Var.f;
                    cg3Var.getClass();
                    bg3 bg3Var = new bg3(cg3Var);
                    bg3Var.c();
                    hg3Var.m(new cg3(bg3Var));
                    if (!this.m0) {
                        this.m0 = true;
                        this.U = null;
                        this.n0 = 0L;
                        this.d.o1(e0(0L, d0, "hls"), false);
                    }
                    z2 = g;
                } else {
                    vff W = W(Boolean.TRUE);
                    if (W == null) {
                        W = W(Boolean.FALSE);
                    }
                    if (W == null || W.d.isEmpty()) {
                        return;
                    }
                    this.m0 = false;
                    this.T = W;
                    this.k0 = W.a;
                    fa4 fa4Var3 = this.d;
                    xff a2 = W.a();
                    this.U = a2;
                    fa4Var3.o1(e0(0L, a2.d, "other"), false);
                }
                i5 = 1;
                z2 = g;
            } else {
                ArrayList arrayList2 = vffVar.d;
                this.k0 = false;
                if (arrayList2.isEmpty()) {
                    return;
                }
                Uri d02 = arrayList2.size() > 1 ? d0(this.S) : null;
                if (d02 == null || arrayList2.size() == 1 || hg3Var.c == null) {
                    z2 = g;
                    this.m0 = false;
                    fa4 fa4Var4 = this.d;
                    xff a3 = vffVar.a();
                    this.U = a3;
                    fa4Var4.o1(e0(0L, a3.d, "other"), false);
                    i5 = 1;
                } else {
                    if (this.m0) {
                        i = 0;
                    } else {
                        this.m0 = true;
                        this.U = null;
                        this.n0 = 0L;
                        this.d.o1(e0(0L, d02, "hls"), false);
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
                        xff xffVar = (xff) arrayList2.get(i7);
                        try {
                            int indexOf = this.V.indexOf(xffVar);
                            tz4 tz4Var = hg3Var.c;
                            int i9 = i5;
                            while (i9 < tz4Var.a) {
                                b0f b0fVar = ((b0f[]) tz4Var.c)[i9];
                                z3 = g;
                                int i10 = 0;
                                while (i10 < b0fVar.a) {
                                    try {
                                        a0f a4 = b0fVar.a(i10);
                                        i2 = i;
                                        i3 = size;
                                        int i11 = 0;
                                        while (i11 < a4.a) {
                                            try {
                                                et4 et4Var = a4.d[i11];
                                                int i12 = i9;
                                                try {
                                                    i4 = Integer.parseInt(et4Var.a);
                                                } catch (Exception unused) {
                                                    i4 = -1;
                                                }
                                                if (i4 >= 0 && indexOf == i4) {
                                                    g0fVar = new g0f(a4, i11);
                                                    break;
                                                }
                                                int i13 = indexOf;
                                                if (et4Var.A == xffVar.i && et4Var.B == xffVar.j) {
                                                    g0fVar = new g0f(a4, i11);
                                                    break;
                                                } else {
                                                    i11++;
                                                    i9 = i12;
                                                    indexOf = i13;
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                ug4.g(e, true);
                                                g0fVar = null;
                                                if (g0fVar != null) {
                                                }
                                                i = i2;
                                                i7 = i8;
                                                g = z3;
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
                                        ug4.g(e, true);
                                        g0fVar = null;
                                        if (g0fVar != null) {
                                        }
                                        i = i2;
                                        i7 = i8;
                                        g = z3;
                                        size = i3;
                                        i5 = 0;
                                    }
                                }
                                i9++;
                                g = z3;
                            }
                            z3 = g;
                            i2 = i;
                            i3 = size;
                        } catch (Exception e3) {
                            e = e3;
                            z3 = g;
                        }
                        g0fVar = null;
                        if (g0fVar != null) {
                            bg3Var2.H.put(g0fVar.a, g0fVar);
                        }
                        i = i2;
                        i7 = i8;
                        g = z3;
                        size = i3;
                        i5 = 0;
                    }
                    z2 = g;
                    hg3Var.m(new cg3(bg3Var2));
                    i5 = i;
                }
            }
            if (i5 != 0) {
                this.d.a();
                if (!z) {
                    this.d.l1(k);
                    if (z2) {
                        this.d.V(true);
                    }
                }
                pk8 pk8Var = this.q0;
                if (pk8Var != null) {
                    nm.h3(pk8Var);
                }
                t0.add(Integer.valueOf(this.a));
            }
        }
    }

    @Override // bl
    public final void w(al alVar, int i) {
        if (i == 1) {
            wff wffVar = this.N;
            if (wffVar != null) {
                wffVar.onSeekFinished(alVar);
            }
            ArrayList arrayList = this.r0;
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

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        fa4 fa4Var = this.d;
        if (fa4Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            fa4Var.i0(new n10(i5, 0, i4, 1, false, 0, true), false);
        }
        fa4 fa4Var2 = this.e;
        if (fa4Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            fa4Var2.i0(new n10(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            fa4 fa4Var = this.d;
            if (fa4Var == null) {
                return;
            }
            fa4Var.u1(surface);
        }
    }

    public final void y0(SurfaceView surfaceView) {
        if (this.r != surfaceView) {
            this.r = surfaceView;
            fa4 fa4Var = this.d;
            if (fa4Var == null) {
                return;
            }
            fa4Var.B1();
            fa4Var.Q(surfaceView == null ? null : surfaceView.getHolder());
        }
    }

    public final void z() {
        int i;
        int i2;
        HashMap hashMap = new HashMap();
        hashMap.put(mq8.c.a, 144179200);
        bh0 bh0Var = new bh0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        we3.a(i2, 0, "bufferForPlaybackMs", "0");
        we3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        we3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        we3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        we3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        we3.a(0, 0, "backBufferDurationMs", "0");
        we3 we3Var = new we3(bh0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        byte b = 4;
        if (this.d == null) {
            if3 tffVar = this.O != null ? new tff(this, a.b) : new if3(a.b);
            tffVar.c = true;
            p94 p94Var = new p94(a.b);
            wyh.q(!p94Var.A);
            p94Var.c = new ze3(tffVar, b);
            p94Var.d(this.f);
            p94Var.c(we3Var);
            p94Var.b();
            fa4 a = p94Var.a();
            this.d = a;
            List list = this.i0;
            if (list != null) {
                a.r1(list);
            }
            wta wtaVar = this.j0;
            if (wtaVar != null) {
                this.d.s1(wtaVar);
            }
            this.d.i0(new n10(3, 0, 1, 1, false, 0, true), false);
            jc3 jc3Var = this.d.s;
            jc3Var.getClass();
            jc3Var.f.a(this);
            this.d.m.a(this);
            this.d.t0.add(this);
            TextureView textureView = this.n;
            if (textureView != null) {
                this.d.v1(textureView);
            } else {
                Surface surface = this.s;
                if (surface != null) {
                    this.d.u1(surface);
                } else {
                    SurfaceView surfaceView = this.r;
                    if (surfaceView != null) {
                        fa4 fa4Var = this.d;
                        fa4Var.B1();
                        fa4Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            this.d.n0(this.b0 ? 2 : 0);
        }
        if (this.y && this.e == null) {
            p94 p94Var2 = new p94(a.b);
            p94Var2.d(this.f);
            p94Var2.c(we3Var);
            p94Var2.b();
            fa4 a2 = p94Var2.a();
            this.e = a2;
            a2.i0(new n10(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new c50(this, b));
            this.e.V(this.x);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            fa4 fa4Var = this.d;
            if (fa4Var == null) {
                return;
            }
            fa4Var.v1(textureView);
        }
    }

    @Override // fq8
    public void onRenderedFirstFrame() {
        this.N.onRenderedFirstFrame();
    }

    @Override // fq8
    public final void C(c17 c17Var) {
    }

    @Override // fq8
    public final void D(c17 c17Var) {
    }

    @Override // fq8
    public final void F(o94 o94Var) {
    }

    @Override // fq8
    public final void H(gj9 gj9Var) {
    }

    @Override // fq8
    public final void K(rp8 rp8Var) {
    }

    @Override // fq8
    public final void L(dq8 dq8Var) {
    }

    @Override // fq8
    public final void M(on7 on7Var) {
    }

    @Override // fq8
    public final void P(boolean z) {
    }

    @Override // bl
    public final void a(y07 y07Var) {
    }

    @Override // bl
    public final void b(ub3 ub3Var) {
    }

    @Override // fq8
    public final void c(int i) {
    }

    @Override // fq8
    public final void f(int i) {
    }

    @Override // fq8
    public final void g(int i) {
    }

    @Override // fq8
    public final void h(boolean z) {
    }

    @Override // fq8
    public final void i(eq8 eq8Var) {
    }

    @Override // fq8
    public final void j(boolean z) {
    }

    @Override // fq8
    public final void k(int i) {
    }

    @Override // fq8
    public final void l(n10 n10Var) {
    }

    @Override // bl
    public final void n(ahf ahfVar) {
    }

    @Override // fq8
    public final void o(boolean z) {
    }

    @Override // fq8
    public final void q(float f) {
    }

    @Override // bl
    public final void s(o94 o94Var) {
    }

    @Override // fq8
    public final void t(int i) {
    }

    @Override // fq8
    public final void v(boolean z) {
    }

    @Override // fq8
    public final void y(l63 l63Var) {
    }

    @Override // fq8
    public final void E(dqe dqeVar, int i) {
    }

    @Override // fq8
    public final void N(int i, int i2) {
    }

    @Override // fq8
    public final void p(int i, boolean z) {
    }

    @Override // fq8
    public final void r(int i, u07 u07Var) {
    }

    @Override // bl
    public final void x(fa4 fa4Var, gj2 gj2Var) {
    }

    @Override // fq8
    public final void B(int i, gq8 gq8Var, gq8 gq8Var2) {
    }

    @Override // bl
    public final void d(al alVar, int i, long j) {
    }

    public yff() {
        this(true, false);
    }
}
