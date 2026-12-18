// default package

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vp0 implements yvc {
    public final /* synthetic */ zp0 a;
    public final /* synthetic */ TL_stories.TL_prepaidStarsGiveaway b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stories.PrepaidGiveaway e;

    public /* synthetic */ vp0(zp0 zp0Var, TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway, long j, long j2, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.a = zp0Var;
        this.b = tL_prepaidStarsGiveaway;
        this.c = j;
        this.d = j2;
        this.e = prepaidGiveaway;
    }

    @Override // yvc
    public final void a(Object obj) {
        zp0 zp0Var = this.a;
        zp0Var.dismiss();
        if (this.b == null) {
            cm.g3(new n40(zp0Var, this.e, (byte) 15), 220L);
            return;
        }
        e S = LaunchActivity.S();
        if (S != null) {
            zw1 ka = zw1.ka(this.c);
            ka.whenFullyVisible(new wp0(ka, this.d, (byte) 0));
            S.presentFragment(ka);
        }
    }
}
