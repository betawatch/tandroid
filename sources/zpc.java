// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zpc implements ihb {
    public static final y43 e;
    public final b08 a = new b08();
    public final b08 b = new b08();
    public final ypc c;
    public Inflater d;

    static {
        mp5 mp5Var = op5.b;
        e = new y43(-9223372036854775807L, -9223372036854775807L, rb9.e);
    }

    public zpc(List list) {
        int i;
        ypc ypcVar = new ypc();
        this.c = ypcVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = xec.a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                ypcVar.f = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = ypcVar.f;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        bid.g("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    bid.f("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        ypcVar.g = Integer.parseInt(split2[0]);
                        ypcVar.h = Integer.parseInt(split2[1]);
                        ypcVar.d = true;
                    } catch (RuntimeException e3) {
                        bid.g("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    @Override // ihb
    public final /* synthetic */ ygb j(int i, int i2, byte[] bArr) {
        return ck9.c(this, bArr, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x00b7. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0276  */
    @Override // ihb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(byte[] bArr, int i, int i2, hhb hhbVar, xt2 xt2Var) {
        y43 y43Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        v43 v43Var;
        long j2;
        long j3;
        rb9 rb9Var;
        Rect rect;
        b08 b08Var = this.a;
        b08Var.L(i + i2, bArr);
        b08Var.N(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        b08 b08Var2 = this.b;
        if (xec.R(b08Var, b08Var2, inflater)) {
            b08Var.L(b08Var2.c, b08Var2.a);
        }
        ypc ypcVar = this.c;
        long j4 = -9223372036854775807L;
        ypcVar.b = -9223372036854775807L;
        ypcVar.c = -9223372036854775807L;
        boolean z4 = false;
        ypcVar.e = false;
        ypcVar.i = null;
        ypcVar.j = -1;
        ypcVar.k = -1;
        int a = b08Var.a();
        if (a < 2 || b08Var.H() != a) {
            y43Var = e;
        } else {
            if (ypcVar.f == null) {
                bid.f("VobsubParser", "Skipping SPU (no palette)");
            } else if (ypcVar.d) {
                int i3 = b08Var.b - 2;
                b08Var.N(b08Var.H() + i3);
                while (true) {
                    if (b08Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = b08Var.b;
                        int H = b08Var.H() * 10000;
                        int H2 = b08Var.H() + i3;
                        z = (H2 == i4 || H2 >= b08Var.c) ? z4 : true;
                        int i5 = z ? H2 : b08Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (b08Var.b < i5 && z5) {
                            long j5 = H;
                            int[] iArr = ypcVar.a;
                            boolean z6 = z4;
                            int A = b08Var.A();
                            if (A != 255) {
                                switch (A) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        ypcVar.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        ypcVar.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (b08Var.a() >= 2) {
                                            int A2 = b08Var.A();
                                            int A3 = b08Var.A();
                                            iArr[3] = ypc.a(ypcVar.f, A2 >> 4);
                                            iArr[2] = ypc.a(ypcVar.f, A2 & 15);
                                            iArr[1] = ypc.a(ypcVar.f, A3 >> 4);
                                            iArr[z6 ? 1 : 0] = ypc.a(ypcVar.f, A3 & 15);
                                            ypcVar.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            bid.f("VobsubParser", "Incomplete color command");
                                            break;
                                        }
                                    case 4:
                                        if (b08Var.a() >= 2) {
                                            if (!ypcVar.e) {
                                                bid.f("VobsubParser", "Ignoring alpha command before color command");
                                                break;
                                            } else {
                                                int A4 = b08Var.A();
                                                int A5 = b08Var.A();
                                                iArr[3] = ypc.c(iArr[3], A4 >> 4);
                                                iArr[2] = ypc.c(iArr[2], A4 & 15);
                                                iArr[1] = ypc.c(iArr[1], A5 >> 4);
                                                iArr[z6 ? 1 : 0] = ypc.c(iArr[z6 ? 1 : 0], A5 & 15);
                                                z3 = true;
                                                break;
                                            }
                                        } else {
                                            bid.f("VobsubParser", "Incomplete alpha command");
                                            break;
                                        }
                                    case 5:
                                        if (b08Var.a() >= 6) {
                                            int A6 = b08Var.A();
                                            int A7 = b08Var.A();
                                            int i6 = (A6 << 4) | (A7 >> 4);
                                            int A8 = ((A7 & 15) << 8) | b08Var.A();
                                            int A9 = b08Var.A();
                                            int A10 = b08Var.A();
                                            ypcVar.i = new Rect(i6, (A9 << 4) | (A10 >> 4), A8 + 1, (((A10 & 15) << 8) | b08Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            bid.f("VobsubParser", "Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (b08Var.a() >= 4) {
                                            ypcVar.j = b08Var.H();
                                            ypcVar.k = b08Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            bid.f("VobsubParser", "Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        b00.p(A, "Unrecognized command: ", "VobsubParser");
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
                            b08Var.N(H2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (ypcVar.f != null || !ypcVar.d || !ypcVar.e || (rect = ypcVar.i) == null || ypcVar.j == -1 || ypcVar.k == -1 || rect.width() < 2 || ypcVar.i.height() < 2) {
                            v43Var = null;
                        } else {
                            Rect rect2 = ypcVar.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            be1 be1Var = new be1();
                            b08Var.N(ypcVar.j);
                            be1Var.k(b08Var);
                            ypcVar.b(be1Var, true, rect2, iArr2);
                            b08Var.N(ypcVar.k);
                            be1Var.k(b08Var);
                            ypcVar.b(be1Var, z2, rect2, iArr2);
                            v43Var = new v43(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / ypcVar.h, 0, 0, rect2.left / ypcVar.g, 0, TLObject.FLAG_31, -3.4028235E38f, rect2.width() / ypcVar.g, rect2.height() / ypcVar.h, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                        }
                        j2 = ypcVar.c;
                        if (j2 == j) {
                            long j6 = ypcVar.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (v43Var == null) {
                            rb9Var = op5.u(v43Var);
                        } else {
                            mp5 mp5Var = op5.b;
                            rb9Var = rb9.e;
                        }
                        y43Var = new y43(ypcVar.b, j3, rb9Var);
                    }
                }
            } else {
                bid.f("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (ypcVar.f != null) {
            }
            v43Var = null;
            j2 = ypcVar.c;
            if (j2 == j) {
            }
            if (v43Var == null) {
            }
            y43Var = new y43(ypcVar.b, j3, rb9Var);
        }
        xt2Var.accept(y43Var);
    }

    @Override // ihb
    public final int s() {
        return 2;
    }

    @Override // ihb
    public final void reset() {
    }
}
