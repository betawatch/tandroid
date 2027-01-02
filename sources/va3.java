// default package

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class va3 implements ak2 {
    public final Context a;
    public final boolean b;

    public va3(n41 n41Var) {
        this.a = (Context) n41Var.c;
        this.b = n41Var.b;
    }

    public static j74 c(wo4 wo4Var, String str) {
        return j74.c(new IllegalArgumentException(str), 4003, new s24(wo4Var.toString(), (String) null, ch7.m(wo4Var.t), false));
    }

    public static j74 d(wo4 wo4Var, boolean z) {
        String str;
        nl2 nl2Var = wo4Var.L;
        if (z && nl2.h(nl2Var)) {
            str = "No MIME type is supported by both encoder and muxer. Requested HDR colorInfo: " + nl2Var;
        } else {
            str = "No MIME type is supported by both encoder and muxer.";
        }
        return j74.c(new IllegalArgumentException(str), 4003, new s24(wo4Var.toString(), (String) null, z, false));
    }

    public static xp5 e(xp5 xp5Var, ta3 ta3Var) {
        ArrayList arrayList = new ArrayList(xp5Var.size());
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < xp5Var.size(); i2++) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) xp5Var.get(i2);
            int b = ta3Var.b(mediaCodecInfo);
            if (b != Integer.MAX_VALUE) {
                if (b < i) {
                    arrayList.clear();
                    arrayList.add(mediaCodecInfo);
                    i = b;
                } else if (b == i) {
                    arrayList.add(mediaCodecInfo);
                }
            }
        }
        return xp5.q(arrayList);
    }

    @Override // ak2
    public final ba3 a(wo4 wo4Var, LogSessionId logSessionId) {
        xy6 xy6Var;
        if (wo4Var.k == -1) {
            vo4 a = wo4Var.a();
            a.i = 131072;
            wo4Var = new wo4(a);
        }
        String str = wo4Var.t;
        if (str == null) {
            throw d(wo4Var, false);
        }
        MediaFormat d = re.d(wo4Var);
        xp5 e = f34.e(str);
        if (e.isEmpty()) {
            throw c(wo4Var, "No audio media codec found");
        }
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) e.get(0);
        int i = wo4Var.P;
        if (e.isEmpty()) {
            xy6Var = null;
        } else {
            ArrayList arrayList = new ArrayList(e.size());
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < e.size(); i3++) {
                MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) e.get(i3);
                int abs = Math.abs(f34.c(mediaCodecInfo2, str, i) - i);
                if (abs != Integer.MAX_VALUE) {
                    if (abs < i2) {
                        arrayList.clear();
                        arrayList.add(mediaCodecInfo2);
                        i2 = abs;
                    } else if (abs == i2) {
                        arrayList.add(mediaCodecInfo2);
                    }
                }
            }
            MediaCodecInfo mediaCodecInfo3 = (MediaCodecInfo) xp5.q(arrayList).get(0);
            int c = f34.c(mediaCodecInfo3, str, i);
            vo4 a2 = wo4Var.a();
            a2.O = c;
            xy6Var = new xy6(mediaCodecInfo3, new wo4(a2), (byte) 26);
        }
        if (xy6Var != null) {
            mediaCodecInfo = (MediaCodecInfo) xy6Var.b;
            wo4Var = (wo4) xy6Var.c;
            d = re.d(wo4Var);
        }
        wo4 wo4Var2 = wo4Var;
        MediaFormat mediaFormat = d;
        if (Build.VERSION.SDK_INT >= 35 && logSessionId != null) {
            qz.B(mediaFormat, logSessionId);
        }
        return new ba3(this.a, wo4Var2, mediaFormat, mediaCodecInfo.getName(), false, null);
    }

    @Override // ak2
    public final boolean b() {
        dmf dmfVar = dmf.e;
        return !dmfVar.equals(dmfVar);
    }

    @Override // ak2
    public final boolean h() {
        return !true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ak2
    public final ba3 n(wo4 wo4Var, LogSessionId logSessionId) {
        xp5 g;
        int i;
        String j;
        int i2;
        int i3;
        wo4 wo4Var2 = wo4Var;
        if (wo4Var2.F == -1.0f || (Build.VERSION.SDK_INT < 30 && Build.DEVICE.equals("joyeuse"))) {
            vo4 a = wo4Var2.a();
            a.a(30.0f);
            wo4Var2 = new wo4(a);
        }
        final int i4 = wo4Var2.B;
        final int i5 = wo4Var2.A;
        final String str = wo4Var2.t;
        nl2 nl2Var = wo4Var2.L;
        if (str == null) {
            throw d(wo4Var2, true);
        }
        byte b = 0;
        d7i.f(i5 != -1);
        d7i.f(i4 != -1);
        d7i.f(wo4Var2.G == 0);
        int i6 = wo4Var2.i;
        xp5 e = f34.e(str);
        xl8 xl8Var = new xl8() { // from class: e34
            @Override // xl8
            public final boolean apply(Object obj) {
                boolean z;
                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
                xt xtVar = f34.a;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 29) {
                    return re.o(mediaCodecInfo);
                }
                if (i7 >= 29) {
                    z = re.q(mediaCodecInfo);
                } else {
                    if (!ch7.i(str)) {
                        String c = k1h.c(mediaCodecInfo.getName());
                        if (c.startsWith("arc.") || (!c.startsWith("omx.google.") && !c.startsWith("omx.ffmpeg.") && ((!c.startsWith("omx.sec.") || !c.contains(".sw.")) && !c.equals("omx.qcom.video.decoder.hevcswvdec") && !c.startsWith("c2.android.") && !c.startsWith("c2.google.") && (c.startsWith("omx.") || c.startsWith("c2."))))) {
                            z = false;
                        }
                    }
                    z = true;
                }
                return !z;
            }
        };
        e.getClass();
        Iterable aw5Var = new aw5(e, xl8Var);
        if (aw5Var instanceof Collection) {
            g = xp5.q((Collection) aw5Var);
        } else {
            bw5 bw5Var = (bw5) aw5Var.iterator();
            if (bw5Var.hasNext()) {
                Object next = bw5Var.next();
                if (bw5Var.hasNext()) {
                    vp5 vp5Var = new vp5(4);
                    vp5Var.c(next);
                    while (bw5Var.hasNext()) {
                        vp5Var.c(bw5Var.next());
                    }
                    g = vp5Var.g();
                } else {
                    g = xp5.u(next);
                }
            } else {
                g = da9.e;
            }
        }
        if (!g.isEmpty()) {
            e = g;
        }
        ua3 ua3Var = null;
        if (!e.isEmpty()) {
            xp5 q = (Build.VERSION.SDK_INT < 33 || !nl2.h(nl2Var)) ? xp5.q(e) : e(e, new i72((Object) str, (Object) nl2Var, (byte) 22));
            if (!q.isEmpty()) {
                final boolean z = this.b;
                xp5 e2 = e(q, new ta3() { // from class: sa3
                    @Override // ta3
                    public final int b(MediaCodecInfo mediaCodecInfo) {
                        String str2 = str;
                        int i7 = i5;
                        int i8 = i4;
                        Size g2 = f34.g(mediaCodecInfo, str2, i7, i8);
                        if (g2 == null) {
                            return ConnectionsManager.DEFAULT_DATACENTER_ID;
                        }
                        if (z) {
                            return Math.abs((i7 * i8) - (g2.getHeight() * g2.getWidth()));
                        }
                        if (g2.getWidth() == i7 && g2.getHeight() == i8) {
                            return 0;
                        }
                        return ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                });
                if (!e2.isEmpty()) {
                    Size g2 = f34.g((MediaCodecInfo) e2.get(0), str, i5, i4);
                    g2.getClass();
                    int width = g2.getWidth();
                    int height = g2.getHeight();
                    vo4 a2 = wo4Var2.a();
                    a2.z = width;
                    a2.A = height;
                    wo4 wo4Var3 = new wo4(a2);
                    if (i6 != -1) {
                        dog.b("DefaultEncoderFactory", "Using bitrate from requested Format");
                    } else {
                        dog.b("DefaultEncoderFactory", "Using Kush Gauge bitrate");
                        i6 = (int) (width * height * wo4Var2.F * 0.07d * 2.0d);
                    }
                    vo4 a3 = wo4Var3.a();
                    xp5 e3 = e(e2, new ri((Object) str, i6, (byte) 7));
                    if (!e3.isEmpty()) {
                        xp5 e4 = e(e3, new ra3(str, b));
                        if (!e4.isEmpty()) {
                            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) e4.get(0);
                            MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
                            videoCapabilities.getClass();
                            int intValue = videoCapabilities.getBitrateRange().clamp(Integer.valueOf(i6)).intValue();
                            a3.i = intValue;
                            ua3Var = new ua3(mediaCodecInfo, new wo4(a3), new dmf(intValue, -1, -1, -1));
                        }
                    }
                }
            }
        }
        if (ua3Var == null) {
            throw c(wo4Var2, "The requested video encoding format is not supported.");
        }
        MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) ua3Var.b;
        wo4 wo4Var4 = (wo4) ua3Var.c;
        dmf dmfVar = ua3Var.h;
        String str2 = wo4Var4.t;
        str2.getClass();
        MediaFormat d = re.d(wo4Var4);
        d.setInteger("bitrate-mode", 1);
        d.setInteger("frame-rate", Math.round(wo4Var4.F));
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 24 && nl2.h(nl2Var)) {
            nl2Var.getClass();
            d.setInteger("profile", ((Integer) f34.d(nl2Var.c, str2).get(0)).intValue());
        }
        if (str2.equals("video/avc")) {
            int i8 = 8;
            if (i7 >= 29) {
                if (nl2Var != null) {
                    da9 d2 = f34.d(nl2Var.c, "video/avc");
                    if (!d2.isEmpty()) {
                        i8 = ((Integer) d2.get(0)).intValue();
                    }
                }
                int b2 = f34.b(mediaCodecInfo2, "video/avc", i8);
                if (b2 != -1) {
                    d.setInteger("profile", i8);
                    if (!d.containsKey("level")) {
                        d.setInteger("level", b2);
                    }
                }
            } else {
                if (i7 >= 26) {
                    if (i7 == 27) {
                        String str3 = Build.DEVICE;
                        if (str3.equals("ASUS_X00T_3") || str3.equals("TC77")) {
                            i3 = 24;
                            i2 = 1;
                        }
                    }
                    int b3 = f34.b(mediaCodecInfo2, "video/avc", 8);
                    if (b3 != -1) {
                        d.setInteger("profile", 8);
                        if (!d.containsKey("level")) {
                            d.setInteger("level", b3);
                        }
                        d.setInteger("latency", 1);
                    }
                } else {
                    i2 = 1;
                    i3 = 24;
                }
                if (i7 >= i3) {
                    int b4 = f34.b(mediaCodecInfo2, "video/avc", i2);
                    d7i.q(b4 != -1 ? i2 : 0);
                    d.setInteger("profile", i2);
                    if (!d.containsKey("level")) {
                        d.setInteger("level", b4);
                    }
                }
            }
        }
        if (i7 < 31 || !nl2.h(nl2Var)) {
            d.setInteger("color-format", 2130708361);
        } else {
            if (i7 < 33 || !xp5.q(k1i.a(mediaCodecInfo2.getCapabilitiesForType(str2).colorFormats)).contains(2130750114)) {
                throw c(wo4Var2, "Encoding HDR is not supported on this device.");
            }
            d.setInteger("color-format", 2130750114);
        }
        if (i7 >= 25) {
            d.setFloat("i-frame-interval", 1.0f);
            i = 1;
        } else {
            i = 1;
            d.setInteger("i-frame-interval", 1);
        }
        if (i7 >= 25) {
            d.setInteger("priority", i);
            if (i7 == 26) {
                d.setInteger("operating-rate", 30);
            } else {
                if (i7 >= 31 && i7 <= 34) {
                    String str4 = Build.SOC_MODEL;
                    if (str4.equals("SM8550") || str4.equals("SM7450") || str4.equals("SM6450") || str4.equals("SC9863A") || str4.equals("T612") || str4.equals("T606") || str4.equals("T603")) {
                        d.setInteger("operating-rate", 1000);
                    }
                }
                d.setInteger("operating-rate", ConnectionsManager.DEFAULT_DATACENTER_ID);
            }
        }
        if (i7 >= 35) {
            d.setInteger("importance", 2000);
            if (logSessionId != null) {
                qz.B(d, logSessionId);
            }
        }
        int i9 = dmfVar.b;
        if (i7 >= 29 && i9 != -1) {
            d.setInteger("max-bframes", i9);
        }
        int i10 = dmfVar.c;
        int i11 = dmfVar.d;
        if (i7 >= 29 && i10 >= 0) {
            if (i11 > 0) {
                Locale locale = Locale.ROOT;
                j = b50.h(i10, i11, "android.generic.", "+");
            } else {
                Locale locale2 = Locale.ROOT;
                j = dja.j(i10, "android.generic.");
            }
            d.setString("ts-schema", j);
        }
        return new ba3(this.a, wo4Var4, d, mediaCodecInfo2.getName(), false, null);
    }
}
