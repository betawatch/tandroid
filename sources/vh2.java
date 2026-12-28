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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wh2 b;

    public /* synthetic */ vh2(wh2 wh2Var, byte b) {
        this.a = b;
        this.b = wh2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0152  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        xa7 messageObject;
        TL_wallet.walletTransaction wallettransaction;
        vh2 vh2Var;
        byte b = this.a;
        wh2 wh2Var = this.b;
        switch (b) {
            case 0:
                if (wh2Var.m0() && (messageObject = wh2Var.getMessageObject()) != null && messageObject.k != null) {
                    c F = c.F(wh2Var.getCurrentAccount());
                    ucc uccVar = (ucc) messageObject.k.action;
                    byte b2 = 1;
                    boolean z = messageObject.b4() && messageObject.k.send_state == 2;
                    boolean z2 = messageObject.b4() && messageObject.k.send_state == 1;
                    wh2Var.playSoundEffect(0);
                    TLRPC.Message message = messageObject.k;
                    if (message != null) {
                        ibc ibcVar = message.action;
                        if (ibcVar instanceof ucc) {
                            ucc uccVar2 = (ucc) ibcVar;
                            if (!TextUtils.isEmpty(uccVar2.transaction_id) && F.n != null) {
                                for (int i = 0; i < F.n.c.size(); i++) {
                                    wallettransaction = (TL_wallet.walletTransaction) F.n.c.get(i);
                                    if (TextUtils.equals(wallettransaction.id, uccVar2.transaction_id)) {
                                        if (wallettransaction == null) {
                                            if ((!z2 && !TextUtils.isEmpty(uccVar.transaction_id)) || uccVar.comment_encrypted_preparing) {
                                                wallettransaction = new TL_wallet.walletTransaction();
                                                wallettransaction.id = uccVar.transaction_id;
                                                wallettransaction.failed = z;
                                                wallettransaction.pending = z2;
                                                wallettransaction.incoming = !messageObject.b4();
                                                wallettransaction.comment = uccVar.comment;
                                                wallettransaction.comment_encrypted = uccVar.comment_encrypted;
                                                wallettransaction.comment_encrypted_preparing = uccVar.comment_encrypted_preparing;
                                                wallettransaction.amount = uccVar.amount;
                                                if (TextUtils.isEmpty(uccVar.onramp_provider_name) || !n6f.C(xa7.E0(messageObject.k))) {
                                                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                                                    wallettransaction.peer = wallettransactionpeeruser;
                                                    wallettransactionpeeruser.address = uccVar.peer_address;
                                                    wallettransactionpeeruser.user_id = xa7.E0(messageObject.k);
                                                } else {
                                                    TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = new TL_wallet.walletTransactionPeerOnramp();
                                                    wallettransactionpeeronramp.provider_name = uccVar.onramp_provider_name;
                                                    wallettransactionpeeronramp.address = uccVar.peer_address;
                                                    wallettransaction.peer = wallettransactionpeeronramp;
                                                }
                                                wallettransaction.preview = true;
                                                wallettransaction.date = messageObject.k.date;
                                            }
                                        }
                                        vh2Var = new vh2(wh2Var, b2);
                                        if (!messageObject.b4() || !gj7.w1(wh2Var.getCurrentAccount()).A3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            cof.V0(wh2Var.getContext(), wh2Var.getCurrentAccount(), wallettransaction, null, null, null, vh2Var, wh2Var.getResourcesProvider());
                                            break;
                                        } else {
                                            gj7.w1(wh2Var.getCurrentAccount()).C4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = wh2Var.getContext();
                                            int currentAccount = wh2Var.getCurrentAccount();
                                            wie resourcesProvider = wh2Var.getResourcesProvider();
                                            dz0 h = g59.h(1, resourcesProvider, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = nm.M(16.0f);
                                            int i2 = aje.b5;
                                            Drawable Z = aje.Z(M, aje.u0(i2, resourcesProvider));
                                            yje M2 = cke.M(i2);
                                            frameLayout.setBackground(Z);
                                            cke.j(frameLayout, Z, M2, null, resourcesProvider);
                                            frameLayout.setPadding(nm.M(36.0f), 0, nm.M(36.0f), nm.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, nqh.c(-2.0f, -1));
                                            linearLayout.addView(new hpf(yv7.E1, context, false), nqh.t(yv7.E1, yv7.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(ki6.M0(2131742558, null));
                                            cke.X(textView, aje.d5, resourcesProvider);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(nm.r1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView l = g59.l(linearLayout, textView, nqh.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
                                            double d = gj7.w1(currentAccount).r4.k.i;
                                            l.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? ki6.M0(2131742557, null) : ki6.a0(null, null, 2131742556, c.y(1000000000L, false), String.format(ki6.D0().y, "%.2f", Double.valueOf(d))));
                                            cke.X(l, aje.l5, resourcesProvider);
                                            l.setTextSize(1, 14.0f);
                                            l.setGravity(17);
                                            l.setLineSpacing(nm.M(1.0f), 1.0f);
                                            linearLayout.addView(l, nqh.t(-1, -2, 1, 0, 0, 0, 24));
                                            unf unfVar = new unf(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131742555, null));
                                            so2 so2Var = new so2(R.drawable.mini_attach, 2);
                                            so2Var.c(nm.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(so2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new so2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            unfVar.setPadding(nm.M(0.0f), nm.M(8.0f), nm.M(0.0f), nm.M(8.0f));
                                            unfVar.a(R.drawable.wallet_intro_telegram, ki6.M0(2131742444, null), spannableStringBuilder);
                                            ImageView imageView = unfVar.b;
                                            int i3 = aje.h6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            cke.s(imageView, i3, resourcesProvider, mode);
                                            linearLayout.addView(unfVar, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            unf unfVar2 = new unf(context, resourcesProvider);
                                            unfVar2.setPadding(nm.M(0.0f), nm.M(8.0f), nm.M(0.0f), nm.M(8.0f));
                                            unfVar2.a(R.drawable.wallet_intro_trade, ki6.M0(2131742348, null), ki6.M0(2131742553, null));
                                            cke.s(unfVar2.b, i3, resourcesProvider, mode);
                                            linearLayout.addView(unfVar2, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            unf unfVar3 = new unf(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.M0(2131742554, null));
                                            so2 so2Var2 = new so2(R.drawable.wallet_intro_chats, 2);
                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("💬");
                                            spannableStringBuilder2.setSpan(so2Var2, indexOf3, indexOf3 + 2, 33);
                                            int indexOf4 = spannableStringBuilder2.toString().indexOf("⋮");
                                            spannableStringBuilder2.setSpan(new so2(R.drawable.wallet_intro_options, 2), indexOf4, indexOf4 + 1, 33);
                                            int indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→");
                                            while (indexOf5 >= 0) {
                                                int i4 = indexOf5 + 1;
                                                spannableStringBuilder2.setSpan(new so2(R.drawable.wallet_intro_arrow, 2), indexOf5, i4, 33);
                                                indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→", i4);
                                            }
                                            unfVar3.setPadding(nm.M(0.0f), nm.M(8.0f), nm.M(0.0f), nm.M(8.0f));
                                            unfVar3.a(R.drawable.wallet_intro_store, ki6.M0(2131742368, null), spannableStringBuilder2);
                                            cke.s(unfVar3.b, aje.h6, resourcesProvider, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(unfVar3, nqh.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            v61 h2 = emb.h(24, resourcesProvider, context, true);
                                            h2.setText(ki6.M0(2131742543, null));
                                            linearLayout.addView(h2, nqh.t(-1, 48, 1, 0, 0, 0, 0));
                                            cxh.b(h2, 0.02f, 1.1f);
                                            h.Q = frameLayout;
                                            dz0[] dz0VarArr = {h};
                                            dz0VarArr[0].o0(true);
                                            dz0VarArr[0].D();
                                            h2.setOnClickListener(new g5(dz0VarArr, (byte) 9));
                                            dz0VarArr[0].show();
                                            dz0VarArr[0].m(new up1(wh2Var, wallettransaction2, vh2Var, (byte) 21));
                                            break;
                                        }
                                    }
                                }
                            }
                            if (messageObject.k.random_id != 0) {
                                ArrayList arrayList = F.p;
                                int size = arrayList.size();
                                int i5 = 0;
                                while (i5 < size) {
                                    Object obj = arrayList.get(i5);
                                    i5++;
                                    wallettransaction = (TL_wallet.walletTransaction) obj;
                                    ArrayList arrayList2 = arrayList;
                                    if (wallettransaction.random_id != messageObject.k.random_id) {
                                        arrayList = arrayList2;
                                    } else {
                                        if (wallettransaction == null) {
                                        }
                                        vh2Var = new vh2(wh2Var, b2);
                                        if (!messageObject.b4()) {
                                        }
                                        cof.V0(wh2Var.getContext(), wh2Var.getCurrentAccount(), wallettransaction, null, null, null, vh2Var, wh2Var.getResourcesProvider());
                                    }
                                }
                            }
                        }
                    }
                    wallettransaction = null;
                    if (wallettransaction == null) {
                    }
                    vh2Var = new vh2(wh2Var, b2);
                    if (!messageObject.b4()) {
                    }
                    cof.V0(wh2Var.getContext(), wh2Var.getCurrentAccount(), wallettransaction, null, null, null, vh2Var, wh2Var.getResourcesProvider());
                }
                break;
            case 1:
                e B = wh2Var.getDelegate() != null ? wh2Var.getDelegate().B() : null;
                if (B == null) {
                    B = LaunchActivity.T();
                }
                if (B != null) {
                    B.presentFragment(new cof());
                    break;
                }
                break;
            default:
                wh2Var.invalidate();
                break;
        }
    }
}
