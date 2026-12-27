// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wo7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = 0;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                kq7 kq7Var = (kq7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (a41.a) {
                        mk4.b("account " + kq7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    kq7Var.getUserConfig().d = true;
                    pxa.f = str;
                    pxa.e = i2;
                    kq7Var.getUserConfig().u(false);
                }
                an.h3(new sl7(kq7Var, (byte) 2));
                break;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                qhe qheVar = (qhe) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) vector.objects.get(i);
                        arrayList.add(tL_premiumGiftCodeOption);
                        String str2 = tL_premiumGiftCodeOption.store_product;
                        if (str2 != null) {
                            r53 r53Var = new r53();
                            r53Var.c = "inapp";
                            r53Var.b = str2;
                            arrayList2.add(r53Var.a());
                        }
                        i++;
                    }
                    boolean isEmpty = arrayList2.isEmpty();
                    int i3 = this.b;
                    if (!isEmpty && jq0.j()) {
                        vk0.h().o(arrayList2, new ap(arrayList, chat, i3, qheVar));
                        break;
                    } else {
                        an.h3(new bq0(chat, i3, arrayList, qheVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 2:
                an.h3(new n27((e) obj2, tLObject, this.b, obj, (byte) 9));
                break;
            case 3:
                an.h3(new tk7((Object) tLObject, this.b, obj2, (Object) tL_error, obj, (byte) 6));
                break;
            case 4:
                yr3 yr3Var = (yr3) obj2;
                yr3Var.getClass();
                an.h3(new n27((no9) yr3Var, this.b, tLObject, (String) obj, (byte) 21));
                break;
            case 5:
                an.h3(new ii4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                break;
            case 6:
                rj4 rj4Var = (rj4) obj2;
                qj4 qj4Var = (qj4) obj;
                rj4Var.A0 = false;
                if (!(tLObject instanceof Vector)) {
                    if (tL_error != null) {
                        if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                            rj4Var.h(0, false);
                            break;
                        } else {
                            rj4Var.v0 = false;
                            rj4Var.c(qj4Var, false, false);
                            rj4Var.q(i2);
                            break;
                        }
                    }
                } else {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (rj4Var.r0 == null) {
                            rj4Var.r0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            rj4Var.r0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    rj4Var.q(i2);
                    break;
                }
                break;
            case 7:
                an.h3(new n27((e) obj2, tLObject, this.b, obj, (byte) 24));
                break;
            case 8:
                an.h3(new n27((no9) obj2, this.b, tLObject, (String) obj, (byte) 28));
                break;
            case 9:
                q57 q57Var = (q57) obj2;
                qhe qheVar2 = (qhe) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (!z) {
                    q57Var.C1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new eq0(qheVar2, (byte) 8));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    q57Var.C1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), q57.t(arrayList3), new eq0(qheVar2, (byte) 7));
                    break;
                }
            case 10:
                an.h3(new wg6(obj2, (Object) tLObject, this.b, obj, (byte) 10));
                break;
            case 11:
                an.h3(new wg6((Object) tLObject, this.b, obj2, obj, (byte) 13));
                break;
            case 12:
                an.h3(new wg6(obj2, this.b, (Object) tLObject, obj, (byte) 25));
                break;
            case 13:
                an.h3(new ixa(obj2, this.b, (Object) tLObject, obj, (byte) 0));
                break;
            case 14:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                break;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ wo7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
