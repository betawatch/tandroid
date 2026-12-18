// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class z65 implements df4, y85, xj0 {
    public final /* synthetic */ u75 a;

    public /* synthetic */ z65(u75 u75Var) {
        this.a = u75Var;
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        z2b z2bVar = this.a.u2;
        if (z2bVar != null) {
            z2bVar.setTitlesAlpha(f);
        }
    }

    @Override // xj0
    public final void b(bk0 bk0Var, List list) {
        int i;
        u75 u75Var = this.a;
        ArrayList arrayList = u75Var.f2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            n49 n49Var = (n49) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    m65 m65Var = (m65) obj;
                    if (m65Var.h() != null && m65Var.h().equals(n49Var.c)) {
                        m65Var.h = n49Var;
                        if (m65Var.f() > j) {
                            j = m65Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((m65) obj2).g = j;
        }
        cm.f3(new cp4(u75Var, (byte) 21));
    }

    @Override // y85
    public final int h() {
        return j6c.u0(j6c.V5, this.a.K0);
    }

    @Override // df4
    public final void z0(float f, int i) {
    }
}
