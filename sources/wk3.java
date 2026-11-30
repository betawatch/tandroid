// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class wk3 extends ccc {
    public final int Q;
    public final int R;
    public final boolean S;
    public final vk3 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public boolean X;
    public boolean Y;
    public final SpannableStringBuilder Z;
    public int a0;
    public int b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public int f0;
    public int g0;
    public String h0;
    public final rk3 i0;
    public boolean j0;
    public final ik3 k0;

    public wk3(l99 l99Var, Context context, int i, int i2, boolean z, kqb kqbVar) {
        super(l99Var, context, i, 0, true, null, kqbVar);
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.i0 = new rk3(this, (byte) 0);
        this.j0 = true;
        this.k0 = new ik3(this, (byte) 1);
        this.w = new t82(this, (byte) 19);
        this.Q = i;
        this.R = i2;
        this.S = z;
        this.T = new vk3(i, new rk3(this, (byte) 1));
        this.Z = gl.E2(gl.O2(sc6.M0(2131754162, null), -1, 0, new he0(this, kqbVar, context), null), true);
        O(false);
        ot6.d0(i).P0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.h0);
        l99 l99Var = this.d;
        if (isEmpty) {
            if (!this.j0) {
                if (l99Var != null) {
                    for (int i = 0; i < l99Var.getChildCount(); i++) {
                        if (!(l99Var.getChildAt(i) instanceof pl4)) {
                        }
                    }
                }
            }
            this.T.a();
            break;
        }
        if (this.e0 && !this.c0 && l99Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= l99Var.getChildCount()) {
                    break;
                }
                if (!(l99Var.getChildAt(i2) instanceof pl4)) {
                    i2++;
                } else if (this.e0 && !this.c0 && !TextUtils.isEmpty(this.h0)) {
                    X(true);
                }
            }
        }
        this.j0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(boolean z) {
        this.c0 = true;
        int i = this.g0 + 1;
        this.g0 = i;
        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = new TLRPC.TL_messages_searchGlobal();
        tL_messages_searchGlobal.broadcasts_only = false;
        int i2 = this.R;
        if (i2 != 0) {
            tL_messages_searchGlobal.flags |= 1;
            tL_messages_searchGlobal.folder_id = i2;
        }
        tL_messages_searchGlobal.q = this.h0;
        tL_messages_searchGlobal.limit = 25;
        tL_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        int i3 = this.Q;
        if (z) {
            ArrayList arrayList = this.W;
            if (!arrayList.isEmpty()) {
                y57 y57Var = (y57) b00.g(1, arrayList);
                tL_messages_searchGlobal.offset_rate = this.f0;
                tL_messages_searchGlobal.offset_id = y57Var.e1();
                if (y57Var.k.peer_id == null) {
                    tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                } else {
                    tL_messages_searchGlobal.offset_peer = ce7.s1(i3).m1(y57Var.k.peer_id);
                }
                gl.e3(new rs1(this, i, tL_messages_searchGlobal, z, (byte) 2), !z ? 800L : 0L);
                if (z) {
                    this.d0 = true;
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.limit = 30;
                    tL_contacts_search.bots = true;
                    tL_contacts_search.q = this.h0;
                    ConnectionsManager.getInstance(i3).sendRequestTyped(tL_contacts_search, new hc((byte) 0), new ze2(this, tL_contacts_search, (byte) 11));
                    return;
                }
                return;
            }
        }
        tL_messages_searchGlobal.offset_rate = 0;
        tL_messages_searchGlobal.offset_id = 0;
        tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
        gl.e3(new rs1(this, i, tL_messages_searchGlobal, z, (byte) 2), !z ? 800L : 0L);
        if (z) {
        }
    }
}
