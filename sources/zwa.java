// default package

import android.os.Bundle;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zwa implements ny4, ks7, sp3 {
    public final /* synthetic */ t0b a;

    public /* synthetic */ zwa(t0b t0bVar) {
        this.a = t0bVar;
    }

    @Override // sp3
    public final boolean I() {
        return false;
    }

    @Override // ks7
    public final void a(String str) {
        this.a.C0(str);
    }

    public final void b(boolean z) {
        t0b t0bVar = this.a;
        if (!z) {
            t0bVar.requestLayout();
        }
        t0bVar.setVisibleHeight(t0bVar.D1);
    }

    @Override // sp3
    public final boolean s(yp3 yp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, h2e h2eVar) {
        t0b t0bVar = this.a;
        SparseArray[] sparseArrayArr = t0bVar.S0;
        e eVar = t0bVar.k1;
        ArrayList arrayList2 = new ArrayList();
        boolean z3 = true;
        int i3 = 1;
        while (true) {
            int i4 = 0;
            if (i3 < 0) {
                break;
            }
            ArrayList arrayList3 = new ArrayList();
            for (int i5 = 0; i5 < sparseArrayArr[i3].size(); i5++) {
                arrayList3.add(Integer.valueOf(sparseArrayArr[i3].keyAt(i5)));
            }
            Collections.sort(arrayList3);
            int size = arrayList3.size();
            while (i4 < size) {
                Object obj = arrayList3.get(i4);
                i4++;
                Integer num = (Integer) obj;
                if (num.intValue() > 0) {
                    arrayList2.add((hh7) sparseArrayArr[i3].get(num.intValue()));
                }
            }
            sparseArrayArr[i3].clear();
            i3--;
        }
        t0bVar.T0 = 0;
        t0bVar.r1(false);
        e0b e0bVar = t0bVar.K;
        if (e0bVar != null) {
            e0bVar.x.clear();
        }
        UndoView undoView = null;
        if (arrayList.size() <= 1 && ((ls7) arrayList.get(0)).a != eVar.getUserConfig().e() && charSequence == null) {
            long j = ((ls7) arrayList.get(0)).a;
            Bundle m = rw2.m("scrollToTopOnResume", true);
            if (cm3.B(j)) {
                m.putInt("enc_id", (int) (j & 4294967295L));
            } else {
                if (cm3.D(j)) {
                    m.putLong("user_id", j);
                } else {
                    m.putLong("chat_id", -j);
                }
                if (!eVar.getMessagesController().C(m, yp3Var, null, null)) {
                    return true;
                }
            }
            eVar.getNotificationCenter().k(q28.s, new Object[0]);
            qx1 qx1Var = new qx1(m);
            ix4.a(qx1Var, (ls7) arrayList.get(0));
            yp3Var.presentFragment(qx1Var, true);
            qx1Var.rc(arrayList2);
            return true;
        }
        t0bVar.O1(true);
        int i6 = 0;
        while (i6 < arrayList.size()) {
            long j2 = ((ls7) arrayList.get(i6)).a;
            if (charSequence != null) {
                eVar.getSendMessagesHelper().q0(voa.b(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            eVar.getSendMessagesHelper().p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
            i6++;
            z3 = z3;
            undoView = undoView;
        }
        boolean z4 = z3;
        UndoView undoView2 = undoView;
        yp3Var.finishFragment();
        UndoView undoView3 = eVar instanceof ProfileActivity ? ((ProfileActivity) eVar).P : undoView2;
        if (undoView3 == null) {
            return z4;
        }
        if (arrayList.size() == z4) {
            undoView3.m(((ls7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
            return z4;
        }
        undoView3.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
        return z4;
    }

    @Override // sp3
    public final boolean w(yp3 yp3Var) {
        return false;
    }
}
