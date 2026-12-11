// default package

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class w64 implements gra, t49, t9, hp5, vla, gf8, u49, o48, k6a, al2, moc, iv3, n03, ii9, tg8, p2a, ty7, rnc, qkb {
    public static w64 c;
    public static w64 d;
    public final /* synthetic */ byte a;
    public Object b;

    public w64(String str, Charset charset) {
        int i;
        this.a = (byte) 21;
        hv3 hv3Var = new hv3(str, charset);
        CharsetEncoder[] charsetEncoderArr = hv3Var.a;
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
        ul7[][] ul7VarArr = (ul7[][]) Array.newInstance((Class<?>) ul7.class, length + 1, charsetEncoderArr.length);
        E(str, hv3Var, ul7VarArr, 0, null);
        for (int i4 = 1; i4 <= length; i4++) {
            for (int i5 = 0; i5 < charsetEncoderArr.length; i5++) {
                ul7 ul7Var = ul7VarArr[i4][i5];
                if (ul7Var != null && i4 < length) {
                    E(str, hv3Var, ul7VarArr, i4, ul7Var);
                }
            }
            for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                ul7VarArr[i4 - 1][i6] = null;
            }
        }
        int i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            ul7 ul7Var2 = ul7VarArr[length][i8];
            if (ul7Var2 != null && (i = ul7Var2.d) < i7) {
                i3 = i8;
                i7 = i;
            }
        }
        if (i3 < 0) {
            xpb.d(ah4.y("Failed to encode \"", str, "\""));
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ul7 ul7Var3 = ul7VarArr[length][i3];
        while (ul7Var3 != null) {
            ul7 ul7Var4 = ul7Var3.c;
            int i9 = ul7Var3.b;
            char c2 = ul7Var3.a;
            if (c2 == 1000) {
                arrayList.add(0, 1000);
            } else {
                byte[] bytes = String.valueOf(c2).getBytes(charsetEncoderArr[i9].charset());
                for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                    arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                }
            }
            if ((ul7Var4 == null ? 0 : ul7Var4.b) != i9) {
                arrayList.add(0, Integer.valueOf(sl1.a(charsetEncoderArr[i9].charset()).a[0] + 256));
            }
            ul7Var3 = ul7Var4;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        while (i2 < size) {
            iArr2[i2] = ((Integer) arrayList.get(i2)).intValue();
            i2++;
        }
        this.b = iArr2;
    }

    public static void E(String str, hv3 hv3Var, ul7[][] ul7VarArr, int i, ul7 ul7Var) {
        char charAt = str.charAt(i);
        CharsetEncoder[] charsetEncoderArr = hv3Var.a;
        int length = charsetEncoderArr.length;
        int i2 = hv3Var.b;
        if (i2 < 0 || !(charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt)))) {
            i2 = 0;
        } else {
            length = i2 + 1;
        }
        while (i2 < length) {
            if (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt))) {
                ul7 ul7Var2 = new ul7(charAt, hv3Var, i2, ul7Var);
                ul7[] ul7VarArr2 = ul7VarArr[i + 1];
                ul7 ul7Var3 = ul7VarArr2[i2];
                if (ul7Var3 == null || ul7Var3.d > ul7Var2.d) {
                    ul7VarArr2[i2] = ul7Var2;
                }
            }
            i2++;
        }
    }

    public static w64 J(boolean z) {
        if (z) {
            w64 w64Var = d;
            if (w64Var != null) {
                return w64Var;
            }
            Point point = am.q;
            w64 w64Var2 = new w64("pip_round_", point.x, point.y);
            d = w64Var2;
            return w64Var2;
        }
        w64 w64Var3 = c;
        if (w64Var3 != null) {
            return w64Var3;
        }
        Point point2 = am.q;
        w64 w64Var4 = new w64("pip_floating_", point2.x, point2.y);
        c = w64Var4;
        return w64Var4;
    }

    @Override // ii9
    public final boolean A() {
        fjb fjbVar = (fjb) this.b;
        boolean z = fjbVar.j0 == null;
        if (!z) {
            fjbVar.x0(null, true);
        }
        return z;
    }

    @Override // moc
    public final void B() {
        e94 e94Var = ((ws6) this.b).Y;
        if (e94Var != null) {
            e94Var.a();
        }
    }

    @Override // vla
    public final boolean C() {
        if (!am.F3()) {
            return true;
        }
        ((xe5) this.b).X0().k(0L, 33, null, null, null, null);
        return true;
    }

    @Override // n03
    public final void D(k03 k03Var) {
        fr7 fr7Var = (fr7) this.b;
        fr7Var.t1 = true;
        String str = k03Var.c;
        fr7Var.D1.setText(str);
        fr7Var.B0(str, k03Var);
        fr7Var.t1 = false;
        am.g3(new qa7(this, (byte) 11), 300L);
        fr7Var.F1.requestFocus();
        er7 er7Var = fr7Var.F1;
        er7Var.setSelection(er7Var.length());
    }

    @Override // al2
    public final void E1(View view, float f, float f2) {
        ep6 ep6Var = (ep6) this.b;
        ep6.n(view, f, f2);
        ep6Var.m(false, false, f);
        ep6Var.invalidate();
    }

    @Override // gf8
    public final void F() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((lt5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        aq8 aq8Var = (aq8) this.b;
        xv5 g = kbdVar.a.g(519);
        aq8Var.r = g;
        aq8Var.d.setPadding(g.a, g.b, g.c, g.d);
        aq8Var.c.requestLayout();
        return kbd.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026c, code lost:
    
        throw r58.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G(int i, int i2, kd3 kd3Var) {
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
        rr6 rr6Var = (rr6) this.b;
        klc klcVar = rr6Var.b;
        SparseArray sparseArray = rr6Var.c;
        o58 o58Var = rr6Var.m;
        o58 o58Var2 = rr6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (rr6Var.V == 2) {
                    qr6 qr6Var = (qr6) sparseArray.get(rr6Var.b0);
                    int i12 = rr6Var.e0;
                    o58 o58Var3 = rr6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(qr6Var.c)) {
                        kd3Var.l(i2, false);
                        return;
                    }
                    o58Var3.K(i2);
                    kd3Var.c(o58Var3.a, 0, i2, false);
                    if (rr6Var.f) {
                        return;
                    }
                    byte[] bArr = o58Var3.a;
                    byte[] bArr2 = rm2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        o58Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                rr6Var.h(i);
                qr6 qr6Var2 = rr6Var.B;
                int i14 = qr6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    kd3Var.l(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                qr6Var2.P = bArr3;
                kd3Var.c(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                rr6Var.h(i);
                byte[] bArr4 = new byte[i2];
                rr6Var.B.k = bArr4;
                kd3Var.c(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                kd3Var.c(bArr5, 0, i2, false);
                rr6Var.h(i);
                rr6Var.B.l = new cac(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(o58Var.a, (byte) 0);
                kd3Var.c(o58Var.a, 4 - i2, i2, false);
                o58Var.N(0);
                rr6Var.D = (int) o58Var.C();
                return;
            }
            if (i == 25506) {
                rr6Var.h(i);
                byte[] bArr6 = new byte[i2];
                rr6Var.B.m = bArr6;
                kd3Var.c(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw r58.a("Unexpected id: " + i, null);
            }
            rr6Var.h(i);
            byte[] bArr7 = new byte[i2];
            rr6Var.B.y = bArr7;
            kd3Var.c(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (rr6Var.V == 0) {
            rr6Var.b0 = (int) klcVar.e(kd3Var, false, true, 8);
            rr6Var.c0 = klcVar.b;
            rr6Var.X = -9223372036854775807L;
            rr6Var.V = (byte) 1;
            o58Var2.K(0);
        }
        qr6 qr6Var3 = (qr6) sparseArray.get(rr6Var.b0);
        if (qr6Var3 == null) {
            kd3Var.l(i2 - rr6Var.c0, false);
            rr6Var.V = (byte) 0;
            return;
        }
        qr6Var3.d0.getClass();
        if (rr6Var.V == 1) {
            rr6Var.n(kd3Var, 3);
            int i16 = (o58Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                rr6Var.Z = 1;
                int[] iArr2 = rr6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                rr6Var.a0 = iArr2;
                iArr2[0] = (i2 - rr6Var.c0) - 3;
            } else {
                rr6Var.n(kd3Var, 4);
                int i17 = (o58Var2.a[3] & ru7.d4) + 1;
                rr6Var.Z = i17;
                int[] iArr3 = rr6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                rr6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - rr6Var.c0) - 4;
                    int i19 = rr6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = rr6Var.Z - 1;
                        iArr = rr6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            rr6Var.n(kd3Var, i9);
                            int i23 = o58Var2.a[i22] & 255;
                            int[] iArr4 = rr6Var.a0;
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
                    iArr[i8] = ah4.f(i2, rr6Var.c0, i22, i21);
                } else {
                    if (i16 != 3) {
                        throw r58.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = rr6Var.Z - 1;
                        int[] iArr5 = rr6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = ah4.f(i2, rr6Var.c0, i26, i25);
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        rr6Var.n(kd3Var, i28);
                        if (o58Var2.a[i26] == 0) {
                            throw r58.a("No valid varint length mask found", null);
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
                            if ((o58Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                rr6Var.n(kd3Var, i7);
                                b2 = b3;
                                j = o58Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (o58Var2.a[i28] & 255);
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
                        int[] iArr6 = rr6Var.a0;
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
            byte[] bArr8 = o58Var2.a;
            rr6Var.W = rr6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + rr6Var.T;
            rr6Var.d0 = (qr6Var3.f == 1 || (i == 163 && (o58Var2.a[b] & 128) == 128)) ? 1 : i4;
            rr6Var.V = b;
            rr6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = rr6Var.Y;
                if (i32 >= rr6Var.Z) {
                    rr6Var.V = (byte) 0;
                    return;
                } else {
                    rr6Var.i(qr6Var3, ((rr6Var.Y * qr6Var3.g) / 1000) + rr6Var.W, rr6Var.d0, rr6Var.r(kd3Var, qr6Var3, rr6Var.a0[i32], false), 0);
                    rr6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = rr6Var.Y;
                if (i33 >= rr6Var.Z) {
                    return;
                }
                int[] iArr7 = rr6Var.a0;
                iArr7[i33] = rr6Var.r(kd3Var, qr6Var3, iArr7[i33], true);
                rr6Var.Y++;
            }
        }
    }

    public final y55 I() {
        e56 e56Var = (e56) this.b;
        f5f.j("no included points", !Double.isNaN(e56Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(e56Var.b, e56Var.d), new LatLng(e56Var.c, e56Var.e));
        y55 y55Var = new y55();
        y55Var.a = latLngBounds;
        return y55Var;
    }

    @Override // ii9
    public final void K() {
        fjb fjbVar = (fjb) this.b;
        fjbVar.d0.a.j();
        fjbVar.D0.setViewHidden(false);
    }

    @Override // ii9
    public final void L() {
        fjb fjbVar = (fjb) this.b;
        if (fjbVar.j0 != null) {
            fjbVar.x0(null, true);
        }
        fjbVar.D0.setViewHidden(true);
    }

    @Override // p2a
    public final boolean L0(int i, View view) {
        return false;
    }

    public final vt6 M(vw4 vw4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        ox4 ox4Var = (ox4) sparseArray.get(vw4Var.a);
        if (ox4Var == null) {
            int i = vw4Var.b;
            int i2 = vw4Var.a;
            long j = vw4Var.d;
            String str = vw4Var.e;
            ox4Var = new ox4(vw4Var, new vt6(i, i2, vw4Var.f, vw4Var.g, vw4Var.h, vw4Var.i, j, vw4Var.j, str, vw4Var.c));
            sparseArray.put(i2, ox4Var);
        }
        return ox4Var.b;
    }

    public final SparseIntArray N(long j) {
        return (SparseIntArray) ((vn6) this.b).f(j);
    }

    @Override // o48
    public final void O(float f) {
        vj8 vj8Var = (vj8) this.b;
        le8.e(vj8Var.p1).k(String.valueOf(e21.a.indexOf(vj8Var.w0.getCurrentBrush())), f);
        rob robVar = vj8Var.k1;
        robVar.c = f;
        vj8Var.o0(robVar, null);
    }

    public final w64 P(mp5 mp5Var) {
        e56 e56Var = (e56) this.b;
        LatLng latLng = new LatLng(mp5Var.a, mp5Var.b);
        e56Var.getClass();
        double d2 = e56Var.b;
        double d3 = latLng.a;
        e56Var.b = Math.min(d2, d3);
        e56Var.c = Math.max(e56Var.c, d3);
        boolean isNaN = Double.isNaN(e56Var.d);
        double d4 = latLng.b;
        if (isNaN) {
            e56Var.d = d4;
            e56Var.e = d4;
            return this;
        }
        double d5 = e56Var.d;
        double d6 = e56Var.e;
        if (d5 > d6 ? !(d5 <= d4 || d4 <= d6) : !(d5 <= d4 && d4 <= d6)) {
            if (((d5 - d4) + 360.0d) % 360.0d < ((d4 - d6) + 360.0d) % 360.0d) {
                e56Var.d = d4;
                return this;
            }
            e56Var.e = d4;
        }
        return this;
    }

    public final void Q(int i, long j) {
        rr6 rr6Var = (rr6) this.b;
        if (i == 136) {
            rr6Var.h(i);
            rr6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            rr6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            rr6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            rr6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (rr6Var.C) {
                return;
            }
            rr6Var.g(i);
            if (rr6Var.K == -1) {
                rr6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (rr6Var.C) {
                return;
            }
            rr6Var.g(i);
            if (rr6Var.J == -1) {
                rr6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw r58.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw r58.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            rr6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            rr6Var.h(i);
            rr6Var.B.e = j;
            return;
        }
        switch (i) {
            case ru7.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    rr6Var.h(i);
                    rr6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    rr6Var.h(i);
                    rr6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    rr6Var.h(i);
                    rr6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    rr6Var.h(i);
                    rr6Var.B.f = -1;
                    return;
                } else {
                    rr6Var.h(i);
                    rr6Var.B.f = 5;
                    return;
                }
            case ru7.h2 /* 152 */:
                rr6Var.k(i).d = j == 1;
                return;
            case ru7.k2 /* 155 */:
                rr6Var.X = rr6Var.p(j);
                return;
            case ru7.o2 /* 159 */:
                rr6Var.h(i);
                rr6Var.B.Q = (int) j;
                return;
            case ru7.F2 /* 176 */:
                rr6Var.h(i);
                rr6Var.B.o = (int) j;
                return;
            case ru7.I2 /* 179 */:
                if (rr6Var.C) {
                    return;
                }
                rr6Var.g(i);
                rr6Var.H = rr6Var.p(j);
                return;
            case ru7.P2 /* 186 */:
                rr6Var.h(i);
                rr6Var.B.p = (int) j;
                return;
            case ru7.r3 /* 215 */:
                rr6Var.h(i);
                rr6Var.B.d = (int) j;
                return;
            case 231:
                rr6Var.T = rr6Var.p(j);
                return;
            case 238:
                rr6Var.e0 = (int) j;
                return;
            case ru7.V3 /* 247 */:
                if (rr6Var.C) {
                    return;
                }
                rr6Var.g(i);
                rr6Var.I = (int) j;
                return;
            case ru7.Z3 /* 251 */:
                rr6Var.f0 = true;
                return;
            case 16871:
                rr6Var.h(i);
                rr6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw r58.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw r58.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw r58.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw r58.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw r58.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                rr6Var.E = j + rr6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                rr6Var.h(i);
                if (i3 == 0) {
                    rr6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    rr6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    rr6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        rr6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                rr6Var.h(i);
                rr6Var.B.r = (int) j;
                return;
            case 21682:
                rr6Var.h(i);
                rr6Var.B.t = (int) j;
                return;
            case 21690:
                rr6Var.h(i);
                rr6Var.B.s = (int) j;
                return;
            case 21930:
                rr6Var.h(i);
                rr6Var.B.a0 = j == 1;
                return;
            case 21938:
                rr6Var.h(i);
                rr6Var.B.q = (int) j;
                return;
            case 21998:
                rr6Var.h(i);
                rr6Var.B.h = (int) j;
                return;
            case 22186:
                rr6Var.h(i);
                rr6Var.B.U = j;
                return;
            case 22203:
                rr6Var.h(i);
                rr6Var.B.V = j;
                return;
            case 25188:
                rr6Var.h(i);
                rr6Var.B.R = (int) j;
                return;
            case 30114:
                rr6Var.g0 = j;
                return;
            case 30321:
                rr6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    rr6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    rr6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    rr6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        rr6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                rr6Var.h(i);
                rr6Var.B.g = (int) j;
                return;
            case 2807729:
                rr6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        rr6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            rr6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                rr6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        rr6Var.h(i);
                        int g = bo2.g((int) j);
                        if (g != -1) {
                            rr6Var.B.B = g;
                            return;
                        }
                        return;
                    case 21947:
                        rr6Var.h(i);
                        int f = bo2.f((int) j);
                        if (f != -1) {
                            rr6Var.B.A = f;
                            return;
                        }
                        return;
                    case 21948:
                        rr6Var.h(i);
                        rr6Var.B.D = (int) j;
                        return;
                    case 21949:
                        rr6Var.h(i);
                        rr6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    public final vw4 R(vt6 vt6Var) {
        ox4 ox4Var = (ox4) ((SparseArray) this.b).get(vt6Var.C);
        if (ox4Var == null || ox4Var.b != vt6Var) {
            return null;
        }
        return ox4Var.a;
    }

    @Override // al2
    public final boolean R0(float f, float f2) {
        ep6 ep6Var = (ep6) this.b;
        View view = null;
        ep6Var.P = null;
        int childCount = ep6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = ep6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || ep6Var.Q.contains(view)) ? false : true;
    }

    public final void S(bn6 bn6Var) {
        mn6 mn6Var = (mn6) this.b;
        boolean z = true;
        mn6Var.O = true;
        nn6 nn6Var = mn6Var.h0;
        nn6Var.K = false;
        nn6Var.C1(0, false);
        if (am.O1()) {
            boolean z2 = nn6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = nn6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || nn6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || nn6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            kn6 kn6Var = mn6Var.a;
            if (kn6Var != null && "888".equals(kn6Var.getText())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (nn6Var.w) {
                nn6Var.r.clear();
                if (!z2) {
                    nn6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    nn6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    nn6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    nn6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!nn6Var.r.isEmpty()) {
                    SharedPreferences e1 = li7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !nn6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !nn6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            nn6Var.getParentActivity().requestPermissions((String[]) nn6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            lf4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nn6Var.getParentActivity());
                    alertDialog$Builder.j(jh6.M0(2131751730, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    ce ceVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        ceVar.U = jh6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        ceVar.U = jh6.M0(2131754260, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        ceVar.U = jh6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = jwb.L5;
                    alertDialog$Builder.l(i2, 46, jwb.x0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    nn6Var.h = nn6Var.showDialog(ceVar);
                    mn6Var.O = true;
                    return;
                }
            }
            z = true;
        }
        ln6 ln6Var = new ln6((byte) 0, this, bn6Var);
        int i4 = bn6.G;
        bn6Var.h.b.a(z, z);
        am.g3(ln6Var, 400L);
    }

    public final void T(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.O0(true, false);
        pVar.K0(false);
        if ((exc instanceof f1) || (exc instanceof g1)) {
            ck.t0(jh6.M0(2131747062, null), pVar);
        } else {
            ck.t0(exc.getMessage(), pVar);
        }
    }

    public final void U(long j, int i, long j2) {
        rr6 rr6Var = (rr6) this.b;
        rr6Var.q0.getClass();
        if (i == 128) {
            rr6Var.k(i).h = null;
            rr6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            rr6Var.f0 = false;
            rr6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            qr6 qr6Var = new qr6();
            qr6Var.o = -1;
            qr6Var.p = -1;
            qr6Var.q = -1;
            qr6Var.r = -1;
            qr6Var.s = -1;
            qr6Var.t = 0;
            qr6Var.u = -1;
            qr6Var.v = 0.0f;
            qr6Var.w = 0.0f;
            qr6Var.x = 0.0f;
            qr6Var.y = null;
            qr6Var.z = -1;
            qr6Var.A = -1;
            qr6Var.B = -1;
            qr6Var.C = -1;
            qr6Var.D = 1000;
            qr6Var.E = ru7.d3;
            qr6Var.F = -1.0f;
            qr6Var.G = -1.0f;
            qr6Var.H = -1.0f;
            qr6Var.I = -1.0f;
            qr6Var.J = -1.0f;
            qr6Var.K = -1.0f;
            qr6Var.L = -1.0f;
            qr6Var.M = -1.0f;
            qr6Var.N = -1.0f;
            qr6Var.O = -1.0f;
            qr6Var.Q = 1;
            qr6Var.R = -1;
            qr6Var.S = -1;
            qr6Var.T = 8000;
            qr6Var.U = 0L;
            qr6Var.V = 0L;
            qr6Var.X = false;
            qr6Var.b0 = true;
            qr6Var.c0 = "eng";
            rr6Var.B = qr6Var;
            qr6Var.a = rr6Var.y;
            return;
        }
        if (i == 187) {
            if (rr6Var.C) {
                return;
            }
            rr6Var.g(i);
            rr6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            rr6Var.D = -1;
            rr6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            rr6Var.h(i);
            rr6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = rr6Var.u;
            if (j3 != -1 && j3 != j) {
                throw r58.a("Multiple Segment elements not supported", null);
            }
            rr6Var.u = j;
            rr6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (rr6Var.C) {
                return;
            }
            rr6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (rr6Var.P == -1 || rr6Var.S) {
                rr6Var.m();
                return;
            } else {
                rr6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            nr6 nr6Var = new nr6();
            nr6Var.b = -9223372036854775807L;
            nr6Var.c = -9223372036854775807L;
            rr6Var.A = nr6Var;
            return;
        }
        if (i != 183 || rr6Var.C) {
            return;
        }
        rr6Var.g(i);
        rr6Var.I = -1;
        rr6Var.J = -1L;
        rr6Var.K = -1L;
    }

    @Override // al2
    public final boolean U0(View view, float f, float f2) {
        ep6 ep6Var = (ep6) this.b;
        ep6.n(view, f, f2);
        am.r(ep6Var.I);
        ep6Var.setSkipDrawSelector(true);
        ep6Var.m(true, false, f);
        ep6Var.invalidate();
        ep6Var.R.a(true, true);
        return true;
    }

    public final void V(int i, String str) {
        rr6 rr6Var = (rr6) this.b;
        if (i == 133) {
            rr6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            rr6Var.h(i);
            rr6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                rr6Var.y = str.equals("webm");
                return;
            }
            throw r58.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            rr6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            rr6Var.h(i);
            rr6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            rr6Var.h(i);
            rr6Var.B.c0 = str;
        }
    }

    public final void W(vx4 vx4Var, nx4 nx4Var) {
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            ox4 ox4Var = (ox4) ((SparseArray) this.b).valueAt(size);
            vw4 vw4Var = ox4Var.a;
            vw4 c2 = vx4Var.c(vw4Var.a, vw4Var.c);
            if (c2 == null) {
                c2 = vx4Var.c(ox4Var.a.a, !r3.c);
            }
            if (c2 == null) {
                if (!nx4Var.d(ox4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c2 != ox4Var.a) {
                vt6 vt6Var = ox4Var.b;
                boolean z = (TextUtils.equals(vt6Var.I, c2.e) && vt6Var.H == c2.j && vt6Var.D == c2.d) ? false : true;
                vt6Var.B = c2.b;
                vt6Var.D = c2.d;
                vt6Var.I = c2.e;
                vt6Var.J = c2.f;
                vt6Var.E = c2.g;
                vt6Var.F = c2.h;
                vt6Var.G = c2.i;
                vt6Var.H = c2.j;
                if (z) {
                    synchronized (vt6Var) {
                        vt6Var.V = false;
                        vt6Var.W = false;
                        vt6Var.m = 0L;
                        vt6Var.P = 0L;
                        vt6Var.b = c2.c;
                    }
                }
                ox4Var.a = c2;
            } else {
                continue;
            }
        }
    }

    @Override // al2
    public final boolean Y1() {
        return true;
    }

    @Override // p2a
    public final void a(float f) {
        dh8 dh8Var = (dh8) this.b;
        ch8[] ch8VarArr = dh8Var.n;
        if (f != 1.0f || ch8VarArr[1].getVisibility() == 0) {
            if (dh8Var.w) {
                ch8VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                ch8VarArr[1].setTranslationX(ch8VarArr[0].getMeasuredWidth() - (f * ch8VarArr[0].getMeasuredWidth()));
            } else {
                ch8VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                ch8VarArr[1].setTranslationX((f * ch8VarArr[0].getMeasuredWidth()) - ch8VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                ch8 ch8Var = ch8VarArr[0];
                ch8VarArr[0] = ch8VarArr[1];
                ch8VarArr[1] = ch8Var;
                ch8Var.setVisibility(8);
            }
        }
    }

    @Override // p2a
    public final void c(int i, boolean z) {
        dh8 dh8Var = (dh8) this.b;
        ch8[] ch8VarArr = dh8Var.n;
        if (ch8VarArr[0].e == i) {
            return;
        }
        dh8Var.e = i == dh8Var.h.getFirstTabId();
        ch8 ch8Var = ch8VarArr[1];
        ch8Var.e = i;
        ch8Var.setVisibility(0);
        dh8Var.p0(true);
        dh8Var.w = z;
        t7 t7Var = dh8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(jh6.M0(2131745417, null));
        } else {
            t7Var.setSearchFieldHint(jh6.M0(2131745420, null));
        }
    }

    @Override // iv3
    public final char charAt(int i) {
        int[] iArr = (int[]) this.b;
        if (i < 0 || i >= iArr.length) {
            fu3.g(String.valueOf(i));
            return (char) 0;
        }
        if (s(i)) {
            ih6.i(ah4.n(i, "value at ", " is not a character but an ECI"));
            return (char) 0;
        }
        if (i < 0 || i >= iArr.length) {
            fu3.g(String.valueOf(i));
            return (char) 0;
        }
        int i2 = iArr[i];
        if (i2 == 1000) {
            return (char) 65535;
        }
        return (char) i2;
    }

    @Override // al2
    public final boolean d0() {
        return false;
    }

    @Override // tg8
    public final boolean e() {
        return true;
    }

    @Override // iv3
    public final int f(int i) {
        int[] iArr = (int[]) this.b;
        if (i < 0 || i >= iArr.length) {
            fu3.g(String.valueOf(i));
            return 0;
        }
        if (s(i)) {
            return iArr[i] - 256;
        }
        ih6.i(ah4.n(i, "value at ", " is not an ECI but a character"));
        return 0;
    }

    @Override // tg8
    public final void g() {
        hf8 hf8Var = (hf8) this.b;
        int size = hf8Var.b.size();
        vb vbVar = hf8Var.T;
        if (size != 0) {
            vbVar.invalidate();
            hf8Var.c0(true);
        } else {
            vbVar.setPivotX(0.0f);
            hf8Var.T.setPivotY(0.0f);
            hf8Var.c0(false);
        }
    }

    @Override // o48
    public final float get() {
        vj8 vj8Var = (vj8) this.b;
        e21 currentBrush = vj8Var.w0.getCurrentBrush();
        int i = vj8Var.p1;
        return currentBrush == null ? le8.e(i).i : le8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // k6a
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // al2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // k6a
    public final int h0() {
        return 0;
    }

    @Override // gf8
    public final void i(ArrayList arrayList) {
        ((lt5) this.b).e(arrayList, false);
    }

    @Override // al2
    public final void j(View view, float f, float f2) {
        ep6 ep6Var = (ep6) this.b;
        ep6.n(view, f, f2);
        ep6Var.m(false, true, f);
        am.g3(ep6Var.I, 450L);
        View view2 = ep6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        ep6Var.P = null;
        ep6Var.invalidate();
        ep6Var.R.a(false, true);
    }

    @Override // tg8
    public final void k(Editable editable) {
        hf8 hf8Var = (hf8) this.b;
        vw3 vw3Var = hf8Var.P;
        hf8Var.a = editable;
        vw3Var.setText(editable);
    }

    @Override // iv3
    public final int length() {
        return ((int[]) this.b).length;
    }

    @Override // k6a
    public final void m(boolean z, float f) {
        ge6 ge6Var = (ge6) this.b;
        ie6 ie6Var = ge6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != ae6.c()) {
            ae6.g = i2f.b(round, 0, 100);
            ae6.k();
            ae6.d(false);
            ie6Var.e0();
            ArrayList arrayList = ie6Var.s;
            if (arrayList.isEmpty()) {
                ie6Var.d0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new ce6(2, 0, 0, 0, ae6.c() <= 0 ? jh6.M0(2131748598, null) : ae6.c() >= 100 ? jh6.M0(2131748597, null) : jh6.a0(null, null, 2131748599, String.format("%d%%", Integer.valueOf(ae6.c())))));
                ie6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    ge6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // t9
    public final void n(Object obj) {
        Map map = (Map) obj;
        st4 st4Var = (st4) this.b;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        ot4 ot4Var = (ot4) st4Var.F.pollFirst();
        if (ot4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = ot4Var.a;
            if (st4Var.c.w(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    @Override // qkb
    public final boolean o(long j, int i, int i2, int i3, rkb rkbVar) {
        ImageReceiver imageReceiver;
        i39 i39Var;
        i39 i39Var2;
        rkbVar.b = null;
        rkbVar.c = null;
        gy8 gy8Var = (gy8) this.b;
        dy8 dy8Var = gy8Var.h;
        ArrayList arrayList = gy8Var.x;
        if (gy8Var.O < 0.2f) {
            rkbVar.b = dy8Var.getImageReceiver();
            rkbVar.c = null;
            rkbVar.a = dy8Var;
            rkbVar.h = 0.0f;
            rkbVar.i = am.q.y;
            rkbVar.g = (View) gy8Var.getParent();
            rkbVar.d = gy8Var.E;
            rkbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                imageReceiver = null;
                i39Var = null;
                i39Var2 = null;
                break;
            }
            i39 i39Var3 = (i39) arrayList.get(i4);
            if (i39Var3.e < 1.0f || i39Var3.a != i2) {
                i4++;
            } else {
                int i5 = i4 - 1;
                int i6 = i4 - 2;
                i39 d2 = ProfileStoriesView.d(i5 >= 0 ? (i39) arrayList.get(i5) : null, i6 >= 0 ? (i39) arrayList.get(i6) : null, i39Var3);
                imageReceiver = i39Var3.b;
                i39Var2 = d2;
                i39Var = i39Var3;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        rkbVar.c = imageReceiver;
        rkbVar.b = null;
        rkbVar.a = gy8Var;
        rkbVar.h = 0.0f;
        rkbVar.i = am.q.y;
        rkbVar.g = (View) gy8Var.getParent();
        if (i39Var == null || i39Var2 == null) {
            rkbVar.f = null;
            return true;
        }
        rkbVar.f = new qh(this, new RectF(i39Var.m), i39Var, new RectF(i39Var2.m), i39Var2);
        return true;
    }

    @Override // moc
    public final void onFirstFrameRendered() {
        ws6 ws6Var = (ws6) this.b;
        Surface surface = ws6Var.v1;
        if (surface != null) {
            ws6Var.c1.w(surface);
            ws6Var.y1 = true;
        }
    }

    @Override // rnc
    public final void onStateChanged(boolean z, int i) {
        gu8 gu8Var = (gu8) this.b;
        tnc tncVar = gu8Var.y;
        if (tncVar == null) {
            return;
        }
        boolean c0 = tncVar.c0();
        eu8 eu8Var = gu8Var.N;
        if (c0) {
            am.f3(eu8Var);
        } else {
            am.r(eu8Var);
        }
    }

    @Override // rnc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // rnc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        ex9 ex9Var = ((gu8) this.b).x;
        if (ex9Var != null) {
            float f2 = i / i2;
            if (Math.abs(ex9Var.A0 - f2) >= 1.0E-4f) {
                ex9Var.A0 = f2;
                ex9Var.requestLayout();
            }
        }
    }

    @Override // tg8
    public final void q(int i, boolean z, boolean z2) {
        hf8 hf8Var = (hf8) this.b;
        hf8Var.removeSelfFromStack();
        if (z) {
            return;
        }
        hf8Var.b0(hf8Var.b, hf8Var.c, z2, i);
    }

    @Override // al2
    public final void r(View view, float f, float f2) {
        ep6 ep6Var = (ep6) this.b;
        ep6.n(view, f, f2);
        ep6Var.m(false, true, f);
        am.g3(ep6Var.I, 450L);
        ep6Var.P = null;
        ep6Var.invalidate();
        ep6Var.R.a(false, true);
    }

    @Override // iv3
    public final boolean s(int i) {
        if (i >= 0) {
            int[] iArr = (int[]) this.b;
            if (i < iArr.length) {
                int i2 = iArr[i];
                return i2 > 255 && i2 <= 999;
            }
        }
        fu3.g(String.valueOf(i));
        return false;
    }

    @Override // iv3
    public final CharSequence subSequence(int i, int i2) {
        if (i < 0 || i > i2 || i2 > ((int[]) this.b).length) {
            fu3.g(String.valueOf(i));
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (i < i2) {
            if (s(i)) {
                ih6.i(ah4.n(i, "value at ", " is not a character but an ECI"));
                return null;
            }
            sb.append(charAt(i));
            i++;
        }
        return sb;
    }

    public final String toString() {
        switch (this.a) {
            case 21:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < ((int[]) this.b).length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (s(i)) {
                        sb.append("ECI(");
                        sb.append(f(i));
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

    @Override // ii9
    public final void u() {
        vb vbVar = ((fjb) this.b).p0;
        if (vbVar != null) {
            vbVar.invalidate();
        }
    }

    @Override // ii9
    public final void v() {
        fjb fjbVar = (fjb) this.b;
        if (fjbVar.C0) {
            fjbVar.C0 = false;
        } else {
            fjbVar.K0.b(1);
            fjbVar.s((e21) e21.a.get(0));
        }
    }

    @Override // qkb
    public final void x(long j, int i, id8 id8Var) {
        gy8 gy8Var = (gy8) this.b;
        int i2 = ProfileStoriesView.t0;
        gy8Var.f(true, false);
        id8Var.run();
    }

    @Override // moc
    public final void z() {
        ws6 ws6Var = (ws6) this.b;
        if (ws6Var.v1 != null) {
            ws6Var.Y0(0, 1);
        }
    }

    @Override // rnc
    public final void onRenderedFirstFrame() {
    }

    @Override // p2a
    public final void d() {
    }

    @Override // al2
    public final void o0() {
    }

    @Override // tg8
    public final void p() {
    }

    @Override // ii9
    public final void t() {
    }

    @Override // k6a
    public final void w() {
    }

    @Override // al2
    public final void w0() {
    }

    @Override // vla
    public final void y() {
    }

    @Override // moc
    public final void b(poc pocVar) {
    }

    @Override // qkb
    public final void h(boolean z) {
    }

    @Override // rnc
    public final void onRenderedFirstFrame(nk nkVar) {
    }

    @Override // rnc
    public final void onSeekFinished(nk nkVar) {
    }

    @Override // rnc
    public final void onSeekStarted(nk nkVar) {
    }

    @Override // rnc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // al2
    public final void H(float f, float f2) {
    }

    @Override // al2
    public final void l(float f, float f2) {
    }

    @Override // rnc
    public final void onError(tnc tncVar, Exception exc) {
    }

    @Override // u49
    public final Object get() {
        switch (this.a) {
            case 3:
                sl4 sl4Var = (sl4) ((u9) this.b).a;
                sl4Var.getClass();
                nha nhaVar = nha.a;
                return nha.a(sl4Var);
            default:
                return this.b;
        }
    }

    public /* synthetic */ w64(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public w64(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new HashMap();
                break;
            case 6:
                this.b = new SparseArray();
                break;
            case 9:
                break;
            default:
                this.b = new vn6();
                break;
        }
    }

    public w64(String str, int i, int i2) {
        this.a = (byte) 4;
        this.b = a.b.getSharedPreferences(j10.h(i, i2, str, "_"), 0);
    }
}
