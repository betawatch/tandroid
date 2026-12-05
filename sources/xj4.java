// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xj4 extends sd9 {
    public final /* synthetic */ ek4 c;

    public xj4(ek4 ek4Var) {
        this.c = ek4Var;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override // yd9
    public final int b() {
        ek4 ek4Var = this.c;
        ArrayList arrayList = ek4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!ek4Var.O ? 1 : 0);
    }

    @Override // yd9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        if (ue9Var.f == 0) {
            mh3 mh3Var = (mh3) ue9Var.a;
            ek4 ek4Var = this.c;
            e97 e97Var = (e97) ek4Var.f.get(i);
            mh3Var.P = ek4Var.q0;
            mh3Var.e0(e97.B0(e97Var.k), e97Var, e97Var.k.date, false, false);
            mh3Var.t2 = i != b() - 1;
            mh3Var.getViewTreeObserver().addOnPreDrawListener(new a52(this, mh3Var, e97Var, mh3Var.getMessage() != null && mh3Var.getMessage().f1() == e97Var.f1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [q95] */
    /* JADX WARN: Type inference failed for: r4v4, types: [vn4] */
    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        kn3 kn3Var;
        ?? r2;
        if (i == 0) {
            kn3Var = new kn3((byte) 1, viewGroup.getContext(), true);
        } else {
            if (i != 3) {
                r2 = new q95(viewGroup.getContext(), null);
                r2.setText(ag6.M0(2131745428, null));
                return wx6.h(r2, r2, -1, -2);
            }
            ?? vn4Var = new vn4(viewGroup.getContext(), null);
            vn4Var.setIsSingleCell(true);
            vn4Var.setViewType(1);
            kn3Var = vn4Var;
        }
        r2 = kn3Var;
        return wx6.h(r2, r2, -1, -2);
    }
}
