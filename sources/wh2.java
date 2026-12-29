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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xh2 b;

    public /* synthetic */ wh2(xh2 xh2Var, byte b) {
        this.a = b;
        this.b = xh2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0152  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        dc7 messageObject;
        TL_wallet.walletTransaction wallettransaction;
        wh2 wh2Var;
        byte b = this.a;
        xh2 xh2Var = this.b;
        switch (b) {
            case 0:
                if (xh2Var.m0() && (messageObject = xh2Var.getMessageObject()) != null && messageObject.k != null) {
                    c F = c.F(xh2Var.getCurrentAccount());
                    mfc mfcVar = (mfc) messageObject.k.action;
                    byte b2 = 1;
                    boolean z = messageObject.c4() && messageObject.k.send_state == 2;
                    boolean z2 = messageObject.c4() && messageObject.k.send_state == 1;
                    xh2Var.playSoundEffect(0);
                    TLRPC.Message message = messageObject.k;
                    if (message != null) {
                        aec aecVar = message.action;
                        if (aecVar instanceof mfc) {
                            mfc mfcVar2 = (mfc) aecVar;
                            if (!TextUtils.isEmpty(mfcVar2.transaction_id) && F.n != null) {
                                for (int i = 0; i < F.n.c.size(); i++) {
                                    wallettransaction = (TL_wallet.walletTransaction) F.n.c.get(i);
                                    if (TextUtils.equals(wallettransaction.id, mfcVar2.transaction_id)) {
                                        if (wallettransaction == null) {
                                            if ((!z2 && !TextUtils.isEmpty(mfcVar.transaction_id)) || mfcVar.comment_encrypted_preparing) {
                                                wallettransaction = new TL_wallet.walletTransaction();
                                                wallettransaction.id = mfcVar.transaction_id;
                                                wallettransaction.failed = z;
                                                wallettransaction.pending = z2;
                                                wallettransaction.incoming = !messageObject.c4();
                                                wallettransaction.comment = mfcVar.comment;
                                                wallettransaction.comment_encrypted = mfcVar.comment_encrypted;
                                                wallettransaction.comment_encrypted_preparing = mfcVar.comment_encrypted_preparing;
                                                wallettransaction.amount = mfcVar.amount;
                                                if (TextUtils.isEmpty(mfcVar.onramp_provider_name) || !faf.C(dc7.E0(messageObject.k))) {
                                                    TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                                                    wallettransaction.peer = wallettransactionpeeruser;
                                                    wallettransactionpeeruser.address = mfcVar.peer_address;
                                                    wallettransactionpeeruser.user_id = dc7.E0(messageObject.k);
                                                } else {
                                                    TL_wallet.walletTransactionPeerOnramp wallettransactionpeeronramp = new TL_wallet.walletTransactionPeerOnramp();
                                                    wallettransactionpeeronramp.provider_name = mfcVar.onramp_provider_name;
                                                    wallettransactionpeeronramp.address = mfcVar.peer_address;
                                                    wallettransaction.peer = wallettransactionpeeronramp;
                                                }
                                                wallettransaction.preview = true;
                                                wallettransaction.date = messageObject.k.date;
                                            }
                                        }
                                        wh2Var = new wh2(xh2Var, b2);
                                        if (!messageObject.c4() || !mk7.w1(xh2Var.getCurrentAccount()).A3.contains("WALLET_FIRST_INCOMING_TRANSFER")) {
                                            wrf.V0(xh2Var.getContext(), xh2Var.getCurrentAccount(), wallettransaction, null, null, null, wh2Var, xh2Var.getResourcesProvider());
                                            break;
                                        } else {
                                            mk7.w1(xh2Var.getCurrentAccount()).A4(0L, "WALLET_FIRST_INCOMING_TRANSFER");
                                            Context context = xh2Var.getContext();
                                            int currentAccount = xh2Var.getCurrentAccount();
                                            ule resourcesProvider = xh2Var.getResourcesProvider();
                                            dz0 h = y69.h(1, resourcesProvider, context, false);
                                            FrameLayout frameLayout = new FrameLayout(context);
                                            int M = nm.M(16.0f);
                                            int i2 = yle.b5;
                                            Drawable Z = yle.Z(M, yle.u0(i2, resourcesProvider));
                                            wme M2 = ane.M(i2);
                                            frameLayout.setBackground(Z);
                                            ane.j(frameLayout, Z, M2, null, resourcesProvider);
                                            frameLayout.setPadding(nm.M(36.0f), 0, nm.M(36.0f), nm.M(14.0f));
                                            LinearLayout linearLayout = new LinearLayout(context);
                                            linearLayout.setOrientation(1);
                                            linearLayout.setGravity(1);
                                            frameLayout.addView(linearLayout, euh.c(-2.0f, -1));
                                            linearLayout.addView(new btf(ex7.E1, context, false), euh.t(ex7.E1, ex7.E1, 1, 0, 0, 0, -8));
                                            TextView textView = new TextView(context);
                                            textView.setText(fj6.M0(2131742523, null));
                                            ane.X(textView, yle.d5, resourcesProvider);
                                            textView.setTextSize(1, 17.0f);
                                            textView.setTypeface(nm.r1("fonts/rmedium.ttf"));
                                            textView.setGravity(17);
                                            TextView l = y69.l(linearLayout, textView, euh.t(-1, -2, 1, 0, 0, 0, 6), context);
                                            TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
                                            double d = mk7.w1(currentAccount).r4.k.i;
                                            l.setText((d <= 0.0d || Double.isNaN(d) || Double.isInfinite(d)) ? fj6.M0(2131742522, null) : fj6.a0(null, null, 2131742521, c.y(1000000000L, false), String.format(fj6.D0().y, "%.2f", Double.valueOf(d))));
                                            ane.X(l, yle.l5, resourcesProvider);
                                            l.setTextSize(1, 14.0f);
                                            l.setGravity(17);
                                            l.setLineSpacing(nm.M(1.0f), 1.0f);
                                            linearLayout.addView(l, euh.t(-1, -2, 1, 0, 0, 0, 24));
                                            orf orfVar = new orf(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131742520, null));
                                            to2 to2Var = new to2(R.drawable.mini_attach, 2);
                                            to2Var.c(nm.M(14.0f));
                                            int indexOf = spannableStringBuilder.toString().indexOf("📎");
                                            spannableStringBuilder.setSpan(to2Var, indexOf, indexOf + 2, 33);
                                            int indexOf2 = spannableStringBuilder.toString().indexOf("→");
                                            spannableStringBuilder.setSpan(new to2(R.drawable.wallet_intro_arrow, 2), indexOf2, indexOf2 + 1, 33);
                                            orfVar.setPadding(nm.M(0.0f), nm.M(8.0f), nm.M(0.0f), nm.M(8.0f));
                                            orfVar.a(R.drawable.wallet_intro_telegram, fj6.M0(2131742409, null), spannableStringBuilder);
                                            ImageView imageView = orfVar.b;
                                            int i3 = yle.h6;
                                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                            ane.s(imageView, i3, resourcesProvider, mode);
                                            linearLayout.addView(orfVar, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            orf orfVar2 = new orf(context, resourcesProvider);
                                            orfVar2.setPadding(nm.M(0.0f), nm.M(8.0f), nm.M(0.0f), nm.M(8.0f));
                                            orfVar2.a(R.drawable.wallet_intro_trade, fj6.M0(2131742313, null), fj6.M0(2131742518, null));
                                            ane.s(orfVar2.b, i3, resourcesProvider, mode);
                                            linearLayout.addView(orfVar2, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                                            orf orfVar3 = new orf(context, resourcesProvider);
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fj6.M0(2131742519, null));
                                            to2 to2Var2 = new to2(R.drawable.wallet_intro_chats, 2);
                                            int indexOf3 = spannableStringBuilder2.toString().indexOf("💬");
                                            spannableStringBuilder2.setSpan(to2Var2, indexOf3, indexOf3 + 2, 33);
                                            int indexOf4 = spannableStringBuilder2.toString().indexOf("⋮");
                                            spannableStringBuilder2.setSpan(new to2(R.drawable.wallet_intro_options, 2), indexOf4, indexOf4 + 1, 33);
                                            int indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→");
                                            while (indexOf5 >= 0) {
                                                int i4 = indexOf5 + 1;
                                                spannableStringBuilder2.setSpan(new to2(R.drawable.wallet_intro_arrow, 2), indexOf5, i4, 33);
                                                indexOf5 = TextUtils.indexOf(spannableStringBuilder2, "→", i4);
                                            }
                                            orfVar3.setPadding(nm.M(0.0f), nm.M(8.0f), nm.M(0.0f), nm.M(8.0f));
                                            orfVar3.a(R.drawable.wallet_intro_store, fj6.M0(2131742333, null), spannableStringBuilder2);
                                            ane.s(orfVar3.b, yle.h6, resourcesProvider, PorterDuff.Mode.SRC_IN);
                                            linearLayout.addView(orfVar3, euh.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
                                            w61 h2 = mob.h(24, resourcesProvider, context, true);
                                            h2.setText(fj6.M0(2131742508, null));
                                            linearLayout.addView(h2, euh.t(-1, 48, 1, 0, 0, 0, 0));
                                            u0i.b(h2, 0.02f, 1.1f);
                                            h.Q = frameLayout;
                                            dz0[] dz0VarArr = {h};
                                            dz0VarArr[0].o0(true);
                                            dz0VarArr[0].D();
                                            h2.setOnClickListener(new g5(dz0VarArr, (byte) 9));
                                            dz0VarArr[0].show();
                                            dz0VarArr[0].m(new ip1(xh2Var, wallettransaction2, wh2Var, (byte) 22));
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
                                        wh2Var = new wh2(xh2Var, b2);
                                        if (!messageObject.c4()) {
                                        }
                                        wrf.V0(xh2Var.getContext(), xh2Var.getCurrentAccount(), wallettransaction, null, null, null, wh2Var, xh2Var.getResourcesProvider());
                                    }
                                }
                            }
                        }
                    }
                    wallettransaction = null;
                    if (wallettransaction == null) {
                    }
                    wh2Var = new wh2(xh2Var, b2);
                    if (!messageObject.c4()) {
                    }
                    wrf.V0(xh2Var.getContext(), xh2Var.getCurrentAccount(), wallettransaction, null, null, null, wh2Var, xh2Var.getResourcesProvider());
                }
                break;
            case 1:
                e B = xh2Var.getDelegate() != null ? xh2Var.getDelegate().B() : null;
                if (B == null) {
                    B = LaunchActivity.T();
                }
                if (B != null) {
                    B.presentFragment(new wrf());
                    break;
                }
                break;
            default:
                xh2Var.invalidate();
                break;
        }
    }
}
