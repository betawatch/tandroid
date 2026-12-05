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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        e97 e97Var;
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
                    w.presentFragment(new pyc());
                    break;
                }
                break;
            case 1:
                em1 em1Var = this.b;
                if (em1Var.T() && (e97Var = em1Var.Q0) != null && e97Var.k != null) {
                    c D = c.D(em1Var.I);
                    TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) e97Var.k.action;
                    boolean z = e97Var.P3() && e97Var.k.send_state == 2;
                    boolean z2 = e97Var.P3() && e97Var.k.send_state == 1;
                    em1Var.playSoundEffect(0);
                    TLRPC.Message message = e97Var.k;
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
                                                wallettransaction.incoming = !e97Var.P3();
                                                wallettransaction.comment = tL_messageActionGramTransfer.comment;
                                                wallettransaction.comment_encrypted = tL_messageActionGramTransfer.comment_encrypted;
                                                wallettransaction.comment_encrypted_preparing = tL_messageActionGramTransfer.comment_encrypted_preparing;
                                                wallettransaction.amount = tL_messageActionGramTransfer.amount;
                                                if (TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name) || !bjc.C(e97.B0(e97Var.k))) {
                                                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                                                    wallettransaction.peer = wallettransactionpeeruser;
                                                    wallettransactionpeeruser.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransactionpeeruser.user_id = e97.B0(e97Var.k);
                                                } else {
                                                    TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = new TL_wallet.walletTransactionPeerOnramp();
                                                    wallettransactionpeeronramp.provider_name = tL_messageActionGramTransfer.onramp_provider_name;
                                                    wallettransactionpeeronramp.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransaction.peer = wallettransactionpeeronramp;
                                                }
                                                wallettransaction.preview = true;
                                                wallettransaction.date = e97Var.k.date;
                                            }
                                        }
                                        wallettransaction2 = wallettransaction;
                                        xl1Var = new xl1(em1Var, (byte) 0);
                                        if (!em1Var.Q0.P3() || !kh7.s1(em1Var.I).x3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            pyc.L0(em1Var.getContext(), em1Var.I, wallettransaction2, null, null, null, xl1Var, em1Var.h1);
                                            break;
                                        } else {
                                            kh7.s1(em1Var.I).w4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = em1Var.getContext();
                                            int i2 = em1Var.I;
                                            hvb hvbVar = em1Var.h1;
                                            ly0 h = io9.h(1, hvbVar, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = pl.M(16.0f);
                                            int i3 = lvb.h5;
                                            Drawable b0 = lvb.b0(M, lvb.v0(i3, hvbVar));
                                            fwb M2 = jwb.M(i3);
                                            frameLayout.setBackground(b0);
                                            jwb.j(frameLayout, b0, M2, null, hvbVar);
                                            frameLayout.setPadding(pl.M(36.0f), 0, pl.M(36.0f), pl.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, j0f.c(-2.0f, -1));
                                            linearLayout.addView(new vzc(rt7.E1, context, false), j0f.t(rt7.E1, rt7.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(ag6.M0(2131742707, null));
                                            jwb.X(textView, lvb.j5, hvbVar);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(pl.p1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView m = xq8.m(linearLayout, textView, j0f.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            double d = kh7.s1(i2).n4.k.i;
                                            m.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? ag6.M0(2131742706, null) : ag6.a0(null, null, 2131742705, c.w(1000000000L, false), String.format(ag6.D0().y, "%.2f", Double.valueOf(d))));
                                            jwb.X(m, lvb.r5, hvbVar);
                                            m.setTextSize(1, 14.0f);
                                            m.setGravity(17);
                                            m.setLineSpacing(pl.M(1.0f), 1.0f);
                                            linearLayout.addView(m, j0f.t(-1, -2, 1, 0, 0, 0, 24));
                                            iyc iycVar = new iyc(context, hvbVar);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131742704, null));
                                            no2 no2Var = new no2(R.drawable.mini_attach, 2);
                                            no2Var.c(pl.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(no2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new no2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            iycVar.setPadding(pl.M(0.0f), pl.M(8.0f), pl.M(0.0f), pl.M(8.0f));
                                            iycVar.a(R.drawable.wallet_intro_telegram, ag6.M0(2131742594, null), spannableStringBuilder);
                                            ImageView imageView = iycVar.b;
                                            int i4 = lvb.n6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            jwb.s(imageView, i4, hvbVar, mode);
                                            linearLayout.addView(iycVar, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            iyc iycVar2 = new iyc(context, hvbVar);
                                            iycVar2.setPadding(pl.M(0.0f), pl.M(8.0f), pl.M(0.0f), pl.M(8.0f));
                                            iycVar2.a(R.drawable.wallet_intro_trade, ag6.M0(2131742501, null), ag6.M0(2131742702, null));
                                            jwb.s(iycVar2.b, i4, hvbVar, mode);
                                            linearLayout.addView(iycVar2, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            iyc iycVar3 = new iyc(context, hvbVar);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ag6.M0(2131742703, null));
                                            no2 no2Var2 = new no2(R.drawable.wallet_intro_chats, 2);
                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("💬");
                                            spannableStringBuilder2.setSpan(no2Var2, indexOf3, indexOf3 + 2, 33);
                                            int indexOf4 = spannableStringBuilder2.toString().indexOf("⋮");
                                            spannableStringBuilder2.setSpan(new no2(R.drawable.wallet_intro_options, 2), indexOf4, indexOf4 + 1, 33);
                                            int indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→");
                                            while (indexOf5 >= 0) {
                                                int i5 = indexOf5 + 1;
                                                spannableStringBuilder2.setSpan(new no2(R.drawable.wallet_intro_arrow, 2), indexOf5, i5, 33);
                                                indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→", i5);
                                            }
                                            iycVar3.setPadding(pl.M(0.0f), pl.M(8.0f), pl.M(0.0f), pl.M(8.0f));
                                            iycVar3.a(R.drawable.wallet_intro_store, ag6.M0(2131742521, null), spannableStringBuilder2);
                                            jwb.s(iycVar3.b, lvb.n6, hvbVar, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(iycVar3, j0f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            b61 i6 = wub.i(24, hvbVar, context, true);
                                            i6.setText(ag6.M0(2131742692, null));
                                            linearLayout.addView(i6, j0f.t(-1, 48, 1, 0, 0, 0, 0));
                                            x6f.b(i6, 0.02f, 1.1f);
                                            h.N = frameLayout;
                                            ly0[] ly0VarArr = {h};
                                            ly0VarArr[0].n0(true);
                                            ly0VarArr[0].F();
                                            i6.setOnClickListener(new g5(ly0VarArr, (byte) 8));
                                            ly0VarArr[0].show();
                                            ly0VarArr[0].n(new sv0(em1Var, wallettransaction2, xl1Var, (byte) 23));
                                            break;
                                        }
                                    }
                                }
                            }
                            if (e97Var.k.random_id != 0) {
                                ArrayList arrayList = D.p;
                                int size = arrayList.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj = arrayList.get(i7);
                                    i7++;
                                    wallettransaction = (TL_wallet.walletTransaction) obj;
                                    ArrayList arrayList2 = arrayList;
                                    if (wallettransaction.random_id != e97Var.k.random_id) {
                                        arrayList = arrayList2;
                                    } else {
                                        if (wallettransaction == null) {
                                        }
                                        wallettransaction2 = wallettransaction;
                                        xl1Var = new xl1(em1Var, (byte) 0);
                                        if (!em1Var.Q0.P3()) {
                                        }
                                        pyc.L0(em1Var.getContext(), em1Var.I, wallettransaction2, null, null, null, xl1Var, em1Var.h1);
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
                    if (!em1Var.Q0.P3()) {
                    }
                    pyc.L0(em1Var.getContext(), em1Var.I, wallettransaction2, null, null, null, xl1Var, em1Var.h1);
                }
                break;
            case 2:
                this.b.U();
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
