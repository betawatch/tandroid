// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zi7(int i, Object obj, Object obj2, byte b) {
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
                mk7 mk7Var = (mk7) obj2;
                String str = (String) obj;
                if (mob.d(psb.b, tLObject)) {
                    if (z21.a) {
                        ug4.b("account " + mk7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    mk7Var.getUserConfig().d = true;
                    apa.f = str;
                    apa.e = i2;
                    mk7Var.getUserConfig().u(false);
                }
                nm.h3(new ze7(mk7Var, (byte) 2));
                break;
            case 1:
                bxb bxbVar = (bxb) obj2;
                ubf ubfVar = (ubf) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        umc umcVar = (umc) vector.objects.get(i);
                        arrayList.add(umcVar);
                        String str2 = umcVar.store_product;
                        if (str2 != null) {
                            r75 r75Var = new r75();
                            r75Var.b = "inapp";
                            r75Var.a = str2;
                            arrayList2.add(r75Var.a());
                        }
                        i++;
                    }
                    boolean isEmpty = arrayList2.isEmpty();
                    int i3 = this.b;
                    if (!isEmpty && mp0.j()) {
                        ck0.h().o(arrayList2, new no(arrayList, bxbVar, i3, ubfVar));
                        break;
                    } else {
                        nm.h3(new fp0(bxbVar, i3, arrayList, ubfVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 2:
                nm.h3(new ww6((e) obj2, tLObject, this.b, obj, (byte) 9));
                break;
            case 3:
                nm.h3(new xe7((Object) tLObject, this.b, obj2, (Object) tL_error, obj, (byte) 6));
                break;
            case 4:
                e7a e7aVar = (e7a) obj2;
                e7aVar.getClass();
                nm.h3(new ww6((bh9) e7aVar, this.b, tLObject, (String) obj, (byte) 21));
                break;
            case 5:
                nm.h3(new qe4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                break;
            case 6:
                ag4 ag4Var = (ag4) obj2;
                zf4 zf4Var = (zf4) obj;
                ag4Var.y0 = false;
                if (!(tLObject instanceof Vector)) {
                    if (tL_error != null) {
                        if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                            ag4Var.j(0, false);
                            break;
                        } else {
                            ag4Var.t0 = false;
                            ag4Var.e(zf4Var, false, false);
                            ag4Var.s(i2);
                            break;
                        }
                    }
                } else {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (ag4Var.p0 == null) {
                            ag4Var.p0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            f3c f3cVar = (f3c) vector2.objects.get(i);
                            ag4Var.p0.put(Long.valueOf(f3cVar.offset), f3cVar);
                            i++;
                        }
                    }
                    ag4Var.s(i2);
                    break;
                }
                break;
            case 7:
                nm.h3(new ww6((e) obj2, tLObject, this.b, obj, (byte) 24));
                break;
            case 8:
                nm.h3(new ww6((bh9) obj2, this.b, tLObject, (String) obj, (byte) 28));
                break;
            case 9:
                zz6 zz6Var = (zz6) obj2;
                ubf ubfVar2 = (ubf) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (!z) {
                    zz6Var.C1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new gp0(ubfVar2, (byte) 8));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    zz6Var.C1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), zz6.t(arrayList3), new gp0(ubfVar2, (byte) 7));
                    break;
                }
            case 10:
                nm.h3(new ya6(obj2, (Object) tLObject, this.b, obj, (byte) 10));
                break;
            case 11:
                nm.h3(new ya6((Object) tLObject, this.b, obj2, obj, (byte) 13));
                break;
            case 12:
                nm.h3(new xma(obj2, this.b, (Object) tLObject, obj, (byte) 1));
                break;
            case 13:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                break;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ zi7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
