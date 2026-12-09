// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class y9b extends pf2 {
    public final /* synthetic */ boolean[] d1;
    public final /* synthetic */ hab e1;
    public final /* synthetic */ aab f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y9b(aab aabVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, hab habVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = aabVar;
        this.d1 = zArr;
        this.e1 = habVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            hab habVar = this.e1;
            if (m41.a(habVar)) {
                m41.C(this.f1.a.first_name, habVar).j();
            }
        }
    }
}
