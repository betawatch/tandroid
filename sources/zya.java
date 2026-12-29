// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zya extends h1i {
    public final r88 a = new r88();
    public final pf1 b = new pf1();
    public bre c;

    @Override // h1i
    public final on7 b(qn7 qn7Var, ByteBuffer byteBuffer) {
        mn7 bzaVar;
        long j;
        bre breVar = this.c;
        if (breVar == null || qn7Var.r != breVar.e()) {
            bre breVar2 = new bre(qn7Var.e);
            this.c = breVar2;
            breVar2.a(qn7Var.e - qn7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        r88 r88Var = this.a;
        r88Var.L(limit, array);
        pf1 pf1Var = this.b;
        pf1Var.j(limit, array);
        pf1Var.n(39);
        long f = (pf1Var.f(1) << 32) | pf1Var.f(32);
        pf1Var.n(20);
        int f2 = pf1Var.f(12);
        int f3 = pf1Var.f(8);
        r88Var.O(14);
        if (f3 == 0) {
            bzaVar = new bza();
        } else if (f3 == 255) {
            long C = r88Var.C();
            int i = f2 - 4;
            r88Var.k(0, i, new byte[i]);
            bzaVar = new yx8(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = r88Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                r88Var.C();
                boolean z = (r88Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = r88Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        r88Var.C();
                    } else {
                        int A3 = r88Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            r88Var.A();
                            r88Var.C();
                            arrayList3.add(new jbi((byte) 27));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        r88Var.A();
                        r88Var.C();
                    }
                    r88Var.H();
                    r88Var.A();
                    r88Var.A();
                }
                arrayList.add(new xa8(arrayList2));
            }
            bzaVar = new cza(arrayList);
        } else if (f3 == 5) {
            bre breVar3 = this.c;
            r88Var.C();
            boolean z4 = (r88Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = r88Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : yx8.d(f, r88Var);
                if (!z5) {
                    int A5 = r88Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        r88Var.A();
                        breVar3.b(!z7 ? yx8.d(f, r88Var) : -9223372036854775807L);
                        arrayList4.add(new d8i((byte) 27));
                    }
                    list = arrayList4;
                }
                if (z6) {
                    r88Var.A();
                    r88Var.C();
                }
                r88Var.H();
                r88Var.A();
                r88Var.A();
                j = d;
            }
            bzaVar = new aza(j, breVar3.b(j), list);
        } else if (f3 != 6) {
            bzaVar = null;
        } else {
            bre breVar4 = this.c;
            long d2 = yx8.d(f, r88Var);
            bzaVar = new yx8(d2, breVar4.b(d2), (byte) 1);
        }
        return bzaVar == null ? new on7(new mn7[0]) : new on7(bzaVar);
    }
}
