// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yra extends i2f {
    public final n08 a = new n08();
    public final ze1 b = new ze1();
    public wvb c;

    @Override // i2f
    public final yh7 b(ai7 ai7Var, ByteBuffer byteBuffer) {
        wh7 asaVar;
        long j;
        wvb wvbVar = this.c;
        if (wvbVar == null || ai7Var.r != wvbVar.e()) {
            wvb wvbVar2 = new wvb(ai7Var.e);
            this.c = wvbVar2;
            wvbVar2.a(ai7Var.e - ai7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        n08 n08Var = this.a;
        n08Var.L(limit, array);
        ze1 ze1Var = this.b;
        ze1Var.j(limit, array);
        ze1Var.n(39);
        long f = (ze1Var.f(1) << 32) | ze1Var.f(32);
        ze1Var.n(20);
        int f2 = ze1Var.f(12);
        int f3 = ze1Var.f(8);
        n08Var.O(14);
        if (f3 == 0) {
            asaVar = new asa();
        } else if (f3 == 255) {
            long C = n08Var.C();
            int i = f2 - 4;
            n08Var.k(0, i, new byte[i]);
            asaVar = new jq8(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = n08Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                n08Var.C();
                boolean z = (n08Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = n08Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        n08Var.C();
                    } else {
                        int A3 = n08Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            n08Var.A();
                            n08Var.C();
                            arrayList3.add(new i7f((byte) 26));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        n08Var.A();
                        n08Var.C();
                    }
                    n08Var.H();
                    n08Var.A();
                    n08Var.A();
                }
                arrayList.add(new ha9(arrayList2));
            }
            asaVar = new bsa(arrayList);
        } else if (f3 == 5) {
            wvb wvbVar3 = this.c;
            n08Var.C();
            boolean z4 = (n08Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = n08Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : jq8.d(f, n08Var);
                if (!z5) {
                    int A5 = n08Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        n08Var.A();
                        wvbVar3.b(!z7 ? jq8.d(f, n08Var) : -9223372036854775807L);
                        arrayList4.add(new dee());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    n08Var.A();
                    n08Var.C();
                }
                n08Var.H();
                n08Var.A();
                n08Var.A();
                j = d;
            }
            asaVar = new zra(j, wvbVar3.b(j), list);
        } else if (f3 != 6) {
            asaVar = null;
        } else {
            wvb wvbVar4 = this.c;
            long d2 = jq8.d(f, n08Var);
            asaVar = new jq8(d2, wvbVar4.b(d2), (byte) 1);
        }
        return asaVar == null ? new yh7(new wh7[0]) : new yh7(asaVar);
    }
}
