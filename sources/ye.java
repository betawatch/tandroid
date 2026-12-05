// default package

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ye implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ye(int i, long j, hvb hvbVar, fkc fkcVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = hvbVar;
        this.h = fkcVar;
        this.n = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = null;
        long j = this.b;
        int i = this.c;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.n;
        Object obj5 = this.d;
        final byte b2 = 1;
        final byte b3 = 0;
        switch (b) {
            case 0:
                Activity activity = (Activity) obj5;
                ArrayList arrayList = (ArrayList) obj3;
                hvb hvbVar = (hvb) obj2;
                fkc fkcVar = (fkc) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = o4b.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new h6b(activity, hvbVar, j3, 13, uh3.r(i, longValue), new hg(fkcVar, hashMap, (byte) 0), longValue).show();
                        break;
                    }
                } else {
                    fkcVar.a(hashMap);
                    break;
                }
                break;
            case 1:
                final b95 b95Var = (b95) obj5;
                final x85 x85Var = (x85) obj3;
                final gg2 gg2Var = (gg2) obj2;
                String str = (String) obj;
                v65 v65Var = (v65) obj4;
                b95Var.h = false;
                if (x85Var == null) {
                    gg2Var.a(null, str);
                    break;
                } else {
                    String str2 = x85Var.e;
                    if (!b95Var.A(x85Var) || b95Var.i(x85Var)) {
                        gg2Var.a(null, "Request expired or wallet changed");
                        break;
                    } else {
                        b95Var.g = x85Var;
                        if (!"sendTransaction".equals(str2) || x85Var.f == null || !kh7.s1(b95Var.a).a4.contains(b95.k(j, i).concat(".transfer"))) {
                            if (x85Var.l >= 0 || "disconnect".equals(str2)) {
                                v65Var.close();
                                b95Var.e(x85Var, false, new fkc() { // from class: w75
                                    @Override // fkc
                                    public final void a(Object obj6) {
                                        byte b4 = b2;
                                        gg2 gg2Var2 = gg2Var;
                                        x85 x85Var2 = x85Var;
                                        b95 b95Var2 = b95Var;
                                        String str3 = (String) obj6;
                                        switch (b4) {
                                            case 0:
                                                b95Var2.getClass();
                                                x85Var2.m = false;
                                                b95Var2.u(x85Var2);
                                                gg2Var2.a(null, str3);
                                                break;
                                            default:
                                                b95Var2.u(x85Var2);
                                                gg2Var2.a(null, str3);
                                                break;
                                        }
                                    }
                                });
                                break;
                            } else {
                                gg2Var.a(x85Var, null);
                                break;
                            }
                        } else {
                            x85Var.m = true;
                            b95Var.B(x85Var, v65Var, new fkc() { // from class: w75
                                @Override // fkc
                                public final void a(Object obj6) {
                                    byte b4 = b3;
                                    gg2 gg2Var2 = gg2Var;
                                    x85 x85Var2 = x85Var;
                                    b95 b95Var2 = b95Var;
                                    String str3 = (String) obj6;
                                    switch (b4) {
                                        case 0:
                                            b95Var2.getClass();
                                            x85Var2.m = false;
                                            b95Var2.u(x85Var2);
                                            gg2Var2.a(null, str3);
                                            break;
                                        default:
                                            b95Var2.u(x85Var2);
                                            gg2Var2.a(null, str3);
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    }
                }
                break;
            case 2:
                rt7.f(i).k(rt7.W1, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                break;
            case 3:
                kh7 kh7Var = (kh7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                zg7 zg7Var = (zg7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        kh7Var.getMessagesController().b4(chat, true);
                        runnableArr[0] = kh7Var.r0(j, i, zg7Var);
                        break;
                    } else if (zg7Var != null) {
                        zg7Var.a();
                        break;
                    }
                }
                break;
            default:
                kh7 kh7Var2 = (kh7) obj5;
                TLObject tLObject = (TLObject) obj2;
                lm6 lm6Var = (lm6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        kh7Var2.k4(webpagepreview.users, false);
                        kh7Var2.d4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((e97) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((e97) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if ((webPage instanceof TLRPC.TL_webPage) || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((e97) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    kr5.S(((e97) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((e97) arrayList2.get(i3)).k);
                            }
                        } else {
                            lm6Var.k(webPage.id, arrayList2);
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        ak7 messagesStorage = kh7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.j1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        kh7Var2.getNotificationCenter().k(52, Long.valueOf(j4), arrayList2);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ye(int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.a = (byte) 2;
        this.c = i;
        this.d = str;
        this.e = inputFile;
        this.f = inputEncryptedFile;
        this.h = bArr;
        this.n = bArr2;
        this.b = j;
    }

    public /* synthetic */ ye(kh7 kh7Var, HashMap hashMap, String str, TLObject tLObject, lm6 lm6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = kh7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = lm6Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ ye(Object obj, Object obj2, Object obj3, Serializable serializable, long j, int i, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.h = serializable;
        this.b = j;
        this.c = i;
        this.n = obj4;
    }
}
