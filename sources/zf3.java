// default package

import java.nio.ByteBuffer;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class zf3 {
    public static final xu5 a = new xu5("CLOSED");

    public static void a(rd rdVar, rd rdVar2) {
        boolean j0;
        int[] iArr = {0};
        do {
            j0 = rdVar.j0(iArr[0]);
            iArr[0] = iArr[0] + 1;
            int p0 = rdVar.p0(iArr, 2);
            if (p0 == 0) {
                int i = ((iArr[0] + 7) & (-8)) / 8;
                int g0 = (rdVar.g0(i) & 255) + ((rdVar.g0(i + 1) & 255) << 8);
                int i2 = i + 4;
                rdVar2.getClass();
                byte[] array = ((ByteBuffer) rdVar.c).array();
                int capacity = ((ByteBuffer) rdVar2.c).capacity();
                int i3 = rdVar2.b + g0;
                if (capacity < i3) {
                    rdVar2.d0(i3 + 1024);
                }
                ((ByteBuffer) rdVar2.c).put(array, i2, g0);
                rdVar2.b += g0;
                iArr[0] = (i2 + g0) << 3;
            } else if (p0 == 1) {
                c(rdVar, iArr, rdVar2, fn4.e, an4.e);
            } else {
                if (p0 != 2) {
                    throw new y40(String.format("[%s] Bad compression type '11' at the bit index '%d'.", zf3.class.getSimpleName(), Integer.valueOf(iArr[0])));
                }
                ar[] arVarArr = new ar[2];
                ag3.d(rdVar, iArr, arVarArr);
                c(rdVar, iArr, rdVar2, arVarArr[0], arVarArr[1]);
            }
            if (rdVar.b <= iArr[0] / 8) {
                j0 = true;
            }
        } while (!j0);
    }

    public static final Object b(k6a k6aVar, long j, ov4 ov4Var) {
        while (true) {
            k6a k6aVar2 = k6aVar;
            while (true) {
                if (k6aVar2.d >= j && !k6aVar2.d()) {
                    return k6aVar2;
                }
                Object objectVolatile = wx.a.getObjectVolatile(k6aVar2, nt2.a);
                xu5 xu5Var = a;
                if (objectVolatile == xu5Var) {
                    return xu5Var;
                }
                k6aVar = (k6a) ((nt2) objectVolatile);
                if (k6aVar == null) {
                    k6a k6aVar3 = (k6a) ov4Var.invoke(Long.valueOf(k6aVar2.d + 1), k6aVar2);
                    while (true) {
                        Unsafe unsafe = wx.a;
                        long j2 = nt2.a;
                        if (unsafe.compareAndSwapObject(k6aVar2, j2, (Object) null, k6aVar3)) {
                            if (k6aVar2.d()) {
                                k6aVar2.e();
                            }
                            k6aVar2 = k6aVar3;
                        } else if (unsafe.getObjectVolatile(k6aVar2, j2) != null) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public static void c(rd rdVar, int[] iArr, rd rdVar2, ar arVar, ar arVar2) {
        while (true) {
            int p = arVar.p(rdVar, iArr);
            if (p == 256) {
                return;
            }
            if (p < 0 || p > 255) {
                int e = ag3.e(rdVar, iArr, p);
                int c = ag3.c(rdVar, iArr, arVar2);
                int i = rdVar2.b;
                byte[] bArr = new byte[e];
                int i2 = i - c;
                int i3 = 0;
                int i4 = i2;
                while (i3 < e) {
                    if (i <= i4) {
                        i4 = i2;
                    }
                    bArr[i3] = rdVar2.g0(i4);
                    i3++;
                    i4++;
                }
                rdVar2.o0(bArr);
            } else {
                rdVar2.n0(p);
            }
        }
    }
}
