// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y25 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ y25(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                kh0 kh0Var = new kh0();
                kh0Var.a = true;
                eVar.showAsSheet((e) obj, kh0Var);
                break;
            default:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.b3(l.longValue()), true);
                        break;
                    } else {
                        bm.f3(new ln6((byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
