// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dm1 b;

    public /* synthetic */ wl1(dm1 dm1Var, byte b) {
        this.a = b;
        this.b = dm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        s67 s67Var;
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletTransaction wallettransaction2;
        wl1 wl1Var;
        switch (this.a) {
            case 0:
                am1 am1Var = this.b.g1;
                e w = am1Var != null ? am1Var.w() : null;
                if (w == null) {
                    w = LaunchActivity.S();
                }
                if (w != null) {
                    w.presentFragment(new ytc());
                    break;
                }
                break;
            case 1:
                dm1 dm1Var = this.b;
                if (dm1Var.U() && (s67Var = dm1Var.Q0) != null && s67Var.k != null) {
                    c C = c.C(dm1Var.I);
                    TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) s67Var.k.action;
                    boolean z = s67Var.O3() && s67Var.k.send_state == 2;
                    boolean z2 = s67Var.O3() && s67Var.k.send_state == 1;
                    dm1Var.playSoundEffect(0);
                    TLRPC.Message message = s67Var.k;
                    if (message != null) {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer2 = (TLRPC.TL_messageActionGramTransfer) messageAction;
                            if (!TextUtils.isEmpty(tL_messageActionGramTransfer2.transaction_id) && C.n != null) {
                                for (int i = 0; i < C.n.c.size(); i++) {
                                    wallettransaction = (TL_wallet.walletTransaction) C.n.c.get(i);
                                    if (TextUtils.equals(wallettransaction.id, tL_messageActionGramTransfer2.transaction_id)) {
                                        if (wallettransaction == null) {
                                            if ((!z2 && !TextUtils.isEmpty(tL_messageActionGramTransfer.transaction_id)) || tL_messageActionGramTransfer.comment_encrypted_preparing) {
                                                wallettransaction = new TL_wallet.walletTransaction();
                                                wallettransaction.id = tL_messageActionGramTransfer.transaction_id;
                                                wallettransaction.failed = z;
                                                wallettransaction.pending = z2;
                                                wallettransaction.incoming = !s67Var.O3();
                                                wallettransaction.comment = tL_messageActionGramTransfer.comment;
                                                wallettransaction.comment_encrypted = tL_messageActionGramTransfer.comment_encrypted;
                                                wallettransaction.comment_encrypted_preparing = tL_messageActionGramTransfer.comment_encrypted_preparing;
                                                wallettransaction.amount = tL_messageActionGramTransfer.amount;
                                                if (TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name) || !nec.C(s67.B0(s67Var.k))) {
                                                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                                                    wallettransaction.peer = wallettransactionpeeruser;
                                                    wallettransactionpeeruser.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransactionpeeruser.user_id = s67.B0(s67Var.k);
                                                } else {
                                                    TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = new TL_wallet.walletTransactionPeerOnramp();
                                                    wallettransactionpeeronramp.provider_name = tL_messageActionGramTransfer.onramp_provider_name;
                                                    wallettransactionpeeronramp.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransaction.peer = wallettransactionpeeronramp;
                                                }
                                                wallettransaction.preview = true;
                                                wallettransaction.date = s67Var.k.date;
                                            }
                                        }
                                        wallettransaction2 = wallettransaction;
                                        wl1Var = new wl1(dm1Var, (byte) 0);
                                        if (!dm1Var.Q0.O3() || !ye7.t1(dm1Var.I).v3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            ytc.I0(dm1Var.getContext(), dm1Var.I, wallettransaction2, null, null, null, wl1Var, dm1Var.h1);
                                            break;
                                        } else {
                                            ye7.t1(dm1Var.I).w4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = dm1Var.getContext();
                                            int i2 = dm1Var.I;
                                            wqb wqbVar = dm1Var.h1;
                                            my0 h = mk9.h(1, wqbVar, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int L = hm.L(16.0f);
                                            int i3 = brb.h5;
                                            Drawable b0 = brb.b0(L, brb.v0(i3, wqbVar));
                                            wrb M = asb.M(i3);
                                            frameLayout.setBackground(b0);
                                            asb.j(frameLayout, b0, M, null, wqbVar);
                                            frameLayout.setPadding(hm.L(36.0f), 0, hm.L(36.0f), hm.L(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, dve.c(-2.0f, -1));
                                            linearLayout.addView(new evc(op7.E1, context, false), dve.t(op7.E1, op7.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(nd6.M0(2131742734, null));
                                            asb.X(textView, brb.j5, wqbVar);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(hm.n1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView m = um8.m(linearLayout, textView, dve.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            double d = ye7.t1(i2).m4.k.i;
                                            m.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? nd6.M0(2131742733, null) : nd6.a0(null, null, 2131742732, c.w(1000000000L, false), String.format(nd6.D0().y, "%.2f", Double.valueOf(d))));
                                            asb.X(m, brb.r5, wqbVar);
                                            m.setTextSize(1, 14.0f);
                                            m.setGravity(17);
                                            m.setLineSpacing(hm.L(1.0f), 1.0f);
                                            linearLayout.addView(m, dve.t(-1, -2, 1, 0, 0, 0, 24));
                                            rtc rtcVar = new rtc(context, wqbVar);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131742731, null));
                                            do2 do2Var = new do2(R.drawable.mini_attach, 2);
                                            do2Var.c(hm.L(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(do2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new do2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            rtcVar.setPadding(hm.L(0.0f), hm.L(8.0f), hm.L(0.0f), hm.L(8.0f));
                                            rtcVar.a(R.drawable.wallet_intro_telegram, nd6.M0(2131742621, null), spannableStringBuilder);
                                            ImageView imageView = rtcVar.b;
                                            int i4 = brb.n6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            asb.s(imageView, i4, wqbVar, mode);
                                            linearLayout.addView(rtcVar, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            rtc rtcVar2 = new rtc(context, wqbVar);
                                            rtcVar2.setPadding(hm.L(0.0f), hm.L(8.0f), hm.L(0.0f), hm.L(8.0f));
                                            rtcVar2.a(R.drawable.wallet_intro_trade, nd6.M0(2131742587, null), nd6.M0(2131742729, null));
                                            asb.s(rtcVar2.b, i4, wqbVar, mode);
                                            linearLayout.addView(rtcVar2, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            rtc rtcVar3 = new rtc(context, wqbVar);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(nd6.M0(2131742730, null));
                                            do2 do2Var2 = new do2(R.drawable.wallet_intro_chats, 2);
                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("💬");
                                            spannableStringBuilder2.setSpan(do2Var2, indexOf3, indexOf3 + 2, 33);
                                            int indexOf4 = spannableStringBuilder2.toString().indexOf("⋮");
                                            spannableStringBuilder2.setSpan(new do2(R.drawable.wallet_intro_options, 2), indexOf4, indexOf4 + 1, 33);
                                            int indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→");
                                            while (indexOf5 >= 0) {
                                                int i5 = indexOf5 + 1;
                                                spannableStringBuilder2.setSpan(new do2(R.drawable.wallet_intro_arrow, 2), indexOf5, i5, 33);
                                                indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→", i5);
                                            }
                                            rtcVar3.setPadding(hm.L(0.0f), hm.L(8.0f), hm.L(0.0f), hm.L(8.0f));
                                            rtcVar3.a(R.drawable.wallet_intro_store, nd6.M0(2131742607, null), spannableStringBuilder2);
                                            asb.s(rtcVar3.b, brb.n6, wqbVar, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(rtcVar3, dve.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            c61 i6 = yqb.i(24, wqbVar, context, true);
                                            i6.setText(nd6.M0(2131742719, null));
                                            linearLayout.addView(i6, dve.t(-1, 48, 1, 0, 0, 0, 0));
                                            s1f.b(i6, 0.02f, 1.1f);
                                            h.O = frameLayout;
                                            my0[] my0VarArr = {h};
                                            my0VarArr[0].s0(true);
                                            my0VarArr[0].J();
                                            i6.setOnClickListener(new g5(my0VarArr, (byte) 8));
                                            my0VarArr[0].show();
                                            my0VarArr[0].n(new tv0(dm1Var, wallettransaction2, wl1Var, (byte) 23));
                                            break;
                                        }
                                    }
                                }
                            }
                            if (s67Var.k.random_id != 0) {
                                ArrayList arrayList = C.p;
                                int size = arrayList.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj = arrayList.get(i7);
                                    i7++;
                                    wallettransaction = (TL_wallet.walletTransaction) obj;
                                    ArrayList arrayList2 = arrayList;
                                    if (wallettransaction.random_id != s67Var.k.random_id) {
                                        arrayList = arrayList2;
                                    } else {
                                        if (wallettransaction == null) {
                                        }
                                        wallettransaction2 = wallettransaction;
                                        wl1Var = new wl1(dm1Var, (byte) 0);
                                        if (!dm1Var.Q0.O3()) {
                                        }
                                        ytc.I0(dm1Var.getContext(), dm1Var.I, wallettransaction2, null, null, null, wl1Var, dm1Var.h1);
                                    }
                                }
                            }
                        }
                    }
                    wallettransaction = null;
                    if (wallettransaction == null) {
                    }
                    wallettransaction2 = wallettransaction;
                    wl1Var = new wl1(dm1Var, (byte) 0);
                    if (!dm1Var.Q0.O3()) {
                    }
                    ytc.I0(dm1Var.getContext(), dm1Var.I, wallettransaction2, null, null, null, wl1Var, dm1Var.h1);
                }
                break;
            case 2:
                this.b.V();
                break;
            case 3:
                dm1 dm1Var2 = this.b;
                am1 am1Var2 = dm1Var2.g1;
                if (am1Var2 != null) {
                    am1Var2.X(dm1Var2);
                    break;
                }
                break;
            case 4:
                dm1 dm1Var3 = this.b;
                dm1Var3.post(new wl1(dm1Var3, (byte) 6));
                break;
            case 5:
                this.b.requestLayout();
                break;
            case 6:
                dm1 dm1Var4 = this.b;
                dm1Var4.H = false;
                dm1Var4.getMessageObject().N0 = true;
                dm1Var4.t1.f.clear();
                dm1Var4.invalidate();
                break;
            default:
                this.b.invalidate();
                break;
        }
    }
}
