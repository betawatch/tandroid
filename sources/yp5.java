// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class yp5 extends l7f {
    public static final ea5 b = new ea5((byte) 2);
    public static final ea5 c = new ea5((byte) 3);
    public final wp5 a;

    public yp5(wp5 wp5Var) {
        this.a = wp5Var;
    }

    public static wo d(l48 l48Var, int i, int i2) {
        int v;
        String concat;
        int A = l48Var.A();
        Charset s = s(A);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        l48Var.k(0, i3, bArr);
        if (i2 == 2) {
            concat = "image/" + wzd.c(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(concat)) {
                concat = "image/jpeg";
            }
            v = 2;
        } else {
            v = v(0, bArr);
            String c2 = wzd.c(new String(bArr, 0, v, StandardCharsets.ISO_8859_1));
            concat = c2.indexOf(47) == -1 ? "image/".concat(c2) : c2;
        }
        int i4 = bArr[v + 1] & 255;
        int i5 = v + 2;
        int u = u(i5, A, bArr);
        String str = new String(bArr, i5, u - i5, s);
        int r = r(A) + u;
        return new wo(i4, concat, str, i3 <= r ? wjc.b : Arrays.copyOfRange(bArr, r, i3));
    }

    public static tk1 e(l48 l48Var, int i, int i2, boolean z, int i3, wp5 wp5Var) {
        int i4 = l48Var.b;
        int v = v(i4, l48Var.a);
        String str = new String(l48Var.a, i4, v - i4, StandardCharsets.ISO_8859_1);
        l48Var.N(v + 1);
        int m = l48Var.m();
        int m2 = l48Var.m();
        if (m > m2) {
            return null;
        }
        long C = l48Var.C();
        if (C == 4294967295L) {
            C = -1;
        }
        long C2 = l48Var.C();
        long j = C2 == 4294967295L ? -1L : C2;
        ArrayList arrayList = new ArrayList();
        int i5 = i4 + i;
        while (l48Var.b < i5) {
            zp5 h = h(i2, l48Var, z, i3, wp5Var);
            if (h != null) {
                arrayList.add(h);
            }
        }
        return new tk1(str, m, m2, C, j, (zp5[]) arrayList.toArray(new zp5[0]));
    }

    public static vk1 f(l48 l48Var, int i, int i2, boolean z, int i3, wp5 wp5Var) {
        int i4 = l48Var.b;
        int v = v(i4, l48Var.a);
        String str = new String(l48Var.a, i4, v - i4, StandardCharsets.ISO_8859_1);
        l48Var.N(v + 1);
        int A = l48Var.A();
        boolean z2 = (A & 2) != 0;
        boolean z3 = (A & 1) != 0;
        int A2 = l48Var.A();
        String[] strArr = new String[A2];
        for (int i5 = 0; i5 < A2; i5++) {
            int i6 = l48Var.b;
            int v2 = v(i6, l48Var.a);
            strArr[i5] = new String(l48Var.a, i6, v2 - i6, StandardCharsets.ISO_8859_1);
            l48Var.N(v2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = i4 + i;
        while (l48Var.b < i7) {
            zp5 h = h(i2, l48Var, z, i3, wp5Var);
            if (h != null) {
                arrayList.add(h);
            }
        }
        return new vk1(str, z2, z3, strArr, (zp5[]) arrayList.toArray(new zp5[0]));
    }

    public static uo2 g(int i, l48 l48Var) {
        if (i < 4) {
            return null;
        }
        int A = l48Var.A();
        Charset s = s(A);
        byte[] bArr = new byte[3];
        l48Var.k(0, 3, bArr);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        l48Var.k(0, i2, bArr2);
        int u = u(0, A, bArr2);
        String str2 = new String(bArr2, 0, u, s);
        int r = r(A) + u;
        return new uo2(str, str2, l(bArr2, r, u(r, A, bArr2), s));
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x0195, code lost:
    
        if (r5 == 67) goto L133;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0247  */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [zp5] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24, types: [l48] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [l48] */
    /* JADX WARN: Type inference failed for: r1v8, types: [l48] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zp5 h(int i, l48 l48Var, boolean z, int i2, wp5 wp5Var) {
        int E;
        int i3;
        ?? r1;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i4;
        int i5;
        int i6;
        Throwable th;
        ?? r12;
        l48 l48Var2;
        jk7 ij0Var;
        int i7 = i;
        int A = l48Var.A();
        int A2 = l48Var.A();
        int A3 = l48Var.A();
        int A4 = i7 >= 3 ? l48Var.A() : 0;
        if (i7 == 4) {
            E = l48Var.E();
            if (!z) {
                E = (((E >> 24) & rt7.d4) << 21) | (E & rt7.d4) | (((E >> 8) & rt7.d4) << 7) | (((E >> 16) & rt7.d4) << 14);
            }
        } else {
            E = i7 == 3 ? l48Var.E() : l48Var.D();
        }
        int i8 = E;
        int H = i7 >= 3 ? l48Var.H() : 0;
        if (A == 0 && A2 == 0 && A3 == 0 && A4 == 0 && i8 == 0 && H == 0) {
            l48Var.N(l48Var.c);
            return null;
        }
        int i9 = l48Var.b + i8;
        if (i9 > l48Var.c) {
            qnd.f("Id3Decoder", "Frame size exceeds remaining tag data");
            l48Var.N(l48Var.c);
            return null;
        }
        if (wp5Var != null) {
            boolean a = wp5Var.a(i7, A, A2, A3, A4);
            i7 = i7;
            r1 = A;
            i3 = A2;
            if (!a) {
                l48Var.N(i9);
                return null;
            }
        } else {
            i3 = A2;
            r1 = A;
        }
        if (i7 == 3) {
            z2 = (H & 128) != 0;
            z5 = (H & 64) != 0;
            z6 = false;
            z4 = (H & 32) != 0;
            z3 = z2;
        } else if (i7 == 4) {
            boolean z7 = (H & 64) != 0;
            boolean z8 = (H & 8) != 0;
            z5 = (H & 4) != 0;
            z6 = (H & 2) != 0;
            z3 = (H & 1) != 0;
            boolean z9 = z8;
            z4 = z7;
            z2 = z9;
        } else {
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
        }
        if (z2 || z5) {
            qnd.f("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            l48Var.N(i9);
            return null;
        }
        if (z4) {
            i8--;
            l48Var.O(1);
        }
        if (z3) {
            i8 -= 4;
            l48Var.O(4);
        }
        if (z6) {
            i8 = w(i8, l48Var);
        }
        try {
            try {
            } catch (Throwable th2) {
                th = th2;
                r1 = l48Var;
            }
        } catch (Exception | OutOfMemoryError e) {
            e = e;
            int i10 = i8;
            i8 = i3;
            i3 = i10;
            i4 = r1;
            i5 = A3;
            i6 = A4;
            r1 = l48Var;
            th = null;
        }
        if (r1 == 84 && i3 == 88 && A3 == 88 && (i7 == 2 || A4 == 88)) {
            ij0Var = o(i8, l48Var);
        } else if (r1 == 84) {
            ij0Var = m(i8, l48Var, t(i7, r1, i3, A3, A4));
        } else if (r1 == 87 && i3 == 88 && A3 == 88 && (i7 == 2 || A4 == 88)) {
            ij0Var = q(i8, l48Var);
        } else if (r1 == 87) {
            ij0Var = p(i8, l48Var, t(i7, r1, i3, A3, A4));
        } else {
            if (r1 != 80 || i3 != 82 || A3 != 73 || A4 != 86) {
                th = null;
                try {
                } catch (Exception | OutOfMemoryError e2) {
                    e = e2;
                    int i11 = i8;
                    i8 = i3;
                    i3 = i11;
                    i4 = r1;
                    i5 = A3;
                    i6 = A4;
                    r1 = l48Var;
                }
                if (r1 == 71 && i3 == 69 && A3 == 79 && (A4 == 66 || i7 == 2)) {
                    ij0Var = i(i8, l48Var);
                } else {
                    if (i7 != 2) {
                        if (r1 == 65) {
                            if (i3 == 80) {
                                if (A3 == 73) {
                                }
                            }
                        }
                        if (r1 == 67) {
                        }
                        if (r1 != 67) {
                        }
                        int i12 = i8;
                        i8 = i3;
                        i3 = i12;
                        i4 = r1;
                        i5 = A3;
                        i6 = A4;
                        if (i4 != 67) {
                        }
                        i7 = i;
                        l48Var2 = l48Var;
                        if (i4 != 77) {
                        }
                        String t = t(i7, i4, i8, i5, i6);
                        byte[] bArr = new byte[i3];
                        l48Var2.k(0, i3, bArr);
                        ij0Var = new ij0(t, bArr);
                        r1 = l48Var2;
                        r1.N(i9);
                        r12 = ij0Var;
                        e = th;
                        if (r12 == 0) {
                        }
                        return r12;
                    }
                    if (r1 == 80 && i3 == 73 && A3 == 67) {
                        ij0Var = d(l48Var, i8, i7);
                    }
                    if (r1 == 67 || i3 != 79 || A3 != 77 || (A4 != 77 && i7 != 2)) {
                        if (r1 != 67 && i3 == 72 && A3 == 65 && A4 == 80) {
                            int i13 = i8;
                            i8 = i3;
                            i3 = i13;
                            i4 = r1;
                            i5 = A3;
                            i6 = A4;
                            try {
                                ij0Var = e(l48Var, i3, i7, z, i2, wp5Var);
                                i7 = i;
                                r1 = l48Var;
                            } catch (Exception e3) {
                                e = e3;
                                i7 = i;
                                r1 = l48Var;
                                r1.N(i9);
                                r12 = th;
                                if (r12 == 0) {
                                }
                                return r12;
                            } catch (OutOfMemoryError e4) {
                                e = e4;
                                i7 = i;
                                r1 = l48Var;
                                r1.N(i9);
                                r12 = th;
                                if (r12 == 0) {
                                }
                                return r12;
                            } catch (Throwable th3) {
                                th = th3;
                                r1 = l48Var;
                                r1.N(i9);
                                throw th;
                            }
                        } else {
                            int i122 = i8;
                            i8 = i3;
                            i3 = i122;
                            i4 = r1;
                            i5 = A3;
                            i6 = A4;
                            try {
                                if (i4 != 67 && i8 == 84 && i5 == 79 && i6 == 67) {
                                    i7 = i;
                                    l48 l48Var3 = l48Var;
                                    ij0Var = f(l48Var3, i3, i7, z, i2, wp5Var);
                                    r1 = l48Var3;
                                } else {
                                    i7 = i;
                                    l48Var2 = l48Var;
                                    if (i4 != 77 && i8 == 76 && i5 == 76 && i6 == 84) {
                                        ij0Var = j(i3, l48Var2);
                                        r1 = l48Var2;
                                    } else {
                                        String t2 = t(i7, i4, i8, i5, i6);
                                        byte[] bArr2 = new byte[i3];
                                        l48Var2.k(0, i3, bArr2);
                                        ij0Var = new ij0(t2, bArr2);
                                        r1 = l48Var2;
                                    }
                                }
                            } catch (Exception e5) {
                                e = e5;
                                r1.N(i9);
                                r12 = th;
                                if (r12 == 0) {
                                }
                                return r12;
                            } catch (OutOfMemoryError e6) {
                                e = e6;
                                r1.N(i9);
                                r12 = th;
                                if (r12 == 0) {
                                }
                                return r12;
                            } catch (Throwable th4) {
                                th = th4;
                                r1.N(i9);
                                throw th;
                            }
                        }
                        r1.N(i9);
                        r12 = ij0Var;
                        e = th;
                        if (r12 == 0) {
                            qnd.g("Id3Decoder", "Failed to decode frame: id=" + t(i7, i4, i8, i5, i6) + ", frameSize=" + i3, e);
                        }
                        return r12;
                    }
                    ij0Var = g(i8, l48Var);
                }
                int i14 = i8;
                i8 = i3;
                i3 = i14;
                i4 = r1;
                i5 = A3;
                i6 = A4;
                r1 = l48Var;
                r1.N(i9);
                r12 = ij0Var;
                e = th;
                if (r12 == 0) {
                }
                return r12;
            }
            ij0Var = k(i8, l48Var);
        }
        int i15 = i8;
        i8 = i3;
        i3 = i15;
        i4 = r1;
        i5 = A3;
        i6 = A4;
        r1 = l48Var;
        th = null;
        r1.N(i9);
        r12 = ij0Var;
        e = th;
        if (r12 == 0) {
        }
        return r12;
    }

    public static gy4 i(int i, l48 l48Var) {
        int A = l48Var.A();
        Charset s = s(A);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        l48Var.k(0, i2, bArr);
        int v = v(0, bArr);
        String n = uk7.n(new String(bArr, 0, v, StandardCharsets.ISO_8859_1));
        int i3 = v + 1;
        int u = u(i3, A, bArr);
        String l = l(bArr, i3, u, s);
        int r = r(A) + u;
        int u2 = u(r, A, bArr);
        String l2 = l(bArr, r, u2, s);
        int r2 = r(A) + u2;
        return new gy4(n, i2 <= r2 ? wjc.b : Arrays.copyOfRange(bArr, r2, i2), l, l2);
    }

    public static dl7 j(int i, l48 l48Var) {
        int H = l48Var.H();
        int D = l48Var.D();
        int D2 = l48Var.D();
        int A = l48Var.A();
        int A2 = l48Var.A();
        af1 af1Var = new af1();
        af1Var.k(l48Var);
        int i2 = ((i - 10) << 3) / (A + A2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int f = af1Var.f(A);
            int f2 = af1Var.f(A2);
            iArr[i3] = f;
            iArr2[i3] = f2;
        }
        return new dl7(H, D, D2, iArr, iArr2);
    }

    public static pt8 k(int i, l48 l48Var) {
        byte[] bArr = new byte[i];
        l48Var.k(0, i, bArr);
        int v = v(0, bArr);
        String str = new String(bArr, 0, v, StandardCharsets.ISO_8859_1);
        int i2 = v + 1;
        return new pt8(str, i <= i2 ? wjc.b : Arrays.copyOfRange(bArr, i2, i));
    }

    public static String l(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    public static usb m(int i, l48 l48Var, String str) {
        if (i < 1) {
            return null;
        }
        int A = l48Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        l48Var.k(0, i2, bArr);
        return new usb(str, null, n(A, 0, bArr));
    }

    public static yf9 n(int i, int i2, byte[] bArr) {
        if (i2 >= bArr.length) {
            return rs5.u("");
        }
        os5 p = rs5.p();
        int u = u(i2, i, bArr);
        while (i2 < u) {
            p.c(new String(bArr, i2, u - i2, s(i)));
            i2 = r(i) + u;
            u = u(i2, i, bArr);
        }
        yf9 f = p.f();
        return f.isEmpty() ? rs5.u("") : f;
    }

    public static usb o(int i, l48 l48Var) {
        if (i < 1) {
            return null;
        }
        int A = l48Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        l48Var.k(0, i2, bArr);
        int u = u(0, A, bArr);
        return new usb("TXXX", new String(bArr, 0, u, s(A)), n(A, r(A) + u, bArr));
    }

    public static hic p(int i, l48 l48Var, String str) {
        byte[] bArr = new byte[i];
        l48Var.k(0, i, bArr);
        return new hic(str, null, new String(bArr, 0, v(0, bArr), StandardCharsets.ISO_8859_1));
    }

    public static hic q(int i, l48 l48Var) {
        if (i < 1) {
            return null;
        }
        int A = l48Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        l48Var.k(0, i2, bArr);
        int u = u(0, A, bArr);
        String str = new String(bArr, 0, u, s(A));
        int r = r(A) + u;
        return new hic("WXXX", str, l(bArr, r, v(r, bArr), StandardCharsets.ISO_8859_1));
    }

    public static int r(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    public static Charset s(int i) {
        return i != 1 ? i != 2 ? i != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8 : StandardCharsets.UTF_16BE : StandardCharsets.UTF_16;
    }

    public static String t(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    public static int u(int i, int i2, byte[] bArr) {
        int v = v(i, bArr);
        if (i2 == 0 || i2 == 3) {
            return v;
        }
        while (v < bArr.length - 1) {
            if ((v - i) % 2 == 0 && bArr[v + 1] == 0) {
                return v;
            }
            v = v(v + 1, bArr);
        }
        return bArr.length;
    }

    public static int v(int i, byte[] bArr) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    public static int w(int i, l48 l48Var) {
        byte[] bArr = l48Var.a;
        int i2 = l48Var.b;
        int i3 = i2;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i2 + i) {
                return i;
            }
            if ((bArr[i3] & 255) == 255 && bArr[i4] == 0) {
                System.arraycopy(bArr, i3 + 2, bArr, i4, (i - (i3 - i2)) - 2);
                i--;
            }
            i3 = i4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x007a, code lost:
    
        if ((r10 & 128) == 0) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0082 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:3:0x0006, B:7:0x0013, B:20:0x0039, B:22:0x0041, B:27:0x0063, B:30:0x006a, B:34:0x0082, B:35:0x0084, B:37:0x0089, B:41:0x0097, B:47:0x0071, B:50:0x0078, B:54:0x0020), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0089 A[Catch: all -> 0x00a0, TRY_LEAVE, TryCatch #0 {all -> 0x00a0, blocks: (B:3:0x0006, B:7:0x0013, B:20:0x0039, B:22:0x0041, B:27:0x0063, B:30:0x006a, B:34:0x0082, B:35:0x0084, B:37:0x0089, B:41:0x0097, B:47:0x0071, B:50:0x0078, B:54:0x0020), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0092 A[ADDED_TO_REGION, EDGE_INSN: B:43:0x0092->B:24:0x0092 BREAK  A[LOOP:0: B:2:0x0006->B:41:0x0097], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean x(l48 l48Var, int i, int i2, boolean z) {
        int D;
        long D2;
        int i3;
        int i4;
        int i5 = l48Var.b;
        while (true) {
            try {
                boolean z2 = true;
                if (l48Var.a() >= i2) {
                    if (i >= 3) {
                        D = l48Var.m();
                        D2 = l48Var.C();
                        i3 = l48Var.H();
                    } else {
                        D = l48Var.D();
                        D2 = l48Var.D();
                        i3 = 0;
                    }
                    if (D == 0 && D2 == 0 && i3 == 0) {
                        break;
                    }
                    if (i == 4 && !z) {
                        if ((8421504 & D2) != 0) {
                            break;
                        }
                        D2 = (((D2 >> 24) & 255) << 21) | (D2 & 255) | (((D2 >> 8) & 255) << 7) | (((D2 >> 16) & 255) << 14);
                    }
                    if (i == 4) {
                        i4 = (i3 & 64) != 0 ? 1 : 0;
                        if ((i3 & 1) != 0) {
                            if (z2) {
                                i4 += 4;
                            }
                            if (D2 < i4 || l48Var.a() < D2) {
                                break;
                                break;
                            }
                            l48Var.O((int) D2);
                        }
                        z2 = false;
                        if (z2) {
                        }
                        if (D2 < i4) {
                            break;
                        }
                        l48Var.O((int) D2);
                    } else {
                        if (i == 3) {
                            i4 = (i3 & 32) != 0 ? 1 : 0;
                        } else {
                            i4 = 0;
                            z2 = false;
                        }
                        if (z2) {
                        }
                        if (D2 < i4) {
                        }
                    }
                } else {
                    break;
                }
            } finally {
                l48Var.N(i5);
            }
        }
        return false;
    }

    @Override // l7f
    public final lk7 b(nk7 nk7Var, ByteBuffer byteBuffer) {
        return c(byteBuffer.limit(), byteBuffer.array());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lk7 c(int i, byte[] bArr) {
        xp5 xp5Var;
        ArrayList arrayList = new ArrayList();
        l48 l48Var = new l48(i, bArr);
        boolean z = false;
        if (l48Var.a() < 10) {
            qnd.f("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int D = l48Var.D();
            if (D != 4801587) {
                qnd.f("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(D))));
            } else {
                int A = l48Var.A();
                if (A >= 2 && A <= 4) {
                    l48Var.O(1);
                    int A2 = l48Var.A();
                    int z2 = l48Var.z();
                    if (A == 2) {
                        if ((A2 & 64) != 0) {
                            qnd.f("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                        }
                    } else if (A == 3) {
                        if ((A2 & 64) != 0) {
                            int m = l48Var.m();
                            l48Var.O(m);
                            z2 -= m + 4;
                        }
                    } else if (A == 4) {
                        if ((A2 & 64) != 0) {
                            int z3 = l48Var.z();
                            l48Var.O(z3 - 4);
                            z2 -= z3;
                        }
                        if ((A2 & 16) != 0) {
                            z2 -= 10;
                        }
                    }
                    xp5Var = new xp5(A, z2, A < 4 && (A2 & 128) != 0);
                    if (xp5Var != null) {
                        return null;
                    }
                    short s = xp5Var.a;
                    int i2 = l48Var.b;
                    int i3 = s == 2 ? 6 : 10;
                    int i4 = xp5Var.c;
                    if (xp5Var.b) {
                        i4 = w(i4, l48Var);
                    }
                    l48Var.M(i2 + i4);
                    if (!x(l48Var, s, i3, false)) {
                        if (s != 4 || !x(l48Var, 4, i3, true)) {
                            a10.p(s, "Failed to validate ID3 tag with majorVersion=", "Id3Decoder");
                            return null;
                        }
                        z = true;
                    }
                    while (l48Var.a() >= i3) {
                        zp5 h = h(s, l48Var, z, i3, this.a);
                        if (h != null) {
                            arrayList.add(h);
                        }
                    }
                    return new lk7(arrayList);
                }
                a10.p(A, "Skipped ID3 tag with unsupported majorVersion=", "Id3Decoder");
            }
        }
        xp5Var = null;
        if (xp5Var != null) {
        }
    }
}
