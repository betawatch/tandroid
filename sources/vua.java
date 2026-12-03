// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class vua extends s5f {
    public final d38 a = new d38();
    public final af1 b = new af1();
    public ryb c;

    @Override // s5f
    public final ak7 b(ck7 ck7Var, ByteBuffer byteBuffer) {
        yj7 xuaVar;
        long j;
        ryb rybVar = this.c;
        if (rybVar == null || ck7Var.r != rybVar.e()) {
            ryb rybVar2 = new ryb(ck7Var.e);
            this.c = rybVar2;
            rybVar2.a(ck7Var.e - ck7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        d38 d38Var = this.a;
        d38Var.L(limit, array);
        af1 af1Var = this.b;
        af1Var.j(limit, array);
        af1Var.n(39);
        long f = (af1Var.f(1) << 32) | af1Var.f(32);
        af1Var.n(20);
        int f2 = af1Var.f(12);
        int f3 = af1Var.f(8);
        d38Var.O(14);
        if (f3 == 0) {
            xuaVar = new xua();
        } else if (f3 == 255) {
            long C = d38Var.C();
            int i = f2 - 4;
            d38Var.k(0, i, new byte[i]);
            xuaVar = new et8(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = d38Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                d38Var.C();
                boolean z = (d38Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = d38Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        d38Var.C();
                    } else {
                        int A3 = d38Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            d38Var.A();
                            d38Var.C();
                            arrayList3.add(new qaf((byte) 26));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        d38Var.A();
                        d38Var.C();
                    }
                    d38Var.H();
                    d38Var.A();
                    d38Var.A();
                }
                arrayList.add(new ff1(arrayList2));
            }
            xuaVar = new yua(arrayList);
        } else if (f3 == 5) {
            ryb rybVar3 = this.c;
            d38Var.C();
            boolean z4 = (d38Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = d38Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : et8.d(f, d38Var);
                if (!z5) {
                    int A5 = d38Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        d38Var.A();
                        rybVar3.b(!z7 ? et8.d(f, d38Var) : -9223372036854775807L);
                        arrayList4.add(new khe());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    d38Var.A();
                    d38Var.C();
                }
                d38Var.H();
                d38Var.A();
                d38Var.A();
                j = d;
            }
            xuaVar = new wua(j, rybVar3.b(j), list);
        } else if (f3 != 6) {
            xuaVar = null;
        } else {
            ryb rybVar4 = this.c;
            long d2 = et8.d(f, d38Var);
            xuaVar = new et8(d2, rybVar4.b(d2), (byte) 1);
        }
        return xuaVar == null ? new ak7(new yj7[0]) : new ak7(xuaVar);
    }
}
