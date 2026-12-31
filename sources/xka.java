// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xka extends qb9 {
    public final Context c;
    public s2a e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ tla w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public xka(tla tlaVar, Context context, int i) {
        this.w = tlaVar;
        this.c = context;
        this.r = i;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final z77 E(int i) {
        return i < this.d.size() ? (z77) this.d.get(i) : (z77) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.k1;
        if (nth.B(j)) {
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
        lee leeVar = new lee();
        leeVar.limit = 50;
        leeVar.offset_id = i;
        byte b = this.r;
        if (b == 1) {
            leeVar.filter = new sic();
        } else if (b == 3) {
            leeVar.filter = new ajc();
        } else if (b == 4) {
            leeVar.filter = new uic();
        }
        leeVar.q = str;
        leeVar.peer = eVar.getMessagesController().n1(j);
        if (j2 != 0) {
            long e = eVar.getUserConfig().e();
            int i2 = leeVar.flags;
            if (j == e) {
                leeVar.flags = i2 | 4;
                leeVar.saved_peer_id = eVar.getMessagesController().n1(j2);
            } else {
                leeVar.flags = i2 | 2;
                leeVar.top_msg_id = (int) j2;
            }
        }
        if (leeVar.peer == null) {
            return;
        }
        int i3 = this.n + 1;
        this.n = i3;
        this.s++;
        this.h = eVar.getConnectionsManager().sendRequest(leeVar, new uc7(this, i, i3, str, (byte) 1), 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        s2a s2aVar = this.e;
        if (s2aVar != null) {
            pm.r(s2aVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        tla tlaVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                tlaVar.k1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            wka[] wkaVarArr = tlaVar.b0;
            if (i >= wkaVarArr.length) {
                s2a s2aVar2 = new s2a((Object) this, (Object) str, (byte) 19);
                this.e = s2aVar2;
                pm.i3(s2aVar2, 300L);
                return;
            } else {
                wka wkaVar = wkaVarArr[i];
                if (wkaVar.y == this.r) {
                    wkaVar.r.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // vb9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // vb9
    public final int d(int i) {
        return 24;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        View view = rc9Var.a;
        tla tlaVar = this.w;
        long j = tlaVar.c1;
        SparseArray[] sparseArrayArr = tlaVar.S0;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof qia) {
                qia qiaVar = (qia) view;
                z77 E = E(i);
                qiaVar.c(E, i != b() - 1);
                if (tlaVar.r1) {
                    qiaVar.b(sparseArrayArr[(z77.E0(E.k) > j ? 1 : (z77.E0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.j1()) >= 0, !tlaVar.U0);
                    return;
                } else {
                    qiaVar.b(false, !tlaVar.U0);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof mia)) {
                mia miaVar = (mia) view;
                z77 E2 = E(i);
                miaVar.f(E2, i != b() - 1);
                if (tlaVar.r1) {
                    miaVar.e(sparseArrayArr[(z77.E0(E2.k) > j ? 1 : (z77.E0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.j1()) >= 0, !tlaVar.U0);
                    return;
                } else {
                    miaVar.e(false, !tlaVar.U0);
                    return;
                }
            }
            return;
        }
        if (view instanceof tia) {
            tia tiaVar = (tia) view;
            z77 E3 = E(i);
            tiaVar.H = i != b() - 1;
            tiaVar.e();
            tiaVar.f0 = E3;
            tiaVar.requestLayout();
            if (tlaVar.r1) {
                tiaVar.f(sparseArrayArr[(z77.E0(E3.k) > j ? 1 : (z77.E0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.j1()) >= 0, !tlaVar.U0);
            } else {
                tiaVar.f(false, !tlaVar.U0);
            }
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        FrameLayout cj4Var;
        tla tlaVar = this.w;
        wue wueVar = tlaVar.u1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            cj4Var = new qia(0, wueVar, context);
        } else if (b == 4) {
            cj4Var = new cj4(this, context, wueVar, (byte) 2);
        } else {
            tia tiaVar = new tia(0, wueVar, context);
            tiaVar.setDelegate(tlaVar.J1);
            cj4Var = tiaVar;
        }
        cj4Var.setLayoutParams(new dc9(-1, -2));
        return new bb9(cj4Var);
    }
}
