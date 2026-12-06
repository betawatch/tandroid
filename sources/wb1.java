// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wb1 implements xb1 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ wb1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xb1
    public final void a(Throwable th) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((av4) obj).invoke(th);
                break;
            default:
                ((lr3) obj).dispose();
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
                return "CancelHandler.UserSupplied[" + ((av4) obj).getClass().getSimpleName() + '@' + pb3.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((lr3) obj) + ']';
        }
    }
}
