// default package

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vq0 implements kyc {
    public final /* synthetic */ zq0 a;
    public final /* synthetic */ TL_stories.TL_prepaidStarsGiveaway b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ TL_stories.PrepaidGiveaway e;

    public /* synthetic */ vq0(zq0 zq0Var, TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway, long j, long j2, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.a = zq0Var;
        this.b = tL_prepaidStarsGiveaway;
        this.c = j;
        this.d = j2;
        this.e = prepaidGiveaway;
    }

    @Override // kyc
    public final void a(Object obj) {
        zq0 zq0Var = this.a;
        zq0Var.dismiss();
        if (this.b == null) {
            cn.h3(new a30(zq0Var, this.e, (byte) 16), 220L);
            return;
        }
        e T = LaunchActivity.T();
        if (T != null) {
            yx1 na = yx1.na(this.c);
            na.whenFullyVisible(new wq0(na, this.d, (byte) 0));
            T.presentFragment(na);
        }
    }
}
