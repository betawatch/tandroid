// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vxc implements yob {
    public static final k73 e;
    public final v68 a = new v68();
    public final v68 b = new v68();
    public final uxc c;
    public Inflater d;

    static {
        zu5 zu5Var = bv5.b;
        e = new k73(-9223372036854775807L, -9223372036854775807L, li9.e);
    }

    public vxc(List list) {
        int i;
        uxc uxcVar = new uxc();
        this.c = uxcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = smc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                uxcVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = uxcVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        nqd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    nqd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        uxcVar.g = Integer.parseInt(split2[0]);
                        uxcVar.h = Integer.parseInt(split2[1]);
                        uxcVar.d = true;
                    } catch (RuntimeException e3) {
                        nqd.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override // yob
    public final /* synthetic */ oob j(int i, int i2, byte[] bArr) {
        return ss9.c(this, bArr, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x00b7. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0276  */
    @Override // yob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(byte[] bArr, int i, int i2, xob xobVar, ew2 ew2Var) {
        k73 k73Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        h73 h73Var;
        long j2;
        long j3;
        li9 li9Var;
        Rect rect;
        v68 v68Var = this.a;
        v68Var.L(i + i2, bArr);
        v68Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        v68 v68Var2 = this.b;
        if (smc.R(v68Var, v68Var2, inflater)) {
            v68Var.L(v68Var2.c, v68Var2.a);
        }
        uxc uxcVar = this.c;
        long j4 = -9223372036854775807L;
        uxcVar.b = -9223372036854775807L;
        uxcVar.c = -9223372036854775807L;
        boolean z4 = false;
        uxcVar.e = false;
        uxcVar.i = null;
        uxcVar.j = -1;
        uxcVar.k = -1;
        int a = v68Var.a();
        if (a < 2 || v68Var.H() != a) {
            k73Var = e;
        } else {
            if (uxcVar.f == null) {
                nqd.f("VobsubParser", "Skipping SPU (no palette)");
            } else if (uxcVar.d) {
                int i3 = v68Var.b - 2;
                v68Var.N(v68Var.H() + i3);
                while (true) {
                    if (v68Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = v68Var.b;
                        int H = v68Var.H() * 10000;
                        int H2 = v68Var.H() + i3;
                        z = (H2 == i4 || H2 >= v68Var.c) ? z4 : true;
                        int i5 = z ? H2 : v68Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (v68Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = uxcVar.a;
                            boolean z6 = z4;
                            int A = v68Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        uxcVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        uxcVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (v68Var.a() >= 2) {
                                            int A2 = v68Var.A();
                                            int A3 = v68Var.A();
                                            iArr[3] = uxc.a(uxcVar.f, A2 >> 4);
                                            iArr[2] = uxc.a(uxcVar.f, A2 & 15);
                                            iArr[1] = uxc.a(uxcVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = uxc.a(uxcVar.f, A3 & 15);
                                            uxcVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            nqd.f("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (v68Var.a() >= 2) {
                                            if (!uxcVar.e) {
                                                nqd.f("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = v68Var.A();
                                                int A5 = v68Var.A();
                                                iArr[3] = uxc.c(iArr[3], A4 >> 4);
                                                iArr[2] = uxc.c(iArr[2], A4 & 15);
                                                iArr[1] = uxc.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = uxc.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            nqd.f("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (v68Var.a() >= 6) {
                                            int A6 = v68Var.A();
                                            int A7 = v68Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | v68Var.A();
                                            int A9 = v68Var.A();
                                            int A10 = v68Var.A();
                                            uxcVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | v68Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            nqd.f("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (v68Var.a() >= 4) {
                                            uxcVar.j = v68Var.H();
                                            uxcVar.k = v68Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            nqd.f("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        ft8.q(A, "Unrecognized command: ", "VobsubParser");
                                        break;
                                }
                                z4 = z6 ? 1 : 0;
                                z5 = z3;
                            }
                            z3 = z6 ? 1 : 0;
                            z4 = z6 ? 1 : 0;
                            z5 = z3;
                        }
                        z2 = z4;
                        if (z) {
                            v68Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (uxcVar.f != null || !uxcVar.d || !uxcVar.e || (rect = uxcVar.i) == null || uxcVar.j == -1 || uxcVar.k == -1 || rect.width() < 2 || uxcVar.i.height() < 2) {
                            h73Var = null;
                        } else {
                            Rect rect2 = uxcVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            nf1 nf1Var = new nf1();
                            v68Var.N(uxcVar.j);
                            nf1Var.k(v68Var);
                            uxcVar.b(nf1Var, true, rect2, iArr2);
                            v68Var.N(uxcVar.k);
                            nf1Var.k(v68Var);
                            uxcVar.b(nf1Var, z2, rect2, iArr2);
                            h73Var = new h73(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / uxcVar.h, 0, 0, rect2.left / uxcVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / uxcVar.g, rect2.height() / uxcVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = uxcVar.c;
                        if (j2 == j) {
                            long j6 = uxcVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (h73Var == null) {
                            li9Var = bv5.u(h73Var);
                        } else {
                            zu5 zu5Var = bv5.b;
                            li9Var = li9.e;
                        }
                        k73Var = new k73(uxcVar.b, j3, li9Var);
                    }
                }
            } else {
                nqd.f("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (uxcVar.f != null) {
            }
            h73Var = null;
            j2 = uxcVar.c;
            if (j2 == j) {
            }
            if (h73Var == null) {
            }
            k73Var = new k73(uxcVar.b, j3, li9Var);
        }
        ew2Var.accept(k73Var);
    }

    @Override // yob
    public final int p() {
        return 2;
    }

    @Override // yob
    public final void reset() {
    }
}
