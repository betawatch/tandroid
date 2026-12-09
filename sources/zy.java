// default package

import android.os.Build;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zy extends bcd {
    public final /* synthetic */ byte J;
    public final /* synthetic */ Object K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zy(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override // bcd
    public final sbd b(sbd sbdVar) {
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (sbdVar == null || ((iz) obj).i(sbdVar)) {
                    return sbdVar;
                }
                int i = Build.VERSION.SDK_INT;
                ibd hbdVar = i >= 34 ? new hbd(sbdVar) : i >= 30 ? new gbd(sbdVar) : i >= 29 ? new fbd(sbdVar) : new ebd(sbdVar);
                hbdVar.c(8, yv5.e);
                return hbdVar.b();
            default:
                return ((kw1) obj).Q6(sbdVar);
        }
    }
}
