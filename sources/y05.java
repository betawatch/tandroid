// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y05 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ y05(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                zg0 zg0Var = new zg0();
                zg0Var.a = true;
                eVar.showAsSheet((e) obj, zg0Var);
                break;
            default:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.Q2(l.longValue()), true);
                        break;
                    } else {
                        pl.e3(new cl6((byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
