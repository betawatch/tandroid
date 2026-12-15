// default package

import android.os.Build;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zy extends xdd {
    public final /* synthetic */ byte J;
    public final /* synthetic */ Object K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zy(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override // xdd
    public final pdd b(pdd pddVar) {
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (pddVar == null || ((hz) obj).i(pddVar)) {
                    return pddVar;
                }
                int i = Build.VERSION.SDK_INT;
                fdd eddVar = i >= 34 ? new edd(pddVar) : i >= 30 ? new ddd(pddVar) : i >= 29 ? new cdd(pddVar) : new bdd(pddVar);
                eddVar.c(8, vw5.e);
                return eddVar.b();
            default:
                return ((gw1) obj).P6(pddVar);
        }
    }
}
