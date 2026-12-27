// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wte implements uyb {
    public static final i93 e;
    public final te8 a = new te8();
    public final te8 b = new te8();
    public final vte c;
    public Inflater d;

    static {
        vv4 vv4Var = t06.b;
        e = new i93(-9223372036854775807L, -9223372036854775807L, tq9.e);
    }

    public wte(List list) {
        int i;
        vte vteVar = new vte();
        this.c = vteVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = ghe.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                vteVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = vteVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        rmf.h("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    rmf.g("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        vteVar.g = Integer.parseInt(split2[0]);
                        vteVar.h = Integer.parseInt(split2[1]);
                        vteVar.d = true;
                    } catch (RuntimeException e3) {
                        rmf.h("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override // uyb
    public final /* synthetic */ jyb p(int i, int i2, byte[] bArr) {
        return ayb.d(this, bArr, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x00b7. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0276  */
    @Override // uyb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(byte[] bArr, int i, int i2, tyb tybVar, fy2 fy2Var) {
        i93 i93Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        f93 f93Var;
        long j2;
        long j3;
        tq9 tq9Var;
        Rect rect;
        te8 te8Var = this.a;
        te8Var.L(i + i2, bArr);
        te8Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        te8 te8Var2 = this.b;
        if (ghe.V(te8Var, te8Var2, inflater)) {
            te8Var.L(te8Var2.c, te8Var2.a);
        }
        vte vteVar = this.c;
        long j4 = -9223372036854775807L;
        vteVar.b = -9223372036854775807L;
        vteVar.c = -9223372036854775807L;
        boolean z4 = false;
        vteVar.e = false;
        vteVar.i = null;
        vteVar.j = -1;
        vteVar.k = -1;
        int a = te8Var.a();
        if (a < 2 || te8Var.H() != a) {
            i93Var = e;
        } else {
            if (vteVar.f == null) {
                rmf.g("VobsubParser", "Skipping SPU (no palette)");
            } else if (vteVar.d) {
                int i3 = te8Var.b - 2;
                te8Var.N(te8Var.H() + i3);
                while (true) {
                    if (te8Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = te8Var.b;
                        int H = te8Var.H() * 10000;
                        int H2 = te8Var.H() + i3;
                        z = (H2 == i4 || H2 >= te8Var.c) ? z4 : true;
                        int i5 = z ? H2 : te8Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (te8Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = vteVar.a;
                            boolean z6 = z4;
                            int A = te8Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        vteVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        vteVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (te8Var.a() >= 2) {
                                            int A2 = te8Var.A();
                                            int A3 = te8Var.A();
                                            iArr[3] = vte.a(vteVar.f, A2 >> 4);
                                            iArr[2] = vte.a(vteVar.f, A2 & 15);
                                            iArr[1] = vte.a(vteVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = vte.a(vteVar.f, A3 & 15);
                                            vteVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            rmf.g("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (te8Var.a() >= 2) {
                                            if (!vteVar.e) {
                                                rmf.g("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = te8Var.A();
                                                int A5 = te8Var.A();
                                                iArr[3] = vte.c(iArr[3], A4 >> 4);
                                                iArr[2] = vte.c(iArr[2], A4 & 15);
                                                iArr[1] = vte.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = vte.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            rmf.g("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (te8Var.a() >= 6) {
                                            int A6 = te8Var.A();
                                            int A7 = te8Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | te8Var.A();
                                            int A9 = te8Var.A();
                                            int A10 = te8Var.A();
                                            vteVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | te8Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            rmf.g("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (te8Var.a() >= 4) {
                                            vteVar.j = te8Var.H();
                                            vteVar.k = te8Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            rmf.g("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        g19.q(A, "Unrecognized command: ", "VobsubParser");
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
                            te8Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (vteVar.f != null || !vteVar.d || !vteVar.e || (rect = vteVar.i) == null || vteVar.j == -1 || vteVar.k == -1 || rect.width() < 2 || vteVar.i.height() < 2) {
                            f93Var = null;
                        } else {
                            Rect rect2 = vteVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            xg1 xg1Var = new xg1();
                            te8Var.N(vteVar.j);
                            xg1Var.k(te8Var);
                            vteVar.b(xg1Var, true, rect2, iArr2);
                            te8Var.N(vteVar.k);
                            xg1Var.k(te8Var);
                            vteVar.b(xg1Var, z2, rect2, iArr2);
                            f93Var = new f93(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / vteVar.h, 0, 0, rect2.left / vteVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / vteVar.g, rect2.height() / vteVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = vteVar.c;
                        if (j2 == j) {
                            long j6 = vteVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (f93Var == null) {
                            tq9Var = t06.u(f93Var);
                        } else {
                            vv4 vv4Var = t06.b;
                            tq9Var = tq9.e;
                        }
                        i93Var = new i93(vteVar.b, j3, tq9Var);
                    }
                }
            } else {
                rmf.g("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (vteVar.f != null) {
            }
            f93Var = null;
            j2 = vteVar.c;
            if (j2 == j) {
            }
            if (f93Var == null) {
            }
            i93Var = new i93(vteVar.b, j3, tq9Var);
        }
        fy2Var.accept(i93Var);
    }

    @Override // uyb
    public final int w() {
        return 2;
    }

    @Override // uyb
    public final void reset() {
    }
}
