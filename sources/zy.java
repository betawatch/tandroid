// default package

import android.os.Build;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zy extends vdd {
    public final /* synthetic */ byte J;
    public final /* synthetic */ Object K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zy(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override // vdd
    public final ndd b(ndd nddVar) {
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (nddVar == null || ((hz) obj).i(nddVar)) {
                    return nddVar;
                }
                int i = Build.VERSION.SDK_INT;
                ddd cddVar = i >= 34 ? new cdd(nddVar) : i >= 30 ? new bdd(nddVar) : i >= 29 ? new add(nddVar) : new zcd(nddVar);
                cddVar.c(8, uw5.e);
                return cddVar.b();
            default:
                return ((gw1) obj).P6(nddVar);
        }
    }
}
