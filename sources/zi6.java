// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zi6 extends to5 {
    public zi6(cj6 cj6Var, Bundle bundle) {
        super(bundle);
    }

    public final void H0(TLObject tLObject, HashSet hashSet, TLRPC.TL_error tL_error) {
        int i = 0;
        if (!(tLObject instanceof TLRPC.Updates)) {
            if (!(tLObject instanceof TL_phone.groupCall)) {
                if (tL_error != null) {
                    cj6.d().g0(tL_error, false);
                    return;
                }
                return;
            }
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            wp7.w1(this.currentAccount).q4(groupcall.users, false);
            wp7.w1(this.currentAccount).j4(groupcall.chats, false);
            if (LaunchActivity.N1 != null) {
                TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                TLRPC.GroupCall groupCall = groupcall.call;
                tL_inputGroupCall.id = groupCall.id;
                tL_inputGroupCall.access_hash = groupCall.access_hash;
                wpe.g(LaunchActivity.N1, this.currentAccount, tL_inputGroupCall, false, groupCall, hashSet);
                return;
            }
            return;
        }
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        wp7.w1(this.currentAccount).q4(updates.users, false);
        wp7.w1(this.currentAccount).j4(updates.chats, false);
        ArrayList A0 = wp7.A0(updates, xac.class);
        int size = A0.size();
        TLRPC.GroupCall groupCall2 = null;
        while (i < size) {
            Object obj = A0.get(i);
            i++;
            groupCall2 = ((xac) obj).call;
        }
        if (LaunchActivity.N1 == null || groupCall2 == null) {
            return;
        }
        TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
        tL_inputGroupCall2.id = groupCall2.id;
        tL_inputGroupCall2.access_hash = groupCall2.access_hash;
        wpe.g(LaunchActivity.N1, this.currentAccount, tL_inputGroupCall2, false, groupCall2, hashSet);
    }

    @Override // to5
    public final void z0(HashSet hashSet) {
        if (hashSet.size() == 1) {
            TLRPC.User b2 = getMessagesController().b2((Long) hashSet.iterator().next());
            TLRPC.UserFull c2 = getMessagesController().c2(b2.id);
            if (c2 == null) {
                hid hidVar = new hid();
                hidVar.id = getMessagesController().s1(b2.id);
                getConnectionsManager().sendRequest(hidVar, new k34(this, b2, (byte) 18));
                return;
            }
            wpe.m(b2, false, c2.video_calls_available, getParentActivity(), c2, getAccountInstance());
        } else {
            fed fedVar = new fed();
            fedVar.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(fedVar, new k34(this, hashSet, (byte) 19));
        }
        finishFragment();
    }
}
