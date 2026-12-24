// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zk2 implements we, iyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl2 b;

    public /* synthetic */ zk2(dl2 dl2Var, byte b) {
        this.a = b;
        this.b = dl2Var;
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.l0((htc) obj, (View) obj2);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        dl2 dl2Var = this.b;
        switch (b) {
            case 0:
                dl2Var.m0();
                break;
            case 1:
                dl2Var.finishFragment();
                break;
            default:
                dl2Var.m0();
                break;
        }
    }
}
