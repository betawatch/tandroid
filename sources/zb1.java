// default package

import android.os.Bundle;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zb1 extends to5 {
    public final /* synthetic */ e A0;
    public final /* synthetic */ int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb1(Bundle bundle, int i, e eVar) {
        super(bundle);
        this.z0 = i;
        this.A0 = eVar;
    }

    @Override // to5
    public final void z0(HashSet hashSet) {
        int size = hashSet.size();
        int i = this.z0;
        if (size == 1) {
            TLRPC.User b2 = wp7.w1(i).b2((Long) hashSet.iterator().next());
            TLRPC.UserFull c2 = wp7.w1(i).c2(b2.id);
            if (c2 == null) {
                hid hidVar = new hid();
                hidVar.id = wp7.w1(i).s1(b2.id);
                ConnectionsManager.getInstance(i).sendRequest(hidVar, new io7((Object) this, i, (Object) b2, (byte) 2));
                return;
            }
            wpe.m(b2, false, c2.video_calls_available, getParentActivity(), c2, k5.a(i));
        } else {
            fed fedVar = new fed();
            fedVar.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i).sendRequest(fedVar, new io7(i, (Object) hashSet, (Object) this.A0, (byte) 3));
        }
        finishFragment();
    }
}
