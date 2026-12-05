// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yoa extends sd9 {
    public final Context c;
    public r3a e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ bqa w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public yoa(bqa bqaVar, Context context, int i) {
        this.w = bqaVar;
        this.c = context;
        this.r = i;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final e97 E(int i) {
        return i < this.d.size() ? (e97) this.d.get(i) : (e97) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.y1;
        if (uh3.B(j)) {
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
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = 50;
        tL_messages_search.offset_id = i;
        byte b = this.r;
        if (b == 1) {
            tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterDocument();
        } else if (b == 3) {
            tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterUrl();
        } else if (b == 4) {
            tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterMusic();
        }
        tL_messages_search.q = str;
        tL_messages_search.peer = eVar.getMessagesController().j1(j);
        if (j2 != 0) {
            long e = eVar.getUserConfig().e();
            int i2 = tL_messages_search.flags;
            if (j == e) {
                tL_messages_search.flags = i2 | 4;
                tL_messages_search.saved_peer_id = eVar.getMessagesController().j1(j2);
            } else {
                tL_messages_search.flags = i2 | 2;
                tL_messages_search.top_msg_id = (int) j2;
            }
        }
        if (tL_messages_search.peer == null) {
            return;
        }
        int i3 = this.n + 1;
        this.n = i3;
        this.s++;
        this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new ae7(this, i, i3, str, (byte) 1), 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        r3a r3aVar = this.e;
        if (r3aVar != null) {
            pl.r(r3aVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        bqa bqaVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                bqaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            xoa[] xoaVarArr = bqaVar.n0;
            if (i >= xoaVarArr.length) {
                r3a r3aVar2 = new r3a(this, str, (byte) 22);
                this.e = r3aVar2;
                pl.f3(r3aVar2, 300L);
                return;
            } else {
                xoa xoaVar = xoaVarArr[i];
                if (xoaVar.F == this.r) {
                    xoaVar.w.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // yd9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // yd9
    public final int d(int i) {
        return 24;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        View view = ue9Var.a;
        bqa bqaVar = this.w;
        long j = bqaVar.m1;
        SparseArray[] sparseArrayArr = bqaVar.c1;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof vla) {
                vla vlaVar = (vla) view;
                e97 E = E(i);
                vlaVar.c(E, i != b() - 1);
                if (bqaVar.F1) {
                    vlaVar.b(sparseArrayArr[(e97.B0(E.k) > j ? 1 : (e97.B0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.f1()) >= 0, !bqaVar.e1);
                    return;
                } else {
                    vlaVar.b(false, !bqaVar.e1);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof qla)) {
                qla qlaVar = (qla) view;
                e97 E2 = E(i);
                qlaVar.f(E2, i != b() - 1);
                if (bqaVar.F1) {
                    qlaVar.e(sparseArrayArr[(e97.B0(E2.k) > j ? 1 : (e97.B0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.f1()) >= 0, !bqaVar.e1);
                    return;
                } else {
                    qlaVar.e(false, !bqaVar.e1);
                    return;
                }
            }
            return;
        }
        if (view instanceof yla) {
            yla ylaVar = (yla) view;
            e97 E3 = E(i);
            ylaVar.E = i != b() - 1;
            ylaVar.e();
            ylaVar.c0 = E3;
            ylaVar.requestLayout();
            if (bqaVar.F1) {
                ylaVar.f(sparseArrayArr[(e97.B0(E3.k) > j ? 1 : (e97.B0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.f1()) >= 0, !bqaVar.e1);
            } else {
                ylaVar.f(false, !bqaVar.e1);
            }
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        FrameLayout yj4Var;
        bqa bqaVar = this.w;
        hvb hvbVar = bqaVar.I1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            yj4Var = new vla(0, hvbVar, context);
        } else if (b == 4) {
            yj4Var = new yj4(this, context, hvbVar, b2);
        } else {
            yla ylaVar = new yla(0, hvbVar, context);
            ylaVar.setDelegate(bqaVar.Y1);
            yj4Var = ylaVar;
        }
        yj4Var.setLayoutParams(new ge9(-1, -2));
        return new dd9(yj4Var);
    }
}
