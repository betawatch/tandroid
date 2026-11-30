// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vla extends qa9 {
    public final Context c;
    public yaa e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ yma w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public vla(yma ymaVar, Context context, int i) {
        this.w = ymaVar;
        this.c = context;
        this.r = i;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final a77 E(int i) {
        return i < this.d.size() ? (a77) this.d.get(i) : (a77) this.f.get(i - this.d.size());
    }

    public final void F(final int i, long j, long j2, final String str) {
        e eVar = this.w.y1;
        if (ig3.B(j)) {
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
        final int i3 = this.n + 1;
        this.n = i3;
        this.s++;
        this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new RequestDelegate() { // from class: ula
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                ArrayList arrayList = new ArrayList();
                vla vlaVar = vla.this;
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i4 = 0; i4 < messages_messages.messages.size(); i4++) {
                        TLRPC.Message message = messages_messages.messages.get(i4);
                        int i5 = i;
                        if (i5 == 0 || message.id <= i5) {
                            arrayList.add(new a77(vlaVar.w.y1.getCurrentAccount(), message, false, true));
                        }
                    }
                }
                hl.d3(new lja((byte) 2, i3, str, vlaVar, arrayList));
            }
        }, 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        yaa yaaVar = this.e;
        if (yaaVar != null) {
            hl.r(yaaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        yma ymaVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                ymaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            tla[] tlaVarArr = ymaVar.n0;
            if (i >= tlaVarArr.length) {
                yaa yaaVar2 = new yaa((Object) this, (Object) str, (byte) 11);
                this.e = yaaVar2;
                hl.e3(yaaVar2, 300L);
                return;
            } else {
                tla tlaVar = tlaVarArr[i];
                if (tlaVar.F == this.r) {
                    tlaVar.w.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // xa9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // xa9
    public final int d(int i) {
        return 24;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        View view = ub9Var.a;
        yma ymaVar = this.w;
        long j = ymaVar.m1;
        SparseArray[] sparseArrayArr = ymaVar.c1;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof sia) {
                sia siaVar = (sia) view;
                a77 E = E(i);
                siaVar.c(E, i != b() - 1);
                if (ymaVar.F1) {
                    siaVar.b(sparseArrayArr[(a77.B0(E.k) > j ? 1 : (a77.B0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.e1()) >= 0, !ymaVar.e1);
                    return;
                } else {
                    siaVar.b(false, !ymaVar.e1);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof oia)) {
                oia oiaVar = (oia) view;
                a77 E2 = E(i);
                oiaVar.f(E2, i != b() - 1);
                if (ymaVar.F1) {
                    oiaVar.e(sparseArrayArr[(a77.B0(E2.k) > j ? 1 : (a77.B0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.e1()) >= 0, !ymaVar.e1);
                    return;
                } else {
                    oiaVar.e(false, !ymaVar.e1);
                    return;
                }
            }
            return;
        }
        if (view instanceof via) {
            via viaVar = (via) view;
            a77 E3 = E(i);
            viaVar.E = i != b() - 1;
            viaVar.e();
            viaVar.c0 = E3;
            viaVar.requestLayout();
            if (ymaVar.F1) {
                viaVar.f(sparseArrayArr[(a77.B0(E3.k) > j ? 1 : (a77.B0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.e1()) >= 0, !ymaVar.e1);
            } else {
                viaVar.f(false, !ymaVar.e1);
            }
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        FrameLayout vh4Var;
        yma ymaVar = this.w;
        trb trbVar = ymaVar.I1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            vh4Var = new sia(0, trbVar, context);
        } else if (b == 4) {
            vh4Var = new vh4(this, context, trbVar, b2);
        } else {
            via viaVar = new via(0, trbVar, context);
            viaVar.setDelegate(ymaVar.W1);
            vh4Var = viaVar;
        }
        vh4Var.setLayoutParams(new gb9(-1, -2));
        return new ba9(vh4Var);
    }
}
