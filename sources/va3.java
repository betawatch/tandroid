// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class va3 implements so4 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final q53 i;
    public final q57 j;
    public final hc9 k;
    public final List l;
    public final r06 m;

    public va3(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, hc9 hc9Var, q53 q53Var, q57 q57Var, ArrayList arrayList, List list) {
        r06 q;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.k = hc9Var;
        this.i = q53Var;
        this.j = q57Var;
        this.l = arrayList;
        if (list == null) {
            uv4 uv4Var = r06.b;
            q = up9.e;
        } else {
            q = r06.q(list);
        }
        this.m = q;
        if (list == null || list.isEmpty()) {
            return;
        }
        Uri uri = ((wo6) hxg.c(list)).a;
    }

    @Override // so4
    public final Object a(List list) {
        int i;
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new nvb(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= this.l.size()) {
                break;
            }
            nvb nvbVar = (nvb) linkedList.peek();
            nvbVar.getClass();
            if (nvbVar.a != i2) {
                long c = c(i2);
                if (c != -9223372036854775807L) {
                    j2 += c;
                }
            } else {
                mm8 b = b(i2);
                List list2 = b.c;
                nvb nvbVar2 = (nvb) linkedList.poll();
                nvbVar2.getClass();
                int i3 = nvbVar2.a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i4 = nvbVar2.b;
                    ia iaVar = (ia) list2.get(i4);
                    List list3 = iaVar.c;
                    ArrayList arrayList3 = new ArrayList();
                    while (true) {
                        arrayList3.add((hs9) list3.get(nvbVar2.c));
                        nvbVar2 = (nvb) linkedList.poll();
                        nvbVar2.getClass();
                        i = nvbVar2.a;
                        j = j2;
                        if (i != i3 || nvbVar2.b != i4) {
                            break;
                        }
                        j2 = j;
                    }
                    arrayList2.add(new ia(iaVar.a, iaVar.b, arrayList3, iaVar.d, iaVar.e, iaVar.f));
                    if (i != i3) {
                        break;
                    }
                    j2 = j;
                }
                linkedList.addFirst(nvbVar2);
                arrayList.add(new mm8(b.a, b.b - j, arrayList2, b.d));
                j2 = j;
            }
            i2++;
        }
        long j3 = j2;
        long j4 = this.b;
        return new va3(this.a, j4 != -9223372036854775807L ? j4 - j3 : -9223372036854775807L, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.i, this.j, arrayList, this.m);
    }

    public final mm8 b(int i) {
        return (mm8) this.l.get(i);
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
            j2 = ((mm8) list.get(i)).b;
        } else {
            j = ((mm8) list.get(i + 1)).b;
            j2 = ((mm8) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return ufe.X(c(i));
    }
}
