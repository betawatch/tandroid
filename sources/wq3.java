// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_search;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class wq3 extends jtc {
    public final int T;
    public final int U;
    public final boolean V;
    public final vq3 W;
    public final ArrayList X;
    public final ArrayList Y;
    public final ArrayList Z;
    public boolean a0;
    public boolean b0;
    public final SpannableStringBuilder c0;
    public int d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public int i0;
    public int j0;
    public String k0;
    public final sq3 l0;
    public boolean m0;
    public final jq3 n0;

    public wq3(un9 un9Var, Context context, int i, int i2, boolean z, z6c z6cVar) {
        super(un9Var, context, i, 0, true, null, z6cVar);
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.l0 = new sq3(this, (byte) 0);
        this.m0 = true;
        this.n0 = new jq3(this, (byte) 1);
        this.w = new nc2(this, (byte) 19);
        this.T = i;
        this.U = i2;
        this.V = z;
        this.W = new vq3(i, new sq3(this, (byte) 1));
        this.c0 = cn.H2(cn.R2(uo6.M0(2131754130, null), -1, 0, new ch0(this, z6cVar, context), null), true);
        O(false);
        i57.e0(i).Q0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.k0);
        un9 un9Var = this.d;
        if (isEmpty) {
            if (!this.m0) {
                if (un9Var != null) {
                    for (int i = 0; i < un9Var.getChildCount(); i++) {
                        if (!(un9Var.getChildAt(i) instanceof nt4)) {
                        }
                    }
                }
            }
            this.W.a();
            break;
        }
        if (this.h0 && !this.f0 && un9Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= un9Var.getChildCount()) {
                    break;
                }
                if (!(un9Var.getChildAt(i2) instanceof nt4)) {
                    i2++;
                } else if (this.h0 && !this.f0 && !TextUtils.isEmpty(this.k0)) {
                    X(true);
                }
            }
        }
        this.m0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(boolean z) {
        this.f0 = true;
        int i = this.j0 + 1;
        this.j0 = i;
        TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = new TLMethod_messages_searchGlobal();
        tLMethod_messages_searchGlobal.broadcasts_only = false;
        int i2 = this.U;
        if (i2 != 0) {
            tLMethod_messages_searchGlobal.flags |= 1;
            tLMethod_messages_searchGlobal.folder_id = i2;
        }
        tLMethod_messages_searchGlobal.q = this.k0;
        tLMethod_messages_searchGlobal.limit = 25;
        tLMethod_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        int i3 = this.T;
        if (z) {
            ArrayList arrayList = this.Z;
            if (!arrayList.isEmpty()) {
                qh7 qh7Var = (qh7) y50.g(1, arrayList);
                tLMethod_messages_searchGlobal.offset_rate = this.i0;
                tLMethod_messages_searchGlobal.offset_id = qh7Var.i1();
                if (qh7Var.k.peer_id == null) {
                    tLMethod_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                } else {
                    tLMethod_messages_searchGlobal.offset_peer = cq7.w1(i3).q1(qh7Var.k.peer_id);
                }
                cn.h3(new kv1(this, i, tLMethod_messages_searchGlobal, z, (byte) 3), !z ? 800L : 0L);
                if (z) {
                    this.g0 = true;
                    TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
                    tLMethod_contacts_search.limit = 30;
                    tLMethod_contacts_search.bots = true;
                    tLMethod_contacts_search.q = this.k0;
                    ConnectionsManager.getInstance(i3).sendRequestTyped(tLMethod_contacts_search, new oc((byte) 0), new cj2(this, tLMethod_contacts_search, (byte) 12));
                    return;
                }
                return;
            }
        }
        tLMethod_messages_searchGlobal.offset_rate = 0;
        tLMethod_messages_searchGlobal.offset_id = 0;
        tLMethod_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
        cn.h3(new kv1(this, i, tLMethod_messages_searchGlobal, z, (byte) 3), !z ? 800L : 0L);
        if (z) {
        }
    }
}
