// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zj5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ zj5(bk5 bk5Var, String str, int i, byte b) {
        this.a = b;
        this.b = bk5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                bk5 bk5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (bk5Var.e != null) {
                    bk5Var.e = null;
                    bm.f3(new zj5(bk5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                bk5 bk5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                bk5Var2.e = null;
                if (!bf2.T(bk5Var2.x.L1) && bk5Var2.x.M1 != null) {
                    arrayList = new ArrayList(bk5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new nv6((Object) bk5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    bk5Var2.h = false;
                }
                bk5Var2.d.g(str2, bf2.w(3, bk5Var2.x.L1), false, true, false, bf2.T(bk5Var2.x.L1) ? bk5Var2.x.L1.id : 0L, false, 2, i2);
                break;
        }
    }
}
