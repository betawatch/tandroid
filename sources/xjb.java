// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xjb extends th2 {
    public final /* synthetic */ boolean[] g1;
    public final /* synthetic */ fkb h1;
    public final /* synthetic */ zjb i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xjb(zjb zjbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, fkb fkbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.i1 = zjbVar;
        this.g1 = zArr;
        this.h1 = fkbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            fkb fkbVar = this.h1;
            if (w51.a(fkbVar)) {
                w51.C(this.i1.a.first_name, fkbVar).j();
            }
        }
    }
}
