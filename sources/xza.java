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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xza extends tn9 {
    public final Context c;
    public yka e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ a1b w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public xza(a1b a1bVar, Context context, int i) {
        this.w = a1bVar;
        this.c = context;
        this.r = i;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final qh7 E(int i) {
        return i < this.d.size() ? (qh7) this.d.get(i) : (qh7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.k1;
        if (im3.B(j)) {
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
        tLMethod_messages_search.peer = eVar.getMessagesController().n1(j);
        if (j2 != 0) {
            long e = eVar.getUserConfig().e();
            int i2 = tLMethod_messages_search.flags;
            if (j == e) {
                tLMethod_messages_search.flags = i2 | 4;
                tLMethod_messages_search.saved_peer_id = eVar.getMessagesController().n1(j2);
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
        this.h = eVar.getConnectionsManager().sendRequest(tLMethod_messages_search, new qm7(this, i, i3, str, (byte) 1), 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        yka ykaVar = this.e;
        if (ykaVar != null) {
            cn.r(ykaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        a1b a1bVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                a1bVar.k1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            wza[] wzaVarArr = a1bVar.b0;
            if (i >= wzaVarArr.length) {
                yka ykaVar2 = new yka((Object) this, (Object) str, (byte) 15);
                this.e = ykaVar2;
                cn.h3(ykaVar2, 300L);
                return;
            } else {
                wza wzaVar = wzaVarArr[i];
                if (wzaVar.y == this.r) {
                    wzaVar.r.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // zn9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // zn9
    public final int d(int i) {
        return 24;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        View view = vo9Var.a;
        a1b a1bVar = this.w;
        long j = a1bVar.c1;
        SparseArray[] sparseArrayArr = a1bVar.S0;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof zwa) {
                zwa zwaVar = (zwa) view;
                qh7 E = E(i);
                zwaVar.c(E, i != b() - 1);
                if (a1bVar.r1) {
                    zwaVar.b(sparseArrayArr[(qh7.E0(E.k) > j ? 1 : (qh7.E0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.i1()) >= 0, !a1bVar.U0);
                    return;
                } else {
                    zwaVar.b(false, !a1bVar.U0);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof vwa)) {
                vwa vwaVar = (vwa) view;
                qh7 E2 = E(i);
                vwaVar.f(E2, i != b() - 1);
                if (a1bVar.r1) {
                    vwaVar.e(sparseArrayArr[(qh7.E0(E2.k) > j ? 1 : (qh7.E0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.i1()) >= 0, !a1bVar.U0);
                    return;
                } else {
                    vwaVar.e(false, !a1bVar.U0);
                    return;
                }
            }
            return;
        }
        if (view instanceof cxa) {
            cxa cxaVar = (cxa) view;
            qh7 E3 = E(i);
            cxaVar.H = i != b() - 1;
            cxaVar.e();
            cxaVar.f0 = E3;
            cxaVar.requestLayout();
            if (a1bVar.r1) {
                cxaVar.f(sparseArrayArr[(qh7.E0(E3.k) > j ? 1 : (qh7.E0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.i1()) >= 0, !a1bVar.U0);
            } else {
                cxaVar.f(false, !a1bVar.U0);
            }
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        FrameLayout op4Var;
        a1b a1bVar = this.w;
        z6c z6cVar = a1bVar.u1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            op4Var = new zwa(0, z6cVar, context);
        } else if (b == 4) {
            op4Var = new op4(this, context, z6cVar, b2);
        } else {
            cxa cxaVar = new cxa(0, z6cVar, context);
            cxaVar.setDelegate(a1bVar.J1);
            op4Var = cxaVar;
        }
        op4Var.setLayoutParams(new ho9(-1, -2));
        return new en9(op4Var);
    }
}
