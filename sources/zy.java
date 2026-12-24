// default package

import android.os.Build;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class zy extends jhd {
    public final /* synthetic */ byte J;
    public final /* synthetic */ Object K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zy(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override // jhd
    public final bhd b(bhd bhdVar) {
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (bhdVar == null || ((hz) obj).i(bhdVar)) {
                    return bhdVar;
                }
                int i = Build.VERSION.SDK_INT;
                rgd qgdVar = i >= 34 ? new qgd(bhdVar) : i >= 30 ? new pgd(bhdVar) : i >= 29 ? new ogd(bhdVar) : new ngd(bhdVar);
                qgdVar.c(8, hx5.e);
                return qgdVar.b();
            default:
                return ((zv1) obj).P6(bhdVar);
        }
    }
}
