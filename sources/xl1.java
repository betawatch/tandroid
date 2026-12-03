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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ em1 b;

    public /* synthetic */ xl1(em1 em1Var, byte b) {
        this.a = b;
        this.b = em1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        s87 s87Var;
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletTransaction wallettransaction2;
        xl1 xl1Var;
        switch (this.a) {
            case 0:
                bm1 bm1Var = this.b.g1;
                e w = bm1Var != null ? bm1Var.w() : null;
                if (w == null) {
                    w = LaunchActivity.S();
                }
                if (w != null) {
                    w.presentFragment(new xwc());
                    break;
                }
                break;
            case 1:
                em1 em1Var = this.b;
                if (em1Var.V() && (s87Var = em1Var.Q0) != null && s87Var.k != null) {
                    c D = c.D(em1Var.I);
                    TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) s87Var.k.action;
                    boolean z = s87Var.O3() && s87Var.k.send_state == 2;
                    boolean z2 = s87Var.O3() && s87Var.k.send_state == 1;
                    em1Var.playSoundEffect(0);
                    TLRPC.Message message = s87Var.k;
                    if (message != null) {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer2 = (TLRPC.TL_messageActionGramTransfer) messageAction;
                            if (!TextUtils.isEmpty(tL_messageActionGramTransfer2.transaction_id) && D.n != null) {
                                for (int i = 0; i < D.n.c.size(); i++) {
                                    wallettransaction = (TL_wallet.walletTransaction) D.n.c.get(i);
                                    if (TextUtils.equals(wallettransaction.id, tL_messageActionGramTransfer2.transaction_id)) {
                                        if (wallettransaction == null) {
                                            if ((!z2 && !TextUtils.isEmpty(tL_messageActionGramTransfer.transaction_id)) || tL_messageActionGramTransfer.comment_encrypted_preparing) {
                                                wallettransaction = new TL_wallet.walletTransaction();
                                                wallettransaction.id = tL_messageActionGramTransfer.transaction_id;
                                                wallettransaction.failed = z;
                                                wallettransaction.pending = z2;
                                                wallettransaction.incoming = !s87Var.O3();
                                                wallettransaction.comment = tL_messageActionGramTransfer.comment;
                                                wallettransaction.comment_encrypted = tL_messageActionGramTransfer.comment_encrypted;
                                                wallettransaction.comment_encrypted_preparing = tL_messageActionGramTransfer.comment_encrypted_preparing;
                                                wallettransaction.amount = tL_messageActionGramTransfer.amount;
                                                if (TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name) || !lhc.C(s87.B0(s87Var.k))) {
                                                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                                                    wallettransaction.peer = wallettransactionpeeruser;
                                                    wallettransactionpeeruser.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransactionpeeruser.user_id = s87.B0(s87Var.k);
                                                } else {
                                                    TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = new TL_wallet.walletTransactionPeerOnramp();
                                                    wallettransactionpeeronramp.provider_name = tL_messageActionGramTransfer.onramp_provider_name;
                                                    wallettransactionpeeronramp.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransaction.peer = wallettransactionpeeronramp;
                                                }
                                                wallettransaction.preview = true;
                                                wallettransaction.date = s87Var.k.date;
                                            }
                                        }
                                        wallettransaction2 = wallettransaction;
                                        xl1Var = new xl1(em1Var, (byte) 0);
                                        if (!em1Var.Q0.O3() || !yg7.s1(em1Var.I).v3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            xwc.L0(em1Var.getContext(), em1Var.I, wallettransaction2, null, null, null, xl1Var, em1Var.h1);
                                            break;
                                        } else {
                                            yg7.s1(em1Var.I).u4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = em1Var.getContext();
                                            int i2 = em1Var.I;
                                            rtb rtbVar = em1Var.h1;
                                            ky0 h = cn9.h(1, rtbVar, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = ol.M(16.0f);
                                            int i3 = wtb.h5;
                                            Drawable b0 = wtb.b0(M, wtb.v0(i3, rtbVar));
                                            qub M2 = uub.M(i3);
                                            frameLayout.setBackground(b0);
                                            uub.j(frameLayout, b0, M2, null, rtbVar);
                                            frameLayout.setPadding(ol.M(36.0f), 0, ol.M(36.0f), ol.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, sye.c(-2.0f, -1));
                                            linearLayout.addView(new eyc(ds7.E1, context, false), sye.t(ds7.E1, ds7.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(of6.M0(2131742752, null));
                                            uub.X(textView, wtb.j5, rtbVar);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(ol.o1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView m = np8.m(linearLayout, textView, sye.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            double d = yg7.s1(i2).l4.k.i;
                                            m.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? of6.M0(2131742751, null) : of6.a0(null, null, 2131742750, c.w(1000000000L, false), String.format(of6.D0().y, "%.2f", Double.valueOf(d))));
                                            uub.X(m, wtb.r5, rtbVar);
                                            m.setTextSize(1, 14.0f);
                                            m.setGravity(17);
                                            m.setLineSpacing(ol.M(1.0f), 1.0f);
                                            linearLayout.addView(m, sye.t(-1, -2, 1, 0, 0, 0, 24));
                                            qwc qwcVar = new qwc(context, rtbVar);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131742749, null));
                                            mo2 mo2Var = new mo2(R.drawable.mini_attach, 2);
                                            mo2Var.c(ol.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(mo2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new mo2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            qwcVar.setPadding(ol.M(0.0f), ol.M(8.0f), ol.M(0.0f), ol.M(8.0f));
                                            qwcVar.a(R.drawable.wallet_intro_telegram, of6.M0(2131742639, null), spannableStringBuilder);
                                            ImageView imageView = qwcVar.b;
                                            int i4 = wtb.n6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            uub.s(imageView, i4, rtbVar, mode);
                                            linearLayout.addView(qwcVar, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            qwc qwcVar2 = new qwc(context, rtbVar);
                                            qwcVar2.setPadding(ol.M(0.0f), ol.M(8.0f), ol.M(0.0f), ol.M(8.0f));
                                            qwcVar2.a(R.drawable.wallet_intro_trade, of6.M0(2131742546, null), of6.M0(2131742747, null));
                                            uub.s(qwcVar2.b, i4, rtbVar, mode);
                                            linearLayout.addView(qwcVar2, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            qwc qwcVar3 = new qwc(context, rtbVar);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(of6.M0(2131742748, null));
                                            mo2 mo2Var2 = new mo2(R.drawable.wallet_intro_chats, 2);
                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("💬");
                                            spannableStringBuilder2.setSpan(mo2Var2, indexOf3, indexOf3 + 2, 33);
                                            int indexOf4 = spannableStringBuilder2.toString().indexOf("⋮");
                                            spannableStringBuilder2.setSpan(new mo2(R.drawable.wallet_intro_options, 2), indexOf4, indexOf4 + 1, 33);
                                            int indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→");
                                            while (indexOf5 >= 0) {
                                                int i5 = indexOf5 + 1;
                                                spannableStringBuilder2.setSpan(new mo2(R.drawable.wallet_intro_arrow, 2), indexOf5, i5, 33);
                                                indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→", i5);
                                            }
                                            qwcVar3.setPadding(ol.M(0.0f), ol.M(8.0f), ol.M(0.0f), ol.M(8.0f));
                                            qwcVar3.a(R.drawable.wallet_intro_store, of6.M0(2131742566, null), spannableStringBuilder2);
                                            uub.s(qwcVar3.b, wtb.n6, rtbVar, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(qwcVar3, sye.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            a61 i6 = ttb.i(24, rtbVar, context, true);
                                            i6.setText(of6.M0(2131742737, null));
                                            linearLayout.addView(i6, sye.t(-1, 48, 1, 0, 0, 0, 0));
                                            d5f.b(i6, 0.02f, 1.1f);
                                            h.N = frameLayout;
                                            ky0[] ky0VarArr = {h};
                                            ky0VarArr[0].n0(true);
                                            ky0VarArr[0].F();
                                            i6.setOnClickListener(new g5(ky0VarArr, (byte) 8));
                                            ky0VarArr[0].show();
                                            ky0VarArr[0].n(new rv0(em1Var, wallettransaction2, xl1Var, (byte) 23));
                                            break;
                                        }
                                    }
                                }
                            }
                            if (s87Var.k.random_id != 0) {
                                ArrayList arrayList = D.p;
                                int size = arrayList.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj = arrayList.get(i7);
                                    i7++;
                                    wallettransaction = (TL_wallet.walletTransaction) obj;
                                    ArrayList arrayList2 = arrayList;
                                    if (wallettransaction.random_id != s87Var.k.random_id) {
                                        arrayList = arrayList2;
                                    } else {
                                        if (wallettransaction == null) {
                                        }
                                        wallettransaction2 = wallettransaction;
                                        xl1Var = new xl1(em1Var, (byte) 0);
                                        if (!em1Var.Q0.O3()) {
                                        }
                                        xwc.L0(em1Var.getContext(), em1Var.I, wallettransaction2, null, null, null, xl1Var, em1Var.h1);
                                    }
                                }
                            }
                        }
                    }
                    wallettransaction = null;
                    if (wallettransaction == null) {
                    }
                    wallettransaction2 = wallettransaction;
                    xl1Var = new xl1(em1Var, (byte) 0);
                    if (!em1Var.Q0.O3()) {
                    }
                    xwc.L0(em1Var.getContext(), em1Var.I, wallettransaction2, null, null, null, xl1Var, em1Var.h1);
                }
                break;
            case 2:
                this.b.W();
                break;
            case 3:
                em1 em1Var2 = this.b;
                bm1 bm1Var2 = em1Var2.g1;
                if (bm1Var2 != null) {
                    bm1Var2.b0(em1Var2);
                    break;
                }
                break;
            case 4:
                em1 em1Var3 = this.b;
                em1Var3.post(new xl1(em1Var3, (byte) 6));
                break;
            case 5:
                this.b.requestLayout();
                break;
            case 6:
                em1 em1Var4 = this.b;
                em1Var4.H = false;
                em1Var4.getMessageObject().N0 = true;
                em1Var4.t1.f.clear();
                em1Var4.invalidate();
                break;
            default:
                this.b.invalidate();
                break;
        }
    }
}
