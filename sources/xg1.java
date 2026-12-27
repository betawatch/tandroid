// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import j$.util.DesugarCollections;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xg1 extends ah1 {
    public final td8 h = new td8();
    public final wg1 i = new wg1();
    public int j = -1;
    public final int k;
    public final vg1[] l;
    public vg1 m;
    public List n;
    public List o;
    public wg1 p;
    public int q;

    public xg1(int i, List list) {
        this.k = i == -1 ? 1 : i;
        if (list != null) {
            byte[] bArr = zo2.a;
            if (list.size() == 1 && ((byte[]) list.get(0)).length == 1) {
                byte b = ((byte[]) list.get(0))[0];
            }
        }
        this.l = new vg1[8];
        int i2 = 0;
        while (true) {
            vg1[] vg1VarArr = this.l;
            if (i2 >= 8) {
                this.m = vg1VarArr[0];
                return;
            } else {
                vg1VarArr[i2] = new vg1();
                i2++;
            }
        }
    }

    @Override // ah1
    public final jb5 f() {
        List list = this.n;
        this.o = list;
        list.getClass();
        return new jb5(list);
    }

    @Override // ah1, ne3
    public final void flush() {
        super.flush();
        this.n = null;
        this.o = null;
        this.q = 0;
        this.m = this.l[0];
        l();
        this.p = null;
    }

    @Override // ah1
    public final void g(yg1 yg1Var) {
        wg1 wg1Var;
        ByteBuffer byteBuffer = yg1Var.c;
        byteBuffer.getClass();
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        td8 td8Var = this.h;
        td8Var.L(limit, array);
        while (td8Var.a() >= 3) {
            int A = td8Var.A();
            int i = A & 3;
            boolean z = (A & 4) == 4;
            byte A2 = (byte) td8Var.A();
            byte A3 = (byte) td8Var.A();
            if (i == 2 || i == 3) {
                if (z) {
                    if (i == 3) {
                        j();
                        int i2 = (A2 & 192) >> 6;
                        int i3 = this.j;
                        if (i3 != -1 && i2 != (i3 + 1) % 4) {
                            l();
                            flf.g("Cea708Decoder", "Sequence number discontinuity. previous=" + this.j + " current=" + i2);
                        }
                        this.j = i2;
                        int i4 = A2 & 63;
                        if (i4 == 0) {
                            i4 = 64;
                        }
                        wg1Var = new wg1(i2, i4);
                        this.p = wg1Var;
                        byte[] bArr = wg1Var.b;
                        wg1Var.e = 1;
                        bArr[0] = A3;
                    } else {
                        v2h.f(i == 2);
                        wg1 wg1Var2 = this.p;
                        if (wg1Var2 == null) {
                            flf.d("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = wg1Var2.b;
                            int i5 = wg1Var2.e;
                            int i6 = i5 + 1;
                            wg1Var2.e = i6;
                            bArr2[i5] = A2;
                            wg1Var2.e = i5 + 2;
                            bArr2[i6] = A3;
                            wg1Var = wg1Var2;
                        }
                    }
                    if (wg1Var.e == (wg1Var.d << 1) - 1) {
                        j();
                    }
                }
            }
        }
    }

    @Override // ne3
    public final String getName() {
        return "Cea708Decoder";
    }

    @Override // ah1
    public final boolean i() {
        return this.n != this.o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void j() {
        boolean z;
        int i;
        int i2;
        wg1 wg1Var = this.p;
        if (wg1Var == null) {
            return;
        }
        if (wg1Var.e != (wg1Var.d << 1) - 1) {
            flf.b("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.p.d << 1) - 1) + ", but current index is " + this.p.e + " (sequence number " + this.p.c + ");");
        }
        wg1 wg1Var2 = this.p;
        byte[] bArr = wg1Var2.b;
        int i3 = wg1Var2.e;
        wg1 wg1Var3 = this.i;
        wg1Var3.j(i3, bArr);
        boolean z2 = false;
        while (true) {
            if (wg1Var3.b() > 0) {
                int i4 = 3;
                int f = wg1Var3.f(3);
                int f2 = wg1Var3.f(5);
                int i5 = 2;
                if (f == 7) {
                    wg1Var3.n(2);
                    f = wg1Var3.f(6);
                    if (f < 7) {
                        g09.q(f, "Invalid extended service number: ", "Cea708Decoder");
                    }
                }
                if (f2 == 0) {
                    if (f != 0) {
                        flf.g("Cea708Decoder", "serviceNumber is non-zero (" + f + ") when blockSize is 0");
                    }
                } else if (f != this.k) {
                    wg1Var3.o(f2);
                } else {
                    int i6 = (wg1Var3.c << 3) + wg1Var3.d + (f2 << 3);
                    while ((wg1Var3.c << i4) + wg1Var3.d < i6) {
                        int f3 = wg1Var3.f(8);
                        if (f3 == 16) {
                            z = true;
                            int f4 = wg1Var3.f(8);
                            if (f4 <= 31) {
                                if (f4 > 7) {
                                    if (f4 <= 15) {
                                        wg1Var3.n(8);
                                    } else if (f4 <= 23) {
                                        wg1Var3.n(16);
                                    } else if (f4 <= 31) {
                                        wg1Var3.n(24);
                                    }
                                }
                            } else if (f4 <= 127) {
                                if (f4 == 32) {
                                    this.m.a(' ');
                                } else if (f4 == 33) {
                                    this.m.a((char) 160);
                                } else if (f4 == 37) {
                                    this.m.a((char) 8230);
                                } else if (f4 == 42) {
                                    this.m.a((char) 352);
                                } else if (f4 == 44) {
                                    this.m.a((char) 338);
                                } else if (f4 == 63) {
                                    this.m.a((char) 376);
                                } else if (f4 == 57) {
                                    this.m.a((char) 8482);
                                } else if (f4 == 58) {
                                    this.m.a((char) 353);
                                } else if (f4 == 60) {
                                    this.m.a((char) 339);
                                } else if (f4 != 61) {
                                    switch (f4) {
                                        case 48:
                                            this.m.a((char) 9608);
                                            break;
                                        case 49:
                                            this.m.a((char) 8216);
                                            break;
                                        case 50:
                                            this.m.a((char) 8217);
                                            break;
                                        case q28.n0 /* 51 */:
                                            this.m.a((char) 8220);
                                            break;
                                        case q28.o0 /* 52 */:
                                            this.m.a((char) 8221);
                                            break;
                                        case q28.p0 /* 53 */:
                                            this.m.a((char) 8226);
                                            break;
                                        default:
                                            switch (f4) {
                                                case q28.C1 /* 118 */:
                                                    this.m.a((char) 8539);
                                                    break;
                                                case q28.D1 /* 119 */:
                                                    this.m.a((char) 8540);
                                                    break;
                                                case q28.E1 /* 120 */:
                                                    this.m.a((char) 8541);
                                                    break;
                                                case q28.F1 /* 121 */:
                                                    this.m.a((char) 8542);
                                                    break;
                                                case q28.G1 /* 122 */:
                                                    this.m.a((char) 9474);
                                                    break;
                                                case 123:
                                                    this.m.a((char) 9488);
                                                    break;
                                                case q28.H1 /* 124 */:
                                                    this.m.a((char) 9492);
                                                    break;
                                                case q28.I1 /* 125 */:
                                                    this.m.a((char) 9472);
                                                    break;
                                                case q28.J1 /* 126 */:
                                                    this.m.a((char) 9496);
                                                    break;
                                                case q28.K1 /* 127 */:
                                                    this.m.a((char) 9484);
                                                    break;
                                                default:
                                                    g09.q(f4, "Invalid G2 character: ", "Cea708Decoder");
                                                    break;
                                            }
                                    }
                                } else {
                                    this.m.a((char) 8480);
                                }
                                z2 = z;
                            } else if (f4 > 159) {
                                i = 2;
                                i2 = 3;
                                if (f4 <= 255) {
                                    if (f4 == 160) {
                                        this.m.a((char) 13252);
                                    } else {
                                        g09.q(f4, "Invalid G3 character: ", "Cea708Decoder");
                                        this.m.a('_');
                                    }
                                    z2 = true;
                                } else {
                                    g09.q(f4, "Invalid extended command: ", "Cea708Decoder");
                                }
                            } else if (f4 <= 135) {
                                wg1Var3.n(32);
                            } else if (f4 <= 143) {
                                wg1Var3.n(40);
                            } else if (f4 <= 159) {
                                i = 2;
                                wg1Var3.n(2);
                                i2 = 3;
                                wg1Var3.n(wg1Var3.f(6) << 3);
                            }
                            i = 2;
                            i2 = 3;
                        } else if (f3 <= 31) {
                            if (f3 != 0) {
                                if (f3 == i4) {
                                    this.n = k();
                                } else if (f3 != 8) {
                                    switch (f3) {
                                        case 12:
                                            l();
                                            break;
                                        case 13:
                                            this.m.a('\n');
                                            break;
                                        case 14:
                                            break;
                                        default:
                                            if (f3 < 17 || f3 > 23) {
                                                if (f3 < 24 || f3 > 31) {
                                                    g09.q(f3, "Invalid C0 command: ", "Cea708Decoder");
                                                    break;
                                                } else {
                                                    flf.g("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + f3);
                                                    wg1Var3.n(16);
                                                    break;
                                                }
                                            } else {
                                                flf.g("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + f3);
                                                wg1Var3.n(8);
                                                break;
                                            }
                                    }
                                } else {
                                    SpannableStringBuilder spannableStringBuilder = this.m.b;
                                    int length = spannableStringBuilder.length();
                                    if (length > 0) {
                                        spannableStringBuilder.delete(length - 1, length);
                                    }
                                }
                            }
                            i2 = i4;
                            i = i5;
                        } else if (f3 <= 127) {
                            vg1 vg1Var = this.m;
                            if (f3 == 127) {
                                vg1Var.a((char) 9835);
                            } else {
                                vg1Var.a((char) (f3 & q28.d4));
                            }
                            i2 = i4;
                            i = i5;
                            z2 = true;
                        } else {
                            if (f3 <= 159) {
                                vg1[] vg1VarArr = this.l;
                                switch (f3) {
                                    case 128:
                                    case q28.M1 /* 129 */:
                                    case q28.N1 /* 130 */:
                                    case q28.O1 /* 131 */:
                                    case q28.P1 /* 132 */:
                                    case q28.Q1 /* 133 */:
                                    case q28.R1 /* 134 */:
                                    case q28.S1 /* 135 */:
                                        z = true;
                                        int i7 = f3 - 128;
                                        if (this.q != i7) {
                                            this.q = i7;
                                            this.m = vg1VarArr[i7];
                                            break;
                                        }
                                        break;
                                    case 136:
                                        z = true;
                                        for (int i8 = 1; i8 <= 8; i8++) {
                                            if (wg1Var3.e()) {
                                                vg1 vg1Var2 = vg1VarArr[8 - i8];
                                                vg1Var2.a.clear();
                                                vg1Var2.b.clear();
                                                vg1Var2.o = -1;
                                                vg1Var2.p = -1;
                                                vg1Var2.q = -1;
                                                vg1Var2.s = -1;
                                                vg1Var2.u = 0;
                                            }
                                        }
                                        break;
                                    case 137:
                                        for (int i9 = 1; i9 <= 8; i9++) {
                                            if (wg1Var3.e()) {
                                                vg1VarArr[8 - i9].d = true;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case q28.T1 /* 138 */:
                                        for (int i10 = 1; i10 <= 8; i10++) {
                                            if (wg1Var3.e()) {
                                                vg1VarArr[8 - i10].d = false;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case q28.U1 /* 139 */:
                                        for (int i11 = 1; i11 <= 8; i11++) {
                                            if (wg1Var3.e()) {
                                                vg1VarArr[8 - i11].d = !r1.d;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case q28.V1 /* 140 */:
                                        for (int i12 = 1; i12 <= 8; i12++) {
                                            if (wg1Var3.e()) {
                                                vg1VarArr[8 - i12].d();
                                            }
                                        }
                                        z = true;
                                        break;
                                    case q28.W1 /* 141 */:
                                        wg1Var3.n(8);
                                        z = true;
                                        break;
                                    case q28.X1 /* 142 */:
                                        z = true;
                                        break;
                                    case q28.Y1 /* 143 */:
                                        l();
                                        z = true;
                                        break;
                                    case q28.Z1 /* 144 */:
                                        int i13 = i5;
                                        if (this.m.c) {
                                            wg1Var3.f(4);
                                            wg1Var3.f(i13);
                                            wg1Var3.f(i13);
                                            boolean e = wg1Var3.e();
                                            boolean e2 = wg1Var3.e();
                                            wg1Var3.f(3);
                                            wg1Var3.f(3);
                                            this.m.e(e, e2);
                                        } else {
                                            wg1Var3.n(16);
                                        }
                                        z = true;
                                        break;
                                    case q28.a2 /* 145 */:
                                        if (this.m.c) {
                                            int c = vg1.c(wg1Var3.f(2), wg1Var3.f(2), wg1Var3.f(2), wg1Var3.f(2));
                                            int c2 = vg1.c(wg1Var3.f(2), wg1Var3.f(2), wg1Var3.f(2), wg1Var3.f(2));
                                            wg1Var3.n(2);
                                            vg1.c(wg1Var3.f(2), wg1Var3.f(2), wg1Var3.f(2), 0);
                                            this.m.f(c, c2);
                                        } else {
                                            wg1Var3.n(24);
                                        }
                                        z = true;
                                        break;
                                    case q28.b2 /* 146 */:
                                        if (this.m.c) {
                                            wg1Var3.n(4);
                                            int f5 = wg1Var3.f(4);
                                            wg1Var3.n(2);
                                            wg1Var3.f(6);
                                            vg1 vg1Var3 = this.m;
                                            if (vg1Var3.u != f5) {
                                                vg1Var3.a('\n');
                                            }
                                            vg1Var3.u = f5;
                                        } else {
                                            wg1Var3.n(16);
                                        }
                                        z = true;
                                        break;
                                    case q28.c2 /* 147 */:
                                    case q28.d2 /* 148 */:
                                    case q28.e2 /* 149 */:
                                    case q28.f2 /* 150 */:
                                    default:
                                        g09.q(f3, "Invalid C1 command: ", "Cea708Decoder");
                                        z = true;
                                        break;
                                    case q28.g2 /* 151 */:
                                        if (this.m.c) {
                                            int c3 = vg1.c(wg1Var3.f(2), wg1Var3.f(2), wg1Var3.f(2), wg1Var3.f(2));
                                            wg1Var3.f(2);
                                            vg1.c(wg1Var3.f(2), wg1Var3.f(2), wg1Var3.f(2), 0);
                                            wg1Var3.e();
                                            wg1Var3.e();
                                            wg1Var3.f(2);
                                            wg1Var3.f(2);
                                            int f6 = wg1Var3.f(2);
                                            wg1Var3.n(8);
                                            vg1 vg1Var4 = this.m;
                                            vg1Var4.n = c3;
                                            vg1Var4.k = f6;
                                        } else {
                                            wg1Var3.n(32);
                                        }
                                        z = true;
                                        break;
                                    case q28.h2 /* 152 */:
                                    case q28.i2 /* 153 */:
                                    case q28.j2 /* 154 */:
                                    case q28.k2 /* 155 */:
                                    case q28.l2 /* 156 */:
                                    case q28.m2 /* 157 */:
                                    case q28.n2 /* 158 */:
                                    case q28.o2 /* 159 */:
                                        int i14 = f3 - 152;
                                        vg1 vg1Var5 = vg1VarArr[i14];
                                        wg1Var3.n(i5);
                                        boolean e3 = wg1Var3.e();
                                        wg1Var3.n(i5);
                                        int f7 = wg1Var3.f(i4);
                                        boolean e4 = wg1Var3.e();
                                        int f8 = wg1Var3.f(7);
                                        int f9 = wg1Var3.f(8);
                                        int f10 = wg1Var3.f(4);
                                        int f11 = wg1Var3.f(4);
                                        wg1Var3.n(i5);
                                        wg1Var3.n(6);
                                        wg1Var3.n(i5);
                                        int f12 = wg1Var3.f(3);
                                        int f13 = wg1Var3.f(3);
                                        ArrayList arrayList = vg1Var5.a;
                                        vg1Var5.c = true;
                                        vg1Var5.d = e3;
                                        vg1Var5.e = f7;
                                        vg1Var5.f = e4;
                                        vg1Var5.g = f8;
                                        vg1Var5.h = f9;
                                        vg1Var5.i = f10;
                                        int i15 = f11 + 1;
                                        if (vg1Var5.j != i15) {
                                            vg1Var5.j = i15;
                                            while (true) {
                                                if (arrayList.size() >= vg1Var5.j || arrayList.size() >= 15) {
                                                    arrayList.remove(0);
                                                }
                                            }
                                        }
                                        if (f12 != 0 && vg1Var5.l != f12) {
                                            vg1Var5.l = f12;
                                            int i16 = f12 - 1;
                                            int i17 = vg1.B[i16];
                                            boolean z3 = vg1.A[i16];
                                            int i18 = vg1.y[i16];
                                            int i19 = vg1.z[i16];
                                            int i20 = vg1.x[i16];
                                            vg1Var5.n = i17;
                                            vg1Var5.k = i20;
                                        }
                                        if (f13 != 0 && vg1Var5.m != f13) {
                                            vg1Var5.m = f13;
                                            int i21 = f13 - 1;
                                            int i22 = vg1.D[i21];
                                            int i23 = vg1.C[i21];
                                            vg1Var5.e(false, false);
                                            vg1Var5.f(vg1.v, vg1.E[i21]);
                                        }
                                        if (this.q != i14) {
                                            this.q = i14;
                                            this.m = vg1VarArr[i14];
                                        }
                                        z = true;
                                        break;
                                }
                            } else {
                                z = true;
                                if (f3 <= 255) {
                                    this.m.a((char) (f3 & q28.d4));
                                } else {
                                    g09.q(f3, "Invalid base command: ", "Cea708Decoder");
                                    i = 2;
                                    i2 = 3;
                                }
                            }
                            z2 = z;
                            i = 2;
                            i2 = 3;
                        }
                        i5 = i;
                        i4 = i2;
                    }
                }
            }
        }
        if (z2) {
            this.n = k();
        }
        this.p = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List k() {
        Layout.Alignment alignment;
        boolean z;
        float f;
        float f2;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            vg1[] vg1VarArr = this.l;
            vg1 vg1Var = vg1VarArr[i];
            if (vg1Var.c && (!vg1Var.a.isEmpty() || vg1Var.b.length() != 0)) {
                vg1 vg1Var2 = vg1VarArr[i];
                if (vg1Var2.d) {
                    ArrayList arrayList2 = vg1Var2.a;
                    ug1 ug1Var = null;
                    if (vg1Var2.c && (!arrayList2.isEmpty() || vg1Var2.b.length() != 0)) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            spannableStringBuilder.append((CharSequence) arrayList2.get(i2));
                            spannableStringBuilder.append('\n');
                        }
                        spannableStringBuilder.append((CharSequence) vg1Var2.b());
                        int i3 = vg1Var2.k;
                        if (i3 != 0) {
                            if (i3 == 1) {
                                alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            } else if (i3 == 2) {
                                alignment = Layout.Alignment.ALIGN_CENTER;
                            } else if (i3 != 3) {
                                ns7.i(vg1Var2.k, "Unexpected justification value: ");
                                return null;
                            }
                            Layout.Alignment alignment2 = alignment;
                            z = vg1Var2.f;
                            int i4 = vg1Var2.h;
                            int i5 = vg1Var2.g;
                            if (z) {
                                f = i4 / 209.0f;
                                f2 = i5 / 74.0f;
                            } else {
                                f = i4 / 99.0f;
                                f2 = i5 / 99.0f;
                            }
                            float f3 = (f * 0.9f) + 0.05f;
                            float f4 = (f2 * 0.9f) + 0.05f;
                            int i6 = vg1Var2.i;
                            int i7 = i6 / 3;
                            int i8 = i7 != 0 ? 0 : i7 == 1 ? 1 : 2;
                            int i9 = i6 % 3;
                            int i10 = i9 != 0 ? 0 : i9 == 1 ? 1 : 2;
                            int i11 = vg1Var2.n;
                            ug1Var = new ug1(spannableStringBuilder, alignment2, f4, i8, f3, i10, i11 == vg1.w, i11, vg1Var2.e);
                        }
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                        Layout.Alignment alignment22 = alignment;
                        z = vg1Var2.f;
                        int i42 = vg1Var2.h;
                        int i52 = vg1Var2.g;
                        if (z) {
                        }
                        float f32 = (f * 0.9f) + 0.05f;
                        float f42 = (f2 * 0.9f) + 0.05f;
                        int i62 = vg1Var2.i;
                        int i72 = i62 / 3;
                        if (i72 != 0) {
                        }
                        int i92 = i62 % 3;
                        if (i92 != 0) {
                        }
                        int i112 = vg1Var2.n;
                        ug1Var = new ug1(spannableStringBuilder, alignment22, f42, i8, f32, i10, i112 == vg1.w, i112, vg1Var2.e);
                    }
                    if (ug1Var != null) {
                        arrayList.add(ug1Var);
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(arrayList, ug1.c);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            arrayList3.add(((ug1) arrayList.get(i12)).a);
        }
        return DesugarCollections.unmodifiableList(arrayList3);
    }

    public final void l() {
        for (int i = 0; i < 8; i++) {
            this.l[i].d();
        }
    }
}
