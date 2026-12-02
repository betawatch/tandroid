// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zj6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ak6 b;

    public /* synthetic */ zj6(ak6 ak6Var, byte b) {
        this.a = b;
        this.b = ak6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gl.d3(new f96(this, (byte) 12));
                break;
            default:
                if (this.b.U != null) {
                    gl.d3(new f96(this, (byte) 13));
                    break;
                }
                break;
        }
    }
}
