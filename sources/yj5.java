// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yj5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ak5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ yj5(ak5 ak5Var, String str, int i, byte b) {
        this.a = b;
        this.b = ak5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                ak5 ak5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (ak5Var.e != null) {
                    ak5Var.e = null;
                    bm.f3(new yj5(ak5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                ak5 ak5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                ak5Var2.e = null;
                if (!bf2.T(ak5Var2.x.L1) && ak5Var2.x.M1 != null) {
                    arrayList = new ArrayList(ak5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new mv6((Object) ak5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    ak5Var2.h = false;
                }
                ak5Var2.d.g(str2, bf2.w(3, ak5Var2.x.L1), false, true, false, bf2.T(ak5Var2.x.L1) ? ak5Var2.x.L1.id : 0L, false, 2, i2);
                break;
        }
    }
}
