// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vpa extends gf9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final /* synthetic */ kra f;

    public vpa(kra kraVar, Context context) {
        this.f = kraVar;
        this.c = context;
        E(false);
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    public final void E(boolean z) {
        kra kraVar = this.f;
        long j = kraVar.m1;
        e eVar = kraVar.y1;
        if (eVar != null) {
            if (gi3.y(j)) {
                TLRPC.Chat M0 = xi7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !we2.V(M0)) {
                    return;
                }
            } else if (xi7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)) == null) {
                return;
            }
            zh7 L0 = xi7.s1(eVar.getCurrentAccount()).L0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (L0 != null) {
                ArrayList arrayList2 = L0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && we2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !njc.h(eVar.getCurrentAccount()).p()) {
                i = L0.c;
            }
            this.e = i;
            if (z) {
                f();
            }
        }
    }

    @Override // mf9
    public final int b() {
        return this.d.size();
    }

    @Override // mf9
    public final int d(int i) {
        return (this.e <= 0 || i != this.d.size() + (-1)) ? 17 : 18;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        m39 m39Var;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 == 17) {
            if (!(view instanceof m39)) {
                return;
            } else {
                m39Var = (m39) view;
            }
        } else if (i2 != 18) {
            m39Var = null;
        } else if (!(view instanceof hqa)) {
            return;
        } else {
            m39Var = ((hqa) view).b;
        }
        m39 m39Var2 = m39Var;
        if (m39Var2 != null) {
            ArrayList arrayList = this.d;
            m39Var2.x(arrayList.get(i), null, null, null, false, false);
            m39Var2.M = i != arrayList.size() - 1;
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        kra kraVar = this.f;
        if (i == 18) {
            e eVar = kraVar.y1;
            view = new hqa(eVar == null ? njc.t0 : eVar.getCurrentAccount(), this.c, kraVar.m1 > 0, kraVar.I1, new jea(this, (byte) 8));
        } else {
            m39 m39Var = new m39(this.c, kraVar.I1);
            m39Var.F0 = true;
            view = m39Var;
        }
        view.setLayoutParams(new uf9(-1, -2));
        return new re9(view);
    }
}
