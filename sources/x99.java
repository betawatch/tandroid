// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x99 implements anc, bnc {
    public final /* synthetic */ ca9 a;

    public /* synthetic */ x99(ca9 ca9Var) {
        this.a = ca9Var;
    }

    @Override // bnc
    public final Boolean i(kic kicVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (kicVar.a == 16) {
            Object obj = kicVar.H;
            if (!(obj instanceof fa9) || !((fa9) obj).g) {
                this.a.j0(kicVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // anc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.h0((kic) obj, (View) obj2);
    }
}
