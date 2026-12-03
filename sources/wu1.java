// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
