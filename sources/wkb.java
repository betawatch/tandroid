// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wkb extends uh2 {
    public final /* synthetic */ boolean[] g1;
    public final /* synthetic */ elb h1;
    public final /* synthetic */ ykb i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wkb(ykb ykbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, elb elbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.i1 = ykbVar;
        this.g1 = zArr;
        this.h1 = elbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            elb elbVar = this.h1;
            if (x51.a(elbVar)) {
                x51.C(this.i1.a.first_name, elbVar).j();
            }
        }
    }
}
