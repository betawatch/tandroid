// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class x0b extends to9 {
    public final Context c;
    public aha e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ a2b w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public x0b(a2b a2bVar, Context context, int i) {
        this.w = a2bVar;
        this.c = context;
        this.r = i;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final fi7 E(int i) {
        return i < this.d.size() ? (fi7) this.d.get(i) : (fi7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.k1;
        if (km3.B(j)) {
            return;
        }
        if (this.h != 0) {
            eVar.getConnectionsManager().cancelRequest(this.h, true);
            this.h = 0;
            this.s--;
        }
        if (str == null || str.length() == 0) {
            this.f.clear();
            this.n = 0;
            f();
            return;
        }
        TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
        tLMethod_messages_search.limit = 50;
        tLMethod_messages_search.offset_id = i;
        byte b = this.r;
        if (b == 1) {
            tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterDocument();
        } else if (b == 3) {
            tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterUrl();
        } else if (b == 4) {
            tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterMusic();
        }
        tLMethod_messages_search.q = str;
        tLMethod_messages_search.peer = eVar.getMessagesController().m1(j);
        if (j2 != 0) {
            long e = eVar.getUserConfig().e();
            int i2 = tLMethod_messages_search.flags;
            if (j == e) {
                tLMethod_messages_search.flags = i2 | 4;
                tLMethod_messages_search.saved_peer_id = eVar.getMessagesController().m1(j2);
            } else {
                tLMethod_messages_search.flags = i2 | 2;
                tLMethod_messages_search.top_msg_id = (int) j2;
            }
        }
        if (tLMethod_messages_search.peer == null) {
            return;
        }
        int i3 = this.n + 1;
        this.n = i3;
        this.s++;
        this.h = eVar.getConnectionsManager().sendRequest(tLMethod_messages_search, new fn7(this, i, i3, str, (byte) 1), 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        aha ahaVar = this.e;
        if (ahaVar != null) {
            cn.r(ahaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        a2b a2bVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                a2bVar.k1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            w0b[] w0bVarArr = a2bVar.b0;
            if (i >= w0bVarArr.length) {
                aha ahaVar2 = new aha((Object) this, (Object) str, (byte) 19);
                this.e = ahaVar2;
                cn.h3(ahaVar2, 300L);
                return;
            } else {
                w0b w0bVar = w0bVarArr[i];
                if (w0bVar.y == this.r) {
                    w0bVar.r.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // zo9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // zo9
    public final int d(int i) {
        return 24;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        View view = vp9Var.a;
        a2b a2bVar = this.w;
        long j = a2bVar.c1;
        SparseArray[] sparseArrayArr = a2bVar.S0;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof aya) {
                aya ayaVar = (aya) view;
                fi7 E = E(i);
                ayaVar.c(E, i != b() - 1);
                if (a2bVar.r1) {
                    ayaVar.b(sparseArrayArr[(fi7.E0(E.k) > j ? 1 : (fi7.E0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.i1()) >= 0, !a2bVar.U0);
                    return;
                } else {
                    ayaVar.b(false, !a2bVar.U0);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof wxa)) {
                wxa wxaVar = (wxa) view;
                fi7 E2 = E(i);
                wxaVar.f(E2, i != b() - 1);
                if (a2bVar.r1) {
                    wxaVar.e(sparseArrayArr[(fi7.E0(E2.k) > j ? 1 : (fi7.E0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.i1()) >= 0, !a2bVar.U0);
                    return;
                } else {
                    wxaVar.e(false, !a2bVar.U0);
                    return;
                }
            }
            return;
        }
        if (view instanceof dya) {
            dya dyaVar = (dya) view;
            fi7 E3 = E(i);
            dyaVar.H = i != b() - 1;
            dyaVar.e();
            dyaVar.f0 = E3;
            dyaVar.requestLayout();
            if (a2bVar.r1) {
                dyaVar.f(sparseArrayArr[(fi7.E0(E3.k) > j ? 1 : (fi7.E0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.i1()) >= 0, !a2bVar.U0);
            } else {
                dyaVar.f(false, !a2bVar.U0);
            }
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        FrameLayout qp4Var;
        a2b a2bVar = this.w;
        h8c h8cVar = a2bVar.u1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            qp4Var = new aya(0, h8cVar, context);
        } else if (b == 4) {
            qp4Var = new qp4(this, context, h8cVar, b2);
        } else {
            dya dyaVar = new dya(0, h8cVar, context);
            dyaVar.setDelegate(a2bVar.J1);
            qp4Var = dyaVar;
        }
        qp4Var.setLayoutParams(new hp9(-1, -2));
        return new eo9(qp4Var);
    }
}
