// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vz4 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ vz4(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                lg0 lg0Var = new lg0();
                lg0Var.a = true;
                eVar.showAsSheet((e) obj, lg0Var);
                break;
            default:
                Long l = (Long) obj;
                if (!eVar.isFinished) {
                    if (l != null && l.longValue() != Long.MAX_VALUE) {
                        eVar.presentFragment(ProfileActivity.P2(l.longValue()), true);
                        break;
                    } else {
                        gl.d3(new xj6((byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
