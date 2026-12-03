// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ md2 b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ xu1(md2 md2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = md2Var;
        this.c = rectF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        md2 md2Var = this.b;
        switch (b) {
            case 0:
                pl.f3(new xu1(md2Var, rectF, (byte) 1), 400L);
                break;
            default:
                if (md2Var.getScrimBlockBounds() == rectF) {
                    md2Var.setScrimBlockBounds(null);
                    break;
                }
                break;
        }
    }
}
