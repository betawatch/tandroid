// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vfa extends gf9 {
    public final /* synthetic */ iwb c;
    public final /* synthetic */ List d;
    public final /* synthetic */ xi7 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ TLRPC.Peer h;

    public vfa(iwb iwbVar, List list, xi7 xi7Var, int i, TLRPC.Peer peer) {
        this.c = iwbVar;
        this.d = list;
        this.e = xi7Var;
        this.f = i;
        this.h = peer;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override // mf9
    public final int b() {
        return this.d.size();
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        zfa zfaVar = (zfa) ig9Var.a;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) this.d.get(i);
        TLRPC.Peer peer = tL_sendAsPeer.peer;
        long j = peer.channel_id;
        long j2 = j != 0 ? -j : 0L;
        if (j2 == 0) {
            long j3 = peer.user_id;
            if (j3 != 0) {
                j2 = j3;
            }
        }
        TLRPC.Peer peer2 = this.h;
        boolean z = true;
        xi7 xi7Var = this.e;
        if (j2 >= 0) {
            TLRPC.User X1 = xi7Var.X1(Long.valueOf(j2));
            if (X1 != null) {
                zfaVar.b.setText(bkc.r(X1));
                zfaVar.c.setText(kh6.M0(2131742934, null));
                zfaVar.a.setAvatar(X1);
            }
            iua iuaVar = zfaVar.a;
            if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
                z = false;
            }
            iuaVar.a(z, false);
            return;
        }
        TLRPC.Chat M0 = xi7Var.M0(Long.valueOf(-j2));
        if (M0 != null) {
            if (tL_sendAsPeer.premium_required) {
                StringBuilder sb = new StringBuilder();
                String str = M0.title;
                TextView textView = zfaVar.b;
                sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.f - bm.M(100.0f), TextUtils.TruncateAt.END));
                sb.append(" d");
                SpannableString spannableString = new SpannableString(sb.toString());
                wo2 wo2Var = new wo2(R.drawable.msg_mini_premiumlock, 0);
                wo2Var.n = 1;
                wo2Var.c(bm.M(14.0f));
                wo2Var.a(nwb.C6);
                spannableString.setSpan(wo2Var, spannableString.length() - 1, spannableString.length(), 33);
                textView.setEllipsize(null);
                textView.setText(spannableString);
            } else {
                zfaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                zfaVar.b.setText(M0.title);
            }
            zfaVar.c.setText(kh6.G(M0.participants_count, (!we2.T(M0) || M0.megagroup) ? "Members" : "Subscribers", new Object[0]));
            zfaVar.a.setAvatar(M0);
        }
        iua iuaVar2 = zfaVar.a;
        if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
            z = false;
        }
        iuaVar2.a(z, false);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        return new re9(new zfa(viewGroup.getContext(), this.c));
    }
}
