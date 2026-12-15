// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xqa extends zf9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final /* synthetic */ nsa f;

    public xqa(nsa nsaVar, Context context) {
        this.f = nsaVar;
        this.c = context;
        E(false);
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    public final void E(boolean z) {
        nsa nsaVar = this.f;
        long j = nsaVar.m1;
        e eVar = nsaVar.y1;
        if (eVar != null) {
            if (ri3.y(j)) {
                TLRPC.Chat M0 = ij7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !bf2.V(M0)) {
                    return;
                }
            } else if (ij7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)) == null) {
                return;
            }
            ii7 L0 = ij7.s1(eVar.getCurrentAccount()).L0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (L0 != null) {
                ArrayList arrayList2 = L0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && bf2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !wkc.h(eVar.getCurrentAccount()).p()) {
                i = L0.c;
            }
            this.e = i;
            if (z) {
                f();
            }
        }
    }

    @Override // fg9
    public final int b() {
        return this.d.size();
    }

    @Override // fg9
    public final int d(int i) {
        return (this.e <= 0 || i != this.d.size() + (-1)) ? 17 : 18;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        d49 d49Var;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 == 17) {
            if (!(view instanceof d49)) {
                return;
            } else {
                d49Var = (d49) view;
            }
        } else if (i2 != 18) {
            d49Var = null;
        } else if (!(view instanceof kra)) {
            return;
        } else {
            d49Var = ((kra) view).b;
        }
        d49 d49Var2 = d49Var;
        if (d49Var2 != null) {
            ArrayList arrayList = this.d;
            d49Var2.z(arrayList.get(i), null, null, null, false, false);
            d49Var2.M = i != arrayList.size() - 1;
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        nsa nsaVar = this.f;
        if (i == 18) {
            e eVar = nsaVar.y1;
            view = new kra(eVar == null ? wkc.t0 : eVar.getCurrentAccount(), this.c, nsaVar.m1 > 0, nsaVar.I1, new wea(this, (byte) 9));
        } else {
            d49 d49Var = new d49(this.c, nsaVar.I1);
            d49Var.F0 = true;
            view = d49Var;
        }
        view.setLayoutParams(new ng9(-1, -2));
        return new kf9(view);
    }
}
