// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xb1 implements axc, bxc, a78 {
    public final /* synthetic */ kc1 a;

    public /* synthetic */ xb1(kc1 kc1Var) {
        this.a = kc1Var;
    }

    @Override // bxc
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = yrcVar.H;
        if (obj instanceof hc1) {
            this.a.h0(((hc1) obj).c, (gc1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // axc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.q0((yrc) obj, (View) obj2);
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        return this.a.onInsetsInternal(view, ipdVar);
    }
}
