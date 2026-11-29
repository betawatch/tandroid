// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y12 implements l42 {
    public final /* synthetic */ o22 a;

    public y12(o22 o22Var) {
        this.a = o22Var;
    }

    @Override // l42
    public final void S() {
        this.a.l1(true);
    }

    @Override // l42
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        o22 o22Var = this.a;
        l42 l42Var = o22Var.R1;
        if (l42Var != null) {
            l42Var.k(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        Object obj = o22Var.Z1;
        if (obj instanceof l42) {
            ((l42) obj).k(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        if (obj instanceof j38) {
            j38 j38Var = (j38) obj;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                iaa iaaVar = new iaa();
                iaaVar.c = (String) arrayList.get(i2);
                arrayList4.add(iaaVar);
            }
            j38Var.J1(arrayList4);
        }
    }

    @Override // l42
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
        o22 o22Var = this.a;
        l42 l42Var = o22Var.R1;
        if (l42Var != null) {
            l42Var.m(arrayList, z, i, j);
            return;
        }
        e eVar = o22Var.Z1;
        if (eVar instanceof zv1) {
            ((zv1) eVar).m(arrayList, z, i, j);
        } else if (eVar instanceof j38) {
            ((j38) eVar).J1(arrayList);
        }
    }

    @Override // l42
    public final void y() {
        o22 o22Var = this.a;
        l42 l42Var = o22Var.R1;
        if (l42Var != null) {
            l42Var.y();
            return;
        }
        Object obj = o22Var.Z1;
        if (obj instanceof l42) {
            ((l42) obj).y();
            return;
        }
        if (obj instanceof j38) {
            j38 j38Var = (j38) obj;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                j38Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }
}
