// default package

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import java.io.File;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zh4 implements ana, i09, r9, wl5, tha, ab8, j08, l2a, lj2, ckc, mt3, uy2, ny8, l44, kh8, l43, pc8, pic, z11, bwb, o7, rp5 {
    public static zh4 c;
    public static zh4 d;
    public final /* synthetic */ byte a;
    public Object b;

    public zh4(String str, Charset charset) {
        int i;
        this.a = (byte) 18;
        lt3 lt3Var = new lt3(str, charset);
        CharsetEncoder[] charsetEncoderArr = lt3Var.a;
        int i2 = 0;
        int i3 = -1;
        if (charsetEncoderArr.length == 1) {
            this.b = new int[str.length()];
            while (i2 < ((int[]) this.b).length) {
                char charAt = str.charAt(i2);
                int[] iArr = (int[]) this.b;
                if (charAt == 65535) {
                    charAt = 1000;
                }
                iArr[i2] = charAt;
                i2++;
            }
            return;
        }
        int length = str.length();
        pi7[][] pi7VarArr = (pi7[][]) Array.newInstance((Class<?>) pi7.class, length + 1, charsetEncoderArr.length);
        F(str, lt3Var, pi7VarArr, 0, null);
        for (int i4 = 1; i4 <= length; i4++) {
            for (int i5 = 0; i5 < charsetEncoderArr.length; i5++) {
                pi7 pi7Var = pi7VarArr[i4][i5];
                if (pi7Var != null && i4 < length) {
                    F(str, lt3Var, pi7VarArr, i4, pi7Var);
                }
            }
            for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                pi7VarArr[i4 - 1][i6] = null;
            }
        }
        int i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            pi7 pi7Var2 = pi7VarArr[length][i8];
            if (pi7Var2 != null && (i = pi7Var2.d) < i7) {
                i3 = i8;
                i7 = i;
            }
        }
        if (i3 < 0) {
            llb.g(uv6.o("Failed to encode \"", str, "\""));
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        pi7 pi7Var3 = pi7VarArr[length][i3];
        while (pi7Var3 != null) {
            pi7 pi7Var4 = pi7Var3.c;
            int i9 = pi7Var3.b;
            char c2 = pi7Var3.a;
            if (c2 == 1000) {
                arrayList.add(0, 1000);
            } else {
                byte[] bytes = String.valueOf(c2).getBytes(charsetEncoderArr[i9].charset());
                for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                    arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                }
            }
            if ((pi7Var4 == null ? 0 : pi7Var4.b) != i9) {
                arrayList.add(0, Integer.valueOf(lk1.a(charsetEncoderArr[i9].charset()).a[0] + 256));
            }
            pi7Var3 = pi7Var4;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        while (i2 < size) {
            iArr2[i2] = ((Integer) arrayList.get(i2)).intValue();
            i2++;
        }
        this.b = iArr2;
    }

    public static void F(String str, lt3 lt3Var, pi7[][] pi7VarArr, int i, pi7 pi7Var) {
        char charAt = str.charAt(i);
        CharsetEncoder[] charsetEncoderArr = lt3Var.a;
        int length = charsetEncoderArr.length;
        int i2 = lt3Var.b;
        if (i2 < 0 || !(charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt)))) {
            i2 = 0;
        } else {
            length = i2 + 1;
        }
        while (i2 < length) {
            if (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt))) {
                pi7 pi7Var2 = new pi7(charAt, lt3Var, i2, pi7Var);
                pi7[] pi7VarArr2 = pi7VarArr[i + 1];
                pi7 pi7Var3 = pi7VarArr2[i2];
                if (pi7Var3 == null || pi7Var3.d > pi7Var2.d) {
                    pi7VarArr2[i2] = pi7Var2;
                }
            }
            i2++;
        }
    }

    public static zh4 K(boolean z) {
        if (z) {
            zh4 zh4Var = d;
            if (zh4Var != null) {
                return zh4Var;
            }
            Point point = hl.q;
            zh4 zh4Var2 = new zh4("pip_round_", point.x, point.y);
            d = zh4Var2;
            return zh4Var2;
        }
        zh4 zh4Var3 = c;
        if (zh4Var3 != null) {
            return zh4Var3;
        }
        Point point2 = hl.q;
        zh4 zh4Var4 = new zh4("pip_floating_", point2.x, point2.y);
        c = zh4Var4;
        return zh4Var4;
    }

    @Override // pc8
    public final void A(String str) {
        ((yc8) this.b).l0(str);
    }

    @Override // tha
    public final boolean B() {
        if (!hl.D3()) {
            return true;
        }
        ((lb5) this.b).d1().k(0L, 33, null, null, null, null);
        return true;
    }

    @Override // bwb
    public final void B0(float f, int i) {
        ArrayList arrayList;
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null || (arrayList = zbbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((zbb) zp8Var.d.T.get(i)).P = f;
    }

    @Override // bwb
    public final void C(long j, boolean z) {
        zp8 zp8Var = (zp8) this.b;
        if (!z) {
            zp8Var.m(j);
            return;
        }
        jjc jjcVar = zp8Var.e;
        if (jjcVar != null) {
            jjcVar.p0(j, true);
            return;
        }
        if (zp8Var.i()) {
            zp8Var.F.m(j, true);
            return;
        }
        jjc jjcVar2 = zp8Var.E;
        if (jjcVar2 != null) {
            jjcVar2.p0(j, false);
        }
    }

    @Override // ckc
    public final void D() {
        h74 h74Var = ((jp6) this.b).Y;
        if (h74Var != null) {
            h74Var.a();
        }
    }

    @Override // lj2
    public final void D1(View view, float f, float f2) {
        ql6 ql6Var = (ql6) this.b;
        ql6.n(view, f, f2);
        ql6Var.m(false, false, f);
        ql6Var.invalidate();
    }

    @Override // j08
    public final void E(float f) {
        pf8 pf8Var = (pf8) this.b;
        fa8.e(pf8Var.F1).k(String.valueOf(w01.a.indexOf(pf8Var.M0.getCurrentBrush())), f);
        fkb fkbVar = pf8Var.A1;
        fkbVar.c = f;
        pf8Var.u0(fkbVar, null);
    }

    @Override // bwb
    public final void E1(float f) {
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null) {
            return;
        }
        zbbVar.E = f;
        zbbVar.j = true;
        zp8Var.w(true);
    }

    @Override // l43
    public final void F0(boolean z) {
        ((pb8) this.b).c.setAspectLock(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026c, code lost:
    
        throw l18.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(int i, int i2, ob3 ob3Var) {
        int i3;
        byte b;
        int i4;
        int i5;
        byte b2;
        int i6;
        long j;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int i10;
        do6 do6Var = (do6) this.b;
        ahc ahcVar = do6Var.b;
        SparseArray sparseArray = do6Var.c;
        i18 i18Var = do6Var.m;
        i18 i18Var2 = do6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (do6Var.V == 2) {
                    co6 co6Var = (co6) sparseArray.get(do6Var.b0);
                    int i12 = do6Var.e0;
                    i18 i18Var3 = do6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(co6Var.c)) {
                        ob3Var.m(i2, false);
                        return;
                    }
                    i18Var3.K(i2);
                    ob3Var.c(i18Var3.a, 0, i2, false);
                    if (do6Var.f) {
                        return;
                    }
                    byte[] bArr = i18Var3.a;
                    byte[] bArr2 = bl2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        i18Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                do6Var.h(i);
                co6 co6Var2 = do6Var.B;
                int i14 = co6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    ob3Var.m(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                co6Var2.P = bArr3;
                ob3Var.c(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                do6Var.h(i);
                byte[] bArr4 = new byte[i2];
                do6Var.B.k = bArr4;
                ob3Var.c(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                ob3Var.c(bArr5, 0, i2, false);
                do6Var.h(i);
                do6Var.B.l = new u5c(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(i18Var.a, (byte) 0);
                ob3Var.c(i18Var.a, 4 - i2, i2, false);
                i18Var.N(0);
                do6Var.D = (int) i18Var.C();
                return;
            }
            if (i == 25506) {
                do6Var.h(i);
                byte[] bArr6 = new byte[i2];
                do6Var.B.m = bArr6;
                ob3Var.c(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw l18.a("Unexpected id: " + i, null);
            }
            do6Var.h(i);
            byte[] bArr7 = new byte[i2];
            do6Var.B.y = bArr7;
            ob3Var.c(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (do6Var.V == 0) {
            do6Var.b0 = (int) ahcVar.d(ob3Var, false, true, 8);
            do6Var.c0 = ahcVar.b;
            do6Var.X = -9223372036854775807L;
            do6Var.V = (byte) 1;
            i18Var2.K(0);
        }
        co6 co6Var3 = (co6) sparseArray.get(do6Var.b0);
        if (co6Var3 == null) {
            ob3Var.m(i2 - do6Var.c0, false);
            do6Var.V = (byte) 0;
            return;
        }
        co6Var3.d0.getClass();
        if (do6Var.V == 1) {
            do6Var.n(ob3Var, 3);
            int i16 = (i18Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                do6Var.Z = 1;
                int[] iArr2 = do6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                do6Var.a0 = iArr2;
                iArr2[0] = (i2 - do6Var.c0) - 3;
            } else {
                do6Var.n(ob3Var, 4);
                int i17 = (i18Var2.a[3] & lq7.d4) + 1;
                do6Var.Z = i17;
                int[] iArr3 = do6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                do6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - do6Var.c0) - 4;
                    int i19 = do6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = do6Var.Z - 1;
                        iArr = do6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            do6Var.n(ob3Var, i9);
                            int i23 = i18Var2.a[i22] & 255;
                            int[] iArr4 = do6Var.a0;
                            i10 = iArr4[i20] + i23;
                            iArr4[i20] = i10;
                            if (i23 != 255) {
                                break;
                            } else {
                                i22 = i9;
                            }
                        }
                        i21 += i10;
                        i20++;
                        i22 = i9;
                    }
                    iArr[i8] = se4.f(i2, do6Var.c0, i22, i21);
                } else {
                    if (i16 != 3) {
                        throw l18.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = do6Var.Z - 1;
                        int[] iArr5 = do6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = se4.f(i2, do6Var.c0, i26, i25);
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        do6Var.n(ob3Var, i28);
                        if (i18Var2.a[i26] == 0) {
                            throw l18.a("No valid varint length mask found", null);
                        }
                        int i29 = i11;
                        while (true) {
                            if (i29 >= i15) {
                                i5 = i15;
                                b2 = b3;
                                i6 = i11;
                                j = 0;
                                i7 = i28;
                                break;
                            }
                            i5 = i15;
                            int i30 = 1 << (7 - i29);
                            i6 = i11;
                            if ((i18Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                do6Var.n(ob3Var, i7);
                                b2 = b3;
                                j = i18Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (i18Var2.a[i28] & 255);
                                    i28++;
                                }
                                if (i24 > 0) {
                                    j -= (1 << ((i29 * 7) + 6)) - 1;
                                }
                            } else {
                                i29++;
                                i11 = i6;
                                i15 = i5;
                            }
                        }
                        if (j < -2147483648L || j > 2147483647L) {
                            break;
                        }
                        int i31 = (int) j;
                        int[] iArr6 = do6Var.a0;
                        if (i24 != 0) {
                            i31 += iArr6[i24 - 1];
                        }
                        iArr6[i24] = i31;
                        i25 += i31;
                        i24++;
                        i26 = i7;
                        i11 = i6;
                        i15 = i5;
                        b3 = b2;
                    }
                }
            }
            b = 2;
            i4 = 0;
            byte[] bArr8 = i18Var2.a;
            do6Var.W = do6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + do6Var.T;
            do6Var.d0 = (co6Var3.f == 1 || (i == 163 && (i18Var2.a[b] & 128) == 128)) ? 1 : i4;
            do6Var.V = b;
            do6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = do6Var.Y;
                if (i32 >= do6Var.Z) {
                    do6Var.V = (byte) 0;
                    return;
                } else {
                    do6Var.i(co6Var3, ((do6Var.Y * co6Var3.g) / 1000) + do6Var.W, do6Var.d0, do6Var.r(ob3Var, co6Var3, do6Var.a0[i32], false), 0);
                    do6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = do6Var.Y;
                if (i33 >= do6Var.Z) {
                    return;
                }
                int[] iArr7 = do6Var.a0;
                iArr7[i33] = do6Var.r(ob3Var, co6Var3, iArr7[i33], true);
                do6Var.Y++;
            }
        }
    }

    @Override // bwb
    public final void H0(float f) {
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null) {
            return;
        }
        zbbVar.P = f;
        zp8Var.b();
    }

    @Override // l44
    public final t44 J() {
        return ((ueb) this.b).z0;
    }

    @Override // o7
    public final void L() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        RectF rectF = ProfileActivity.Z6;
        dy9.d(new wl8(profileActivity, (byte) 4));
    }

    public final uq6 M(ou4 ou4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        gv4 gv4Var = (gv4) sparseArray.get(ou4Var.a);
        if (gv4Var == null) {
            int i = ou4Var.b;
            int i2 = ou4Var.a;
            long j = ou4Var.d;
            String str = ou4Var.e;
            gv4Var = new gv4(ou4Var, new uq6(i, i2, ou4Var.f, ou4Var.g, ou4Var.h, ou4Var.i, j, ou4Var.j, str, ou4Var.c));
            sparseArray.put(i2, gv4Var);
        }
        return gv4Var.b;
    }

    public final void N(int i, long j) {
        do6 do6Var = (do6) this.b;
        if (i == 136) {
            do6Var.h(i);
            do6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            do6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            do6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            do6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (do6Var.C) {
                return;
            }
            do6Var.g(i);
            if (do6Var.K == -1) {
                do6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (do6Var.C) {
                return;
            }
            do6Var.g(i);
            if (do6Var.J == -1) {
                do6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw l18.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw l18.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            do6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            do6Var.h(i);
            do6Var.B.e = j;
            return;
        }
        switch (i) {
            case lq7.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    do6Var.h(i);
                    do6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    do6Var.h(i);
                    do6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    do6Var.h(i);
                    do6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    do6Var.h(i);
                    do6Var.B.f = -1;
                    return;
                } else {
                    do6Var.h(i);
                    do6Var.B.f = 5;
                    return;
                }
            case lq7.h2 /* 152 */:
                do6Var.k(i).d = j == 1;
                return;
            case lq7.k2 /* 155 */:
                do6Var.X = do6Var.p(j);
                return;
            case lq7.o2 /* 159 */:
                do6Var.h(i);
                do6Var.B.Q = (int) j;
                return;
            case lq7.F2 /* 176 */:
                do6Var.h(i);
                do6Var.B.o = (int) j;
                return;
            case lq7.I2 /* 179 */:
                if (do6Var.C) {
                    return;
                }
                do6Var.g(i);
                do6Var.H = do6Var.p(j);
                return;
            case lq7.P2 /* 186 */:
                do6Var.h(i);
                do6Var.B.p = (int) j;
                return;
            case lq7.r3 /* 215 */:
                do6Var.h(i);
                do6Var.B.d = (int) j;
                return;
            case lq7.G3 /* 231 */:
                do6Var.T = do6Var.p(j);
                return;
            case lq7.M3 /* 238 */:
                do6Var.e0 = (int) j;
                return;
            case lq7.V3 /* 247 */:
                if (do6Var.C) {
                    return;
                }
                do6Var.g(i);
                do6Var.I = (int) j;
                return;
            case lq7.Z3 /* 251 */:
                do6Var.f0 = true;
                return;
            case 16871:
                do6Var.h(i);
                do6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw l18.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw l18.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw l18.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw l18.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw l18.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                do6Var.E = j + do6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                do6Var.h(i);
                if (i3 == 0) {
                    do6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    do6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    do6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        do6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                do6Var.h(i);
                do6Var.B.r = (int) j;
                return;
            case 21682:
                do6Var.h(i);
                do6Var.B.t = (int) j;
                return;
            case 21690:
                do6Var.h(i);
                do6Var.B.s = (int) j;
                return;
            case 21930:
                do6Var.h(i);
                do6Var.B.a0 = j == 1;
                return;
            case 21938:
                do6Var.h(i);
                do6Var.B.q = (int) j;
                return;
            case 21998:
                do6Var.h(i);
                do6Var.B.h = (int) j;
                return;
            case 22186:
                do6Var.h(i);
                do6Var.B.U = j;
                return;
            case 22203:
                do6Var.h(i);
                do6Var.B.V = j;
                return;
            case 25188:
                do6Var.h(i);
                do6Var.B.R = (int) j;
                return;
            case 30114:
                do6Var.g0 = j;
                return;
            case 30321:
                do6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    do6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    do6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    do6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        do6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                do6Var.h(i);
                do6Var.B.g = (int) j;
                return;
            case 2807729:
                do6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        do6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            do6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                do6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        do6Var.h(i);
                        int g = lm2.g((int) j);
                        if (g != -1) {
                            do6Var.B.B = g;
                            return;
                        }
                        return;
                    case 21947:
                        do6Var.h(i);
                        int f = lm2.f((int) j);
                        if (f != -1) {
                            do6Var.B.A = f;
                            return;
                        }
                        return;
                    case 21948:
                        do6Var.h(i);
                        do6Var.B.D = (int) j;
                        return;
                    case 21949:
                        do6Var.h(i);
                        do6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    public final ou4 O(uq6 uq6Var) {
        gv4 gv4Var = (gv4) ((SparseArray) this.b).get(uq6Var.C);
        if (gv4Var == null || gv4Var.b != uq6Var) {
            return null;
        }
        return gv4Var.a;
    }

    @Override // bwb
    public final void O1(float f, int i) {
        ArrayList arrayList;
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null || (arrayList = zbbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((zbb) zp8Var.d.T.get(i)).W = f;
    }

    public final void P(oj6 oj6Var) {
        zj6 zj6Var = (zj6) this.b;
        boolean z = true;
        zj6Var.O = true;
        ak6 ak6Var = zj6Var.h0;
        ak6Var.K = false;
        ak6Var.A1(0, false);
        if (hl.M1()) {
            boolean z2 = ak6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = ak6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || ak6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || ak6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            wj6 wj6Var = zj6Var.a;
            if (wj6Var != null && "888".equals(wj6Var.getText())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (ak6Var.w) {
                ak6Var.r.clear();
                if (!z2) {
                    ak6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    ak6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    ak6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    ak6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!ak6Var.r.isEmpty()) {
                    SharedPreferences e1 = ef7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !ak6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !ak6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            ak6Var.getParentActivity().requestPermissions((String[]) ak6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            ed4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ak6Var.getParentActivity());
                    alertDialog$Builder.j(xd6.M0(2131751728, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    id idVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        idVar.U = xd6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        idVar.U = xd6.M0(2131754260, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        idVar.U = xd6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = xrb.L5;
                    alertDialog$Builder.l(i2, 46, xrb.w0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    ak6Var.h = ak6Var.showDialog(idVar);
                    zj6Var.O = true;
                    return;
                }
            }
            z = true;
        }
        yj6 yj6Var = new yj6((byte) 0, this, oj6Var);
        int i4 = oj6.G;
        oj6Var.h.f(z, z);
        hl.e3(yj6Var, 400L);
    }

    @Override // bwb
    public final void P1(float f) {
        zbb zbbVar = ((zp8) this.b).d;
        if (zbbVar == null) {
            return;
        }
        zbbVar.a0 = f;
        zbbVar.j = true;
    }

    public final void Q(fy6 fy6Var, kx6 kx6Var, ArrayList arrayList) {
        s15 s15Var = (s15) this.b;
        if (fy6Var != s15Var.y || kx6Var == null) {
            if (fy6Var == s15Var.e) {
                if (kx6Var != null) {
                    s15Var.n(s15Var.d, kx6Var);
                }
                s15Var.d.n(arrayList);
                return;
            }
            return;
        }
        ny6 ny6Var = s15Var.x.a;
        String d2 = kx6Var.d();
        oy6 oy6Var = new oy6(ny6Var, d2, s15Var.b(ny6Var, d2), false);
        oy6Var.i(kx6Var);
        if (s15Var.d != oy6Var) {
            s15Var.h(s15Var, oy6Var, s15Var.y, 3, s15Var.x, arrayList);
            s15Var.x = null;
            s15Var.y = null;
        }
    }

    @Override // kh8
    public final TextureView R() {
        return null;
    }

    public final void S(String str, Bitmap bitmap) {
        ps psVar = MediaMetadataCompat.d;
        if (!psVar.containsKey(str) || ((Integer) psVar.get(str)).intValue() == 2) {
            ((Bundle) this.b).putParcelable(str, bitmap);
        } else {
            wd6.i(uv6.o("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    @Override // l43
    public final void S0(boolean z) {
        ob8 ob8Var = ((pb8) this.b).a;
        if (ob8Var != null) {
            ((be8) ob8Var).b(z);
        }
    }

    @Override // bwb
    public final void S1() {
        ((zp8) this.b).p(null);
    }

    public final void T(long j) {
        ps psVar = MediaMetadataCompat.d;
        if (!psVar.containsKey("android.media.metadata.DURATION") || ((Integer) psVar.get("android.media.metadata.DURATION")).intValue() == 0) {
            ((Bundle) this.b).putLong("android.media.metadata.DURATION", j);
        } else {
            wd6.i("The android.media.metadata.DURATION key cannot be used to put a long");
        }
    }

    @Override // lj2
    public final boolean T0(float f, float f2) {
        ql6 ql6Var = (ql6) this.b;
        View view = null;
        ql6Var.P = null;
        int childCount = ql6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = ql6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || ql6Var.Q.contains(view)) ? false : true;
    }

    public final void U(String str, String str2) {
        ps psVar = MediaMetadataCompat.d;
        if (!psVar.containsKey(str) || ((Integer) psVar.get(str)).intValue() == 1) {
            ((Bundle) this.b).putCharSequence(str, str2);
        } else {
            wd6.i(uv6.o("The ", str, " key cannot be used to put a String"));
        }
    }

    @Override // bwb
    public final void V() {
        zp8 zp8Var = (zp8) this.b;
        zp8Var.s(null, null, true);
        qfb qfbVar = ((ffb) zp8Var).D0;
        ffb ffbVar = qfbVar.Y0;
        if (ffbVar != null) {
            ffbVar.s(null, null, true);
        }
        ueb uebVar = qfbVar.w1;
        if (uebVar != null) {
            uebVar.n0();
        }
        gfb gfbVar = qfbVar.d1;
        if (gfbVar != null) {
            gfbVar.setHasRoundVideo(false);
        }
        zbb zbbVar = qfbVar.L1;
        if (zbbVar != null) {
            File file = zbbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                zbbVar = qfbVar.L1;
                zbbVar.o0 = null;
            }
            if (zbbVar.p0 != null) {
                try {
                    new File(qfbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                qfbVar.L1.p0 = null;
            }
        }
    }

    public final void W(long j, int i, long j2) {
        do6 do6Var = (do6) this.b;
        do6Var.q0.getClass();
        if (i == 128) {
            do6Var.k(i).h = null;
            do6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            do6Var.f0 = false;
            do6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            co6 co6Var = new co6();
            co6Var.o = -1;
            co6Var.p = -1;
            co6Var.q = -1;
            co6Var.r = -1;
            co6Var.s = -1;
            co6Var.t = 0;
            co6Var.u = -1;
            co6Var.v = 0.0f;
            co6Var.w = 0.0f;
            co6Var.x = 0.0f;
            co6Var.y = null;
            co6Var.z = -1;
            co6Var.A = -1;
            co6Var.B = -1;
            co6Var.C = -1;
            co6Var.D = 1000;
            co6Var.E = lq7.d3;
            co6Var.F = -1.0f;
            co6Var.G = -1.0f;
            co6Var.H = -1.0f;
            co6Var.I = -1.0f;
            co6Var.J = -1.0f;
            co6Var.K = -1.0f;
            co6Var.L = -1.0f;
            co6Var.M = -1.0f;
            co6Var.N = -1.0f;
            co6Var.O = -1.0f;
            co6Var.Q = 1;
            co6Var.R = -1;
            co6Var.S = -1;
            co6Var.T = 8000;
            co6Var.U = 0L;
            co6Var.V = 0L;
            co6Var.X = false;
            co6Var.b0 = true;
            co6Var.c0 = "eng";
            do6Var.B = co6Var;
            co6Var.a = do6Var.y;
            return;
        }
        if (i == 187) {
            if (do6Var.C) {
                return;
            }
            do6Var.g(i);
            do6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            do6Var.D = -1;
            do6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            do6Var.h(i);
            do6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = do6Var.u;
            if (j3 != -1 && j3 != j) {
                throw l18.a("Multiple Segment elements not supported", null);
            }
            do6Var.u = j;
            do6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (do6Var.C) {
                return;
            }
            do6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (do6Var.P == -1 || do6Var.S) {
                do6Var.m();
                return;
            } else {
                do6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            zn6 zn6Var = new zn6();
            zn6Var.b = -9223372036854775807L;
            zn6Var.c = -9223372036854775807L;
            do6Var.A = zn6Var;
            return;
        }
        if (i != 183 || do6Var.C) {
            return;
        }
        do6Var.g(i);
        do6Var.I = -1;
        do6Var.J = -1L;
        do6Var.K = -1L;
    }

    @Override // lj2
    public final boolean W0(View view, float f, float f2) {
        ql6 ql6Var = (ql6) this.b;
        ql6.n(view, f, f2);
        hl.r(ql6Var.I);
        ql6Var.setSkipDrawSelector(true);
        ql6Var.m(true, false, f);
        ql6Var.invalidate();
        ql6Var.R.a(true, true);
        return true;
    }

    @Override // bwb
    public final void X(boolean z, float f) {
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar != null) {
            zbbVar.Z = f;
            zbbVar.j = true;
            jjc jjcVar = zp8Var.e;
            if (jjcVar == null || jjcVar.U() == -9223372036854775807L) {
                return;
            }
            zp8Var.m((long) (f * zp8Var.e.U()));
        }
    }

    @Override // l43
    public final void X0() {
        ob8 ob8Var = ((pb8) this.b).a;
        if (ob8Var != null) {
            PhotoViewer photoViewer = ((be8) ob8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    public final void Y(int i, String str) {
        do6 do6Var = (do6) this.b;
        if (i == 133) {
            do6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            do6Var.h(i);
            do6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                do6Var.y = str.equals("webm");
                return;
            }
            throw l18.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            do6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            do6Var.h(i);
            do6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            do6Var.h(i);
            do6Var.B.c0 = str;
        }
    }

    @Override // lj2
    public final boolean Y1() {
        return true;
    }

    public final void Z(nv4 nv4Var, fv4 fv4Var) {
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            gv4 gv4Var = (gv4) ((SparseArray) this.b).valueAt(size);
            ou4 ou4Var = gv4Var.a;
            ou4 b = nv4Var.b(ou4Var.a, ou4Var.c);
            if (b == null) {
                b = nv4Var.b(gv4Var.a.a, !r3.c);
            }
            if (b == null) {
                if (!fv4Var.c(gv4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (b != gv4Var.a) {
                uq6 uq6Var = gv4Var.b;
                boolean z = (TextUtils.equals(uq6Var.I, b.e) && uq6Var.H == b.j && uq6Var.D == b.d) ? false : true;
                uq6Var.B = b.b;
                uq6Var.D = b.d;
                uq6Var.I = b.e;
                uq6Var.J = b.f;
                uq6Var.E = b.g;
                uq6Var.F = b.h;
                uq6Var.G = b.i;
                uq6Var.H = b.j;
                if (z) {
                    synchronized (uq6Var) {
                        uq6Var.V = false;
                        uq6Var.W = false;
                        uq6Var.m = 0L;
                        uq6Var.P = 0L;
                        uq6Var.b = b.c;
                    }
                }
                gv4Var.a = b;
            } else {
                continue;
            }
        }
    }

    @Override // bwb
    public final void Z1(float f) {
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null) {
            return;
        }
        zbbVar.t0 = f;
        zbbVar.j = true;
        zp8Var.y(true);
    }

    @Override // pc8
    public final void b() {
        yc8 yc8Var = (yc8) this.b;
        yc8Var.a.b0();
        yc8Var.b.b0();
    }

    @Override // kh8
    public final void b0(a77 a77Var) {
        ((agb) ((t98) this.b).G1).f(false);
    }

    @Override // bwb
    public final void b1(long j) {
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null) {
            return;
        }
        zbbVar.r0 = j;
        zbbVar.j = true;
        zp8Var.y(true);
    }

    @Override // bwb
    public final void b2(int i, long j) {
        ArrayList arrayList;
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null || (arrayList = zbbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((zbb) zp8Var.d.T.get(i)).X = j;
    }

    @Override // z11
    public final void c(a21 a21Var, k11 k11Var, fv0 fv0Var, d52 d52Var) {
        ((gh8) this.b).g(true, k11Var, fv0Var, d52Var);
    }

    @Override // mt3
    public final char charAt(int i) {
        int[] iArr = (int[]) this.b;
        if (i < 0 || i >= iArr.length) {
            js3.g(String.valueOf(i));
            return (char) 0;
        }
        if (i(i)) {
            wd6.i(se4.o(i, "value at ", " is not a character but an ECI"));
            return (char) 0;
        }
        if (i < 0 || i >= iArr.length) {
            js3.g(String.valueOf(i));
            return (char) 0;
        }
        int i2 = iArr[i];
        if (i2 == 1000) {
            return (char) 65535;
        }
        return (char) i2;
    }

    @Override // l44
    public final void d() {
        ueb uebVar = (ueb) this.b;
        uebVar.C0(null, true);
        if (uebVar.C0) {
            qfb qfbVar = uebVar.u2;
            qfbVar.d1.f.d();
            qfbVar.l0(-1, false, true);
            uebVar.C0 = false;
        }
        uebVar.N0(false);
    }

    @Override // lj2
    public final boolean e0() {
        return false;
    }

    @Override // bwb
    public final void e1(boolean z) {
        gt9 gt9Var;
        qfb qfbVar = ((ffb) ((zp8) this.b)).D0;
        ueb uebVar = qfbVar.w1;
        if (uebVar != null) {
            gt9 gt9Var2 = null;
            if (!z) {
                if (uebVar.getSelectedEntity() instanceof gt9) {
                    qfbVar.w1.C0(null, true);
                    return;
                }
                return;
            }
            if (uebVar.getSelectedEntity() instanceof gt9) {
                return;
            }
            c08 c08Var = qfbVar.w1.H0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= c08Var.getChildCount()) {
                    gt9Var = null;
                    break;
                }
                View childAt = c08Var.getChildAt(i2);
                if (childAt instanceof gt9) {
                    gt9Var = (gt9) childAt;
                    break;
                }
                i2++;
            }
            if (gt9Var != null) {
                ueb uebVar2 = qfbVar.w1;
                c08 c08Var2 = uebVar2.H0;
                while (true) {
                    if (i >= c08Var2.getChildCount()) {
                        break;
                    }
                    View childAt2 = c08Var2.getChildAt(i);
                    if (childAt2 instanceof gt9) {
                        gt9Var2 = (gt9) childAt2;
                        break;
                    }
                    i++;
                }
                uebVar2.C0(gt9Var2, true);
            }
        }
    }

    @Override // bwb
    public final void f(int i) {
        ul2 ul2Var = ((zp8) this.b).F;
        if (ul2Var != null) {
            ArrayList arrayList = ul2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                tl2 tl2Var = (tl2) obj;
                if (tl2Var.a == i) {
                    tl2Var.b.e(true, 1.0f);
                    ul2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override // lj2
    public final void g(View view, float f, float f2) {
        ql6 ql6Var = (ql6) this.b;
        ql6.n(view, f, f2);
        ql6Var.m(false, true, f);
        hl.e3(ql6Var.I, 450L);
        View view2 = ql6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        ql6Var.P = null;
        ql6Var.invalidate();
        ql6Var.R.a(false, true);
    }

    @Override // bwb
    public final void g2(long j) {
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null) {
            return;
        }
        zbbVar.D = j;
        zbbVar.j = true;
        zp8Var.w(true);
    }

    @Override // j08
    public final float get() {
        pf8 pf8Var = (pf8) this.b;
        w01 currentBrush = pf8Var.M0.getCurrentBrush();
        int i = pf8Var.F1;
        return currentBrush == null ? fa8.e(i).i : fa8.e(i).f(String.valueOf(w01.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // l2a
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // lj2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // mt3
    public final int h(int i) {
        int[] iArr = (int[]) this.b;
        if (i < 0 || i >= iArr.length) {
            js3.g(String.valueOf(i));
            return 0;
        }
        if (i(i)) {
            return iArr[i] - 256;
        }
        wd6.i(se4.o(i, "value at ", " is not an ECI but a character"));
        return 0;
    }

    @Override // mt3
    public final boolean i(int i) {
        if (i >= 0) {
            int[] iArr = (int[]) this.b;
            if (i < iArr.length) {
                int i2 = iArr[i];
                return i2 > 255 && i2 <= 999;
            }
        }
        js3.g(String.valueOf(i));
        return false;
    }

    @Override // l2a
    public final int i0() {
        return 0;
    }

    @Override // pic
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override // ny8
    public final void j() {
        ((qs7) this.b).a();
    }

    @Override // r9
    public final void k(Object obj) {
        Map map = (Map) obj;
        mr4 mr4Var = (mr4) this.b;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        ir4 ir4Var = (ir4) mr4Var.F.pollFirst();
        if (ir4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = ir4Var.a;
            if (mr4Var.c.p(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    @Override // mt3
    public final int length() {
        return ((int[]) this.b).length;
    }

    @Override // ab8
    public final void m(ArrayList arrayList) {
        ((cq5) this.b).e(arrayList, false);
    }

    @Override // bwb
    public final void m0(float f) {
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null) {
            return;
        }
        zbbVar.s0 = f;
        zbbVar.j = true;
        zp8Var.y(true);
    }

    @Override // kh8
    public final void n(a77 a77Var) {
        ((agb) ((t98) this.b).G1).f(true);
    }

    @Override // l2a
    public final void o(boolean z, float f) {
        ua6 ua6Var = (ua6) this.b;
        wa6 wa6Var = ua6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != oa6.c()) {
            oa6.g = xxe.b(round, 0, 100);
            oa6.k();
            oa6.d(false);
            wa6Var.c0();
            ArrayList arrayList = wa6Var.s;
            if (arrayList.isEmpty()) {
                wa6Var.b0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new qa6(2, 0, 0, 0, oa6.c() <= 0 ? xd6.M0(2131748617, null) : oa6.c() >= 100 ? xd6.M0(2131748616, null) : xd6.a0(null, null, 2131748618, String.format("%d%%", Integer.valueOf(oa6.c())))));
                wa6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    ua6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // ckc
    public final void onFirstFrameRendered() {
        jp6 jp6Var = (jp6) this.b;
        Surface surface = jp6Var.v1;
        if (surface != null) {
            jp6Var.c1.s(surface);
            jp6Var.y1 = true;
        }
    }

    @Override // z11
    public final void p(a21 a21Var, k11 k11Var, l11 l11Var, gw gwVar) {
        ((gh8) this.b).g(false, k11Var, l11Var, gwVar);
    }

    @Override // bwb
    public final void p1(float f, int i) {
        ArrayList arrayList;
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null || (arrayList = zbbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((zbb) zp8Var.d.T.get(i)).V = f;
    }

    @Override // ckc
    public final void q() {
        jp6 jp6Var = (jp6) this.b;
        if (jp6Var.v1 != null) {
            jp6Var.Y0(0, 1);
        }
    }

    @Override // lj2
    public final void r(View view, float f, float f2) {
        ql6 ql6Var = (ql6) this.b;
        ql6.n(view, f, f2);
        ql6Var.m(false, true, f);
        hl.e3(ql6Var.I, 450L);
        ql6Var.P = null;
        ql6Var.invalidate();
        ql6Var.R.a(false, true);
    }

    @Override // bwb
    public final void s(float f) {
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null) {
            return;
        }
        zbbVar.u0 = f;
        zbbVar.j = true;
        zp8Var.b();
    }

    @Override // bwb
    public final void s1(float f) {
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null) {
            return;
        }
        zbbVar.F = f;
        zbbVar.j = true;
        zp8Var.w(true);
    }

    @Override // mt3
    public final CharSequence subSequence(int i, int i2) {
        if (i < 0 || i > i2 || i2 > ((int[]) this.b).length) {
            js3.g(String.valueOf(i));
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (i < i2) {
            if (i(i)) {
                wd6.i(se4.o(i, "value at ", " is not a character but an ECI"));
                return null;
            }
            sb.append(charAt(i));
            i++;
        }
        return sb;
    }

    @Override // rp5
    public final void t(ImageReceiver imageReceiver) {
        pw8 pw8Var = ((sw8) this.b).h.H0;
        if (pw8Var != null) {
            pw8Var.d();
        }
    }

    @Override // l43
    public final void t0() {
        ob8 ob8Var = ((pb8) this.b).a;
        if (ob8Var != null) {
            ((be8) ob8Var).a.f0.invalidate();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 18:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < ((int[]) this.b).length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (i(i)) {
                        sb.append("ECI(");
                        sb.append(h(i));
                        sb.append(')');
                    } else if (charAt(i) < 128) {
                        sb.append('\'');
                        sb.append(charAt(i));
                        sb.append('\'');
                    } else {
                        sb.append((int) charAt(i));
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // ab8
    public final void u0() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((cq5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // uy2
    public final void v(ry2 ry2Var) {
        eo7 eo7Var = (eo7) this.b;
        eo7Var.x1 = true;
        String str = ry2Var.c;
        eo7Var.H1.setText(str);
        eo7Var.H0(str, ry2Var);
        eo7Var.x1 = false;
        hl.e3(new qg7(this, (byte) 6), 300L);
        eo7Var.J1.requestFocus();
        do7 do7Var = eo7Var.J1;
        do7Var.setSelection(do7Var.length());
    }

    @Override // bwb
    public final void v0(boolean z) {
        zp8 zp8Var = (zp8) this.b;
        if (zp8Var.i()) {
            zp8Var.F.getClass();
        }
        zp8Var.x(-4, z);
    }

    @Override // bwb
    public final void y(float f) {
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null) {
            return;
        }
        zbbVar.G = f;
        zbbVar.j = true;
        zp8Var.b();
    }

    @Override // ckc
    public final void a(fkc fkcVar) {
    }

    @Override // ny8
    public final void e(ys7 ys7Var) {
    }

    @Override // lj2
    public final void p0() {
    }

    @Override // tha
    public final void u() {
    }

    @Override // l2a
    public final void x() {
    }

    @Override // lj2
    public final void x0() {
    }

    @Override // o7
    public final void z() {
    }

    @Override // j09
    public final Object get() {
        mj4 mj4Var = (mj4) ((h44) this.b).b;
        mj4Var.getClass();
        oda odaVar = oda.a;
        return oda.a(mj4Var);
    }

    @Override // rp5
    public final void G(int i, Drawable drawable) {
    }

    @Override // lj2
    public final void I(float f, float f2) {
    }

    @Override // lj2
    public final void l(float f, float f2) {
    }

    @Override // rp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    public zh4(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                break;
            case 16:
                this.b = new Bundle();
                break;
            default:
                this.b = new SparseArray();
                break;
        }
    }

    public /* synthetic */ zh4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public zh4(MediaMetadataCompat mediaMetadataCompat) {
        this.a = (byte) 16;
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.b = bundle;
        wz6.C(bundle);
    }

    public zh4(String str, int i, int i2) {
        this.a = (byte) 2;
        this.b = a.b.getSharedPreferences(b00.h(i, i2, str, "_"), 0);
    }
}
