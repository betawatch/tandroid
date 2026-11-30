// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xsa extends q3f {
    public final i18 a = new i18();
    public final ae1 b = new ae1();
    public rwb c;

    @Override // q3f
    public final fi7 b(hi7 hi7Var, ByteBuffer byteBuffer) {
        di7 zsaVar;
        long j;
        rwb rwbVar = this.c;
        if (rwbVar == null || hi7Var.r != rwbVar.e()) {
            rwb rwbVar2 = new rwb(hi7Var.e);
            this.c = rwbVar2;
            rwbVar2.a(hi7Var.e - hi7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        i18 i18Var = this.a;
        i18Var.L(limit, array);
        ae1 ae1Var = this.b;
        ae1Var.j(limit, array);
        ae1Var.n(39);
        long f = (ae1Var.f(1) << 32) | ae1Var.f(32);
        ae1Var.n(20);
        int f2 = ae1Var.f(12);
        int f3 = ae1Var.f(8);
        i18Var.O(14);
        if (f3 == 0) {
            zsaVar = new zsa();
        } else if (f3 == 255) {
            long C = i18Var.C();
            int i = f2 - 4;
            i18Var.k(0, i, new byte[i]);
            zsaVar = new kr8(C, f, (byte) 0);
        } else if (f3 == 4) {
            int A = i18Var.A();
            ArrayList arrayList = new ArrayList(A);
            for (int i2 = 0; i2 < A; i2++) {
                i18Var.C();
                boolean z = (i18Var.A() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int A2 = i18Var.A();
                    boolean z2 = (A2 & 64) != 0;
                    boolean z3 = (A2 & 32) != 0;
                    if (z2) {
                        i18Var.C();
                    } else {
                        int A3 = i18Var.A();
                        ArrayList arrayList3 = new ArrayList(A3);
                        for (int i3 = 0; i3 < A3; i3++) {
                            i18Var.A();
                            i18Var.C();
                            arrayList3.add(new o8f((byte) 26));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        i18Var.A();
                        i18Var.C();
                    }
                    i18Var.H();
                    i18Var.A();
                    i18Var.A();
                }
                arrayList.add(new eb9(arrayList2));
            }
            zsaVar = new ata(arrayList);
        } else if (f3 == 5) {
            rwb rwbVar3 = this.c;
            i18Var.C();
            boolean z4 = (i18Var.A() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int A4 = i18Var.A();
                boolean z5 = (A4 & 64) != 0;
                boolean z6 = (A4 & 32) != 0;
                boolean z7 = (A4 & 16) != 0;
                long d = (!z5 || z7) ? -9223372036854775807L : kr8.d(f, i18Var);
                if (!z5) {
                    int A5 = i18Var.A();
                    ArrayList arrayList4 = new ArrayList(A5);
                    for (int i4 = 0; i4 < A5; i4++) {
                        i18Var.A();
                        rwbVar3.b(!z7 ? kr8.d(f, i18Var) : -9223372036854775807L);
                        arrayList4.add(new jfe());
                    }
                    list = arrayList4;
                }
                if (z6) {
                    i18Var.A();
                    i18Var.C();
                }
                i18Var.H();
                i18Var.A();
                i18Var.A();
                j = d;
            }
            zsaVar = new ysa(j, rwbVar3.b(j), list);
        } else if (f3 != 6) {
            zsaVar = null;
        } else {
            rwb rwbVar4 = this.c;
            long d2 = kr8.d(f, i18Var);
            zsaVar = new kr8(d2, rwbVar4.b(d2), (byte) 1);
        }
        return zsaVar == null ? new fi7(new di7[0]) : new fi7(zsaVar);
    }
}
