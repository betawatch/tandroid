// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hc2 b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ yt1(hc2 hc2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = hc2Var;
        this.c = rectF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        hc2 hc2Var = this.b;
        switch (b) {
            case 0:
                pm.i3(new yt1(hc2Var, rectF, (byte) 1), 400L);
                break;
            default:
                if (hc2Var.getScrimBlockBounds() == rectF) {
                    hc2Var.setScrimBlockBounds(null);
                    break;
                }
                break;
        }
    }
}
