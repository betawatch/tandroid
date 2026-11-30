// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xh6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yh6 b;

    public /* synthetic */ xh6(yh6 yh6Var, byte b) {
        this.a = b;
        this.b = yh6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gl.d3(new gb6(this, (byte) 7));
                break;
            default:
                if (this.b.U != null) {
                    gl.d3(new gb6(this, (byte) 8));
                    break;
                }
                break;
        }
    }
}
