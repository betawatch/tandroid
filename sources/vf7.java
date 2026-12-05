// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class vf7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vf7(lr7 lr7Var, hr7 hr7Var, int i) {
        this.a = (byte) 11;
        this.c = lr7Var;
        this.d = hr7Var;
        this.b = i;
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
                kh7 kh7Var = (kh7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (e21.a) {
                        ef4.b("account " + kh7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    kh7Var.getUserConfig().d = true;
                    tla.f = str;
                    tla.e = i2;
                    kh7Var.getUserConfig().u(false);
                }
                pl.e3(new wc7(kh7Var, (byte) 10));
                break;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                fkc fkcVar = (fkc) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) vector.objects.get(i);
                        arrayList.add(tL_premiumGiftCodeOption);
                        String str2 = tL_premiumGiftCodeOption.store_product;
                        if (str2 != null) {
                            j5 j5Var = new j5();
                            j5Var.b = "inapp";
                            j5Var.a = str2;
                            arrayList2.add(j5Var.a());
                        }
                        i++;
                    }
                    boolean isEmpty = arrayList2.isEmpty();
                    int i3 = this.b;
                    if (!isEmpty && mo0.j()) {
                        bj0.h().o(arrayList2, new nn(arrayList, chat, i3, fkcVar));
                        break;
                    } else {
                        pl.e3(new eo0(chat, i3, arrayList, fkcVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 2:
                pl.e3(new pt6((e) obj2, tLObject, this.b, obj, (byte) 9));
                break;
            case 3:
                pl.e3(new zb7((Object) tLObject, this.b, obj2, (Object) tL_error, obj, (byte) 6));
                break;
            case 4:
                z3a z3aVar = (z3a) obj2;
                z3aVar.getClass();
                pl.e3(new pt6((sd9) z3aVar, this.b, tLObject, (String) obj, (byte) 21));
                break;
            case 5:
                pl.e3(new bd4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                break;
            case 6:
                je4 je4Var = (je4) obj2;
                ie4 ie4Var = (ie4) obj;
                je4Var.z0 = false;
                if (!(tLObject instanceof Vector)) {
                    if (tL_error != null) {
                        if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                            je4Var.h(0, false);
                            break;
                        } else {
                            je4Var.u0 = false;
                            je4Var.c(ie4Var, false, false);
                            je4Var.q(i2);
                            break;
                        }
                    }
                } else {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (je4Var.q0 == null) {
                            je4Var.q0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            je4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    je4Var.q(i2);
                    break;
                }
                break;
            case 7:
                pl.e3(new pt6((e) obj2, tLObject, this.b, obj, (byte) 24));
                break;
            case 8:
                pl.e3(new pt6((sd9) obj2, this.b, tLObject, (String) obj, (byte) 28));
                break;
            case 9:
                sw6 sw6Var = (sw6) obj2;
                fkc fkcVar2 = (fkc) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (!z) {
                    sw6Var.B1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new ho0(fkcVar2, (byte) 8));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    sw6Var.B1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), sw6.s(arrayList3), new ho0(fkcVar2, (byte) 7));
                    break;
                }
            case 10:
                pl.e3(new g86(obj2, (Object) tLObject, this.b, obj, (byte) 11));
                break;
            case 11:
                pl.e3(new g86(obj2, (Object) tLObject, obj, this.b, (byte) 13));
                break;
            case 12:
                pl.e3(new g86(obj2, this.b, (Object) tLObject, obj, (byte) 29));
                break;
            case 13:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                break;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ vf7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ vf7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
