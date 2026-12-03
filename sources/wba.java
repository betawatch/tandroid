// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class wba implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ dda b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ u87 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Object l;

    public /* synthetic */ wba(dda ddaVar, String str, List list, boolean z, u87 u87Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, cw1 cw1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = ddaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = u87Var;
        this.c = keyboardButtonProto;
        this.f = cw1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = tL_inputCheckPasswordSRP;
        this.k = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0236  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        boolean z;
        TLRPC.TL_messages_sendMedia tL_messages_sendMedia;
        boolean z2;
        byte b = this.a;
        Object obj = this.j;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.c;
        Object obj5 = this.l;
        switch (b) {
            case 0:
                pl.e3(new eca(this.b, tLObject, (TLRPC.TL_messages_addPollAnswer) obj5, (TLObject) obj4, this.d, this.e, (pca) obj3, this.g, (pca) obj2, this.i, (HashMap) obj, this.k));
                break;
            case 1:
                final TLObject tLObject2 = (TLObject) obj4;
                final pca pcaVar = (pca) obj3;
                final pca pcaVar2 = (pca) obj2;
                final HashMap hashMap = (HashMap) obj;
                TLRPC.Message message = (TLRPC.Message) obj5;
                final dda ddaVar = this.b;
                final u87 u87Var = this.d;
                final String str = this.e;
                final boolean z3 = this.g;
                final Object obj6 = this.i;
                boolean z4 = this.k;
                if (tL_error != null && ((((z2 = tLObject2 instanceof TLRPC.TL_messages_sendMedia)) || (tLObject2 instanceof TL_ephemeral.TL_sendMessage) || (tLObject2 instanceof TLRPC.TL_messages_editMessage) || (tLObject2 instanceof TLRPC.TL_messages_addPollAnswer)) && rf4.r(tL_error.text))) {
                    String str2 = tL_error.text;
                    if (str2 == null || !rf4.r(str2) || !str2.endsWith("COVER_EXPIRED")) {
                        z = z4;
                        if (obj6 == null) {
                            if (pcaVar2 != null) {
                                pl.e3(new af7((Object) ddaVar, (Object) message, z, (Object) tLObject2, (Object) pcaVar2, (byte) 19));
                                break;
                            }
                            if (tL_error != null && (tLObject2 instanceof TLRPC.TL_messages_sendMedia)) {
                                tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject2;
                                if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaStakeDice) {
                                    if ("GAME_HASH_INVALID".equalsIgnoreCase(tL_error.text)) {
                                        final boolean z5 = z;
                                        ddaVar.getConnectionsManager().sendRequestTyped(new TLRPC.TL_messages_getEmojiGameInfo(), new qc((byte) 0), new jic() { // from class: fca
                                            @Override // jic
                                            public final void a(Object obj7, Object obj8) {
                                                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj7;
                                                if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                                                    String str3 = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).game_hash;
                                                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject2;
                                                    TLRPC.InputMedia inputMedia = tL_messages_sendMedia2.media;
                                                    if (inputMedia instanceof TLRPC.TL_inputMediaStakeDice) {
                                                        ((TLRPC.TL_inputMediaStakeDice) inputMedia).game_hash = str3;
                                                    }
                                                    dda.this.N(tL_messages_sendMedia2, u87Var, str, pcaVar, z3, pcaVar2, obj6, hashMap, z5);
                                                }
                                            }
                                        });
                                        break;
                                    } else if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                                        TLRPC.TL_inputMediaStakeDice tL_inputMediaStakeDice = (TLRPC.TL_inputMediaStakeDice) tL_messages_sendMedia.media;
                                        e S = LaunchActivity.S();
                                        if (S != null) {
                                            pl.e3(new eca(ddaVar, S, tL_inputMediaStakeDice, tLObject2, u87Var, str, pcaVar, z3, pcaVar2, obj6, hashMap, z));
                                            break;
                                        } else {
                                            tLObject2 = tLObject2;
                                        }
                                    }
                                }
                            }
                            if (!(tLObject2 instanceof TLRPC.TL_messages_addPollAnswer)) {
                                if (!(tLObject2 instanceof TLRPC.TL_messages_editMessage)) {
                                    pl.e3(new gca(ddaVar, z, tL_error, message, tLObject, u87Var, hashMap, str, tLObject2));
                                    break;
                                } else {
                                    pl.e3(new gca(ddaVar, tL_error, message, tLObject, u87Var, str, hashMap, z, tLObject2));
                                    break;
                                }
                            } else {
                                pl.e3(new oba(ddaVar, tL_error, message, tLObject, u87Var, str, hashMap, z, tLObject2));
                                break;
                            }
                        } else {
                            ddaVar.getFileRefController().u(new Object[]{tLObject2, u87Var, str, pcaVar, Boolean.valueOf(z3), pcaVar2, Boolean.valueOf(z)}, obj6);
                            break;
                        }
                    } else {
                        if (z2) {
                            TLRPC.InputMedia inputMedia = ((TLRPC.TL_messages_sendMedia) tLObject2).media;
                            if (inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) inputMedia;
                                tL_inputMediaUploadedDocument.video_cover = null;
                                tL_inputMediaUploadedDocument.flags &= -65;
                            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                                TLRPC.TL_inputMediaDocument tL_inputMediaDocument = (TLRPC.TL_inputMediaDocument) inputMedia;
                                tL_inputMediaDocument.video_cover = null;
                                tL_inputMediaDocument.flags &= -9;
                            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocumentExternal) {
                                TLRPC.TL_inputMediaDocumentExternal tL_inputMediaDocumentExternal = (TLRPC.TL_inputMediaDocumentExternal) inputMedia;
                                tL_inputMediaDocumentExternal.video_cover = null;
                                tL_inputMediaDocumentExternal.flags &= -5;
                            }
                            ddaVar.N(tLObject2, u87Var, str, pcaVar, z3, pcaVar2, obj6, hashMap, z4);
                            break;
                        } else if (tLObject2 instanceof TL_ephemeral.TL_sendMessage) {
                            TLRPC.InputMedia inputMedia2 = ((TL_ephemeral.TL_sendMessage) tLObject2).media;
                            if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument2 = (TLRPC.TL_inputMediaUploadedDocument) inputMedia2;
                                tL_inputMediaUploadedDocument2.video_cover = null;
                                tL_inputMediaUploadedDocument2.flags &= -65;
                            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                                TLRPC.TL_inputMediaDocument tL_inputMediaDocument2 = (TLRPC.TL_inputMediaDocument) inputMedia2;
                                tL_inputMediaDocument2.video_cover = null;
                                tL_inputMediaDocument2.flags &= -9;
                            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocumentExternal) {
                                TLRPC.TL_inputMediaDocumentExternal tL_inputMediaDocumentExternal2 = (TLRPC.TL_inputMediaDocumentExternal) inputMedia2;
                                tL_inputMediaDocumentExternal2.video_cover = null;
                                tL_inputMediaDocumentExternal2.flags &= -5;
                            }
                            ddaVar.N(tLObject2, u87Var, str, pcaVar, z3, pcaVar2, obj6, hashMap, z4);
                        } else if (tLObject2 instanceof TLRPC.TL_messages_editMessage) {
                            TLRPC.InputMedia inputMedia3 = ((TLRPC.TL_messages_editMessage) tLObject2).media;
                            if (inputMedia3 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument3 = (TLRPC.TL_inputMediaUploadedDocument) inputMedia3;
                                tL_inputMediaUploadedDocument3.video_cover = null;
                                tL_inputMediaUploadedDocument3.flags &= -65;
                            } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                                TLRPC.TL_inputMediaDocument tL_inputMediaDocument3 = (TLRPC.TL_inputMediaDocument) inputMedia3;
                                tL_inputMediaDocument3.video_cover = null;
                                tL_inputMediaDocument3.flags &= -9;
                            } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocumentExternal) {
                                TLRPC.TL_inputMediaDocumentExternal tL_inputMediaDocumentExternal3 = (TLRPC.TL_inputMediaDocumentExternal) inputMedia3;
                                tL_inputMediaDocumentExternal3.video_cover = null;
                                tL_inputMediaDocumentExternal3.flags &= -5;
                            }
                            ddaVar.N(tLObject2, u87Var, str, pcaVar, z3, pcaVar2, obj6, hashMap, z4);
                        } else if (tLObject2 instanceof TLRPC.TL_messages_addPollAnswer) {
                            TLRPC.InputMedia inputMedia4 = ((TLRPC.TL_messages_addPollAnswer) tLObject2).answer.input_media;
                            if (inputMedia4 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument4 = (TLRPC.TL_inputMediaUploadedDocument) inputMedia4;
                                tL_inputMediaUploadedDocument4.video_cover = null;
                                tL_inputMediaUploadedDocument4.flags &= -65;
                            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                                TLRPC.TL_inputMediaDocument tL_inputMediaDocument4 = (TLRPC.TL_inputMediaDocument) inputMedia4;
                                tL_inputMediaDocument4.video_cover = null;
                                tL_inputMediaDocument4.flags &= -9;
                            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocumentExternal) {
                                TLRPC.TL_inputMediaDocumentExternal tL_inputMediaDocumentExternal4 = (TLRPC.TL_inputMediaDocumentExternal) inputMedia4;
                                tL_inputMediaDocumentExternal4.video_cover = null;
                                tL_inputMediaDocumentExternal4.flags &= -5;
                            }
                            ddaVar.N(tLObject2, u87Var, str, pcaVar, z3, pcaVar2, obj6, hashMap, z4);
                        }
                        if (tL_error != null) {
                            tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject2;
                            if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaStakeDice) {
                            }
                        }
                        if (!(tLObject2 instanceof TLRPC.TL_messages_addPollAnswer)) {
                        }
                    }
                }
                z = z4;
                if (tL_error != null) {
                }
                if (!(tLObject2 instanceof TLRPC.TL_messages_addPollAnswer)) {
                }
                break;
            default:
                final List list = (List) obj5;
                final TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) obj4;
                final cw1 cw1Var = (cw1) obj3;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                final TLObject[] tLObjectArr = (TLObject[]) this.i;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj;
                final dda ddaVar2 = this.b;
                final String str3 = this.e;
                final boolean z6 = this.g;
                final u87 u87Var2 = this.d;
                final boolean z7 = this.k;
                pl.e3(new Runnable() { // from class: qaa
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str4;
                        y02 y02Var;
                        final dda ddaVar3 = dda.this;
                        String str5 = str3;
                        List list2 = list;
                        boolean z8 = z6;
                        TLObject tLObject3 = tLObject;
                        final u87 u87Var3 = u87Var2;
                        final TL_keyboard.KeyboardButtonProto keyboardButtonProto2 = keyboardButtonProto;
                        final cw1 cw1Var2 = cw1Var;
                        final TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        TLObject[] tLObjectArr2 = tLObjectArr;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                        final boolean z9 = z7;
                        ddaVar3.r.remove(str5);
                        list2.remove(str5);
                        if (z8 && tLObject3 == null) {
                            ddaVar3.m0(false, u87Var3, keyboardButtonProto2, null, null, cw1Var2);
                            return;
                        }
                        if (tLObject3 == null) {
                            if (tL_error2 == null || cw1Var2.getParentActivity() == null) {
                                return;
                            }
                            if ("PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                if (tL_inputCheckPasswordSRP2 == null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cw1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = qf6.M0(2131752995, null);
                                    alertDialog$Builder.a.U = pl.U2(qf6.a0("BotOwnershipTransferReadyAlertText", null, 2131752992, new Object[0]));
                                    alertDialog$Builder.j(qf6.M0(2131752993, null), new ag(ddaVar3, z9, u87Var3, keyboardButtonProto2, cw1Var2));
                                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                    cw1Var2.showDialog(alertDialog$Builder.a);
                                    return;
                                }
                                return;
                            }
                            if (!"PASSWORD_MISSING".equals(tL_error2.text) && !tL_error2.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error2.text.startsWith("SESSION_TOO_FRESH_")) {
                                if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                    ConnectionsManager.getInstance(ddaVar3.currentAccount).sendRequest(new TL_account.getPassword(), new RequestDelegate() { // from class: jba
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject4, TLRPC.TL_error tL_error3) {
                                            pl.e3(new mu6(ddaVar3, tL_error3, tLObject4, twoStepVerificationActivity2, z9, u87Var3, keyboardButtonProto2, cw1Var2));
                                        }
                                    }, 8);
                                    return;
                                } else {
                                    if (twoStepVerificationActivity2 != null) {
                                        twoStepVerificationActivity2.t0();
                                        twoStepVerificationActivity2.finishFragment();
                                        return;
                                    }
                                    return;
                                }
                            }
                            if (twoStepVerificationActivity2 != null) {
                                twoStepVerificationActivity2.t0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(cw1Var2.getParentActivity());
                            alertDialog$Builder2.a.S = qf6.M0(2131751254, null);
                            LinearLayout linearLayout = new LinearLayout(cw1Var2.getParentActivity());
                            linearLayout.setPadding(pl.M(24.0f), pl.M(2.0f), pl.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(cw1Var2.getParentActivity());
                            int i = wtb.j5;
                            uub.X(textView, i, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((qf6.a0 ? 5 : 3) | 48);
                            ep9.q("BotOwnershipTransferAlertText", null, 2131752994, new Object[0], textView);
                            linearLayout.addView(textView, sye.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(cw1Var2.getParentActivity());
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(cw1Var2.getParentActivity());
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(qf6.a0 ? pl.M(11.0f) : 0, pl.M(9.0f), qf6.a0 ? 0 : pl.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            uub.s(imageView, i, null, mode);
                            TextView textView2 = new TextView(cw1Var2.getParentActivity());
                            uub.X(textView2, i, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((qf6.a0 ? 5 : 3) | 48);
                            textView2.setText(pl.U2(qf6.M0(2131751257, null)));
                            if (qf6.a0) {
                                linearLayout2.addView(textView2, sye.o(-1, -2));
                                linearLayout2.addView(imageView, sye.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, sye.o(-2, -2));
                                linearLayout2.addView(textView2, sye.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(cw1Var2.getParentActivity());
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(cw1Var2.getParentActivity());
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(qf6.a0 ? pl.M(11.0f) : 0, pl.M(9.0f), qf6.a0 ? 0 : pl.M(11.0f), 0);
                            uub.s(imageView2, i, null, mode);
                            TextView textView3 = new TextView(cw1Var2.getParentActivity());
                            uub.X(textView3, i, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((qf6.a0 ? 5 : 3) | 48);
                            textView3.setText(pl.U2(qf6.M0(2131751256, null)));
                            if (qf6.a0) {
                                linearLayout3.addView(textView3, sye.o(-1, -2));
                                linearLayout3.addView(imageView2, sye.r(-2, -2, 5));
                            } else {
                                linearLayout3.addView(imageView2, sye.o(-2, -2));
                                linearLayout3.addView(textView3, sye.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                alertDialog$Builder2.j(qf6.M0(2131751248, null), new xp1(cw1Var2, (byte) 5));
                                alertDialog$Builder2.g(qf6.M0(2131752562, null), null);
                            } else {
                                TextView textView4 = new TextView(cw1Var2.getParentActivity());
                                uub.X(textView4, i, null);
                                textView4.setTextSize(1, 16.0f);
                                ep9.p(textView4, (qf6.a0 ? 5 : 3) | 48, null, 2131751255);
                                linearLayout.addView(textView4, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(qf6.M0(2131747545, null), null);
                            }
                            cw1Var2.showDialog(alertDialog$Builder2.a);
                            return;
                        }
                        if (twoStepVerificationActivity2 != null) {
                            twoStepVerificationActivity2.t0();
                            twoStepVerificationActivity2.finishFragment();
                        }
                        long a1 = u87Var3.a1();
                        long j = u87Var3.k.via_bot_id;
                        if (j != 0) {
                            a1 = j;
                        }
                        if (a1 > 0) {
                            TLRPC.User X1 = ddaVar3.getMessagesController().X1(Long.valueOf(a1));
                            if (X1 != null) {
                                str4 = jx2.m(0, X1.first_name, X1.last_name);
                            }
                            str4 = null;
                        } else {
                            TLRPC.Chat M0 = ddaVar3.getMessagesController().M0(Long.valueOf(-a1));
                            if (M0 != null) {
                                str4 = M0.title;
                            }
                            str4 = null;
                        }
                        if (str4 == null) {
                            str4 = "bot";
                        }
                        TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) anb.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                        if (tL_inlineButtonTypeUrlAuth != null) {
                            if (tLObject3 instanceof TLRPC.TL_urlAuthResultRequest) {
                                sv7.b(false, ddaVar3.currentAccount, (TLRPC.TL_messages_requestUrlAuth) tLObjectArr2[0], (TLRPC.TL_urlAuthResultRequest) tLObject3, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else if (tLObject3 instanceof TLRPC.TL_urlAuthResultAccepted) {
                                sv7.b(false, ddaVar3.currentAccount, (TLRPC.TL_messages_requestUrlAuth) tLObjectArr2[0], (TLRPC.TL_urlAuthResultAccepted) tLObject3, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else {
                                if (tLObject3 instanceof TLRPC.TL_urlAuthResultDefault) {
                                    rj.n0(cw1Var2, tL_inlineButtonTypeUrlAuth.url, false, true);
                                    return;
                                }
                                return;
                            }
                        }
                        if (anb.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                            if (tLObject3 instanceof TLRPC.TL_payments_paymentFormStars) {
                                c3b.v(ddaVar3.currentAccount, false).X(u87Var3, ((TLRPC.TL_payments_getPaymentForm) tLObjectArr2[0]).invoice, (TLRPC.TL_payments_paymentFormStars) tLObject3, new iba(ddaVar3, str5, list2, (byte) 0), new zm0((byte) 27));
                                return;
                            }
                            if (tLObject3 instanceof TLRPC.PaymentForm) {
                                TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject3;
                                ddaVar3.getMessagesController().k4(paymentForm.users, false);
                                cw1Var2.presentFragment(new p(paymentForm, u87Var3, null, cw1Var2));
                                return;
                            } else if (!(tLObject3 instanceof TLRPC.TL_payments_paymentReceiptStars)) {
                                if (tLObject3 instanceof TLRPC.PaymentReceipt) {
                                    cw1Var2.presentFragment(new p((TLRPC.PaymentReceipt) tLObject3));
                                    return;
                                }
                                return;
                            } else {
                                Context context = LaunchActivity.H1;
                                if (context == null) {
                                    context = a.b;
                                }
                                f5b.n1(context, ddaVar3.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject3, null);
                                return;
                            }
                        }
                        TLRPC.TL_messages_botCallbackAnswer tL_messages_botCallbackAnswer = (TLRPC.TL_messages_botCallbackAnswer) tLObject3;
                        TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) anb.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeCallback.class);
                        if (!z8 && tL_messages_botCallbackAnswer.cache_time != 0 && (tL_inlineButtonTypeCallback == null || !tL_inlineButtonTypeCallback.requires_password)) {
                            ddaVar3.getMessagesStorage().x1(str5, tL_messages_botCallbackAnswer);
                        }
                        String str6 = tL_messages_botCallbackAnswer.message;
                        if (str6 == null) {
                            if (tL_messages_botCallbackAnswer.url == null || cw1Var2.getParentActivity() == null) {
                                return;
                            }
                            TLRPC.User X12 = ddaVar3.getMessagesController().X1(Long.valueOf(a1));
                            boolean z10 = X12 != null && X12.verified;
                            if (!anb.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                rj.n0(cw1Var2, tL_messages_botCallbackAnswer.url, false, false);
                                return;
                            }
                            TLRPC.MessageMedia messageMedia = u87Var3.k.media;
                            TLRPC.TL_game tL_game = messageMedia instanceof TLRPC.TL_messageMediaGame ? messageMedia.game : null;
                            if (tL_game != null) {
                                cw1Var2.nc(tL_game, u87Var3, tL_messages_botCallbackAnswer.url, !z10 && x07.v("askgame_", a1, ah7.s1(ddaVar3.currentAccount).Z3, true), a1);
                                return;
                            }
                            return;
                        }
                        if (tL_messages_botCallbackAnswer.alert) {
                            if (cw1Var2.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(cw1Var2.getParentActivity());
                                alertDialog$Builder3.a.S = str4;
                                alertDialog$Builder3.j(qf6.M0(2131747545, null), null);
                                String str7 = tL_messages_botCallbackAnswer.message;
                                qd qdVar = alertDialog$Builder3.a;
                                qdVar.U = str7;
                                cw1Var2.showDialog(qdVar);
                                return;
                            }
                            return;
                        }
                        if (cw1Var2.c3 == null && cw1Var2.b1 != null && cw1Var2.getParentActivity() != null) {
                            FrameLayout frameLayout = new FrameLayout(cw1Var2.getParentActivity());
                            cw1Var2.c3 = frameLayout;
                            cw1Var2.b1.addView(frameLayout, sye.o(-1, 48));
                            cw1Var2.b1.i(11, cw1Var2.c3);
                            cw1Var2.b1.h(cw1Var2.c3);
                            TextView textView5 = new TextView(cw1Var2.getParentActivity());
                            cw1Var2.e3 = textView5;
                            textView5.setTextSize(1, 14.0f);
                            uub.X(cw1Var2.e3, wtb.We, cw1Var2.getResourceProvider());
                            cw1Var2.e3.setTypeface(pl.o());
                            cw1Var2.e3.setSingleLine(true);
                            TextView textView6 = cw1Var2.e3;
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            textView6.setEllipsize(truncateAt);
                            cw1Var2.e3.setMaxLines(1);
                            cw1Var2.c3.addView(cw1Var2.e3, sye.d(-2, -2.0f, 51, 8.0f, 5.0f, 8.0f, 0.0f));
                            TextView textView7 = new TextView(cw1Var2.getParentActivity());
                            cw1Var2.f3 = textView7;
                            textView7.setTextSize(1, 14.0f);
                            uub.X(cw1Var2.f3, wtb.Xe, cw1Var2.getResourceProvider());
                            cw1Var2.f3.setSingleLine(true);
                            cw1Var2.f3.setEllipsize(truncateAt);
                            cw1Var2.f3.setMaxLines(1);
                            cw1Var2.c3.addView(cw1Var2.f3, sye.d(-2, -2.0f, 51, 8.0f, 23.0f, 8.0f, 0.0f));
                        }
                        FrameLayout frameLayout2 = cw1Var2.c3;
                        if (frameLayout2 == null || (y02Var = cw1Var2.b1) == null) {
                            return;
                        }
                        y02Var.j(frameLayout2, true, true);
                        cw1Var2.e3.setText(str4);
                        cw1Var2.f3.setText(tx3.m(str6.replace('\n', ' '), cw1Var2.f3.getPaint().getFontMetricsInt(), false, null, 0));
                        ws1 ws1Var = cw1Var2.d3;
                        if (ws1Var != null) {
                            pl.r(ws1Var);
                        }
                        ws1 ws1Var2 = new ws1(cw1Var2, (byte) 1);
                        cw1Var2.d3 = ws1Var2;
                        pl.f3(ws1Var2, 3000L);
                    }
                });
                break;
        }
    }

    public /* synthetic */ wba(dda ddaVar, TLObject tLObject, u87 u87Var, String str, pca pcaVar, boolean z, pca pcaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = ddaVar;
        this.c = tLObject;
        this.d = u87Var;
        this.e = str;
        this.f = pcaVar;
        this.g = z;
        this.h = pcaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public /* synthetic */ wba(dda ddaVar, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject, u87 u87Var, String str, pca pcaVar, boolean z, pca pcaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = ddaVar;
        this.l = tL_messages_addPollAnswer;
        this.c = tLObject;
        this.d = u87Var;
        this.e = str;
        this.f = pcaVar;
        this.g = z;
        this.h = pcaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
