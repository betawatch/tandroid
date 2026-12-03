// default package

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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

    public /* synthetic */ ye(int i, long j, stb stbVar, qic qicVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = stbVar;
        this.h = qicVar;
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
                stb stbVar = (stb) obj2;
                qic qicVar = (qic) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = c3b.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new v4b(activity, stbVar, j3, 13, vh3.r(i, longValue), new hg(qicVar, hashMap, (byte) 0), longValue).show();
                        break;
                    }
                } else {
                    qicVar.a(hashMap);
                    break;
                }
                break;
            case 1:
                final t85 t85Var = (t85) obj5;
                final p85 p85Var = (p85) obj3;
                final hg2 hg2Var = (hg2) obj2;
                String str = (String) obj;
                n65 n65Var = (n65) obj4;
                t85Var.h = false;
                if (p85Var == null) {
                    hg2Var.a(null, str);
                    break;
                } else {
                    String str2 = p85Var.e;
                    if (!t85Var.A(p85Var) || t85Var.i(p85Var)) {
                        hg2Var.a(null, "Request expired or wallet changed");
                        break;
                    } else {
                        t85Var.g = p85Var;
                        if (!"sendTransaction".equals(str2) || p85Var.f == null || !ah7.s1(t85Var.a).a4.contains(t85.k(j, i).concat(".transfer"))) {
                            if (p85Var.l >= 0 || "disconnect".equals(str2)) {
                                n65Var.close();
                                t85Var.e(p85Var, false, new qic() { // from class: o75
                                    @Override // qic
                                    public final void a(Object obj6) {
                                        byte b4 = b2;
                                        hg2 hg2Var2 = hg2Var;
                                        p85 p85Var2 = p85Var;
                                        t85 t85Var2 = t85Var;
                                        String str3 = (String) obj6;
                                        switch (b4) {
                                            case 0:
                                                t85Var2.getClass();
                                                p85Var2.m = false;
                                                t85Var2.u(p85Var2);
                                                hg2Var2.a(null, str3);
                                                break;
                                            default:
                                                t85Var2.u(p85Var2);
                                                hg2Var2.a(null, str3);
                                                break;
                                        }
                                    }
                                });
                                break;
                            } else {
                                hg2Var.a(p85Var, null);
                                break;
                            }
                        } else {
                            p85Var.m = true;
                            t85Var.B(p85Var, n65Var, new qic() { // from class: o75
                                @Override // qic
                                public final void a(Object obj6) {
                                    byte b4 = b3;
                                    hg2 hg2Var2 = hg2Var;
                                    p85 p85Var2 = p85Var;
                                    t85 t85Var2 = t85Var;
                                    String str3 = (String) obj6;
                                    switch (b4) {
                                        case 0:
                                            t85Var2.getClass();
                                            p85Var2.m = false;
                                            t85Var2.u(p85Var2);
                                            hg2Var2.a(null, str3);
                                            break;
                                        default:
                                            t85Var2.u(p85Var2);
                                            hg2Var2.a(null, str3);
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
                es7.f(i).k(es7.U1, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                break;
            case 3:
                ah7 ah7Var = (ah7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                pg7 pg7Var = (pg7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        ah7Var.getMessagesController().b4(chat, true);
                        runnableArr[0] = ah7Var.r0(j, i, pg7Var);
                        break;
                    } else if (pg7Var != null) {
                        pg7Var.a();
                        break;
                    }
                }
                break;
            default:
                ah7 ah7Var2 = (ah7) obj5;
                TLObject tLObject = (TLObject) obj2;
                bm6 bm6Var = (bm6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        ah7Var2.k4(webpagepreview.users, false);
                        ah7Var2.d4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((u87) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((u87) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if ((webPage instanceof TLRPC.TL_webPage) || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((u87) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    dr5.S(((u87) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((u87) arrayList2.get(i3)).k);
                            }
                        } else {
                            bm6Var.k(webPage.id, arrayList2);
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        pj7 messagesStorage = ah7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.j1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        ah7Var2.getNotificationCenter().k(50, Long.valueOf(j4), arrayList2);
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

    public /* synthetic */ ye(ah7 ah7Var, HashMap hashMap, String str, TLObject tLObject, bm6 bm6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = ah7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = bm6Var;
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
