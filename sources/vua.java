// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class vua extends t5f {
    public final d38 a = new d38();
    public final ze1 b = new ze1();
    public syb c;

    @Override // t5f
    public final ak7 b(ck7 ck7Var, ByteBuffer byteBuffer) {
        yj7 xuaVar;
        long j;
        syb sybVar = this.c;
        if (sybVar == null || ck7Var.r != sybVar.e()) {
            syb sybVar2 = new syb(ck7Var.e);
            this.c = sybVar2;
            sybVar2.a(ck7Var.e - ck7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        d38 d38Var = this.a;
        d38Var.L(limit, array);
        ze1 ze1Var = this.b;
        ze1Var.j(limit, array);
        ze1Var.n(39);
        long f = (ze1Var.f(1) << 32) | ze1Var.f(32);
        ze1Var.n(20);
        int f2 = ze1Var.f(12);
        int f3 = ze1Var.f(8);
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
                            arrayList3.add(new raf((byte) 26));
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
                arrayList.add(new ef1(arrayList2));
            }
            xuaVar = new yua(arrayList);
        } else if (f3 == 5) {
            syb sybVar3 = this.c;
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
                        sybVar3.b(!z7 ? et8.d(f, d38Var) : -9223372036854775807L);
                        arrayList4.add(new lhe());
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
            xuaVar = new wua(j, sybVar3.b(j), list);
        } else if (f3 != 6) {
            xuaVar = null;
        } else {
            syb sybVar4 = this.c;
            long d2 = et8.d(f, d38Var);
            xuaVar = new et8(d2, sybVar4.b(d2), (byte) 1);
        }
        return xuaVar == null ? new ak7(new yj7[0]) : new ak7(xuaVar);
    }
}
