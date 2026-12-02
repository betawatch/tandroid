// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class zg2 extends gf2 {
    public final /* synthetic */ boolean[] d1;
    public final /* synthetic */ long e1;
    public final /* synthetic */ rh2 f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zg2(rh2 rh2Var, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, TLRPC.TL_chatBannedRights tL_chatBannedRights2, String str, int i, boolean[] zArr, long j3) {
        super(j, j2, tL_chatAdminRights, tL_chatBannedRights, tL_chatBannedRights2, str, i, true, false, null);
        this.f1 = rh2Var;
        this.d1 = zArr;
        this.e1 = j3;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            rh2 rh2Var = this.f1;
            if (b41.a(rh2Var)) {
                long j = this.e1;
                if (j > 0) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        b41.C(X1.first_name, rh2Var).j();
                        return;
                    }
                    return;
                }
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
                if (M0 != null) {
                    b41.C(M0.title, rh2Var).j();
                }
            }
        }
    }
}
