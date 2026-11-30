// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc2 b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ xt1(fc2 fc2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = fc2Var;
        this.c = rectF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        fc2 fc2Var = this.b;
        switch (b) {
            case 0:
                hl.e3(new xt1(fc2Var, rectF, (byte) 1), 400L);
                break;
            default:
                if (fc2Var.getScrimBlockBounds() == rectF) {
                    fc2Var.setScrimBlockBounds(null);
                    break;
                }
                break;
        }
    }
}
