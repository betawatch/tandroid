// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xc6 extends jj5 {
    public xc6(zc6 zc6Var, Bundle bundle) {
        super(bundle);
    }

    public final void H0(TLObject tLObject, HashSet hashSet, TLRPC.TL_error tL_error) {
        int i = 0;
        if (!(tLObject instanceof ezc)) {
            if (!(tLObject instanceof ogd)) {
                if (tL_error != null) {
                    zc6.d().g0(tL_error, false);
                    return;
                }
                return;
            }
            ogd ogdVar = (ogd) tLObject;
            gj7.w1(this.currentAccount).q4(ogdVar.users, false);
            gj7.w1(this.currentAccount).j4(ogdVar.chats, false);
            if (LaunchActivity.N1 != null) {
                i4c i4cVar = new i4c();
                a1c a1cVar = ogdVar.call;
                i4cVar.id = a1cVar.id;
                i4cVar.access_hash = a1cVar.access_hash;
                yhf.g(LaunchActivity.N1, this.currentAccount, i4cVar, false, a1cVar, hashSet);
                return;
            }
            return;
        }
        ezc ezcVar = (ezc) tLObject;
        gj7.w1(this.currentAccount).q4(ezcVar.users, false);
        gj7.w1(this.currentAccount).j4(ezcVar.chats, false);
        ArrayList A0 = gj7.A0(ezcVar, hvc.class);
        int size = A0.size();
        a1c a1cVar2 = null;
        while (i < size) {
            Object obj = A0.get(i);
            i++;
            a1cVar2 = ((hvc) obj).call;
        }
        if (LaunchActivity.N1 == null || a1cVar2 == null) {
            return;
        }
        i4c i4cVar2 = new i4c();
        i4cVar2.id = a1cVar2.id;
        i4cVar2.access_hash = a1cVar2.access_hash;
        yhf.g(LaunchActivity.N1, this.currentAccount, i4cVar2, false, a1cVar2, hashSet);
    }

    @Override // jj5
    public final void z0(HashSet hashSet) {
        if (hashSet.size() == 1) {
            qzc b2 = getMessagesController().b2((Long) hashSet.iterator().next());
            rzc c2 = getMessagesController().c2(b2.id);
            if (c2 == null) {
                nbe nbeVar = new nbe();
                nbeVar.id = getMessagesController().s1(b2.id);
                getConnectionsManager().sendRequest(nbeVar, new i04(this, b2, (byte) 18));
                return;
            }
            yhf.m(b2, false, c2.video_calls_available, getParentActivity(), c2, getAccountInstance());
        } else {
            n7e n7eVar = new n7e();
            n7eVar.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(n7eVar, new i04(this, hashSet, (byte) 19));
        }
        finishFragment();
    }
}
