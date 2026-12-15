// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wga extends dg9 {
    public final /* synthetic */ ayb c;
    public final /* synthetic */ List d;
    public final /* synthetic */ mj7 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ TLRPC.Peer h;

    public wga(ayb aybVar, List list, mj7 mj7Var, int i, TLRPC.Peer peer) {
        this.c = aybVar;
        this.d = list;
        this.e = mj7Var;
        this.f = i;
        this.h = peer;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    @Override // jg9
    public final int b() {
        return this.d.size();
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        aha ahaVar = (aha) fh9Var.a;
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
        mj7 mj7Var = this.e;
        if (j2 >= 0) {
            TLRPC.User X1 = mj7Var.X1(Long.valueOf(j2));
            if (X1 != null) {
                ahaVar.b.setText(tlc.r(X1));
                ahaVar.c.setText(ii6.M0(2131742903, null));
                ahaVar.a.setAvatar(X1);
            }
            nva nvaVar = ahaVar.a;
            if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
                z = false;
            }
            nvaVar.a(z, false);
            return;
        }
        TLRPC.Chat M0 = mj7Var.M0(Long.valueOf(-j2));
        if (M0 != null) {
            if (tL_sendAsPeer.premium_required) {
                StringBuilder sb = new StringBuilder();
                String str = M0.title;
                TextView textView = ahaVar.b;
                sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.f - bm.M(100.0f), TextUtils.TruncateAt.END));
                sb.append(" d");
                SpannableString spannableString = new SpannableString(sb.toString());
                ip2 ip2Var = new ip2(R.drawable.msg_mini_premiumlock, 0);
                ip2Var.n = 1;
                ip2Var.c(bm.M(14.0f));
                ip2Var.a(eyb.w6);
                spannableString.setSpan(ip2Var, spannableString.length() - 1, spannableString.length(), 33);
                textView.setEllipsize(null);
                textView.setText(spannableString);
            } else {
                ahaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                ahaVar.b.setText(M0.title);
            }
            ahaVar.c.setText(ii6.G(M0.participants_count, (!bf2.T(M0) || M0.megagroup) ? "Members" : "Subscribers", new Object[0]));
            ahaVar.a.setAvatar(M0);
        }
        nva nvaVar2 = ahaVar.a;
        if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
            z = false;
        }
        nvaVar2.a(z, false);
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        return new of9(new aha(viewGroup.getContext(), this.c));
    }
}
