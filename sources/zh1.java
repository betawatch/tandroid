// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class zh1 extends tb9 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ atb d;
    public final /* synthetic */ int e;
    public final /* synthetic */ bi1 f;

    public zh1(bi1 bi1Var, Activity activity, atb atbVar, int i) {
        this.f = bi1Var;
        this.c = activity;
        this.d = atbVar;
        this.e = i;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override // cc9
    public final int b() {
        wf7 wf7Var = fg7.s1(this.e).F3;
        if (wf7Var == null) {
            return 0;
        }
        return wf7Var.c.size();
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        ai1 ai1Var = (ai1) zc9Var.a;
        cub.h(etb.d6, this.d, ai1Var);
        boolean z = i == this.f.e;
        ai1Var.s = z;
        ai1Var.w.f(z, true);
        ai1Var.invalidate();
        wf7 wf7Var = fg7.s1(this.e).F3;
        if (wf7Var != null) {
            ArrayList arrayList = wf7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            ai1Var.a((vf7) arrayList.get(i));
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        return new eb9(new ai1(this.f, this.c));
    }
}
