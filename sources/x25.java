// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x25 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ x25(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // xmc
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
                        bm.f3(new kn6((byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
