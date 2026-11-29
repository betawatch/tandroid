// default package

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vk6 extends g10 {
    public static final Logger r = Logger.getLogger(vk6.class.getName());

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0215, code lost:
    
        if (r0.f != false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0217, code lost:
    
        r2 = r6.u(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x021b, code lost:
    
        r15.d(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0246, code lost:
    
        r2.d.N(r2.a.e());
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0252, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0253, code lost:
    
        r2.d.N(r2.a.e());
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x025e, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x021f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0224, code lost:
    
        if (r12.isLoggable(r5) != false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0226, code lost:
    
        r12.log(r5, "ID3 exception occured in frame " + r10 + ": " + r0.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0211, code lost:
    
        if (r13 <= 0) goto L118;
     */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:234:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vk6(BufferedInputStream bufferedInputStream, long j) {
        long j2;
        long j3;
        long j4;
        String str;
        String str2;
        String str3;
        String str4;
        short s;
        short s2;
        byte b;
        boolean z;
        byte b2;
        byte b3;
        int i;
        int i2;
        wn3 wn3Var;
        Logger logger;
        b59 b59Var;
        byte b4;
        Level level = Level.FINEST;
        this.a = "MP3";
        wk6 wk6Var = new wk6(bufferedInputStream);
        wk6Var.d = 0;
        if (cl5.b(wk6Var)) {
            Logger logger2 = cl5.s;
            cl5 cl5Var = new cl5();
            if (cl5.b(wk6Var)) {
                i61 i61Var = new i61((FilterInputStream) wk6Var);
                dl5 dl5Var = new dl5();
                dl5Var.a = 0;
                dl5Var.b = 0;
                dl5Var.c = (byte) 0;
                long j5 = i61Var.b;
                tk3 tk3Var = new tk3((Object) i61Var, (byte) 11);
                byte[] bArr = new byte[3];
                int i3 = 0;
                for (int i4 = 3; i3 < i4; i4 = 3) {
                    long j6 = j5;
                    int read = ((i61) tk3Var.b).read(bArr, i3, 3 - i3);
                    if (read <= 0) {
                        throw new EOFException();
                    }
                    i3 += read;
                    j5 = j6;
                }
                long j7 = j5;
                String str5 = new String(bArr, "ISO-8859-1");
                if (!"ID3".equals(str5)) {
                    throw new yk5("Invalid ID3 identifier: ".concat(str5));
                }
                byte H = tk3Var.H();
                dl5Var.a = H;
                if (H != 2 && H != 3 && H != 4) {
                    throw new yk5(mk9.k(H, "Unsupported ID3v2 version: "));
                }
                byte H2 = tk3Var.H();
                byte H3 = tk3Var.H();
                int M = tk3Var.M();
                int i5 = M + 10;
                dl5Var.b = i5;
                if (H == 2) {
                    boolean z2 = (H3 & 128) != 0;
                    dl5Var.d = (H3 & 64) != 0;
                    z = z2;
                    b2 = H2;
                } else {
                    boolean z3 = (H3 & 128) != 0;
                    if ((H3 & 64) != 0) {
                        z = z3;
                        if (H == 3) {
                            int K = tk3Var.K();
                            tk3Var.H();
                            tk3Var.H();
                            tk3Var.K();
                            b2 = H2;
                            b3 = H3;
                            tk3Var.N(K - 6);
                        } else {
                            b2 = H2;
                            b3 = H3;
                            tk3Var.N(tk3Var.M() - 4);
                        }
                    } else {
                        z = z3;
                        b2 = H2;
                        b3 = H3;
                    }
                    if (H >= 4 && (b3 & 16) != 0) {
                        dl5Var.c = (byte) 10;
                        int i6 = M + 20;
                        dl5Var.b = i6;
                        i = 10;
                        i2 = i6;
                        int i7 = (int) (i61Var.b - j7);
                        cl5Var.a = "ID3";
                        String.format("2.%d.%d", Integer.valueOf(H), Integer.valueOf(b2));
                        if (!dl5Var.d) {
                            throw new yk5("Tag compression is not supported");
                        }
                        if (H >= 4 || !z) {
                            dl5Var = dl5Var;
                            logger = logger2;
                            wn3Var = new wn3(wk6Var, i7, (i2 - i7) - i, dl5Var);
                        } else {
                            int i8 = i2 - i7;
                            byte[] bArr2 = new byte[i8];
                            int i9 = 0;
                            while (i9 < i8) {
                                int read2 = wk6Var.read(bArr2, i9, i8 - i9);
                                if (read2 <= 0) {
                                    throw new EOFException();
                                }
                                i9 += read2;
                            }
                            boolean z4 = false;
                            int i10 = 0;
                            for (int i11 = 0; i11 < i8; i11++) {
                                byte b5 = bArr2[i11];
                                if (!z4 || b5 != 0) {
                                    bArr2[i10] = b5;
                                    i10++;
                                }
                                z4 = b5 == -1;
                            }
                            wn3Var = new wn3(new ByteArrayInputStream(bArr2, 0, i10), i7, i10, dl5Var);
                            logger = logger2;
                        }
                        tk3 tk3Var2 = (tk3) wn3Var.d;
                        b59 b59Var2 = (b59) wn3Var.b;
                        while (true) {
                            try {
                                if (b59Var2.e() <= 10) {
                                    b59Var = b59Var2;
                                    break;
                                }
                                bl5 bl5Var = new bl5(wn3Var);
                                String str6 = bl5Var.a;
                                int i12 = bl5Var.c;
                                b59Var = b59Var2;
                                int i13 = 0;
                                while (true) {
                                    try {
                                        if (i13 >= str6.length()) {
                                            if (i12 == 0) {
                                                break;
                                            }
                                        } else if (str6.charAt(0) != 0) {
                                            break;
                                        } else {
                                            i13++;
                                        }
                                    } catch (yk5 e) {
                                        e = e;
                                        if (logger.isLoggable(level)) {
                                            logger.log(level, "ID3 exception occured: " + e.getMessage());
                                        }
                                        tk3Var2.N(b59Var.e());
                                        b4 = dl5Var.c;
                                        if (b4 > 0) {
                                        }
                                        this.f = cl5Var.f;
                                        this.e = cl5Var.e;
                                        this.d = cl5Var.d;
                                        this.i = cl5Var.i;
                                        this.o = cl5Var.o;
                                        this.p = cl5Var.p;
                                        this.m = cl5Var.m;
                                        this.l = cl5Var.l;
                                        this.k = cl5Var.k;
                                        this.b = cl5Var.b;
                                        this.h = cl5Var.h;
                                        this.n = cl5Var.n;
                                        this.c = cl5Var.c;
                                        this.j = cl5Var.j;
                                        this.g = cl5Var.g;
                                        j2 = this.b;
                                        if (j2 > 0) {
                                        }
                                        try {
                                            v21 v21Var = new v21();
                                            v21Var.a = j - 128;
                                            this.b = b(wk6Var, j, v21Var);
                                        } catch (sk6 e2) {
                                            Logger logger3 = r;
                                            if (logger3.isLoggable(level)) {
                                                logger3.log(level, "Could not determine MP3 duration", (Throwable) e2);
                                            }
                                        }
                                        if (this.c == null) {
                                        }
                                        j3 = wk6Var.b;
                                        j4 = j - 128;
                                        if (j3 <= j4) {
                                        }
                                    }
                                }
                                if (i12 <= b59Var.e()) {
                                    int i14 = 0;
                                    while (true) {
                                        if (i14 >= str6.length()) {
                                            break;
                                        }
                                        if ((str6.charAt(i14) < 'A' || str6.charAt(i14) > 'Z') && (str6.charAt(i14) < '0' || str6.charAt(i14) > '9')) {
                                            break;
                                        } else {
                                            i14++;
                                        }
                                    }
                                    tk3Var2.N(i12);
                                    b59Var2 = b59Var;
                                } else if (logger.isLoggable(level)) {
                                    logger.log(level, "ID3 frame claims to extend frames area");
                                }
                            } catch (yk5 e3) {
                                e = e3;
                                b59Var = b59Var2;
                            }
                        }
                        tk3Var2.N(b59Var.e());
                        b4 = dl5Var.c;
                        if (b4 > 0) {
                            wk6Var.skip(b4);
                        }
                    }
                }
                i2 = i5;
                i = 0;
                int i72 = (int) (i61Var.b - j7);
                cl5Var.a = "ID3";
                String.format("2.%d.%d", Integer.valueOf(H), Integer.valueOf(b2));
                if (!dl5Var.d) {
                }
            }
            this.f = cl5Var.f;
            this.e = cl5Var.e;
            this.d = cl5Var.d;
            this.i = cl5Var.i;
            this.o = cl5Var.o;
            this.p = cl5Var.p;
            this.m = cl5Var.m;
            this.l = cl5Var.l;
            this.k = cl5Var.k;
            this.b = cl5Var.b;
            this.h = cl5Var.h;
            this.n = cl5Var.n;
            this.c = cl5Var.c;
            this.j = cl5Var.j;
            this.g = cl5Var.g;
        }
        j2 = this.b;
        if (j2 > 0 || j2 >= 3600000) {
            v21 v21Var2 = new v21();
            v21Var2.a = j - 128;
            this.b = b(wk6Var, j, v21Var2);
        }
        if (this.c == null && this.f != null && this.d != null) {
            return;
        }
        j3 = wk6Var.b;
        j4 = j - 128;
        if (j3 <= j4) {
            return;
        }
        long j8 = j4 - j3;
        long j9 = 0;
        while (j9 < j8) {
            long skip = wk6Var.skip(j8 - j9);
            if (skip <= 0) {
                throw new EOFException();
            }
            j9 += skip;
        }
        if (!wk5.c(bufferedInputStream)) {
            return;
        }
        if (wk5.c(bufferedInputStream)) {
            byte[] bArr3 = new byte[128];
            int i15 = 0;
            while (i15 < 128) {
                int read3 = bufferedInputStream.read(bArr3, i15, 128 - i15);
                if (read3 <= 0) {
                    throw new EOFException();
                }
                i15 += read3;
            }
            str3 = wk5.b(3, 30, bArr3);
            str4 = wk5.b(33, 30, bArr3);
            String b6 = wk5.b(63, 30, bArr3);
            try {
                s = Short.parseShort(wk5.b(93, 4, bArr3));
            } catch (NumberFormatException unused) {
                s = 0;
            }
            str = wk5.b(97, 30, bArr3);
            int b7 = te4.b(bArr3[127]);
            r2 = b7 != 0 ? te4.d(b7) : null;
            if (bArr3[125] == 0 && (b = bArr3[126]) != 0) {
                s2 = (short) (b & 255);
                str2 = r2;
                r2 = b6;
                if (this.f == null) {
                    this.f = r2;
                }
                if (this.d == null) {
                    this.d = str4;
                }
                if (this.i == null) {
                    this.i = str;
                }
                if (this.h == null) {
                    this.h = str2;
                }
                if (this.c == null) {
                    this.c = str3;
                }
                if (this.j == 0) {
                    this.j = s2;
                }
                if (this.g != 0) {
                    this.g = s;
                    return;
                }
                return;
            }
            str2 = r2;
            r2 = b6;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            s = 0;
        }
        s2 = 0;
        if (this.f == null) {
        }
        if (this.d == null) {
        }
        if (this.i == null) {
        }
        if (this.h == null) {
        }
        if (this.c == null) {
        }
        if (this.j == 0) {
        }
        if (this.g != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:160:0x00db, code lost:
    
        if ((((r8[4] & 255) << 8) | (r8[5] & 255)) != r13.a) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x004e, code lost:
    
        r22 = 1;
        r20 = 3;
        r21 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0162, code lost:
    
        r24 = r4 ? 1 : 0;
        r19 = 2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0326 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long b(wk6 wk6Var, long j, v21 v21Var) {
        int[][] iArr;
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        int i5;
        do4 do4Var;
        int i6;
        int i7;
        int read;
        int i8;
        long j2;
        int i9;
        uk6 uk6Var;
        byte b;
        int read2;
        v21 v21Var2 = v21Var;
        int i10 = -1;
        int read3 = v21Var2.a(wk6Var) ? -1 : wk6Var.read();
        boolean z = 0;
        int i11 = 0;
        while (true) {
            byte b2 = 7;
            iArr = uk6.m;
            i = 4;
            if (read3 == -1) {
                break;
            }
            if (i11 == 255 && (read3 & op7.A3) == 224) {
                wk6Var.mark(2);
                int read4 = v21Var2.a(wk6Var) ? -1 : wk6Var.read();
                if (read4 == -1) {
                    break;
                }
                if (v21Var2.a(wk6Var)) {
                    i3 = 2;
                    read2 = -1;
                } else {
                    i3 = 2;
                    read2 = wk6Var.read();
                }
                if (read2 != -1) {
                    uk6 uk6Var2 = new uk6(read3, read4, read2);
                    wk6Var.reset();
                    wk6Var.mark(uk6Var2.b() + 2);
                    int b3 = uk6Var2.b();
                    byte[] bArr = new byte[b3];
                    bArr[z ? 1 : 0] = -1;
                    c = 3;
                    bArr[1] = (byte) read3;
                    int i12 = b3 - 2;
                    int i13 = z ? 1 : 0;
                    while (i13 < i12) {
                        i5 = 5;
                        try {
                            int read5 = wk6Var.read(bArr, i3 + i13, i12 - i13);
                            if (read5 <= 0) {
                                throw new EOFException();
                            }
                            i13 += read5;
                        } catch (EOFException unused) {
                            i2 = z ? 1 : 0;
                            i4 = 1;
                            do4Var = null;
                            if (do4Var != null) {
                            }
                        }
                    }
                    i5 = 5;
                    do4Var = new do4(uk6Var2, bArr, z, b2);
                    if (uk6Var2.g == 0 && uk6Var2.b == 1) {
                        tk6 tk6Var = new tk6();
                        tk6Var.a = (short) -1;
                        tk6Var.a(bArr[i3]);
                        tk6Var.a(bArr[3]);
                        i4 = 1;
                        int i14 = iArr[uk6Var2.e][uk6Var2.a];
                        int i15 = z ? 1 : 0;
                        int i16 = z;
                        while (i15 < i14) {
                            tk6Var.a(bArr[i15 + 6]);
                            i15++;
                            i16 = i16;
                        }
                        i2 = i16;
                    } else {
                        i2 = z ? 1 : 0;
                        i4 = 1;
                    }
                    int read6 = v21Var2.a(wk6Var) ? -1 : wk6Var.read();
                    int read7 = v21Var2.a(wk6Var) ? -1 : wk6Var.read();
                    if (read6 == -1 || read7 == -1) {
                        break;
                    }
                    if (read6 == 255 && (read7 & op7.c4) == (read3 & op7.c4)) {
                        int read8 = v21Var2.a(wk6Var) ? -1 : wk6Var.read();
                        int read9 = v21Var2.a(wk6Var) ? -1 : wk6Var.read();
                        if (read8 == -1 || read9 == -1) {
                            break;
                        }
                        if (new uk6(read7, read8, read9).d(uk6Var2)) {
                            wk6Var.reset();
                            long j3 = i12;
                            long j4 = 0;
                            while (j4 < j3) {
                                long skip = wk6Var.skip(j3 - j4);
                                if (skip <= 0) {
                                    throw new EOFException();
                                }
                                j4 += skip;
                            }
                        }
                    }
                    wk6Var.reset();
                } else {
                    i2 = z ? 1 : 0;
                    break;
                }
            } else {
                i2 = z ? 1 : 0;
            }
            i11 = read3;
            read3 = v21Var2.a(wk6Var) ? -1 : wk6Var.read();
            z = i2;
        }
        if (do4Var != null) {
            throw new sk6("No audio frame");
        }
        byte[] bArr2 = (byte[]) do4Var.b;
        uk6 uk6Var3 = (uk6) do4Var.c;
        int i17 = iArr[uk6Var3.e][uk6Var3.a];
        int i18 = i17 + 4;
        if (bArr2.length < i17 + 16 || i18 < 0 || bArr2.length < i17 + 12 || !(((b = bArr2[i18]) == 88 && bArr2[i17 + 5] == 105 && bArr2[i17 + 6] == 110 && bArr2[i17 + 7] == 103) || (b == 73 && bArr2[i17 + 5] == 110 && bArr2[i17 + 6] == 102 && bArr2[i17 + 7] == 111))) {
            if (bArr2.length >= 62 && bArr2[36] == 86 && bArr2[37] == 66 && bArr2[38] == 82 && bArr2[39] == 73) {
                i6 = (bArr2[53] & 255) | ((bArr2[50] & 255) << 24) | ((bArr2[51] & 255) << 16) | ((bArr2[52] & 255) << 8);
            }
            i6 = -1;
        } else {
            if ((bArr2[i17 + 11] & 1) != 0) {
                i6 = ((bArr2[i17 + 12] & 255) << 24) | ((bArr2[i17 + 13] & 255) << 16) | ((bArr2[i17 + 14] & 255) << 8) | (bArr2[i17 + 15] & 255);
            }
            i6 = -1;
        }
        if (i6 > 0) {
            return uk6Var3.c(i6 * bArr2.length);
        }
        long length = wk6Var.b - bArr2.length;
        long length2 = bArr2.length;
        int a = uk6Var3.a();
        long j5 = a;
        int c2 = 10000 / ((int) uk6Var3.c(uk6Var3.b()));
        int i19 = i4;
        do4 do4Var2 = do4Var;
        int i20 = i2;
        while (true) {
            uk6 uk6Var4 = (uk6) do4Var2.c;
            if (i19 == c2 && i20 == 0 && j > 0) {
                return uk6Var4.c(j - length);
            }
            wk6Var.mark(i);
            if (v21Var2.a(wk6Var)) {
                i7 = i;
                read = i10;
            } else {
                i7 = i;
                read = wk6Var.read();
            }
            int read10 = v21Var2.a(wk6Var) ? i10 : wk6Var.read();
            if (read == i10 || read10 == i10) {
                i8 = c2;
            } else {
                if (read == 255 && (read10 & op7.A3) == 224) {
                    int read11 = v21Var2.a(wk6Var) ? -1 : wk6Var.read();
                    int read12 = v21Var2.a(wk6Var) ? -1 : wk6Var.read();
                    i8 = c2;
                    if (read11 != -1 && read12 != -1) {
                        try {
                            uk6Var = new uk6(read10, read11, read12);
                            j2 = length;
                            i9 = i5;
                        } catch (sk6 e) {
                            int i21 = wk6Var.d + 1;
                            wk6Var.d = i21;
                            j2 = length;
                            i9 = i5;
                            if (i21 > i9) {
                                throw e;
                            }
                            uk6Var = null;
                        }
                        if (uk6Var != null && uk6Var.d(uk6Var4)) {
                            int b4 = uk6Var.b();
                            byte[] bArr3 = new byte[b4];
                            bArr3[i2] = (byte) read;
                            bArr3[i4] = (byte) read10;
                            bArr3[i3] = (byte) read11;
                            bArr3[c] = (byte) read12;
                            int i22 = b4 - 4;
                            int i23 = i2;
                            while (i23 < i22) {
                                try {
                                    int read13 = wk6Var.read(bArr3, i7 + i23, i22 - i23);
                                    if (read13 <= 0) {
                                        throw new EOFException();
                                    }
                                    i23 += read13;
                                } catch (EOFException unused2) {
                                }
                            }
                            do4Var2 = new do4(uk6Var, bArr3, i2, (byte) 7);
                            if (do4Var2 == null) {
                                return (((length2 * 1000) * i19) << c) / j5;
                            }
                            int a2 = ((uk6) do4Var2.c).a();
                            if (a2 != a) {
                                i20 = i4;
                            }
                            j5 += a2;
                            length2 += ((byte[]) do4Var2.b).length;
                            i19++;
                            v21Var2 = v21Var;
                            i5 = i9;
                            i = i7;
                            c2 = i8;
                            length = j2;
                            i10 = -1;
                            i2 = 0;
                        }
                    }
                } else {
                    i8 = c2;
                    j2 = length;
                    i9 = i5;
                }
                wk6Var.reset();
                do4Var2 = null;
                if (do4Var2 == null) {
                }
            }
            j2 = length;
            i9 = i5;
            do4Var2 = null;
            if (do4Var2 == null) {
            }
        }
    }
}
