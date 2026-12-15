// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yj5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ wj5(yj5 yj5Var, String str, int i, byte b) {
        this.a = b;
        this.b = yj5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                yj5 yj5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (yj5Var.e != null) {
                    yj5Var.e = null;
                    bm.f3(new wj5(yj5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                yj5 yj5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                yj5Var2.e = null;
                if (!bf2.T(yj5Var2.x.L1) && yj5Var2.x.M1 != null) {
                    arrayList = new ArrayList(yj5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new jv6((Object) yj5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    yj5Var2.h = false;
                }
                yj5Var2.d.g(str2, bf2.w(3, yj5Var2.x.L1), false, true, false, bf2.T(yj5Var2.x.L1) ? yj5Var2.x.L1.id : 0L, false, 2, i2);
                break;
        }
    }
}
