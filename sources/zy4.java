// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zy4 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ zy4(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                ch0 ch0Var = new ch0();
                ch0Var.a = true;
                eVar.showAsSheet((e) obj, ch0Var);
                break;
            default:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.S2(l.longValue()), true);
                        break;
                    } else {
                        hm.c3(new qi6((byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
