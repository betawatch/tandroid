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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wka extends t99 {
    public final Context c;
    public naa e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ zla w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public wka(zla zlaVar, Context context, int i) {
        this.w = zlaVar;
        this.c = context;
        this.r = i;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final s67 E(int i) {
        return i < this.d.size() ? (s67) this.d.get(i) : (s67) this.f.get(i - this.d.size());
    }

    public final void F(final int i, long j, long j2, final String str) {
        e eVar = this.w.y1;
        if (fh3.B(j)) {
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
        tL_messages_search.peer = eVar.getMessagesController().k1(j);
        if (j2 != 0) {
            long e = eVar.getUserConfig().e();
            int i2 = tL_messages_search.flags;
            if (j == e) {
                tL_messages_search.flags = i2 | 4;
                tL_messages_search.saved_peer_id = eVar.getMessagesController().k1(j2);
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
        this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new RequestDelegate() { // from class: vka
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                ArrayList arrayList = new ArrayList();
                wka wkaVar = wka.this;
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i4 = 0; i4 < messages_messages.messages.size(); i4++) {
                        TLRPC.Message message = messages_messages.messages.get(i4);
                        int i5 = i;
                        if (i5 == 0 || message.id <= i5) {
                            arrayList.add(new s67(wkaVar.w.y1.getCurrentAccount(), message, false, true));
                        }
                    }
                }
                hm.c3(new yha(wkaVar, i3, arrayList, str, (byte) 3));
            }
        }, 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        naa naaVar = this.e;
        if (naaVar != null) {
            hm.r(naaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        zla zlaVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                zlaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            uka[] ukaVarArr = zlaVar.n0;
            if (i >= ukaVarArr.length) {
                naa naaVar2 = new naa(this, str, (byte) 8);
                this.e = naaVar2;
                hm.d3(naaVar2, 300L);
                return;
            } else {
                uka ukaVar = ukaVarArr[i];
                if (ukaVar.F == this.r) {
                    ukaVar.w.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // aa9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // aa9
    public final int d(int i) {
        return 24;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        View view = xa9Var.a;
        zla zlaVar = this.w;
        long j = zlaVar.m1;
        SparseArray[] sparseArrayArr = zlaVar.c1;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof tha) {
                tha thaVar = (tha) view;
                s67 E = E(i);
                thaVar.c(E, i != b() - 1);
                if (zlaVar.F1) {
                    thaVar.b(sparseArrayArr[(s67.B0(E.k) > j ? 1 : (s67.B0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.e1()) >= 0, !zlaVar.e1);
                    return;
                } else {
                    thaVar.b(false, !zlaVar.e1);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof pha)) {
                pha phaVar = (pha) view;
                s67 E2 = E(i);
                phaVar.f(E2, i != b() - 1);
                if (zlaVar.F1) {
                    phaVar.e(sparseArrayArr[(s67.B0(E2.k) > j ? 1 : (s67.B0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.e1()) >= 0, !zlaVar.e1);
                    return;
                } else {
                    phaVar.e(false, !zlaVar.e1);
                    return;
                }
            }
            return;
        }
        if (view instanceof wha) {
            wha whaVar = (wha) view;
            s67 E3 = E(i);
            whaVar.E = i != b() - 1;
            whaVar.e();
            whaVar.c0 = E3;
            whaVar.requestLayout();
            if (zlaVar.F1) {
                whaVar.f(sparseArrayArr[(s67.B0(E3.k) > j ? 1 : (s67.B0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.e1()) >= 0, !zlaVar.e1);
            } else {
                whaVar.f(false, !zlaVar.e1);
            }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        FrameLayout yh4Var;
        zla zlaVar = this.w;
        wqb wqbVar = zlaVar.I1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            yh4Var = new tha(0, wqbVar, context);
        } else if (b == 4) {
            yh4Var = new yh4(this, context, wqbVar, b2);
        } else {
            wha whaVar = new wha(0, wqbVar, context);
            whaVar.setDelegate(zlaVar.W1);
            yh4Var = whaVar;
        }
        yh4Var.setLayoutParams(new ja9(-1, -2));
        return new e99(yh4Var);
    }
}
