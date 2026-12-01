// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zh1 extends sb9 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ ysb d;
    public final /* synthetic */ int e;
    public final /* synthetic */ bi1 f;

    public zh1(bi1 bi1Var, Activity activity, ysb ysbVar, int i) {
        this.f = bi1Var;
        this.c = activity;
        this.d = ysbVar;
        this.e = i;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    @Override // bc9
    public final int b() {
        wf7 wf7Var = fg7.s1(this.e).F3;
        if (wf7Var == null) {
            return 0;
        }
        return wf7Var.c.size();
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        ai1 ai1Var = (ai1) yc9Var.a;
        aub.h(ctb.d6, this.d, ai1Var);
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

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        return new db9(new ai1(this.f, this.c));
    }
}
