// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ vy8(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 1:
                eVar.presentFragment(new eb9());
                break;
            case 2:
                eVar.presentFragment(new pyc());
                break;
            case 3:
                pyc.N0(eVar.getContext(), eVar.getResourceProvider());
                break;
            case 4:
                rj.q0(7, null, eVar);
                break;
            case 5:
                rj.q0(8, null, eVar);
                break;
            case 6:
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.V0 = true;
                eVar.presentFragment(themeActivity);
                break;
            case 7:
                io9.n(1, eVar);
                break;
            case 8:
                eVar.presentFragment(new PremiumPreviewFragment(0, "summarize_limit"));
                break;
            default:
                if (c41.a(eVar)) {
                    c41.b0(eVar).I(R.raw.contact_check, ag6.M0(2131742742, null), ag6.M0(2131742741, null)).j();
                    break;
                }
                break;
        }
    }
}
