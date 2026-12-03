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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fm1 b;

    public /* synthetic */ yl1(fm1 fm1Var, byte b) {
        this.a = b;
        this.b = fm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        u87 u87Var;
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletTransaction wallettransaction2;
        yl1 yl1Var;
        switch (this.a) {
            case 0:
                cm1 cm1Var = this.b.g1;
                e w = cm1Var != null ? cm1Var.w() : null;
                if (w == null) {
                    w = LaunchActivity.S();
                }
                if (w != null) {
                    w.presentFragment(new ywc());
                    break;
                }
                break;
            case 1:
                fm1 fm1Var = this.b;
                if (fm1Var.V() && (u87Var = fm1Var.Q0) != null && u87Var.k != null) {
                    c D = c.D(fm1Var.I);
                    TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) u87Var.k.action;
                    boolean z = u87Var.P3() && u87Var.k.send_state == 2;
                    boolean z2 = u87Var.P3() && u87Var.k.send_state == 1;
                    fm1Var.playSoundEffect(0);
                    TLRPC.Message message = u87Var.k;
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
                                                wallettransaction.incoming = !u87Var.P3();
                                                wallettransaction.comment = tL_messageActionGramTransfer.comment;
                                                wallettransaction.comment_encrypted = tL_messageActionGramTransfer.comment_encrypted;
                                                wallettransaction.comment_encrypted_preparing = tL_messageActionGramTransfer.comment_encrypted_preparing;
                                                wallettransaction.amount = tL_messageActionGramTransfer.amount;
                                                if (TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name) || !mhc.C(u87.B0(u87Var.k))) {
                                                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                                                    wallettransaction.peer = wallettransactionpeeruser;
                                                    wallettransactionpeeruser.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransactionpeeruser.user_id = u87.B0(u87Var.k);
                                                } else {
                                                    TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = new TL_wallet.walletTransactionPeerOnramp();
                                                    wallettransactionpeeronramp.provider_name = tL_messageActionGramTransfer.onramp_provider_name;
                                                    wallettransactionpeeronramp.address = tL_messageActionGramTransfer.peer_address;
                                                    wallettransaction.peer = wallettransactionpeeronramp;
                                                }
                                                wallettransaction.preview = true;
                                                wallettransaction.date = u87Var.k.date;
                                            }
                                        }
                                        wallettransaction2 = wallettransaction;
                                        yl1Var = new yl1(fm1Var, (byte) 0);
                                        if (!fm1Var.Q0.P3() || !ah7.s1(fm1Var.I).x3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            ywc.L0(fm1Var.getContext(), fm1Var.I, wallettransaction2, null, null, null, yl1Var, fm1Var.h1);
                                            break;
                                        } else {
                                            ah7.s1(fm1Var.I).w4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = fm1Var.getContext();
                                            int i2 = fm1Var.I;
                                            stb stbVar = fm1Var.h1;
                                            ly0 g = ep9.g(1, stbVar, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = pl.M(16.0f);
                                            int i3 = wtb.h5;
                                            Drawable b0 = wtb.b0(M, wtb.v0(i3, stbVar));
                                            qub M2 = uub.M(i3);
                                            frameLayout.setBackground(b0);
                                            uub.j(frameLayout, b0, M2, null, stbVar);
                                            frameLayout.setPadding(pl.M(36.0f), 0, pl.M(36.0f), pl.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, sye.c(-2.0f, -1));
                                            linearLayout.addView(new fyc(es7.E1, context, false), sye.t(es7.E1, es7.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(qf6.M0(2131742750, null));
                                            uub.X(textView, wtb.j5, stbVar);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(pl.p1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView m = op8.m(linearLayout, textView, sye.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            double d = ah7.s1(i2).n4.k.i;
                                            m.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? qf6.M0(2131742749, null) : qf6.a0(null, null, 2131742748, c.w(1000000000L, false), String.format(qf6.D0().y, "%.2f", Double.valueOf(d))));
                                            uub.X(m, wtb.r5, stbVar);
                                            m.setTextSize(1, 14.0f);
                                            m.setGravity(17);
                                            m.setLineSpacing(pl.M(1.0f), 1.0f);
                                            linearLayout.addView(m, sye.t(-1, -2, 1, 0, 0, 0, 24));
                                            rwc rwcVar = new rwc(context, stbVar);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.M0(2131742747, null));
                                            no2 no2Var = new no2(R.drawable.mini_attach, 2);
                                            no2Var.c(pl.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(no2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new no2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            rwcVar.setPadding(pl.M(0.0f), pl.M(8.0f), pl.M(0.0f), pl.M(8.0f));
                                            rwcVar.a(R.drawable.wallet_intro_telegram, qf6.M0(2131742637, null), spannableStringBuilder);
                                            ImageView imageView = rwcVar.b;
                                            int i4 = wtb.n6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            uub.s(imageView, i4, stbVar, mode);
                                            linearLayout.addView(rwcVar, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            rwc rwcVar2 = new rwc(context, stbVar);
                                            rwcVar2.setPadding(pl.M(0.0f), pl.M(8.0f), pl.M(0.0f), pl.M(8.0f));
                                            rwcVar2.a(R.drawable.wallet_intro_trade, qf6.M0(2131742544, null), qf6.M0(2131742745, null));
                                            uub.s(rwcVar2.b, i4, stbVar, mode);
                                            linearLayout.addView(rwcVar2, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            rwc rwcVar3 = new rwc(context, stbVar);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qf6.M0(2131742746, null));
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
                                            rwcVar3.setPadding(pl.M(0.0f), pl.M(8.0f), pl.M(0.0f), pl.M(8.0f));
                                            rwcVar3.a(R.drawable.wallet_intro_store, qf6.M0(2131742564, null), spannableStringBuilder2);
                                            uub.s(rwcVar3.b, wtb.n6, stbVar, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(rwcVar3, sye.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            b61 i6 = zzb.i(24, stbVar, context, true);
                                            i6.setText(qf6.M0(2131742735, null));
                                            linearLayout.addView(i6, sye.t(-1, 48, 1, 0, 0, 0, 0));
                                            d5f.b(i6, 0.02f, 1.1f);
                                            g.N = frameLayout;
                                            ly0[] ly0VarArr = {g};
                                            ly0VarArr[0].n0(true);
                                            ly0VarArr[0].F();
                                            i6.setOnClickListener(new g5(ly0VarArr, (byte) 8));
                                            ly0VarArr[0].show();
                                            ly0VarArr[0].n(new sv0(fm1Var, wallettransaction2, yl1Var, (byte) 23));
                                            break;
                                        }
                                    }
                                }
                            }
                            if (u87Var.k.random_id != 0) {
                                ArrayList arrayList = D.p;
                                int size = arrayList.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj = arrayList.get(i7);
                                    i7++;
                                    wallettransaction = (TL_wallet.walletTransaction) obj;
                                    ArrayList arrayList2 = arrayList;
                                    if (wallettransaction.random_id != u87Var.k.random_id) {
                                        arrayList = arrayList2;
                                    } else {
                                        if (wallettransaction == null) {
                                        }
                                        wallettransaction2 = wallettransaction;
                                        yl1Var = new yl1(fm1Var, (byte) 0);
                                        if (!fm1Var.Q0.P3()) {
                                        }
                                        ywc.L0(fm1Var.getContext(), fm1Var.I, wallettransaction2, null, null, null, yl1Var, fm1Var.h1);
                                    }
                                }
                            }
                        }
                    }
                    wallettransaction = null;
                    if (wallettransaction == null) {
                    }
                    wallettransaction2 = wallettransaction;
                    yl1Var = new yl1(fm1Var, (byte) 0);
                    if (!fm1Var.Q0.P3()) {
                    }
                    ywc.L0(fm1Var.getContext(), fm1Var.I, wallettransaction2, null, null, null, yl1Var, fm1Var.h1);
                }
                break;
            case 2:
                this.b.W();
                break;
            case 3:
                fm1 fm1Var2 = this.b;
                cm1 cm1Var2 = fm1Var2.g1;
                if (cm1Var2 != null) {
                    cm1Var2.b0(fm1Var2);
                    break;
                }
                break;
            case 4:
                fm1 fm1Var3 = this.b;
                fm1Var3.post(new yl1(fm1Var3, (byte) 6));
                break;
            case 5:
                this.b.requestLayout();
                break;
            case 6:
                fm1 fm1Var4 = this.b;
                fm1Var4.H = false;
                fm1Var4.getMessageObject().N0 = true;
                fm1Var4.t1.f.clear();
                fm1Var4.invalidate();
                break;
            default:
                this.b.invalidate();
                break;
        }
    }
}
