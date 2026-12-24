// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class xsa extends ai9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final /* synthetic */ kua f;

    public xsa(kua kuaVar, Context context) {
        this.f = kuaVar;
        this.c = context;
        E(false);
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    public final void E(boolean z) {
        kua kuaVar = this.f;
        long j = kuaVar.Z0;
        e eVar = kuaVar.h1;
        if (eVar != null) {
            if (qi3.y(j)) {
                TLRPC.Chat M0 = pk7.u1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !bf2.V(M0)) {
                    return;
                }
            } else if (pk7.u1(eVar.getCurrentAccount()).Z1(Long.valueOf(j)) == null) {
                return;
            }
            qj7 L0 = pk7.u1(eVar.getCurrentAccount()).L0(j);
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
            if (!arrayList.isEmpty() && !znc.h(eVar.getCurrentAccount()).p()) {
                i = L0.c;
            }
            this.e = i;
            if (z) {
                f();
            }
        }
    }

    @Override // gi9
    public final int b() {
        return this.d.size();
    }

    @Override // gi9
    public final int d(int i) {
        return (this.e <= 0 || i != this.d.size() + (-1)) ? 17 : 18;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        d69 d69Var;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 == 17) {
            if (!(view instanceof d69)) {
                return;
            } else {
                d69Var = (d69) view;
            }
        } else if (i2 != 18) {
            d69Var = null;
        } else if (!(view instanceof ita)) {
            return;
        } else {
            d69Var = ((ita) view).b;
        }
        d69 d69Var2 = d69Var;
        if (d69Var2 != null) {
            ArrayList arrayList = this.d;
            d69Var2.x(arrayList.get(i), null, null, null, false, false);
            d69Var2.M = i != arrayList.size() - 1;
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        kua kuaVar = this.f;
        if (i == 18) {
            e eVar = kuaVar.h1;
            view = new ita(eVar == null ? znc.t0 : eVar.getCurrentAccount(), this.c, kuaVar.Z0 > 0, kuaVar.r1, new jha(this, (byte) 8));
        } else {
            d69 d69Var = new d69(this.c, kuaVar.r1);
            d69Var.F0 = true;
            view = d69Var;
        }
        view.setLayoutParams(new oi9(-1, -2));
        return new lh9(view);
    }
}
