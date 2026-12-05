// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class yuc implements bmb {
    public static final o63 e;
    public final l48 a = new l48();
    public final l48 b = new l48();
    public final xuc c;
    public Inflater d;

    static {
        ps5 ps5Var = rs5.b;
        e = new o63(-9223372036854775807L, -9223372036854775807L, yf9.e);
    }

    public yuc(List list) {
        int i;
        xuc xucVar = new xuc();
        this.c = xucVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = wjc.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                xucVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = xucVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        qnd.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    qnd.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        xucVar.g = Integer.parseInt(split2[0]);
                        xucVar.h = Integer.parseInt(split2[1]);
                        xucVar.d = true;
                    } catch (RuntimeException e3) {
                        qnd.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override // bmb
    public final /* synthetic */ rlb l(int i, int i2, byte[] bArr) {
        return io9.c(this, bArr, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x00b7. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0276  */
    @Override // bmb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(byte[] bArr, int i, int i2, amb ambVar, kv2 kv2Var) {
        o63 o63Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        l63 l63Var;
        long j2;
        long j3;
        yf9 yf9Var;
        Rect rect;
        l48 l48Var = this.a;
        l48Var.L(i + i2, bArr);
        l48Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        l48 l48Var2 = this.b;
        if (wjc.R(l48Var, l48Var2, inflater)) {
            l48Var.L(l48Var2.c, l48Var2.a);
        }
        xuc xucVar = this.c;
        long j4 = -9223372036854775807L;
        xucVar.b = -9223372036854775807L;
        xucVar.c = -9223372036854775807L;
        boolean z4 = false;
        xucVar.e = false;
        xucVar.i = null;
        xucVar.j = -1;
        xucVar.k = -1;
        int a = l48Var.a();
        if (a < 2 || l48Var.H() != a) {
            o63Var = e;
        } else {
            if (xucVar.f == null) {
                qnd.f("VobsubParser", "Skipping SPU (no palette)");
            } else if (xucVar.d) {
                int i3 = l48Var.b - 2;
                l48Var.N(l48Var.H() + i3);
                while (true) {
                    if (l48Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = l48Var.b;
                        int H = l48Var.H() * 10000;
                        int H2 = l48Var.H() + i3;
                        z = (H2 == i4 || H2 >= l48Var.c) ? z4 : true;
                        int i5 = z ? H2 : l48Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (l48Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = xucVar.a;
                            boolean z6 = z4;
                            int A = l48Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        xucVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        xucVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (l48Var.a() >= 2) {
                                            int A2 = l48Var.A();
                                            int A3 = l48Var.A();
                                            iArr[3] = xuc.a(xucVar.f, A2 >> 4);
                                            iArr[2] = xuc.a(xucVar.f, A2 & 15);
                                            iArr[1] = xuc.a(xucVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = xuc.a(xucVar.f, A3 & 15);
                                            xucVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            qnd.f("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (l48Var.a() >= 2) {
                                            if (!xucVar.e) {
                                                qnd.f("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = l48Var.A();
                                                int A5 = l48Var.A();
                                                iArr[3] = xuc.c(iArr[3], A4 >> 4);
                                                iArr[2] = xuc.c(iArr[2], A4 & 15);
                                                iArr[1] = xuc.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = xuc.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            qnd.f("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (l48Var.a() >= 6) {
                                            int A6 = l48Var.A();
                                            int A7 = l48Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | l48Var.A();
                                            int A9 = l48Var.A();
                                            int A10 = l48Var.A();
                                            xucVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | l48Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            qnd.f("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (l48Var.a() >= 4) {
                                            xucVar.j = l48Var.H();
                                            xucVar.k = l48Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            qnd.f("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        a10.p(A, "Unrecognized command: ", "VobsubParser");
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
                            l48Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (xucVar.f != null || !xucVar.d || !xucVar.e || (rect = xucVar.i) == null || xucVar.j == -1 || xucVar.k == -1 || rect.width() < 2 || xucVar.i.height() < 2) {
                            l63Var = null;
                        } else {
                            Rect rect2 = xucVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            af1 af1Var = new af1();
                            l48Var.N(xucVar.j);
                            af1Var.k(l48Var);
                            xucVar.b(af1Var, true, rect2, iArr2);
                            l48Var.N(xucVar.k);
                            af1Var.k(l48Var);
                            xucVar.b(af1Var, z2, rect2, iArr2);
                            l63Var = new l63(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / xucVar.h, 0, 0, rect2.left / xucVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / xucVar.g, rect2.height() / xucVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = xucVar.c;
                        if (j2 == j) {
                            long j6 = xucVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (l63Var == null) {
                            yf9Var = rs5.u(l63Var);
                        } else {
                            ps5 ps5Var = rs5.b;
                            yf9Var = yf9.e;
                        }
                        o63Var = new o63(xucVar.b, j3, yf9Var);
                    }
                }
            } else {
                qnd.f("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (xucVar.f != null) {
            }
            l63Var = null;
            j2 = xucVar.c;
            if (j2 == j) {
            }
            if (l63Var == null) {
            }
            o63Var = new o63(xucVar.b, j3, yf9Var);
        }
        kv2Var.accept(o63Var);
    }

    @Override // bmb
    public final int p() {
        return 2;
    }

    @Override // bmb
    public final void reset() {
    }
}
