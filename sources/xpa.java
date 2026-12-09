// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xpa extends gf9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final /* synthetic */ kra r;

    public xpa(kra kraVar, Context context) {
        this.r = kraVar;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return i == 14 || i == 25;
    }

    public final void E(long j) {
        e eVar = this.r.y1;
        if (this.e) {
            return;
        }
        TLRPC.TL_messages_getCommonChats tL_messages_getCommonChats = new TLRPC.TL_messages_getCommonChats();
        TLRPC.InputUser o1 = eVar.getMessagesController().o1(F());
        tL_messages_getCommonChats.user_id = o1;
        if (o1 instanceof TLRPC.TL_inputUserEmpty) {
            return;
        }
        tL_messages_getCommonChats.limit = 100;
        tL_messages_getCommonChats.max_id = j;
        this.e = true;
        f();
        this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new uu9(this, (byte) 3));
        eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
    }

    public final long F() {
        kra kraVar = this.r;
        long j = kraVar.m1;
        return gi3.B(j) ? kraVar.y1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id : j;
    }

    public final boolean G() {
        TLRPC.User X1;
        return (this.d.isEmpty() || (X1 = this.r.y1.getMessagesController().X1(Long.valueOf(F()))) == null || X1.bot || X1.self || bkc.z(X1)) ? false : true;
    }

    @Override // mf9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty() && !this.e) {
            return 1;
        }
        int size = arrayList.size();
        if (arrayList.isEmpty()) {
            return size;
        }
        if (G()) {
            size++;
        }
        return !this.h ? size + 1 : size;
    }

    @Override // mf9
    public final int d(int i) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty() && !this.e) {
            return 15;
        }
        if (G()) {
            if (i == 0) {
                return 25;
            }
            i--;
        }
        return i < arrayList.size() ? 14 : 16;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 != 14) {
            if (i2 == 25 && (view instanceof gp6)) {
                ((gp6) view).b(R.drawable.msg_groups_create, 5, kh6.a0(null, null, 2131751703, bkc.k(this.r.y1.getMessagesController().X1(Long.valueOf(F())), true)), true);
                return;
            }
            return;
        }
        if (view instanceof m39) {
            m39 m39Var = (m39) view;
            if (G()) {
                i--;
            }
            ArrayList arrayList = this.d;
            m39Var.x((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
            m39Var.M = (i == arrayList.size() - 1 && this.h) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        m39 m39Var;
        kra kraVar = this.r;
        iwb iwbVar = kraVar.I1;
        Context context = this.c;
        if (i == 14) {
            m39 m39Var2 = new m39(context, iwbVar);
            m39Var2.F0 = true;
            m39Var = m39Var2;
        } else {
            if (i == 15) {
                wi H = kra.H(6, kraVar.m1, iwbVar, context);
                H.setLayoutParams(new uf9(-1, -1));
                return new re9(H);
            }
            if (i != 25) {
                bo4 bo4Var = new bo4(context, iwbVar);
                bo4Var.setIsSingleCell(true);
                bo4Var.x = false;
                bo4Var.setViewType(1);
                m39Var = bo4Var;
            } else {
                gp6 gp6Var = new gp6(context, iwbVar);
                gp6Var.a(nwb.v6, nwb.u6);
                gp6Var.setTextLeft(bm.C);
                m39Var = gp6Var;
            }
        }
        return j07.h(m39Var, m39Var, -1, -2);
    }
}
