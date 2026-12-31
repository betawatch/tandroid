// default package

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xm6 extends c20 {
    public static final Logger r = Logger.getLogger(xm6.class.getName());

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0215, code lost:
    
        if (r0.f != false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0217, code lost:
    
        r2 = r6.r(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x021b, code lost:
    
        r15.d(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0246, code lost:
    
        r2.d.D(r2.a.f());
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0252, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0253, code lost:
    
        r2.d.D(r2.a.f());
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
    public xm6(BufferedInputStream bufferedInputStream, long j) {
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
        oh2 oh2Var;
        Logger logger;
        m79 m79Var;
        byte b4;
        Level level = Level.FINEST;
        this.a = "MP3";
        ym6 ym6Var = new ym6(bufferedInputStream);
        ym6Var.d = 0;
        if (rm5.b(ym6Var)) {
            Logger logger2 = rm5.s;
            rm5 rm5Var = new rm5();
            if (rm5.b(ym6Var)) {
                q61 q61Var = new q61((FilterInputStream) ym6Var);
                sm5 sm5Var = new sm5();
                sm5Var.a = 0;
                sm5Var.b = 0;
                sm5Var.c = (byte) 0;
                long j5 = q61Var.b;
                bn3 bn3Var = new bn3((Object) q61Var, (byte) 11);
                byte[] bArr = new byte[3];
                int i3 = 0;
                for (int i4 = 3; i3 < i4; i4 = 3) {
                    long j6 = j5;
                    int read = ((q61) bn3Var.b).read(bArr, i3, 3 - i3);
                    if (read <= 0) {
                        throw new EOFException();
                    }
                    i3 += read;
                    j5 = j6;
                }
                long j7 = j5;
                String str5 = new String(bArr, "ISO-8859-1");
                if (!"ID3".equals(str5)) {
                    throw new nm5("Invalid ID3 identifier: ".concat(str5));
                }
                byte u = bn3Var.u();
                sm5Var.a = u;
                if (u != 2 && u != 3 && u != 4) {
                    throw new nm5(loa.k(u, "Unsupported ID3v2 version: "));
                }
                byte u2 = bn3Var.u();
                byte u3 = bn3Var.u();
                int y = bn3Var.y();
                int i5 = y + 10;
                sm5Var.b = i5;
                if (u == 2) {
                    boolean z2 = (u3 & 128) != 0;
                    sm5Var.d = (u3 & 64) != 0;
                    z = z2;
                    b2 = u2;
                } else {
                    boolean z3 = (u3 & 128) != 0;
                    if ((u3 & 64) != 0) {
                        z = z3;
                        if (u == 3) {
                            int w = bn3Var.w();
                            bn3Var.u();
                            bn3Var.u();
                            bn3Var.w();
                            b2 = u2;
                            b3 = u3;
                            bn3Var.D(w - 6);
                        } else {
                            b2 = u2;
                            b3 = u3;
                            bn3Var.D(bn3Var.y() - 4);
                        }
                    } else {
                        z = z3;
                        b2 = u2;
                        b3 = u3;
                    }
                    if (u >= 4 && (b3 & 16) != 0) {
                        sm5Var.c = (byte) 10;
                        int i6 = y + 20;
                        sm5Var.b = i6;
                        i = 10;
                        i2 = i6;
                        int i7 = (int) (q61Var.b - j7);
                        rm5Var.a = "ID3";
                        String.format("2.%d.%d", Integer.valueOf(u), Integer.valueOf(b2));
                        if (!sm5Var.d) {
                            throw new nm5("Tag compression is not supported");
                        }
                        if (u >= 4 || !z) {
                            sm5Var = sm5Var;
                            logger = logger2;
                            oh2Var = new oh2(ym6Var, i7, (i2 - i7) - i, sm5Var);
                        } else {
                            int i8 = i2 - i7;
                            byte[] bArr2 = new byte[i8];
                            int i9 = 0;
                            while (i9 < i8) {
                                int read2 = ym6Var.read(bArr2, i9, i8 - i9);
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
                            oh2Var = new oh2(new ByteArrayInputStream(bArr2, 0, i10), i7, i10, sm5Var);
                            logger = logger2;
                        }
                        bn3 bn3Var2 = (bn3) oh2Var.d;
                        m79 m79Var2 = (m79) oh2Var.b;
                        while (true) {
                            try {
                                if (m79Var2.f() <= 10) {
                                    m79Var = m79Var2;
                                    break;
                                }
                                qm5 qm5Var = new qm5(oh2Var);
                                String str6 = qm5Var.a;
                                int i12 = qm5Var.c;
                                m79Var = m79Var2;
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
                                    } catch (nm5 e) {
                                        e = e;
                                        if (logger.isLoggable(level)) {
                                            logger.log(level, "ID3 exception occured: " + e.getMessage());
                                        }
                                        bn3Var2.D(m79Var.f());
                                        b4 = sm5Var.c;
                                        if (b4 > 0) {
                                        }
                                        this.f = rm5Var.f;
                                        this.e = rm5Var.e;
                                        this.d = rm5Var.d;
                                        this.i = rm5Var.i;
                                        this.o = rm5Var.o;
                                        this.p = rm5Var.p;
                                        this.m = rm5Var.m;
                                        this.l = rm5Var.l;
                                        this.k = rm5Var.k;
                                        this.b = rm5Var.b;
                                        this.h = rm5Var.h;
                                        this.n = rm5Var.n;
                                        this.c = rm5Var.c;
                                        this.j = rm5Var.j;
                                        this.g = rm5Var.g;
                                        j2 = this.b;
                                        if (j2 > 0) {
                                        }
                                        try {
                                            d31 d31Var = new d31();
                                            d31Var.a = j - 128;
                                            this.b = b(ym6Var, j, d31Var);
                                        } catch (um6 e2) {
                                            Logger logger3 = r;
                                            if (logger3.isLoggable(level)) {
                                                logger3.log(level, "Could not determine MP3 duration", (Throwable) e2);
                                            }
                                        }
                                        if (this.c == null) {
                                        }
                                        j3 = ym6Var.b;
                                        j4 = j - 128;
                                        if (j3 <= j4) {
                                        }
                                    }
                                }
                                if (i12 <= m79Var.f()) {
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
                                    bn3Var2.D(i12);
                                    m79Var2 = m79Var;
                                } else if (logger.isLoggable(level)) {
                                    logger.log(level, "ID3 frame claims to extend frames area");
                                }
                            } catch (nm5 e3) {
                                e = e3;
                                m79Var = m79Var2;
                            }
                        }
                        bn3Var2.D(m79Var.f());
                        b4 = sm5Var.c;
                        if (b4 > 0) {
                            ym6Var.skip(b4);
                        }
                    }
                }
                i2 = i5;
                i = 0;
                int i72 = (int) (q61Var.b - j7);
                rm5Var.a = "ID3";
                String.format("2.%d.%d", Integer.valueOf(u), Integer.valueOf(b2));
                if (!sm5Var.d) {
                }
            }
            this.f = rm5Var.f;
            this.e = rm5Var.e;
            this.d = rm5Var.d;
            this.i = rm5Var.i;
            this.o = rm5Var.o;
            this.p = rm5Var.p;
            this.m = rm5Var.m;
            this.l = rm5Var.l;
            this.k = rm5Var.k;
            this.b = rm5Var.b;
            this.h = rm5Var.h;
            this.n = rm5Var.n;
            this.c = rm5Var.c;
            this.j = rm5Var.j;
            this.g = rm5Var.g;
        }
        j2 = this.b;
        if (j2 > 0 || j2 >= 3600000) {
            d31 d31Var2 = new d31();
            d31Var2.a = j - 128;
            this.b = b(ym6Var, j, d31Var2);
        }
        if (this.c == null && this.f != null && this.d != null) {
            return;
        }
        j3 = ym6Var.b;
        j4 = j - 128;
        if (j3 <= j4) {
            return;
        }
        long j8 = j4 - j3;
        long j9 = 0;
        while (j9 < j8) {
            long skip = ym6Var.skip(j8 - j9);
            if (skip <= 0) {
                throw new EOFException();
            }
            j9 += skip;
        }
        if (!lm5.c(bufferedInputStream)) {
            return;
        }
        if (lm5.c(bufferedInputStream)) {
            byte[] bArr3 = new byte[128];
            int i15 = 0;
            while (i15 < 128) {
                int read3 = bufferedInputStream.read(bArr3, i15, 128 - i15);
                if (read3 <= 0) {
                    throw new EOFException();
                }
                i15 += read3;
            }
            str3 = lm5.b(3, 30, bArr3);
            str4 = lm5.b(33, 30, bArr3);
            String b6 = lm5.b(63, 30, bArr3);
            try {
                s = Short.parseShort(lm5.b(93, 4, bArr3));
            } catch (NumberFormatException unused) {
                s = 0;
            }
            str = lm5.b(97, 30, bArr3);
            int c = of4.c(bArr3[127]);
            r2 = c != 0 ? of4.f(c) : null;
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

    /* JADX WARN: Code restructure failed: missing block: B:161:0x00d3, code lost:
    
        if ((((r8[4] & 255) << 8) | (r8[5] & 255)) != r11.a) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0155, code lost:
    
        r24 = 16;
        r19 = 2;
        r22 = 1;
        r20 = 3;
        r21 = 5;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0318 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long b(ym6 ym6Var, long j, d31 d31Var) {
        byte b;
        int i;
        char c;
        int i2;
        oj3 oj3Var;
        int i3;
        int i4;
        int read;
        int i5;
        long j2;
        int i6;
        wm6 wm6Var;
        byte b2;
        d31 d31Var2 = d31Var;
        int read2 = d31Var2.a(ym6Var) ? -1 : ym6Var.read();
        int i7 = 0;
        while (true) {
            byte b3 = 16;
            int[][] iArr = wm6.m;
            int i8 = 4;
            if (read2 == -1) {
                break;
            }
            if (i7 == 255 && (read2 & ws7.A3) == 224) {
                ym6Var.mark(2);
                int read3 = d31Var2.a(ym6Var) ? -1 : ym6Var.read();
                if (read3 != -1) {
                    int read4 = d31Var2.a(ym6Var) ? -1 : ym6Var.read();
                    if (read4 == -1) {
                        break;
                    }
                    char c2 = 2;
                    wm6 wm6Var2 = new wm6(read2, read3, read4);
                    ym6Var.reset();
                    ym6Var.mark(wm6Var2.b() + 2);
                    int b4 = wm6Var2.b();
                    byte[] bArr = new byte[b4];
                    bArr[0] = -1;
                    bArr[1] = (byte) read2;
                    int i9 = b4 - 2;
                    int i10 = 0;
                    while (i10 < i9) {
                        c = 3;
                        i2 = 5;
                        try {
                            int read5 = ym6Var.read(bArr, 2 + i10, i9 - i10);
                            if (read5 <= 0) {
                                throw new EOFException();
                            }
                            i10 += read5;
                        } catch (EOFException unused) {
                            b = 16;
                            i = 1;
                            oj3Var = null;
                            if (oj3Var == null) {
                                throw new um6("No audio frame");
                            }
                            byte[] bArr2 = (byte[]) oj3Var.b;
                            wm6 wm6Var3 = (wm6) oj3Var.c;
                            int i11 = iArr[wm6Var3.e][wm6Var3.a];
                            int i12 = i11 + 4;
                            if (bArr2.length < i11 + 16 || i12 < 0 || bArr2.length < i11 + 12 || !(((b2 = bArr2[i12]) == 88 && bArr2[i11 + 5] == 105 && bArr2[i11 + 6] == 110 && bArr2[i11 + 7] == 103) || (b2 == 73 && bArr2[i11 + 5] == 110 && bArr2[i11 + 6] == 102 && bArr2[i11 + 7] == 111))) {
                                if (bArr2.length >= 62 && bArr2[36] == 86 && bArr2[37] == 66 && bArr2[38] == 82 && bArr2[39] == 73) {
                                    i3 = (bArr2[53] & 255) | ((bArr2[50] & 255) << 24) | ((bArr2[51] & 255) << 16) | ((bArr2[52] & 255) << 8);
                                }
                                i3 = -1;
                            } else {
                                if ((bArr2[i11 + 11] & 1) != 0) {
                                    i3 = ((bArr2[i11 + 12] & 255) << 24) | ((bArr2[i11 + 13] & 255) << 16) | ((bArr2[i11 + 14] & 255) << 8) | (bArr2[i11 + 15] & 255);
                                }
                                i3 = -1;
                            }
                            if (i3 > 0) {
                                return wm6Var3.c(i3 * bArr2.length);
                            }
                            long length = ym6Var.b - bArr2.length;
                            long length2 = bArr2.length;
                            int a = wm6Var3.a();
                            long j3 = a;
                            int c3 = 10000 / ((int) wm6Var3.c(wm6Var3.b()));
                            int i13 = 0;
                            int i14 = i;
                            while (true) {
                                wm6 wm6Var4 = (wm6) oj3Var.c;
                                if (i14 == c3 && i13 == 0 && j > 0) {
                                    return wm6Var4.c(j - length);
                                }
                                ym6Var.mark(i8);
                                if (d31Var2.a(ym6Var)) {
                                    i4 = i8;
                                    read = -1;
                                } else {
                                    i4 = i8;
                                    read = ym6Var.read();
                                }
                                int read6 = d31Var2.a(ym6Var) ? -1 : ym6Var.read();
                                int i15 = c3;
                                if (read == -1 || read6 == -1) {
                                    i5 = i13;
                                } else {
                                    if (read == 255 && (read6 & ws7.A3) == 224) {
                                        int read7 = d31Var2.a(ym6Var) ? -1 : ym6Var.read();
                                        int read8 = d31Var2.a(ym6Var) ? -1 : ym6Var.read();
                                        i5 = i13;
                                        if (read7 != -1 && read8 != -1) {
                                            try {
                                                wm6Var = new wm6(read6, read7, read8);
                                                j2 = length;
                                                i6 = i2;
                                            } catch (um6 e) {
                                                int i16 = ym6Var.d + 1;
                                                ym6Var.d = i16;
                                                j2 = length;
                                                i6 = i2;
                                                if (i16 > i6) {
                                                    throw e;
                                                }
                                                wm6Var = null;
                                            }
                                            if (wm6Var != null && wm6Var.d(wm6Var4)) {
                                                int b5 = wm6Var.b();
                                                byte[] bArr3 = new byte[b5];
                                                bArr3[0] = (byte) read;
                                                bArr3[i] = (byte) read6;
                                                bArr3[c2] = (byte) read7;
                                                bArr3[c] = (byte) read8;
                                                int i17 = b5 - 4;
                                                int i18 = 0;
                                                while (i18 < i17) {
                                                    try {
                                                        int read9 = ym6Var.read(bArr3, i4 + i18, i17 - i18);
                                                        if (read9 <= 0) {
                                                            throw new EOFException();
                                                        }
                                                        i18 += read9;
                                                    } catch (EOFException unused2) {
                                                        oj3Var = null;
                                                        if (oj3Var != null) {
                                                        }
                                                    }
                                                }
                                                oj3Var = new oj3(wm6Var, bArr3, b);
                                                if (oj3Var != null) {
                                                    return (((length2 * 1000) * i14) << c) / j3;
                                                }
                                                int a2 = ((wm6) oj3Var.c).a();
                                                i13 = a2 != a ? i : i5;
                                                j3 += a2;
                                                length2 += ((byte[]) oj3Var.b).length;
                                                i14++;
                                                d31Var2 = d31Var;
                                                i2 = i6;
                                                i8 = i4;
                                                c3 = i15;
                                                length = j2;
                                                b = 16;
                                            }
                                        }
                                    } else {
                                        i5 = i13;
                                        j2 = length;
                                        i6 = i2;
                                    }
                                    ym6Var.reset();
                                    oj3Var = null;
                                    if (oj3Var != null) {
                                    }
                                }
                                j2 = length;
                                i6 = i2;
                                oj3Var = null;
                                if (oj3Var != null) {
                                }
                            }
                        }
                    }
                    c = 3;
                    i2 = 5;
                    oj3Var = new oj3(wm6Var2, bArr, b3);
                    if (wm6Var2.g == 0 && wm6Var2.b == 1) {
                        vm6 vm6Var = new vm6();
                        vm6Var.a = (short) -1;
                        vm6Var.a(bArr[2]);
                        vm6Var.a(bArr[3]);
                        i = 1;
                        int i19 = iArr[wm6Var2.e][wm6Var2.a];
                        int i20 = 0;
                        while (i20 < i19) {
                            vm6Var.a(bArr[i20 + 6]);
                            i20++;
                            b3 = b3;
                        }
                        b = b3;
                    } else {
                        b = 16;
                        i = 1;
                    }
                    int read10 = d31Var2.a(ym6Var) ? -1 : ym6Var.read();
                    int read11 = d31Var2.a(ym6Var) ? -1 : ym6Var.read();
                    if (read10 == -1 || read11 == -1) {
                        break;
                    }
                    if (read10 == 255 && (read11 & ws7.c4) == (read2 & ws7.c4)) {
                        int read12 = d31Var2.a(ym6Var) ? -1 : ym6Var.read();
                        int read13 = d31Var2.a(ym6Var) ? -1 : ym6Var.read();
                        if (read12 == -1 || read13 == -1) {
                            break;
                        }
                        if (new wm6(read11, read12, read13).d(wm6Var2)) {
                            ym6Var.reset();
                            long j4 = i9;
                            long j5 = 0;
                            while (j5 < j4) {
                                long skip = ym6Var.skip(j4 - j5);
                                if (skip <= 0) {
                                    throw new EOFException();
                                }
                                j5 += skip;
                            }
                        }
                    }
                    ym6Var.reset();
                } else {
                    break;
                }
            }
            i7 = read2;
            read2 = d31Var2.a(ym6Var) ? -1 : ym6Var.read();
        }
    }
}
