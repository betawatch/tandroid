// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x25 implements qb4, l45, lj0 {
    public final /* synthetic */ s35 a;

    public /* synthetic */ x25(s35 s35Var) {
        this.a = s35Var;
    }

    @Override // lj0
    public final void b(qj0 qj0Var, List list) {
        int i;
        s35 s35Var = this.a;
        ArrayList arrayList = s35Var.c2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            ux8 ux8Var = (ux8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    k25 k25Var = (k25) obj;
                    if (k25Var.h() != null && k25Var.h().equals(ux8Var.c)) {
                        k25Var.h = ux8Var;
                        if (k25Var.f() > j) {
                            j = k25Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((k25) obj2).g = j;
        }
        bm.f3(new ll4(s35Var, (byte) 21));
    }

    @Override // l45
    public final int h() {
        return gyb.u0(gyb.V5, this.a.H0);
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        eva evaVar = this.a.r2;
        if (evaVar != null) {
            evaVar.setTitlesAlpha(f);
        }
    }

    @Override // qb4
    public final void E(float f, int i) {
    }
}
