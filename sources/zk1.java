// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zk1 extends l61 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk1(t09 t09Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = t09Var;
    }

    @Override // l61
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((od2) obj).z2();
                break;
            case 1:
                ((od2) obj).z2();
                break;
            default:
                ((t09) obj).invalidateSelf();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zk1(od2 od2Var, od2 od2Var2, byte b) {
        super(od2Var);
        this.k = b;
        this.l = od2Var2;
    }
}
