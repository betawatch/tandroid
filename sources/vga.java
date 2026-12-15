// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vga extends cg9 {
    public final /* synthetic */ yxb c;
    public final /* synthetic */ List d;
    public final /* synthetic */ lj7 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ TLRPC.Peer h;

    public vga(yxb yxbVar, List list, lj7 lj7Var, int i, TLRPC.Peer peer) {
        this.c = yxbVar;
        this.d = list;
        this.e = lj7Var;
        this.f = i;
        this.h = peer;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    @Override // ig9
    public final int b() {
        return this.d.size();
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        zga zgaVar = (zga) eh9Var.a;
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
        lj7 lj7Var = this.e;
        if (j2 >= 0) {
            TLRPC.User X1 = lj7Var.X1(Long.valueOf(j2));
            if (X1 != null) {
                zgaVar.b.setText(rlc.r(X1));
                zgaVar.c.setText(hi6.M0(2131742903, null));
                zgaVar.a.setAvatar(X1);
            }
            mva mvaVar = zgaVar.a;
            if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
                z = false;
            }
            mvaVar.a(z, false);
            return;
        }
        TLRPC.Chat M0 = lj7Var.M0(Long.valueOf(-j2));
        if (M0 != null) {
            if (tL_sendAsPeer.premium_required) {
                StringBuilder sb = new StringBuilder();
                String str = M0.title;
                TextView textView = zgaVar.b;
                sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.f - bm.M(100.0f), TextUtils.TruncateAt.END));
                sb.append(" d");
                SpannableString spannableString = new SpannableString(sb.toString());
                ip2 ip2Var = new ip2(R.drawable.msg_mini_premiumlock, 0);
                ip2Var.n = 1;
                ip2Var.c(bm.M(14.0f));
                ip2Var.a(cyb.w6);
                spannableString.setSpan(ip2Var, spannableString.length() - 1, spannableString.length(), 33);
                textView.setEllipsize(null);
                textView.setText(spannableString);
            } else {
                zgaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                zgaVar.b.setText(M0.title);
            }
            zgaVar.c.setText(hi6.G(M0.participants_count, (!bf2.T(M0) || M0.megagroup) ? "Members" : "Subscribers", new Object[0]));
            zgaVar.a.setAvatar(M0);
        }
        mva mvaVar2 = zgaVar.a;
        if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
            z = false;
        }
        mvaVar2.a(z, false);
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        return new nf9(new zga(viewGroup.getContext(), this.c));
    }
}
