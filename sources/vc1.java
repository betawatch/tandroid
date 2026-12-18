// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vc1 implements wc1 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ vc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // wc1
    public final void a(Throwable th) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((xz4) obj).invoke(th);
                break;
            default:
                ((tu3) obj).dispose();
                break;
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) obj) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((xz4) obj).getClass().getSimpleName() + '@' + md3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((tu3) obj) + ']';
        }
    }
}
