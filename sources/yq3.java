// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_search;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class yq3 extends jtc {
    public final int T;
    public final int U;
    public final ArrayList V;
    public final ArrayList W;
    public final ArrayList X;
    public final ArrayList Y;
    public boolean Z;
    public boolean a0;
    public final ArrayList b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public int f0;
    public int g0;
    public String h0;
    public final hg3 i0;

    public yq3(un9 un9Var, Activity activity, int i, int i2) {
        super(un9Var, activity, i, 0, false, null, null);
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.b0 = new ArrayList();
        nea neaVar = (nea) this;
        this.i0 = new hg3(neaVar, (byte) 16);
        this.w = new nc2(neaVar, (byte) 20);
        this.T = i;
        this.U = i2;
        O(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(boolean z) {
        this.c0 = true;
        int i = this.g0 + 1;
        this.g0 = i;
        TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = new TLMethod_messages_searchGlobal();
        tLMethod_messages_searchGlobal.broadcasts_only = true;
        int i2 = this.U;
        if (i2 != 0) {
            tLMethod_messages_searchGlobal.flags |= 1;
            tLMethod_messages_searchGlobal.folder_id = i2;
        }
        tLMethod_messages_searchGlobal.q = this.h0;
        tLMethod_messages_searchGlobal.limit = 25;
        tLMethod_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        int i3 = this.T;
        if (z) {
            ArrayList arrayList = this.V;
            if (!arrayList.isEmpty()) {
                qh7 qh7Var = (qh7) y50.g(1, arrayList);
                tLMethod_messages_searchGlobal.offset_rate = this.f0;
                tLMethod_messages_searchGlobal.offset_id = qh7Var.i1();
                if (qh7Var.k.peer_id == null) {
                    tLMethod_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                } else {
                    tLMethod_messages_searchGlobal.offset_peer = cq7.w1(i3).q1(qh7Var.k.peer_id);
                }
                cn.h3(new kv1(this, i, tLMethod_messages_searchGlobal, z, (byte) 4), !z ? 800L : 0L);
                if (z) {
                    this.d0 = true;
                    TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
                    tLMethod_contacts_search.limit = 20;
                    tLMethod_contacts_search.broadcasts = true;
                    tLMethod_contacts_search.q = this.h0;
                    ConnectionsManager.getInstance(i3).sendRequestTyped(tLMethod_contacts_search, new oc((byte) 0), new cj2(this, tLMethod_contacts_search, (byte) 13));
                    return;
                }
                return;
            }
        }
        tLMethod_messages_searchGlobal.offset_rate = 0;
        tLMethod_messages_searchGlobal.offset_id = 0;
        tLMethod_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
        cn.h3(new kv1(this, i, tLMethod_messages_searchGlobal, z, (byte) 4), !z ? 800L : 0L);
        if (z) {
        }
    }

    public final void X() {
        ArrayList arrayList = new ArrayList();
        int i = this.T;
        ArrayList arrayList2 = cq7.w1(i).y;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-((TLRPC.Dialog) obj).id));
            if (O0 != null && fh2.V(O0) && fh2.t0(O0) && !fh2.r0(O0)) {
                arrayList.add(O0);
                if (arrayList.size() >= 100) {
                    break;
                }
            }
        }
        ArrayList arrayList3 = this.b0;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
    }
}
