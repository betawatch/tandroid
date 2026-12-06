// default package

import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import android.view.KeyEvent;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class zh implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zh(int i, fx1 fx1Var, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 7;
        this.b = i;
        this.c = fx1Var;
        this.e = eVar;
        this.d = tL_payments_assignPlayMarketTransaction;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x011b, code lost:
    
        if (r2.restricted == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0149, code lost:
    
        if (r2.restricted == false) goto L38;
     */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        String str2;
        long j;
        boolean z;
        long j2;
        long j3;
        String str3;
        byte b = this.a;
        byte b2 = 10;
        int i = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                wd wdVar = (wd) obj2;
                e eVar = (e) obj;
                if (tL_error != null) {
                    ul.e3(new ed(wdVar, (byte) 5));
                    break;
                } else {
                    ul.e3(new hc7((Object) sharedPreferences, tLObject, (Object) wdVar, this.b, (Object) eVar, (byte) 2));
                    break;
                }
            case 1:
                ul.e3(new hf(obj3, obj2, (Object) tL_error, (Object) tLObject, this.b, obj, (byte) 1));
                break;
            case 2:
                ul.e3(new hf((KeyEvent.Callback) obj3, (Object) tLObject, this.b, obj2, obj, (TLObject) tL_error, (byte) 3));
                break;
            case 3:
                ul.e3(new hc7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 11));
                break;
            case 4:
                String str4 = LaunchActivity.C1;
                ul.f3(new hc7(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 17), 2L);
                break;
            case 5:
                yw6 yw6Var = (yw6) obj3;
                String str5 = (String) obj2;
                String str6 = (String) obj;
                if (tLObject == null) {
                    ul.e3(new ou6(yw6Var, str6, (byte) 2));
                    break;
                } else {
                    TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) tLObject;
                    if (i != -1 && !tL_emojiKeywordsDifference.lang_code.equals(str5)) {
                        yw6Var.getMessagesStorage().a.b(new ou6(yw6Var, str6, (byte) 1));
                        break;
                    } else {
                        yw6Var.getMessagesStorage().a.b(new ql6(yw6Var, tL_emojiKeywordsDifference, str6, (byte) 8));
                        ul.e3(new xt6(yw6Var, b2));
                        break;
                    }
                }
                break;
            case 6:
                qh7 qh7Var = (qh7) obj3;
                String str7 = (String) obj2;
                String str8 = (String) obj;
                int i2 = qh7Var.r2;
                int i3 = this.b;
                if (i3 == i2) {
                    String str9 = "proxyDialogAddress";
                    if (tLObject instanceof TLRPC.TL_help_promoDataEmpty) {
                        qh7Var.o2 = ((TLRPC.TL_help_promoDataEmpty) tLObject).expires;
                        ul.e3(new ed7(qh7Var, b2));
                        z = true;
                        str = "proxyDialogAddress";
                        str2 = "proxy_dialog";
                        j = 0;
                    } else if (tLObject instanceof TLRPC.TL_help_promoData) {
                        TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) tLObject;
                        TLRPC.Peer peer = tL_help_promoData.peer;
                        if (peer == null) {
                            str3 = "proxyDialogAddress";
                            z = false;
                            j3 = 0;
                            j2 = 0;
                        } else {
                            j2 = 0;
                            j3 = peer.user_id;
                            if (j3 == 0) {
                                long j4 = peer.chat_id;
                                if (j4 != 0) {
                                    j3 = -j4;
                                    int i4 = 0;
                                    while (i4 < tL_help_promoData.chats.size()) {
                                        TLRPC.Chat chat = tL_help_promoData.chats.get(i4);
                                        str3 = str9;
                                        if (chat.id == tL_help_promoData.peer.chat_id) {
                                            if (!chat.kicked) {
                                                break;
                                            }
                                            z = true;
                                        } else {
                                            i4++;
                                            str9 = str3;
                                        }
                                    }
                                } else {
                                    str3 = "proxyDialogAddress";
                                    j3 = -peer.channel_id;
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 < tL_help_promoData.chats.size()) {
                                            TLRPC.Chat chat2 = tL_help_promoData.chats.get(i5);
                                            if (chat2.id != tL_help_promoData.peer.channel_id) {
                                                i5++;
                                            } else if (!chat2.kicked) {
                                                break;
                                            }
                                        }
                                    }
                                    z = false;
                                }
                            }
                            str3 = str9;
                            z = false;
                        }
                        qh7Var.u2 = j3;
                        if (tL_help_promoData.proxy) {
                            qh7Var.v2 = 0;
                        } else if (TextUtils.isEmpty(tL_help_promoData.psa_type)) {
                            qh7Var.v2 = 2;
                        } else {
                            qh7Var.v2 = 1;
                            qh7Var.x2 = tL_help_promoData.psa_type;
                        }
                        qh7Var.y2 = xg4.o(str7, str8);
                        qh7Var.w2 = tL_help_promoData.psa_message;
                        qh7Var.o2 = tL_help_promoData.expires;
                        SharedPreferences.Editor edit = qh7.e1().edit();
                        edit.putLong("proxy_dialog", qh7Var.u2);
                        str = str3;
                        edit.putString(str, qh7Var.y2);
                        edit.putInt("promo_dialog_type", qh7Var.v2);
                        String str10 = qh7Var.w2;
                        if (str10 != null) {
                            edit.putString("promo_psa_message", str10);
                        } else {
                            edit.remove("promo_psa_message");
                        }
                        String str11 = qh7Var.x2;
                        if (str11 != null) {
                            edit.putString("promo_psa_type", str11);
                        } else {
                            edit.remove("promo_psa_type");
                        }
                        edit.putInt("nextPromoInfoCheckTime", qh7Var.o2);
                        edit.commit();
                        ul.e3(new qq6((Object) qh7Var, (Object) tL_help_promoData, (byte) 28));
                        str2 = "proxy_dialog";
                        if (z) {
                            j = j2;
                        } else {
                            j = j2;
                            ul.e3(new nc7((Object) qh7Var, j3, (Object) tL_help_promoData, i3, (byte) 9));
                        }
                    } else {
                        str = "proxyDialogAddress";
                        str2 = "proxy_dialog";
                        j = 0;
                        qh7Var.o2 = qh7Var.getConnectionsManager().getCurrentTime() + 3600;
                        z = true;
                    }
                    if (z) {
                        qh7Var.u2 = j;
                        qh7.e1().edit().putLong(str2, qh7Var.u2).remove(str).putInt("nextPromoInfoCheckTime", qh7Var.o2).commit();
                        qh7Var.q2 = 0;
                        qh7Var.p2 = false;
                        ul.e3(new ef7(qh7Var, (byte) 17));
                        break;
                    }
                }
                break;
            case 7:
                fx1 fx1Var = (fx1) obj3;
                e eVar2 = (e) obj;
                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = (TLRPC.TL_payments_assignPlayMarketTransaction) obj2;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        ul.e3(new l86(i, tL_error, eVar2, tL_payments_assignPlayMarketTransaction));
                        break;
                    }
                } else {
                    qh7.s1(i).Z3((TLRPC.Updates) tLObject, false);
                    ul.e3(fx1Var);
                    break;
                }
                break;
            case 8:
                ul.e3(new hc7((Object) tLObject, obj3, obj2, this.b, obj, (byte) 26));
                break;
            case 9:
                oqa oqaVar = (oqa) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                ul.e3(new aj0((wd[]) obj2, (byte) 9));
                int i6 = this.b;
                if (tL_error != null) {
                    ul.e3(new xla((Object) oqaVar, i6, (Object) tL_error, (Object) tL_messages_editMessage, (byte) 1));
                    break;
                } else {
                    qh7.s1(i6).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            default:
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                iv0 iv0Var = (iv0) obj;
                if (tL_error != null && eg4.r(tL_error.text) && obj3 != null) {
                    eg4.n(i).u(new Object[]{tL_messages_getAttachedStickers, iv0Var}, obj3);
                    break;
                } else {
                    iv0Var.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ zh(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ zh(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ zh(LaunchActivity launchActivity, Uri uri, int i, wd wdVar) {
        this.a = (byte) 4;
        this.c = launchActivity;
        this.e = uri;
        this.b = i;
        this.d = wdVar;
    }
}
