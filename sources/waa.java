// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class waa implements TextWatcher {
    public final du9 a = new du9(this, 25);
    public final /* synthetic */ dba b;

    public waa(dba dbaVar) {
        this.b = dbaVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        dba dbaVar = this.b;
        String obj = dbaVar.T1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        cba cbaVar = dbaVar.X1;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = cbaVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        cbaVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                cbaVar.r = false;
                if (cbaVar.n >= 0) {
                    ConnectionsManager.getInstance(cbaVar.a).cancelRequest(cbaVar.n, true);
                    cbaVar.n = -1;
                }
                cbaVar.f = false;
                cbaVar.d.clear();
                cbaVar.h = false;
            } else {
                cbaVar.r = true;
                cbaVar.h = false;
            }
            cbaVar.b();
        }
        vjc vjcVar = dbaVar.Z1;
        if (vjcVar != null) {
            vjcVar.O(true);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        du9 du9Var = this.a;
        if (length <= 0) {
            bm.r(du9Var);
            a();
        } else {
            bm.r(du9Var);
            bm.g3(du9Var, 300L);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
