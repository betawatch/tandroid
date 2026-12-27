// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zt6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au6 b;

    public /* synthetic */ zt6(au6 au6Var, byte b) {
        this.a = b;
        this.b = au6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                an.h3(new k46(this, (byte) 20));
                break;
            default:
                if (this.b.a0 != null) {
                    an.h3(new k46(this, (byte) 21));
                    break;
                }
                break;
        }
    }
}
