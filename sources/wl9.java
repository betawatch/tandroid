// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class wl9 implements e73 {
    public final ArrayList a;

    public wl9(byte b) {
        switch (b) {
            case 1:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    @Override // e73
    public final long a(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((f73) arrayList.get(0)).b) {
            return ((f73) arrayList.get(0)).b;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((f73) arrayList.get(i)).b;
            if (j < j2) {
                long j3 = ((f73) arrayList.get(i - 1)).d;
                return (j3 == -9223372036854775807L || j3 <= j || j3 >= j2) ? j2 : j3;
            }
        }
        long j4 = ((f73) t4f.b(arrayList)).d;
        if (j4 == -9223372036854775807L || j >= j4) {
            return Long.MIN_VALUE;
        }
        return j4;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // e73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(f73 f73Var, long j) {
        boolean z;
        int size;
        long j2 = f73Var.b;
        vaf.f(j2 != -9223372036854775807L);
        if (j2 <= j) {
            long j3 = f73Var.d;
            if (j3 == -9223372036854775807L || j < j3) {
                z = true;
                ArrayList arrayList = this.a;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (j2 >= ((f73) arrayList.get(size)).b) {
                        arrayList.add(size + 1, f73Var);
                        return z;
                    }
                    if (((f73) arrayList.get(size)).b <= j) {
                        z = false;
                    }
                }
                arrayList.add(0, f73Var);
                return z;
            }
        }
        z = false;
        ArrayList arrayList2 = this.a;
        while (size >= 0) {
        }
        arrayList2.add(0, f73Var);
        return z;
    }

    @Override // e73
    public final lv5 c(long j) {
        int f = f(j);
        if (f == 0) {
            jv5 jv5Var = lv5.b;
            return gk9.e;
        }
        f73 f73Var = (f73) this.a.get(f - 1);
        long j2 = f73Var.d;
        if (j2 == -9223372036854775807L || j < j2) {
            return f73Var.a;
        }
        jv5 jv5Var2 = lv5.b;
        return gk9.e;
    }

    @Override // e73
    public final void clear() {
        this.a.clear();
    }

    @Override // e73
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty() || j < ((f73) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((f73) arrayList.get(i)).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                f73 f73Var = (f73) arrayList.get(i - 1);
                long j3 = f73Var.d;
                return (j3 == -9223372036854775807L || j3 > j) ? f73Var.b : j3;
            }
        }
        f73 f73Var2 = (f73) t4f.b(arrayList);
        long j4 = f73Var2.d;
        return (j4 == -9223372036854775807L || j < j4) ? f73Var2.b : j4;
    }

    @Override // e73
    public final void e(long j) {
        int f = f(j);
        if (f == 0) {
            return;
        }
        ArrayList arrayList = this.a;
        long j2 = ((f73) arrayList.get(f - 1)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            f--;
        }
        arrayList.subList(0, f).clear();
    }

    public final int f(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return arrayList.size();
            }
            if (j < ((f73) arrayList.get(i)).b) {
                return i;
            }
            i++;
        }
    }

    public final synchronized List g() {
        return DesugarCollections.unmodifiableList(new ArrayList(this.a));
    }

    public wl9(ArrayList arrayList) {
        this.a = arrayList;
    }
}
