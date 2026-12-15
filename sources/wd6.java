// default package

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class wd6 implements yd0 {
    public final ji9 a;
    public final int b;

    public wd6(int i, ji9 ji9Var) {
        this.b = i;
        this.a = ji9Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static wd6 b(int i, t68 t68Var) {
        yd0 wmbVar;
        String str;
        int i2 = 4;
        u7e.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i3 = t68Var.c;
        int i4 = -2;
        int i5 = 0;
        while (t68Var.a() > 8) {
            int o = t68Var.o();
            int o2 = t68Var.b + t68Var.o();
            t68Var.M(o2);
            if (o != 1414744396) {
                de0 de0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i4 == 2) {
                            t68Var.O(i2);
                            int o3 = t68Var.o();
                            int o4 = t68Var.o();
                            t68Var.O(i2);
                            int o5 = t68Var.o();
                            switch (o5) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str = "video/avc";
                                    break;
                                case 842289229:
                                    str = "video/mp42";
                                    break;
                                case 859066445:
                                    str = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str = "video/mjpeg";
                                    break;
                                default:
                                    str = null;
                                    break;
                            }
                            if (str != null) {
                                hs4 hs4Var = new hs4();
                                hs4Var.z = o3;
                                hs4Var.A = o4;
                                hs4Var.s = um7.n(str);
                                wmbVar = new wmb(new is4(hs4Var));
                                break;
                            } else {
                                dt8.q(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                wmbVar = de0Var;
                                break;
                            }
                        } else {
                            if (i4 == 1) {
                                int t = t68Var.t();
                                String str2 = t != 1 ? t != 85 ? t != 255 ? t != 8192 ? t != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int t2 = t68Var.t();
                                    int o6 = t68Var.o();
                                    t68Var.O(6);
                                    int t3 = t68Var.t();
                                    String str3 = pmc.a;
                                    int F = pmc.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    int t4 = t68Var.a() > 0 ? t68Var.t() : 0;
                                    hs4 hs4Var2 = new hs4();
                                    hs4Var2.s = um7.n(str2);
                                    hs4Var2.M = t2;
                                    hs4Var2.O = o6;
                                    if (str2.equals("audio/raw") && F != 0) {
                                        hs4Var2.P = F;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && t4 > 0) {
                                        byte[] bArr = new byte[t4];
                                        t68Var.k(0, t4, bArr);
                                        hs4Var2.v = zu5.u(bArr);
                                    }
                                    wmbVar = new wmb(new is4(hs4Var2));
                                    break;
                                } else {
                                    dt8.q(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                lqd.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(pmc.K(i4)));
                            }
                            wmbVar = de0Var;
                        }
                    case 1751742049:
                        int o7 = t68Var.o();
                        t68Var.O(8);
                        int o8 = t68Var.o();
                        int o9 = t68Var.o();
                        t68Var.O(i2);
                        t68Var.o();
                        t68Var.O(12);
                        wmbVar = new ce0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = t68Var.o();
                        t68Var.O(12);
                        t68Var.o();
                        int o11 = t68Var.o();
                        int o12 = t68Var.o();
                        t68Var.O(i2);
                        int o13 = t68Var.o();
                        int o14 = t68Var.o();
                        t68Var.O(i2);
                        de0Var = new de0(o10, o11, o12, o13, o14, t68Var.o());
                        wmbVar = de0Var;
                        break;
                    case 1852994675:
                        wmbVar = new ymb(t68Var.y(t68Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        wmbVar = de0Var;
                        break;
                }
            } else {
                wmbVar = b(t68Var.o(), t68Var);
            }
            if (wmbVar != null) {
                if (wmbVar.getType() == 1752331379) {
                    i4 = ((de0) wmbVar).a();
                }
                int i6 = i5 + 1;
                int b = su5.b(objArr.length, i6);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i5] = wmbVar;
                i5 = i6;
            }
            t68Var.N(o2);
            t68Var.M(i3);
            i2 = 4;
        }
        return new wd6(i, zu5.o(i5, objArr));
    }

    public final yd0 a(Class cls) {
        xu5 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            yd0 yd0Var = (yd0) listIterator.next();
            if (yd0Var.getClass() == cls) {
                return yd0Var;
            }
        }
        return null;
    }

    @Override // yd0
    public final int getType() {
        return this.b;
    }
}
