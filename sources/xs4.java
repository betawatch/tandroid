// default package

import android.os.Bundle;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xs4 implements g93 {
    public ArrayList a;

    public xs4(byte b) {
        switch (b) {
            case 2:
                this.a = new ArrayList();
                break;
            case 3:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    @Override // g93
    public final long a(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((h93) arrayList.get(0)).b) {
            return ((h93) arrayList.get(0)).b;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((h93) arrayList.get(i)).b;
            if (j < j2) {
                long j3 = ((h93) arrayList.get(i - 1)).d;
                return (j3 == -9223372036854775807L || j3 <= j || j3 >= j2) ? j2 : j3;
            }
        }
        long j4 = ((h93) hxg.c(arrayList)).d;
        if (j4 == -9223372036854775807L || j >= j4) {
            return Long.MIN_VALUE;
        }
        return j4;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // g93
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(h93 h93Var, long j) {
        boolean z;
        int size;
        ArrayList arrayList = this.a;
        long j2 = h93Var.b;
        v2h.f(j2 != -9223372036854775807L);
        if (j2 <= j) {
            long j3 = h93Var.d;
            if (j3 == -9223372036854775807L || j < j3) {
                z = true;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (j2 >= ((h93) arrayList.get(size)).b) {
                        arrayList.add(size + 1, h93Var);
                        return z;
                    }
                    if (((h93) arrayList.get(size)).b <= j) {
                        z = false;
                    }
                }
                arrayList.add(0, h93Var);
                return z;
            }
        }
        z = false;
        while (size >= 0) {
        }
        arrayList.add(0, h93Var);
        return z;
    }

    @Override // g93
    public final r06 c(long j) {
        int h = h(j);
        if (h == 0) {
            uv4 uv4Var = r06.b;
            return up9.e;
        }
        h93 h93Var = (h93) this.a.get(h - 1);
        long j2 = h93Var.d;
        if (j2 == -9223372036854775807L || j < j2) {
            return h93Var.a;
        }
        uv4 uv4Var2 = r06.b;
        return up9.e;
    }

    @Override // g93
    public final void clear() {
        this.a.clear();
    }

    @Override // g93
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty() || j < ((h93) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((h93) arrayList.get(i)).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                h93 h93Var = (h93) arrayList.get(i - 1);
                long j3 = h93Var.d;
                return (j3 == -9223372036854775807L || j3 > j) ? h93Var.b : j3;
            }
        }
        h93 h93Var2 = (h93) hxg.c(arrayList);
        long j4 = h93Var2.d;
        return (j4 == -9223372036854775807L || j < j4) ? h93Var2.b : j4;
    }

    @Override // g93
    public final void e(long j) {
        ArrayList arrayList = this.a;
        int h = h(j);
        if (h == 0) {
            return;
        }
        long j2 = ((h93) arrayList.get(h - 1)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            h--;
        }
        arrayList.subList(0, h).clear();
    }

    public final void f(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            if (str == null) {
                no6.j("category must not be null");
                return;
            }
            ArrayList arrayList2 = this.a;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.a = arrayList2;
            }
            if (!arrayList2.contains(str)) {
                this.a.add(str);
            }
        }
    }

    public final r87 g() {
        if (this.a == null) {
            return r87.c;
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("controlCategories", this.a);
        return new r87(bundle, this.a);
    }

    public final int h(long j) {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            if (j < ((h93) arrayList.get(i)).b) {
                return i;
            }
        }
        return arrayList.size();
    }

    public final synchronized List i() {
        return DesugarCollections.unmodifiableList(new ArrayList(this.a));
    }

    public xs4(ArrayList arrayList) {
        this.a = arrayList;
    }
}
