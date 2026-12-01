// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
