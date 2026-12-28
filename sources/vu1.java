// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ od2 b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ vu1(od2 od2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = od2Var;
        this.c = rectF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        od2 od2Var = this.b;
        switch (b) {
            case 0:
                nm.i3(new vu1(od2Var, rectF, (byte) 1), 400L);
                break;
            default:
                if (od2Var.getScrimBlockBounds() == rectF) {
                    od2Var.setScrimBlockBounds(null);
                    break;
                }
                break;
        }
    }
}
