// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vya extends maf {
    public final v68 a = new v68();
    public final nf1 b = new nf1();
    public g3c c;

    @Override // maf
    public final nm7 b(pm7 pm7Var, ByteBuffer byteBuffer) {
        lm7 xyaVar;
        long j;
        g3c g3cVar = this.c;
        if (g3cVar == null || pm7Var.r != g3cVar.e()) {
            g3c g3cVar2 = new g3c(pm7Var.e);
            this.c = g3cVar2;
            g3cVar2.a(pm7Var.e - pm7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        v68 v68Var = this.a;
        v68Var.L(limit, array);
        nf1 nf1Var = this.b;
        nf1Var.j(limit, array);
        nf1Var.n(39);
        long f = (nf1Var.f(1) << 32) | nf1Var.f(32);
        nf1Var.n(20);
        int f2 = nf1Var.f(12);
        int f3 = nf1Var.f(8);
        v68Var.O(14);
        if (f3 == 0) {
            xyaVar = new xya();
        } else if (f3 == 255) {
            long C = v68Var.C();
            int i = f2 - 4;
            v68Var.k(0, i, new byte[i]);
            xyaVar = new uw8(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = v68Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                v68Var.C();
                boolean z = (v68Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = v68Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        v68Var.C();
                    } else {
                        int A3 = v68Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            v68Var.A();
                            v68Var.C();
                            arrayList3.add(new cff((byte) 26));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        v68Var.A();
                        v68Var.C();
                    }
                    v68Var.H();
                    v68Var.A();
                    v68Var.A();
                }
                arrayList.add(new c09(arrayList2));
            }
            xyaVar = new yya(arrayList);
        } else if (f3 == 5) {
            g3c g3cVar3 = this.c;
            v68Var.C();
            boolean z4 = (v68Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = v68Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : uw8.d(f, v68Var);
                if (!z5) {
                    int A5 = v68Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        v68Var.A();
                        g3cVar3.b(!z7 ? uw8.d(f, v68Var) : -9223372036854775807L);
                        arrayList4.add(new yle());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    v68Var.A();
                    v68Var.C();
                }
                v68Var.H();
                v68Var.A();
                v68Var.A();
                j = d;
            }
            xyaVar = new wya(j, g3cVar3.b(j), list);
        } else if (f3 != 6) {
            xyaVar = null;
        } else {
            g3c g3cVar4 = this.c;
            long d2 = uw8.d(f, v68Var);
            xyaVar = new uw8(d2, g3cVar4.b(d2), (byte) 1);
        }
        return xyaVar == null ? new nm7(new lm7[0]) : new nm7(xyaVar);
    }
}
