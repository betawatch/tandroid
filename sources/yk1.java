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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yk1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fl1 b;

    public /* synthetic */ yk1(fl1 fl1Var, byte b) {
        this.a = b;
        this.b = fl1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        a77 a77Var;
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletTransaction wallettransaction2;
        yk1 yk1Var;
        switch (this.a) {
            case 0:
                cl1 cl1Var = this.b.g1;
                e w = cl1Var != null ? cl1Var.w() : null;
                if (w == null) {
                    w = LaunchActivity.S();
                }
                if (w != null) {
                    w.presentFragment(new zuc());
                    break;
                }
                break;
            case 1:
                fl1 fl1Var = this.b;
                if (fl1Var.U() && (a77Var = fl1Var.Q0) != null && a77Var.k != null) {
                    c D = c.D(fl1Var.I);
                    TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) a77Var.k.action;
                    boolean z = a77Var.O3() && a77Var.k.send_state == 2;
                    boolean z2 = a77Var.O3() && a77Var.k.send_state == 1;
                    fl1Var.playSoundEffect(0);
                    TLRPC.Message message = a77Var.k;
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
                                                wallettransaction.incoming = !a77Var.O3();
                                                wallettransaction.comment = tL_messageActionGramTransfer.comment;
                                                wallettransaction.comment_encrypted = tL_messageActionGramTransfer.comment_encrypted;
                                                wallettransaction.comment_encrypted_preparing = tL_messageActionGramTransfer.comment_encrypted_preparing;
                                                wallettransaction.amount = tL_messageActionGramTransfer.amount;
                                                if (TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name) || !jfc.C(a77.B0(a77Var.k))) {
                                                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                                                    wallettransaction.peer = wallettransactionpeeruser;
                                                    wallettransactionpeeruser.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransactionpeeruser.user_id = a77.B0(a77Var.k);
                                                } else {
                                                    TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = new TL_wallet.walletTransactionPeerOnramp();
                                                    wallettransactionpeeronramp.provider_name = tL_messageActionGramTransfer.onramp_provider_name;
                                                    wallettransactionpeeronramp.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransaction.peer = wallettransactionpeeronramp;
                                                }
                                                wallettransaction.preview = true;
                                                wallettransaction.date = a77Var.k.date;
                                            }
                                        }
                                        wallettransaction2 = wallettransaction;
                                        yk1Var = new yk1(fl1Var, (byte) 0);
                                        if (!fl1Var.Q0.O3() || !ef7.s1(fl1Var.I).v3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            zuc.K0(fl1Var.getContext(), fl1Var.I, wallettransaction2, null, null, null, yk1Var, fl1Var.h1);
                                            break;
                                        } else {
                                            ef7.s1(fl1Var.I).v4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = fl1Var.getContext();
                                            int i2 = fl1Var.I;
                                            trb trbVar = fl1Var.h1;
                                            nx0 h = jl9.h(1, trbVar, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = hl.M(16.0f);
                                            int i3 = xrb.h5;
                                            Drawable b0 = xrb.b0(M, xrb.v0(i3, trbVar));
                                            rsb M2 = vsb.M(i3);
                                            frameLayout.setBackground(b0);
                                            vsb.j(frameLayout, b0, M2, null, trbVar);
                                            frameLayout.setPadding(hl.M(36.0f), 0, hl.M(36.0f), hl.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, rwe.c(-2.0f, -1));
                                            linearLayout.addView(new ewc(lq7.E1, context, false), rwe.t(lq7.E1, lq7.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(xd6.M0(2131742758, null));
                                            vsb.X(textView, xrb.j5, trbVar);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(hl.o1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView m = tn8.m(linearLayout, textView, rwe.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            double d = ef7.s1(i2).l4.k.i;
                                            m.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? xd6.M0(2131742757, null) : xd6.a0(null, null, 2131742756, c.w(1000000000L, false), String.format(xd6.D0().y, "%.2f", Double.valueOf(d))));
                                            vsb.X(m, xrb.r5, trbVar);
                                            m.setTextSize(1, 14.0f);
                                            m.setGravity(17);
                                            m.setLineSpacing(hl.M(1.0f), 1.0f);
                                            linearLayout.addView(m, rwe.t(-1, -2, 1, 0, 0, 0, 24));
                                            suc sucVar = new suc(context, trbVar);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131742755, null));
                                            gn2 gn2Var = new gn2(R.drawable.mini_attach, 2);
                                            gn2Var.c(hl.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(gn2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new gn2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            sucVar.setPadding(hl.M(0.0f), hl.M(8.0f), hl.M(0.0f), hl.M(8.0f));
                                            sucVar.a(R.drawable.wallet_intro_telegram, xd6.M0(2131742645, null), spannableStringBuilder);
                                            ImageView imageView = sucVar.b;
                                            int i4 = xrb.n6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            vsb.s(imageView, i4, trbVar, mode);
                                            linearLayout.addView(sucVar, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            suc sucVar2 = new suc(context, trbVar);
                                            sucVar2.setPadding(hl.M(0.0f), hl.M(8.0f), hl.M(0.0f), hl.M(8.0f));
                                            sucVar2.a(R.drawable.wallet_intro_trade, xd6.M0(2131742552, null), xd6.M0(2131742753, null));
                                            vsb.s(sucVar2.b, i4, trbVar, mode);
                                            linearLayout.addView(sucVar2, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            suc sucVar3 = new suc(context, trbVar);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xd6.M0(2131742754, null));
                                            gn2 gn2Var2 = new gn2(R.drawable.wallet_intro_chats, 2);
                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("💬");
                                            spannableStringBuilder2.setSpan(gn2Var2, indexOf3, indexOf3 + 2, 33);
                                            int indexOf4 = spannableStringBuilder2.toString().indexOf("⋮");
                                            spannableStringBuilder2.setSpan(new gn2(R.drawable.wallet_intro_options, 2), indexOf4, indexOf4 + 1, 33);
                                            int indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→");
                                            while (indexOf5 >= 0) {
                                                int i5 = indexOf5 + 1;
                                                spannableStringBuilder2.setSpan(new gn2(R.drawable.wallet_intro_arrow, 2), indexOf5, i5, 33);
                                                indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→", i5);
                                            }
                                            sucVar3.setPadding(hl.M(0.0f), hl.M(8.0f), hl.M(0.0f), hl.M(8.0f));
                                            sucVar3.a(R.drawable.wallet_intro_store, xd6.M0(2131742572, null), spannableStringBuilder2);
                                            vsb.s(sucVar3.b, xrb.n6, trbVar, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(sucVar3, rwe.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            d51 i6 = irb.i(24, trbVar, context, true);
                                            i6.setText(xd6.M0(2131742743, null));
                                            linearLayout.addView(i6, rwe.t(-1, 48, 1, 0, 0, 0, 0));
                                            c3f.b(i6, 0.02f, 1.1f);
                                            h.O = frameLayout;
                                            nx0[] nx0VarArr = {h};
                                            nx0VarArr[0].s0(true);
                                            nx0VarArr[0].J();
                                            i6.setOnClickListener(new g5(nx0VarArr, (byte) 8));
                                            nx0VarArr[0].show();
                                            nx0VarArr[0].n(new tu0(fl1Var, wallettransaction2, yk1Var, (byte) 23));
                                            break;
                                        }
                                    }
                                }
                            }
                            if (a77Var.k.random_id != 0) {
                                ArrayList arrayList = D.p;
                                int size = arrayList.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj = arrayList.get(i7);
                                    i7++;
                                    wallettransaction = (TL_wallet.walletTransaction) obj;
                                    ArrayList arrayList2 = arrayList;
                                    if (wallettransaction.random_id != a77Var.k.random_id) {
                                        arrayList = arrayList2;
                                    } else {
                                        if (wallettransaction == null) {
                                        }
                                        wallettransaction2 = wallettransaction;
                                        yk1Var = new yk1(fl1Var, (byte) 0);
                                        if (!fl1Var.Q0.O3()) {
                                        }
                                        zuc.K0(fl1Var.getContext(), fl1Var.I, wallettransaction2, null, null, null, yk1Var, fl1Var.h1);
                                    }
                                }
                            }
                        }
                    }
                    wallettransaction = null;
                    if (wallettransaction == null) {
                    }
                    wallettransaction2 = wallettransaction;
                    yk1Var = new yk1(fl1Var, (byte) 0);
                    if (!fl1Var.Q0.O3()) {
                    }
                    zuc.K0(fl1Var.getContext(), fl1Var.I, wallettransaction2, null, null, null, yk1Var, fl1Var.h1);
                }
                break;
            case 2:
                this.b.V();
                break;
            case 3:
                fl1 fl1Var2 = this.b;
                cl1 cl1Var2 = fl1Var2.g1;
                if (cl1Var2 != null) {
                    cl1Var2.X(fl1Var2);
                    break;
                }
                break;
            case 4:
                fl1 fl1Var3 = this.b;
                fl1Var3.post(new yk1(fl1Var3, (byte) 6));
                break;
            case 5:
                this.b.requestLayout();
                break;
            case 6:
                fl1 fl1Var4 = this.b;
                fl1Var4.H = false;
                fl1Var4.getMessageObject().N0 = true;
                fl1Var4.t1.f.clear();
                fl1Var4.invalidate();
                break;
            default:
                this.b.invalidate();
                break;
        }
    }
}
