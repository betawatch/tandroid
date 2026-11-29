// default package

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo0 implements rfc {
    public final /* synthetic */ ap0 a;
    public final /* synthetic */ TL_stories.TL_prepaidStarsGiveaway b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stories.PrepaidGiveaway e;

    public /* synthetic */ wo0(ap0 ap0Var, TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway, long j, long j2, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.a = ap0Var;
        this.b = tL_prepaidStarsGiveaway;
        this.c = j;
        this.d = j2;
        this.e = prepaidGiveaway;
    }

    @Override // rfc
    public final void a(Object obj) {
        ap0 ap0Var = this.a;
        ap0Var.dismiss();
        if (this.b == null) {
            hm.d3(new x30(ap0Var, this.e, (byte) 14), 220L);
            return;
        }
        e S = LaunchActivity.S();
        if (S != null) {
            zv1 ha = zv1.ha(this.c);
            ha.whenFullyVisible(new xo0(ha, this.d, (byte) 0));
            S.presentFragment(ha);
        }
    }
}
