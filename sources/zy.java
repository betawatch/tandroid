// default package

import android.os.Build;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zy extends zdd {
    public final /* synthetic */ byte J;
    public final /* synthetic */ Object K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zy(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override // zdd
    public final rdd b(rdd rddVar) {
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (rddVar == null || ((hz) obj).i(rddVar)) {
                    return rddVar;
                }
                int i = Build.VERSION.SDK_INT;
                hdd gddVar = i >= 34 ? new gdd(rddVar) : i >= 30 ? new fdd(rddVar) : i >= 29 ? new edd(rddVar) : new ddd(rddVar);
                gddVar.c(8, xw5.e);
                return gddVar.b();
            default:
                return ((gw1) obj).P6(rddVar);
        }
    }
}
