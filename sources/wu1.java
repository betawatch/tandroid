// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd2 b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ wu1(pd2 pd2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = pd2Var;
        this.c = rectF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        pd2 pd2Var = this.b;
        switch (b) {
            case 0:
                nm.i3(new wu1(pd2Var, rectF, (byte) 1), 400L);
                break;
            default:
                if (pd2Var.getScrimBlockBounds() == rectF) {
                    pd2Var.setScrimBlockBounds(null);
                    break;
                }
                break;
        }
    }
}
