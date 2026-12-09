// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class x87 implements x63 {
    public static final pt2 b = new pt2(new m61(new y41((byte) 14), rq7.b), new m61(new y41((byte) 15), rq7.c));
    public final ArrayList a = new ArrayList();

    @Override // x63
    public final long a(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((y63) arrayList.get(i)).b;
            long j4 = ((y63) arrayList.get(i)).d;
            if (j < j3) {
                j2 = j2 == -9223372036854775807L ? j3 : Math.min(j2, j3);
            } else {
                if (j < j4) {
                    j2 = j2 == -9223372036854775807L ? j4 : Math.min(j2, j4);
                }
                i++;
            }
        }
        if (j2 != -9223372036854775807L) {
            return j2;
        }
        return Long.MIN_VALUE;
    }

    @Override // x63
    public final boolean b(y63 y63Var, long j) {
        long j2 = y63Var.b;
        p5f.f(j2 != -9223372036854775807L);
        p5f.f(y63Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < y63Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((y63) arrayList.get(size)).b) {
                arrayList.add(size + 1, y63Var);
                return z;
            }
        }
        arrayList.add(0, y63Var);
        return z;
    }

    @Override // x63
    public final cu5 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((y63) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    y63 y63Var = (y63) arrayList.get(i);
                    if (j >= y63Var.b && j < y63Var.d) {
                        arrayList2.add(y63Var);
                    }
                    if (j < y63Var.b) {
                        break;
                    }
                }
                mh9 w = cu5.w(b, arrayList2);
                zt5 p = cu5.p();
                for (int i2 = 0; i2 < w.d; i2++) {
                    p.d(((y63) w.get(i2)).a);
                }
                return p.f();
            }
        }
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override // x63
    public final void clear() {
        this.a.clear();
    }

    @Override // x63
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((y63) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long j2 = ((y63) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j3 = ((y63) arrayList.get(i)).b;
            long j4 = ((y63) arrayList.get(i)).d;
            if (j4 > j) {
                if (j3 > j) {
                    break;
                }
                j2 = Math.max(j2, j3);
            } else {
                j2 = Math.max(j2, j4);
            }
        }
        return j2;
    }

    @Override // x63
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((y63) arrayList.get(i)).b;
            if (j > j2 && j > ((y63) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
