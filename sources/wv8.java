// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wv8 extends ce2 {
    public final /* synthetic */ boolean[] g1;
    public final /* synthetic */ s8d h1;
    public final /* synthetic */ ProfileActivity i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv8(ProfileActivity profileActivity, long j, long j2, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, TLRPC.TL_chatBannedRights tL_chatBannedRights2, String str, int i, boolean[] zArr, s8d s8dVar) {
        super(j, j2, jqbVar, tL_chatBannedRights, tL_chatBannedRights2, str, i, true, false, null);
        this.i1 = profileActivity;
        this.g1 = zArr;
        this.h1 = s8dVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            ProfileActivity profileActivity = this.i1;
            if (j41.a(profileActivity)) {
                j41.C(this.h1.first_name, profileActivity).j();
            }
        }
    }
}
