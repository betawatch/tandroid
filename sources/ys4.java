// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ys4 implements Runnable {
    public final /* synthetic */ FragmentContextView a;

    public ys4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentContextView fragmentContextView = this.a;
        e eVar = fragmentContextView.h;
        if (fragmentContextView.g0 == null || !(eVar instanceof hw1)) {
            fragmentContextView.l0 = false;
            return;
        }
        te2 groupCall = fragmentContextView.n.getGroupCall();
        if (groupCall == null || !groupCall.k()) {
            fragmentContextView.h0 = false;
            fragmentContextView.l0 = false;
            return;
        }
        int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
        String G = currentTime >= 86400 ? jh6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : am.k0(currentTime);
        ho hoVar = fragmentContextView.j0;
        if (!fragmentContextView.i0) {
            G = jh6.M0(2131743011, null);
        }
        hoVar.t(G, true, true);
        am.g3(fragmentContextView.m0, 1000L);
        fragmentContextView.r.invalidate();
    }
}
