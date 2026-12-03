// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ld2 b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ wu1(ld2 ld2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = ld2Var;
        this.c = rectF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        ld2 ld2Var = this.b;
        switch (b) {
            case 0:
                ol.e3(new wu1(ld2Var, rectF, (byte) 1), 400L);
                break;
            default:
                if (ld2Var.getScrimBlockBounds() == rectF) {
                    ld2Var.setScrimBlockBounds(null);
                    break;
                }
                break;
        }
    }
}
