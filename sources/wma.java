// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xma b;
    public final /* synthetic */ String c;

    public /* synthetic */ wma(xma xmaVar, String str, byte b) {
        this.a = b;
        this.b = xmaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                xma xmaVar = this.b;
                String str = this.c;
                xmaVar.getClass();
                gl.d3(new wma(xmaVar, str, b));
                break;
            default:
                xma xmaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                xmaVar2.f = null;
                if (!ae2.T(xmaVar2.n) && xmaVar2.s.g1 != null) {
                    arrayList = new ArrayList(xmaVar2.s.g1.participants.participants);
                }
                xmaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.c(new sr9(xmaVar2, str2, arrayList, (byte) 22));
                } else {
                    xmaVar2.r = 1;
                }
                xmaVar2.e.g(str2, false, false, true, false, ae2.T(xmaVar2.n) ? xmaVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}
