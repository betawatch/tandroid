// default package

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class yd6 implements yd0 {
    public final li9 a;
    public final int b;

    public yd6(int i, li9 li9Var) {
        this.b = i;
        this.a = li9Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static yd6 b(int i, v68 v68Var) {
        yd0 ymbVar;
        String str;
        int i2 = 4;
        w7e.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i3 = v68Var.c;
        int i4 = -2;
        int i5 = 0;
        while (v68Var.a() > 8) {
            int o = v68Var.o();
            int o2 = v68Var.b + v68Var.o();
            v68Var.M(o2);
            if (o != 1414744396) {
                de0 de0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i4 == 2) {
                            v68Var.O(i2);
                            int o3 = v68Var.o();
                            int o4 = v68Var.o();
                            v68Var.O(i2);
                            int o5 = v68Var.o();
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
                                hs4Var.s = wm7.n(str);
                                ymbVar = new ymb(new is4(hs4Var));
                                break;
                            } else {
                                ft8.q(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                ymbVar = de0Var;
                                break;
                            }
                        } else {
                            if (i4 == 1) {
                                int t = v68Var.t();
                                String str2 = t != 1 ? t != 85 ? t != 255 ? t != 8192 ? t != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int t2 = v68Var.t();
                                    int o6 = v68Var.o();
                                    v68Var.O(6);
                                    int t3 = v68Var.t();
                                    String str3 = smc.a;
                                    int F = smc.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    int t4 = v68Var.a() > 0 ? v68Var.t() : 0;
                                    hs4 hs4Var2 = new hs4();
                                    hs4Var2.s = wm7.n(str2);
                                    hs4Var2.M = t2;
                                    hs4Var2.O = o6;
                                    if (str2.equals("audio/raw") && F != 0) {
                                        hs4Var2.P = F;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && t4 > 0) {
                                        byte[] bArr = new byte[t4];
                                        v68Var.k(0, t4, bArr);
                                        hs4Var2.v = bv5.u(bArr);
                                    }
                                    ymbVar = new ymb(new is4(hs4Var2));
                                    break;
                                } else {
                                    ft8.q(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                nqd.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(smc.K(i4)));
                            }
                            ymbVar = de0Var;
                        }
                    case 1751742049:
                        int o7 = v68Var.o();
                        v68Var.O(8);
                        int o8 = v68Var.o();
                        int o9 = v68Var.o();
                        v68Var.O(i2);
                        v68Var.o();
                        v68Var.O(12);
                        ymbVar = new ce0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = v68Var.o();
                        v68Var.O(12);
                        v68Var.o();
                        int o11 = v68Var.o();
                        int o12 = v68Var.o();
                        v68Var.O(i2);
                        int o13 = v68Var.o();
                        int o14 = v68Var.o();
                        v68Var.O(i2);
                        de0Var = new de0(o10, o11, o12, o13, o14, v68Var.o());
                        ymbVar = de0Var;
                        break;
                    case 1852994675:
                        ymbVar = new anb(v68Var.y(v68Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        ymbVar = de0Var;
                        break;
                }
            } else {
                ymbVar = b(v68Var.o(), v68Var);
            }
            if (ymbVar != null) {
                if (ymbVar.getType() == 1752331379) {
                    i4 = ((de0) ymbVar).a();
                }
                int i6 = i5 + 1;
                int b = uu5.b(objArr.length, i6);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i5] = ymbVar;
                i5 = i6;
            }
            v68Var.N(o2);
            v68Var.M(i3);
            i2 = 4;
        }
        return new yd6(i, bv5.o(i5, objArr));
    }

    public final yd0 a(Class cls) {
        zu5 listIterator = this.a.listIterator(0);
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
