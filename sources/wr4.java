// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wr4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FragmentContextView b;

    public /* synthetic */ wr4(FragmentContextView fragmentContextView, byte b) {
        this.a = b;
        this.b = fragmentContextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        FragmentContextView fragmentContextView = this.b;
        switch (b) {
            case 0:
                e eVar = fragmentContextView.h;
                if (fragmentContextView.j0 != null && (eVar instanceof wu1)) {
                    ed2 groupCall = fragmentContextView.n.getGroupCall();
                    if (groupCall != null && groupCall.k()) {
                        int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
                        String G = currentTime >= 86400 ? rf6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : pm.k0(currentTime);
                        wo woVar = fragmentContextView.m0;
                        if (!fragmentContextView.l0) {
                            G = rf6.M0(2131742848, null);
                        }
                        woVar.t(G, true, true);
                        pm.i3(fragmentContextView.p0, 1000L);
                        fragmentContextView.r.invalidate();
                        break;
                    } else {
                        fragmentContextView.k0 = false;
                        fragmentContextView.o0 = false;
                        break;
                    }
                } else {
                    fragmentContextView.o0 = false;
                    break;
                }
                break;
            default:
                float[] fArr = FragmentContextView.Z0;
                fragmentContextView.f();
                pm.i3(fragmentContextView.w0, 1000L);
                break;
        }
    }
}
