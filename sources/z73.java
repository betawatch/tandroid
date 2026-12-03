// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class z73 implements bj4 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final x23 i;
    public final ww6 j;
    public final d19 k;
    public final List l;
    public final ks5 m;

    public z73(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, d19 d19Var, x23 x23Var, ww6 ww6Var, ArrayList arrayList, List list) {
        ks5 q;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.k = d19Var;
        this.i = x23Var;
        this.j = ww6Var;
        this.l = arrayList;
        if (list == null) {
            is5 is5Var = ks5.b;
            q = te9.e;
        } else {
            q = ks5.q(list);
        }
        this.m = q;
        if (list == null || list.isEmpty()) {
            return;
        }
        Uri uri = ((yf6) xwe.b(list)).a;
    }

    @Override // bj4
    public final Object a(List list) {
        int i;
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new oib(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= this.l.size()) {
                break;
            }
            oib oibVar = (oib) linkedList.peek();
            oibVar.getClass();
            if (oibVar.a != i2) {
                long c = c(i2);
                if (c != -9223372036854775807L) {
                    j2 += c;
                }
            } else {
                vb8 b = b(i2);
                List list2 = b.c;
                oib oibVar2 = (oib) linkedList.poll();
                oibVar2.getClass();
                int i3 = oibVar2.a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i4 = oibVar2.b;
                    fa faVar = (fa) list2.get(i4);
                    List list3 = faVar.c;
                    ArrayList arrayList3 = new ArrayList();
                    while (true) {
                        arrayList3.add((fh9) list3.get(oibVar2.c));
                        oibVar2 = (oib) linkedList.poll();
                        oibVar2.getClass();
                        i = oibVar2.a;
                        j = j2;
                        if (i != i3 || oibVar2.b != i4) {
                            break;
                        }
                        j2 = j;
                    }
                    arrayList2.add(new fa(faVar.a, faVar.b, arrayList3, faVar.d, faVar.e, faVar.f));
                    if (i != i3) {
                        break;
                    }
                    j2 = j;
                }
                linkedList.addFirst(oibVar2);
                arrayList.add(new vb8(b.a, b.b - j, arrayList2, b.d));
                j2 = j;
            }
            i2++;
        }
        long j3 = j2;
        long j4 = this.b;
        return new z73(this.a, j4 != -9223372036854775807L ? j4 - j3 : -9223372036854775807L, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.i, this.j, arrayList, this.m);
    }

    public final vb8 b(int i) {
        return (vb8) this.l.get(i);
    }

    public final long c(int i) {
        long j;
        long j2;
        List list = this.l;
        if (i == list.size() - 1) {
            j = this.b;
            if (j == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j2 = ((vb8) list.get(i)).b;
        } else {
            j = ((vb8) list.get(i + 1)).b;
            j2 = ((vb8) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return hic.T(c(i));
    }
}
