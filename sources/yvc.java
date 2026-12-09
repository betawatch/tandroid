// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yvc implements fnb {
    public static final y63 e;
    public final z58 a = new z58();
    public final z58 b = new z58();
    public final xvc c;
    public Inflater d;

    static {
        au5 au5Var = cu5.b;
        e = new y63(-9223372036854775807L, -9223372036854775807L, mh9.e);
    }

    public yvc(List list) {
        int i;
        xvc xvcVar = new xvc();
        this.c = xvcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = wkc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                xvcVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = xvcVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        ood.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    ood.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        xvcVar.g = Integer.parseInt(split2[0]);
                        xvcVar.h = Integer.parseInt(split2[1]);
                        xvcVar.d = true;
                    } catch (RuntimeException e3) {
                        ood.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override // fnb
    public final /* synthetic */ vmb h(int i, int i2, byte[] bArr) {
        return op9.c(this, bArr, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x00b7. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0276  */
    @Override // fnb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(byte[] bArr, int i, int i2, enb enbVar, uv2 uv2Var) {
        y63 y63Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        v63 v63Var;
        long j2;
        long j3;
        mh9 mh9Var;
        Rect rect;
        z58 z58Var = this.a;
        z58Var.L(i + i2, bArr);
        z58Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        z58 z58Var2 = this.b;
        if (wkc.R(z58Var, z58Var2, inflater)) {
            z58Var.L(z58Var2.c, z58Var2.a);
        }
        xvc xvcVar = this.c;
        long j4 = -9223372036854775807L;
        xvcVar.b = -9223372036854775807L;
        xvcVar.c = -9223372036854775807L;
        boolean z4 = false;
        xvcVar.e = false;
        xvcVar.i = null;
        xvcVar.j = -1;
        xvcVar.k = -1;
        int a = z58Var.a();
        if (a < 2 || z58Var.H() != a) {
            y63Var = e;
        } else {
            if (xvcVar.f == null) {
                ood.f("VobsubParser", "Skipping SPU (no palette)");
            } else if (xvcVar.d) {
                int i3 = z58Var.b - 2;
                z58Var.N(z58Var.H() + i3);
                while (true) {
                    if (z58Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = z58Var.b;
                        int H = z58Var.H() * 10000;
                        int H2 = z58Var.H() + i3;
                        z = (H2 == i4 || H2 >= z58Var.c) ? z4 : true;
                        int i5 = z ? H2 : z58Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (z58Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = xvcVar.a;
                            boolean z6 = z4;
                            int A = z58Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        xvcVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        xvcVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (z58Var.a() >= 2) {
                                            int A2 = z58Var.A();
                                            int A3 = z58Var.A();
                                            iArr[3] = xvc.a(xvcVar.f, A2 >> 4);
                                            iArr[2] = xvc.a(xvcVar.f, A2 & 15);
                                            iArr[1] = xvc.a(xvcVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = xvc.a(xvcVar.f, A3 & 15);
                                            xvcVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            ood.f("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (z58Var.a() >= 2) {
                                            if (!xvcVar.e) {
                                                ood.f("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = z58Var.A();
                                                int A5 = z58Var.A();
                                                iArr[3] = xvc.c(iArr[3], A4 >> 4);
                                                iArr[2] = xvc.c(iArr[2], A4 & 15);
                                                iArr[1] = xvc.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = xvc.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            ood.f("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (z58Var.a() >= 6) {
                                            int A6 = z58Var.A();
                                            int A7 = z58Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | z58Var.A();
                                            int A9 = z58Var.A();
                                            int A10 = z58Var.A();
                                            xvcVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | z58Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            ood.f("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (z58Var.a() >= 4) {
                                            xvcVar.j = z58Var.H();
                                            xvcVar.k = z58Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            ood.f("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        k10.p(A, "Unrecognized command: ", "VobsubParser");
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
                            z58Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (xvcVar.f != null || !xvcVar.d || !xvcVar.e || (rect = xvcVar.i) == null || xvcVar.j == -1 || xvcVar.k == -1 || rect.width() < 2 || xvcVar.i.height() < 2) {
                            v63Var = null;
                        } else {
                            Rect rect2 = xvcVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            kf1 kf1Var = new kf1();
                            z58Var.N(xvcVar.j);
                            kf1Var.k(z58Var);
                            xvcVar.b(kf1Var, true, rect2, iArr2);
                            z58Var.N(xvcVar.k);
                            kf1Var.k(z58Var);
                            xvcVar.b(kf1Var, z2, rect2, iArr2);
                            v63Var = new v63(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / xvcVar.h, 0, 0, rect2.left / xvcVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / xvcVar.g, rect2.height() / xvcVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = xvcVar.c;
                        if (j2 == j) {
                            long j6 = xvcVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (v63Var == null) {
                            mh9Var = cu5.u(v63Var);
                        } else {
                            au5 au5Var = cu5.b;
                            mh9Var = mh9.e;
                        }
                        y63Var = new y63(xvcVar.b, j3, mh9Var);
                    }
                }
            } else {
                ood.f("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (xvcVar.f != null) {
            }
            v63Var = null;
            j2 = xvcVar.c;
            if (j2 == j) {
            }
            if (v63Var == null) {
            }
            y63Var = new y63(xvcVar.b, j3, mh9Var);
        }
        uv2Var.accept(y63Var);
    }

    @Override // fnb
    public final int r() {
        return 2;
    }

    @Override // fnb
    public final void reset() {
    }
}
