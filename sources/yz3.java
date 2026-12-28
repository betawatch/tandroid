// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yz3 extends vb6 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yz3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // vb6, gg9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((a04) obj).m3 = true;
                break;
            case 1:
                ((t54) obj).j0 = true;
                break;
            case 4:
                ((v9a) obj).B1 = true;
                break;
        }
    }

    @Override // vb6
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((a04) obj).m3 = false;
                break;
            case 1:
                ((t54) obj).j0 = false;
                break;
            case 2:
                ((m34) obj).R.j0 = false;
                break;
            case 3:
                ((k8a) obj).R.B1 = false;
                break;
            case 4:
                ((v9a) obj).B1 = false;
                break;
            default:
                ((k8a) obj).R.B1 = false;
                break;
        }
    }
}
