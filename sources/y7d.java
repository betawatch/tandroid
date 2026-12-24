// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class y7d extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ y7d(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                e8d e8dVar = (e8d) eVar;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            e8dVar.u0();
                            break;
                        }
                    } else {
                        Activity parentActivity = e8dVar.getParentActivity();
                        i2 = ((e) e8dVar).currentAccount;
                        s4d.P0(i2, e8dVar.getResourceProvider(), parentActivity);
                        break;
                    }
                } else {
                    e8dVar.finishFragment();
                    break;
                }
                break;
            default:
                ji2 ji2Var = (ji2) eVar;
                if (i != -1) {
                    if (i == 1) {
                        ji2Var.z0();
                        break;
                    }
                } else if (ji2Var.h0(true)) {
                    ji2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}
