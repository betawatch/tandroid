// default package

import android.os.Build;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yy extends tbd {
    public final /* synthetic */ byte J;
    public final /* synthetic */ Object K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yy(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override // tbd
    public final kbd b(kbd kbdVar) {
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (kbdVar == null || ((gz) obj).i(kbdVar)) {
                    return kbdVar;
                }
                int i = Build.VERSION.SDK_INT;
                abd zadVar = i >= 34 ? new zad(kbdVar) : i >= 30 ? new yad(kbdVar) : i >= 29 ? new xad(kbdVar) : new wad(kbdVar);
                zadVar.c(8, xv5.e);
                return zadVar.b();
            default:
                return ((hw1) obj).R6(kbdVar);
        }
    }
}
