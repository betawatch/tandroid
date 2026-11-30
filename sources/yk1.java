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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
        y57 y57Var;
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
                    w.presentFragment(new otc());
                    break;
                }
                break;
            case 1:
                fl1 fl1Var = this.b;
                if (fl1Var.U() && (y57Var = fl1Var.Q0) != null && y57Var.k != null) {
                    c C = c.C(fl1Var.I);
                    TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) y57Var.k.action;
                    boolean z = y57Var.O3() && y57Var.k.send_state == 2;
                    boolean z2 = y57Var.O3() && y57Var.k.send_state == 1;
                    fl1Var.playSoundEffect(0);
                    TLRPC.Message message = y57Var.k;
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
                                                wallettransaction.incoming = !y57Var.O3();
                                                wallettransaction.comment = tL_messageActionGramTransfer.comment;
                                                wallettransaction.comment_encrypted = tL_messageActionGramTransfer.comment_encrypted;
                                                wallettransaction.comment_encrypted_preparing = tL_messageActionGramTransfer.comment_encrypted_preparing;
                                                wallettransaction.amount = tL_messageActionGramTransfer.amount;
                                                if (TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name) || !cec.C(y57.B0(y57Var.k))) {
                                                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                                                    wallettransaction.peer = wallettransactionpeeruser;
                                                    wallettransactionpeeruser.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransactionpeeruser.user_id = y57.B0(y57Var.k);
                                                } else {
                                                    TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = new TL_wallet.walletTransactionPeerOnramp();
                                                    wallettransactionpeeronramp.provider_name = tL_messageActionGramTransfer.onramp_provider_name;
                                                    wallettransactionpeeronramp.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransaction.peer = wallettransactionpeeronramp;
                                                }
                                                wallettransaction.preview = true;
                                                wallettransaction.date = y57Var.k.date;
                                            }
                                        }
                                        wallettransaction2 = wallettransaction;
                                        yk1Var = new yk1(fl1Var, (byte) 0);
                                        if (!fl1Var.Q0.O3() || !ce7.s1(fl1Var.I).v3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            otc.H0(fl1Var.getContext(), fl1Var.I, wallettransaction2, null, null, null, yk1Var, fl1Var.h1);
                                            break;
                                        } else {
                                            ce7.s1(fl1Var.I).v4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = fl1Var.getContext();
                                            int i2 = fl1Var.I;
                                            kqb kqbVar = fl1Var.h1;
                                            nx0 h = ck9.h(1, kqbVar, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = gl.M(16.0f);
                                            int i3 = pqb.h5;
                                            Drawable b0 = pqb.b0(M, pqb.v0(i3, kqbVar));
                                            jrb M2 = nrb.M(i3);
                                            frameLayout.setBackground(b0);
                                            nrb.j(frameLayout, b0, M2, null, kqbVar);
                                            frameLayout.setPadding(gl.M(36.0f), 0, gl.M(36.0f), gl.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, que.c(-2.0f, -1));
                                            linearLayout.addView(new uuc(ep7.E1, context, false), que.t(ep7.E1, ep7.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(sc6.M0(2131742758, null));
                                            nrb.X(textView, pqb.j5, kqbVar);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(gl.o1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView m = km8.m(linearLayout, textView, que.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            double d = ce7.s1(i2).l4.k.i;
                                            m.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? sc6.M0(2131742757, null) : sc6.a0(null, null, 2131742756, c.w(1000000000L, false), String.format(sc6.D0().y, "%.2f", Double.valueOf(d))));
                                            nrb.X(m, pqb.r5, kqbVar);
                                            m.setTextSize(1, 14.0f);
                                            m.setGravity(17);
                                            m.setLineSpacing(gl.M(1.0f), 1.0f);
                                            linearLayout.addView(m, que.t(-1, -2, 1, 0, 0, 0, 24));
                                            htc htcVar = new htc(context, kqbVar);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131742755, null));
                                            fn2 fn2Var = new fn2(R.drawable.mini_attach, 2);
                                            fn2Var.c(gl.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(fn2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new fn2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            htcVar.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
                                            htcVar.a(R.drawable.wallet_intro_telegram, sc6.M0(2131742645, null), spannableStringBuilder);
                                            ImageView imageView = htcVar.b;
                                            int i4 = pqb.n6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            nrb.s(imageView, i4, kqbVar, mode);
                                            linearLayout.addView(htcVar, que.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            htc htcVar2 = new htc(context, kqbVar);
                                            htcVar2.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
                                            htcVar2.a(R.drawable.wallet_intro_trade, sc6.M0(2131742611, null), sc6.M0(2131742753, null));
                                            nrb.s(htcVar2.b, i4, kqbVar, mode);
                                            linearLayout.addView(htcVar2, que.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            htc htcVar3 = new htc(context, kqbVar);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sc6.M0(2131742754, null));
                                            fn2 fn2Var2 = new fn2(R.drawable.wallet_intro_chats, 2);
                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("💬");
                                            spannableStringBuilder2.setSpan(fn2Var2, indexOf3, indexOf3 + 2, 33);
                                            int indexOf4 = spannableStringBuilder2.toString().indexOf("⋮");
                                            spannableStringBuilder2.setSpan(new fn2(R.drawable.wallet_intro_options, 2), indexOf4, indexOf4 + 1, 33);
                                            int indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→");
                                            while (indexOf5 >= 0) {
                                                int i5 = indexOf5 + 1;
                                                spannableStringBuilder2.setSpan(new fn2(R.drawable.wallet_intro_arrow, 2), indexOf5, i5, 33);
                                                indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→", i5);
                                            }
                                            htcVar3.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
                                            htcVar3.a(R.drawable.wallet_intro_store, sc6.M0(2131742631, null), spannableStringBuilder2);
                                            nrb.s(htcVar3.b, pqb.n6, kqbVar, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(htcVar3, que.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            d51 i6 = mqb.i(24, kqbVar, context, true);
                                            i6.setText(sc6.M0(2131742743, null));
                                            linearLayout.addView(i6, que.t(-1, 48, 1, 0, 0, 0, 0));
                                            g1f.b(i6, 0.02f, 1.1f);
                                            h.O = frameLayout;
                                            nx0[] nx0VarArr = {h};
                                            nx0VarArr[0].r0(true);
                                            nx0VarArr[0].J();
                                            i6.setOnClickListener(new g5(nx0VarArr, (byte) 8));
                                            nx0VarArr[0].show();
                                            nx0VarArr[0].n(new tu0(fl1Var, wallettransaction2, yk1Var, (byte) 23));
                                            break;
                                        }
                                    }
                                }
                            }
                            if (y57Var.k.random_id != 0) {
                                ArrayList arrayList = C.p;
                                int size = arrayList.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj = arrayList.get(i7);
                                    i7++;
                                    wallettransaction = (TL_wallet.walletTransaction) obj;
                                    ArrayList arrayList2 = arrayList;
                                    if (wallettransaction.random_id != y57Var.k.random_id) {
                                        arrayList = arrayList2;
                                    } else {
                                        if (wallettransaction == null) {
                                        }
                                        wallettransaction2 = wallettransaction;
                                        yk1Var = new yk1(fl1Var, (byte) 0);
                                        if (!fl1Var.Q0.O3()) {
                                        }
                                        otc.H0(fl1Var.getContext(), fl1Var.I, wallettransaction2, null, null, null, yk1Var, fl1Var.h1);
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
                    otc.H0(fl1Var.getContext(), fl1Var.I, wallettransaction2, null, null, null, yk1Var, fl1Var.h1);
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
