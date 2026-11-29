// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy4 implements v94, l05, cj0 {
    public final /* synthetic */ rz4 a;

    public /* synthetic */ vy4(rz4 rz4Var) {
        this.a = rz4Var;
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        eoa eoaVar = this.a.u2;
        if (eoaVar != null) {
            eoaVar.setTitlesAlpha(f);
        }
    }

    @Override // cj0
    public final void b(gj0 gj0Var, List list) {
        int i;
        rz4 rz4Var = this.a;
        ArrayList arrayList = rz4Var.g2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            kr8 kr8Var = (kr8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    iy4 iy4Var = (iy4) obj;
                    if (iy4Var.h() != null && iy4Var.h().equals(kr8Var.c)) {
                        iy4Var.h = kr8Var;
                        if (iy4Var.f() > j) {
                            j = iy4Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((iy4) obj2).g = j;
        }
        hm.c3(new qi4(rz4Var, (byte) 19));
    }

    @Override // l05
    public final int i() {
        return brb.v0(brb.b6, this.a.J0);
    }

    @Override // v94
    public final void X(float f, int i) {
    }
}
