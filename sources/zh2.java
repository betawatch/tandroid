// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh2 implements nd, oic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ci2 b;

    public /* synthetic */ zh2(ci2 ci2Var, byte b) {
        this.a = b;
        this.b = ci2Var;
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.e0((cec) obj, (View) obj2);
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        ci2 ci2Var = this.b;
        switch (b) {
            case 0:
                ci2Var.f0();
                break;
            case 1:
                ci2Var.finishFragment();
                break;
            default:
                ci2Var.f0();
                break;
        }
    }
}
