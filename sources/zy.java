// default package

import android.os.Build;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zy extends mdd {
    public final /* synthetic */ byte J;
    public final /* synthetic */ Object K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zy(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override // mdd
    public final edd b(edd eddVar) {
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (eddVar == null || ((hz) obj).i(eddVar)) {
                    return eddVar;
                }
                int i = Build.VERSION.SDK_INT;
                ucd tcdVar = i >= 34 ? new tcd(eddVar) : i >= 30 ? new scd(eddVar) : i >= 29 ? new rcd(eddVar) : new qcd(eddVar);
                tcdVar.c(8, sw5.e);
                return tcdVar.b();
            default:
                return ((gw1) obj).P6(eddVar);
        }
    }
}
