// default package

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vd6 implements yd0 {
    public final ii9 a;
    public final int b;

    public vd6(int i, ii9 ii9Var) {
        this.b = i;
        this.a = ii9Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static vd6 b(int i, s68 s68Var) {
        yd0 tmbVar;
        String str;
        int i2 = 4;
        s7e.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i3 = s68Var.c;
        int i4 = -2;
        int i5 = 0;
        while (s68Var.a() > 8) {
            int o = s68Var.o();
            int o2 = s68Var.b + s68Var.o();
            s68Var.M(o2);
            if (o != 1414744396) {
                de0 de0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i4 == 2) {
                            s68Var.O(i2);
                            int o3 = s68Var.o();
                            int o4 = s68Var.o();
                            s68Var.O(i2);
                            int o5 = s68Var.o();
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
                                gs4 gs4Var = new gs4();
                                gs4Var.z = o3;
                                gs4Var.A = o4;
                                gs4Var.s = tm7.n(str);
                                tmbVar = new tmb(new hs4(gs4Var));
                                break;
                            } else {
                                ct8.q(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                tmbVar = de0Var;
                                break;
                            }
                        } else {
                            if (i4 == 1) {
                                int t = s68Var.t();
                                String str2 = t != 1 ? t != 85 ? t != 255 ? t != 8192 ? t != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int t2 = s68Var.t();
                                    int o6 = s68Var.o();
                                    s68Var.O(6);
                                    int t3 = s68Var.t();
                                    String str3 = nmc.a;
                                    int F = nmc.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    int t4 = s68Var.a() > 0 ? s68Var.t() : 0;
                                    gs4 gs4Var2 = new gs4();
                                    gs4Var2.s = tm7.n(str2);
                                    gs4Var2.M = t2;
                                    gs4Var2.O = o6;
                                    if (str2.equals("audio/raw") && F != 0) {
                                        gs4Var2.P = F;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && t4 > 0) {
                                        byte[] bArr = new byte[t4];
                                        s68Var.k(0, t4, bArr);
                                        gs4Var2.v = yu5.u(bArr);
                                    }
                                    tmbVar = new tmb(new hs4(gs4Var2));
                                    break;
                                } else {
                                    ct8.q(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                jqd.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(nmc.K(i4)));
                            }
                            tmbVar = de0Var;
                        }
                    case 1751742049:
                        int o7 = s68Var.o();
                        s68Var.O(8);
                        int o8 = s68Var.o();
                        int o9 = s68Var.o();
                        s68Var.O(i2);
                        s68Var.o();
                        s68Var.O(12);
                        tmbVar = new ce0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = s68Var.o();
                        s68Var.O(12);
                        s68Var.o();
                        int o11 = s68Var.o();
                        int o12 = s68Var.o();
                        s68Var.O(i2);
                        int o13 = s68Var.o();
                        int o14 = s68Var.o();
                        s68Var.O(i2);
                        de0Var = new de0(o10, o11, o12, o13, o14, s68Var.o());
                        tmbVar = de0Var;
                        break;
                    case 1852994675:
                        tmbVar = new vmb(s68Var.y(s68Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        tmbVar = de0Var;
                        break;
                }
            } else {
                tmbVar = b(s68Var.o(), s68Var);
            }
            if (tmbVar != null) {
                if (tmbVar.getType() == 1752331379) {
                    i4 = ((de0) tmbVar).a();
                }
                int i6 = i5 + 1;
                int b = ru5.b(objArr.length, i6);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i5] = tmbVar;
                i5 = i6;
            }
            s68Var.N(o2);
            s68Var.M(i3);
            i2 = 4;
        }
        return new vd6(i, yu5.o(i5, objArr));
    }

    public final yd0 a(Class cls) {
        wu5 listIterator = this.a.listIterator(0);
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
