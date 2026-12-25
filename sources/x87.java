// default package

import android.os.Bundle;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class x87 implements o93 {
    public ArrayList a;

    public x87(byte b) {
        switch (b) {
            case 2:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    @Override // o93
    public final long a(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((p93) arrayList.get(0)).b) {
            return ((p93) arrayList.get(0)).b;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((p93) arrayList.get(i)).b;
            if (j < j2) {
                long j3 = ((p93) arrayList.get(i - 1)).d;
                return (j3 == -9223372036854775807L || j3 <= j || j3 >= j2) ? j2 : j3;
            }
        }
        long j4 = ((p93) sdf.c(arrayList)).d;
        if (j4 == -9223372036854775807L || j >= j4) {
            return Long.MIN_VALUE;
        }
        return j4;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // o93
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(p93 p93Var, long j) {
        boolean z;
        int size;
        ArrayList arrayList = this.a;
        long j2 = p93Var.b;
        tjf.f(j2 != -9223372036854775807L);
        if (j2 <= j) {
            long j3 = p93Var.d;
            if (j3 == -9223372036854775807L || j < j3) {
                z = true;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (j2 >= ((p93) arrayList.get(size)).b) {
                        arrayList.add(size + 1, p93Var);
                        return z;
                    }
                    if (((p93) arrayList.get(size)).b <= j) {
                        z = false;
                    }
                }
                arrayList.add(0, p93Var);
                return z;
            }
        }
        z = false;
        while (size >= 0) {
        }
        arrayList.add(0, p93Var);
        return z;
    }

    @Override // o93
    public final x06 c(long j) {
        int h = h(j);
        if (h == 0) {
            zv4 zv4Var = x06.b;
            return zp9.e;
        }
        p93 p93Var = (p93) this.a.get(h - 1);
        long j2 = p93Var.d;
        if (j2 == -9223372036854775807L || j < j2) {
            return p93Var.a;
        }
        zv4 zv4Var2 = x06.b;
        return zp9.e;
    }

    @Override // o93
    public final void clear() {
        this.a.clear();
    }

    @Override // o93
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty() || j < ((p93) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((p93) arrayList.get(i)).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                p93 p93Var = (p93) arrayList.get(i - 1);
                long j3 = p93Var.d;
                return (j3 == -9223372036854775807L || j3 > j) ? p93Var.b : j3;
            }
        }
        p93 p93Var2 = (p93) sdf.c(arrayList);
        long j4 = p93Var2.d;
        return (j4 == -9223372036854775807L || j < j4) ? p93Var2.b : j4;
    }

    @Override // o93
    public final void e(long j) {
        ArrayList arrayList = this.a;
        int h = h(j);
        if (h == 0) {
            return;
        }
        long j2 = ((p93) arrayList.get(h - 1)).d;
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
                to6.k("category must not be null");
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

    public final y87 g() {
        if (this.a == null) {
            return y87.c;
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("controlCategories", this.a);
        return new y87(bundle, this.a);
    }

    public final int h(long j) {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            if (j < ((p93) arrayList.get(i)).b) {
                return i;
            }
        }
        return arrayList.size();
    }

    public final synchronized List i() {
        return DesugarCollections.unmodifiableList(new ArrayList(this.a));
    }

    public x87(ArrayList arrayList) {
        this.a = arrayList;
    }
}
