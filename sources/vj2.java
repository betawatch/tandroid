// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vj2 implements wd, wvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj2 b;

    public /* synthetic */ vj2(zj2 zj2Var, byte b) {
        this.a = b;
        this.b = zj2Var;
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.l0((zqc) obj, (View) obj2);
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        zj2 zj2Var = this.b;
        switch (b) {
            case 0:
                zj2Var.m0();
                break;
            case 1:
                zj2Var.finishFragment();
                break;
            default:
                zj2Var.m0();
                break;
        }
    }
}
