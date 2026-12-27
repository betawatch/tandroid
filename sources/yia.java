// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yia implements TextWatcher {
    public final xia a = new xia(this, 0);
    public final /* synthetic */ fja b;

    public yia(fja fjaVar) {
        this.b = fjaVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        fja fjaVar = this.b;
        String obj = fjaVar.W1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        eja ejaVar = fjaVar.a2;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = ejaVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        ejaVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                ejaVar.r = false;
                if (ejaVar.n >= 0) {
                    ConnectionsManager.getInstance(ejaVar.a).cancelRequest(ejaVar.n, true);
                    ejaVar.n = -1;
                }
                ejaVar.f = false;
                ejaVar.d.clear();
                ejaVar.h = false;
            } else {
                ejaVar.r = true;
                ejaVar.h = false;
            }
            ejaVar.b();
        }
        kce kceVar = fjaVar.c2;
        if (kceVar != null) {
            kceVar.O(true);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        xia xiaVar = this.a;
        if (length <= 0) {
            an.r(xiaVar);
            a();
        } else {
            an.r(xiaVar);
            an.i3(xiaVar, 300L);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
