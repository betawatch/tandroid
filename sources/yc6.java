// default package

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yc6 implements xd0 {
    public final mh9 a;
    public final int b;

    public yc6(int i, mh9 mh9Var) {
        this.b = i;
        this.a = mh9Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static yc6 b(int i, z58 z58Var) {
        xd0 flbVar;
        String str;
        int i2 = 4;
        s5e.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i3 = z58Var.c;
        int i4 = -2;
        int i5 = 0;
        while (z58Var.a() > 8) {
            int o = z58Var.o();
            int o2 = z58Var.b + z58Var.o();
            z58Var.M(o2);
            if (o != 1414744396) {
                ce0 ce0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i4 == 2) {
                            z58Var.O(i2);
                            int o3 = z58Var.o();
                            int o4 = z58Var.o();
                            z58Var.O(i2);
                            int o5 = z58Var.o();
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
                                tr4 tr4Var = new tr4();
                                tr4Var.z = o3;
                                tr4Var.A = o4;
                                tr4Var.s = gm7.n(str);
                                flbVar = new flb(new ur4(tr4Var));
                                break;
                            } else {
                                k10.p(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                flbVar = ce0Var;
                                break;
                            }
                        } else {
                            if (i4 == 1) {
                                int t = z58Var.t();
                                String str2 = t != 1 ? t != 85 ? t != 255 ? t != 8192 ? t != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int t2 = z58Var.t();
                                    int o6 = z58Var.o();
                                    z58Var.O(6);
                                    int t3 = z58Var.t();
                                    String str3 = wkc.a;
                                    int F = wkc.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    int t4 = z58Var.a() > 0 ? z58Var.t() : 0;
                                    tr4 tr4Var2 = new tr4();
                                    tr4Var2.s = gm7.n(str2);
                                    tr4Var2.M = t2;
                                    tr4Var2.O = o6;
                                    if (str2.equals("audio/raw") && F != 0) {
                                        tr4Var2.P = F;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && t4 > 0) {
                                        byte[] bArr = new byte[t4];
                                        z58Var.k(0, t4, bArr);
                                        tr4Var2.v = cu5.u(bArr);
                                    }
                                    flbVar = new flb(new ur4(tr4Var2));
                                    break;
                                } else {
                                    k10.p(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                ood.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(wkc.K(i4)));
                            }
                            flbVar = ce0Var;
                        }
                    case 1751742049:
                        int o7 = z58Var.o();
                        z58Var.O(8);
                        int o8 = z58Var.o();
                        int o9 = z58Var.o();
                        z58Var.O(i2);
                        z58Var.o();
                        z58Var.O(12);
                        flbVar = new be0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = z58Var.o();
                        z58Var.O(12);
                        z58Var.o();
                        int o11 = z58Var.o();
                        int o12 = z58Var.o();
                        z58Var.O(i2);
                        int o13 = z58Var.o();
                        int o14 = z58Var.o();
                        z58Var.O(i2);
                        ce0Var = new ce0(o10, o11, o12, o13, o14, z58Var.o());
                        flbVar = ce0Var;
                        break;
                    case 1852994675:
                        flbVar = new hlb(z58Var.y(z58Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        flbVar = ce0Var;
                        break;
                }
            } else {
                flbVar = b(z58Var.o(), z58Var);
            }
            if (flbVar != null) {
                if (flbVar.getType() == 1752331379) {
                    i4 = ((ce0) flbVar).a();
                }
                int i6 = i5 + 1;
                int b = vt5.b(objArr.length, i6);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i5] = flbVar;
                i5 = i6;
            }
            z58Var.N(o2);
            z58Var.M(i3);
            i2 = 4;
        }
        return new yc6(i, cu5.o(i5, objArr));
    }

    public final xd0 a(Class cls) {
        au5 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            xd0 xd0Var = (xd0) listIterator.next();
            if (xd0Var.getClass() == cls) {
                return xd0Var;
            }
        }
        return null;
    }

    @Override // xd0
    public final int getType() {
        return this.b;
    }
}
