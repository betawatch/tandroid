// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec2 b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ xt1(ec2 ec2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = ec2Var;
        this.c = rectF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        ec2 ec2Var = this.b;
        switch (b) {
            case 0:
                gl.e3(new xt1(ec2Var, rectF, (byte) 1), 400L);
                break;
            default:
                if (ec2Var.getScrimBlockBounds() == rectF) {
                    ec2Var.setScrimBlockBounds(null);
                    break;
                }
                break;
        }
    }
}
