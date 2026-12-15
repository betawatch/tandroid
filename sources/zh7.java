// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class zh7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zh7(pt7 pt7Var, lt7 lt7Var, int i) {
        this.a = (byte) 11;
        this.c = pt7Var;
        this.d = lt7Var;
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
                oj7 oj7Var = (oj7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (o21.a) {
                        cg4.b("account " + oj7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    oj7Var.getUserConfig().d = true;
                    joa.f = str;
                    joa.e = i2;
                    oj7Var.getUserConfig().u(false);
                }
                bm.f3(new ah7(oj7Var, (byte) 19));
                break;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                cnc cncVar = (cnc) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) vector.objects.get(i);
                        arrayList.add(tL_premiumGiftCodeOption);
                        String str2 = tL_premiumGiftCodeOption.store_product;
                        if (str2 != null) {
                            s33 s33Var = new s33();
                            s33Var.b = "inapp";
                            s33Var.a = str2;
                            arrayList2.add(s33Var.a());
                        }
                        i++;
                    }
                    boolean isEmpty = arrayList2.isEmpty();
                    int i3 = this.b;
                    if (!isEmpty && xo0.j()) {
                        mj0.h().o(arrayList2, new ao(arrayList, chat, i3, cncVar));
                        break;
                    } else {
                        bm.f3(new po0(chat, i3, arrayList, cncVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 2:
                bm.f3(new pv6((e) obj2, tLObject, this.b, obj, (byte) 9));
                break;
            case 3:
                bm.f3(new de7((Object) tLObject, this.b, obj2, (Object) tL_error, obj, (byte) 6));
                break;
            case 4:
                f6a f6aVar = (f6a) obj2;
                f6aVar.getClass();
                bm.f3(new pv6((fg9) f6aVar, this.b, tLObject, (String) obj, (byte) 21));
                break;
            case 5:
                bm.f3(new zd4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                break;
            case 6:
                hf4 hf4Var = (hf4) obj2;
                gf4 gf4Var = (gf4) obj;
                hf4Var.z0 = false;
                if (!(tLObject instanceof Vector)) {
                    if (tL_error != null) {
                        if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                            hf4Var.h(0, false);
                            break;
                        } else {
                            hf4Var.u0 = false;
                            hf4Var.c(gf4Var, false, false);
                            hf4Var.q(i2);
                            break;
                        }
                    }
                } else {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (hf4Var.q0 == null) {
                            hf4Var.q0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            hf4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    hf4Var.q(i2);
                    break;
                }
                break;
            case 7:
                bm.f3(new pv6((e) obj2, tLObject, this.b, obj, (byte) 24));
                break;
            case 8:
                bm.f3(new pv6((fg9) obj2, this.b, tLObject, (String) obj, (byte) 28));
                break;
            case 9:
                sy6 sy6Var = (sy6) obj2;
                cnc cncVar2 = (cnc) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (!z) {
                    sy6Var.B1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new so0(cncVar2, (byte) 8));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    sy6Var.B1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), sy6.s(arrayList3), new so0(cncVar2, (byte) 7));
                    break;
                }
            case 10:
                bm.f3(new qa6(obj2, (Object) tLObject, this.b, obj, (byte) 11));
                break;
            case 11:
                bm.f3(new qa6(obj2, (Object) tLObject, obj, this.b, (byte) 13));
                break;
            case 12:
                bm.f3(new qa6((Object) tLObject, this.b, obj2, obj, (byte) 15));
                break;
            case 13:
                bm.f3(new qa6(obj2, this.b, (Object) tLObject, obj, (byte) 27));
                break;
            case 14:
                bm.f3(new sla(obj2, this.b, (Object) tLObject, obj, (byte) 2));
                break;
            case 15:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                break;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ zh7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ zh7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
