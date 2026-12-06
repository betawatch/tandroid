// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ai5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ yh5(ai5 ai5Var, String str, int i, byte b) {
        this.a = b;
        this.b = ai5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                ai5 ai5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (ai5Var.e != null) {
                    ai5Var.e = null;
                    ul.e3(new yh5(ai5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                ai5 ai5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                ai5Var2.e = null;
                if (!se2.T(ai5Var2.x.L1) && ai5Var2.x.M1 != null) {
                    arrayList = new ArrayList(ai5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new vt6((Object) ai5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    ai5Var2.h = false;
                }
                ai5Var2.d.g(str2, se2.w(3, ai5Var2.x.L1), false, true, false, se2.T(ai5Var2.x.L1) ? ai5Var2.x.L1.id : 0L, false, 2, i2);
                break;
        }
    }
}
