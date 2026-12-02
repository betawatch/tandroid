// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ww8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ ww8(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                eVar.presentFragment(new l71());
                break;
            case 1:
                eVar.presentFragment(new l71());
                break;
            case 2:
                eVar.presentFragment(new ga3());
                break;
            case 3:
                eVar.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                break;
            case 4:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 5:
                eVar.presentFragment(new DataAutoDownloadActivity(0));
                break;
            case 6:
                eVar.presentFragment(new DataAutoDownloadActivity(1));
                break;
            case 7:
                eVar.presentFragment(new DataAutoDownloadActivity(2));
                break;
            case 8:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 9:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 10:
                op8 op8Var = new op8(eVar, 3, false);
                op8Var.A0();
                eVar.showDialog(op8Var);
                break;
            case 11:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 12:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 13:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 14:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 15:
                eVar.presentFragment(new NotificationsCustomSettingsActivity(0, new ArrayList(), null, true));
                break;
            case 16:
                eVar.presentFragment(new ProxyListActivity());
                break;
            case 17:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 18:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 19:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 20:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 21:
                op8 op8Var2 = new op8(eVar, 4, false);
                op8Var2.A0();
                eVar.showDialog(op8Var2);
                break;
            case 22:
                eVar.presentFragment(new dwc());
                break;
            case 23:
                dwc.N0(eVar.getContext(), eVar.getResourceProvider());
                break;
            case 24:
                ij.q0(7, null, eVar);
                break;
            case 25:
                ij.q0(8, null, eVar);
                break;
            case 26:
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.V0 = true;
                eVar.presentFragment(themeActivity);
                break;
            case 27:
                nm9.n(1, eVar);
                break;
            case 28:
                eVar.presentFragment(new PremiumPreviewFragment(0, "summarize_limit"));
                break;
            default:
                if (p31.a(eVar)) {
                    p31.b0(eVar).I(R.raw.contact_check, ue6.M0(2131742788, null), ue6.M0(2131742787, null)).j();
                    break;
                }
                break;
        }
    }
}
