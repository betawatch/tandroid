// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.concurrent.Executor;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ym implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ym(String str, ArrayList arrayList) {
        this.a = (byte) 4;
        this.c = arrayList;
        this.b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        int indexOf;
        byte b = 11;
        byte b2 = 29;
        byte b3 = 18;
        switch (this.a) {
            case 0:
                an anVar = (an) this.b;
                ws7.f(anVar.e).d(new zm(anVar, (ArrayList) this.c, tLObject, null == true ? 1 : 0));
                break;
            case 1:
                pm.h3(new ft6((e40) this.b, (bf) this.c, tLObject, b));
                break;
            case 2:
                pm.h3(new ft6(tLObject, (gg7) this.b, (n6a) this.c));
                break;
            case 3:
                gg7 gg7Var = (gg7) this.b;
                i75 i75Var = (i75) this.c;
                if (tLObject instanceof fid) {
                    fid fidVar = (fid) tLObject;
                    gg7Var.o4(fidVar.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < fidVar.users.size(); i++) {
                        s8d s8dVar = fidVar.users.get(i);
                        if (!s8dVar.self && !iif.z(s8dVar) && !iif.C(s8dVar.id)) {
                            arrayList.add(s8dVar);
                        }
                    }
                    pm.h3(new e20(i75Var, arrayList, (byte) 14));
                    break;
                }
                break;
            case 4:
                pm.h3(new ic7(tLObject, (ArrayList) this.c, (String) this.b, jxbVar, (byte) 12));
                break;
            case 5:
                pm.h3(new ft6((byte) 26, this.b, this.c, tLObject));
                break;
            case 6:
                pm.h3(new ic7((fu0) this.b, tLObject, (String) this.c, jxbVar, (byte) 13));
                break;
            case 7:
                pm.h3(new ft6((byte) 27, this.b, this.c, tLObject));
                break;
            case 8:
                pm.h3(new zv0((x51) this.b, tLObject, (lnb) this.c, (byte) 7));
                break;
            case 9:
                pm.h3(new ic7((q91) this.b, jxbVar, tLObject, (Calendar) this.c, (byte) 19));
                break;
            case 10:
                mh1 mh1Var = (mh1) this.b;
                bf bfVar = (bf) this.c;
                mh1Var.getClass();
                pm.h3(new zv0(mh1Var, tLObject, bfVar, b3));
                break;
            case 11:
                pm.h3(new zv0((ri1) this.b, tLObject, (zue) this.c, (byte) 19));
                break;
            case 12:
                pm.h3(new zv0((gk1) this.b, tLObject, (Activity) this.c, (byte) 22));
                break;
            case 13:
                pm.h3(new zv0((wu1) this.b, tLObject, (s8d) this.c, (byte) 28));
                break;
            case 14:
                wu1 wu1Var = (wu1) this.b;
                afe afeVar = (afe) this.c;
                wu1Var.getClass();
                if (jxbVar == null) {
                    wu1Var.getMessagesController().d4((g8d) tLObject, false);
                    pm.h3(new xi1(wu1Var, afeVar, b));
                    break;
                } else if (jxbVar.text != null) {
                    pm.h3(new xi1(wu1Var, jxbVar, (byte) 12));
                    break;
                }
                break;
            case 15:
                pm.h3(new ic7((wu1) this.b, tLObject, jxbVar, (wi7) this.c, (byte) 29));
                break;
            case 16:
                wu1 wu1Var2 = (wu1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                wu1Var2.getClass();
                if (tLObject instanceof pnd) {
                    pnd pndVar = (pnd) tLObject;
                    pm.h3(new nm1(wu1Var2, !pndVar.messages.isEmpty() ? ((pnd) tLObject2).offset_id_offset - pndVar.offset_id_offset : ((pnd) tLObject2).offset_id_offset, (byte) 4));
                    break;
                }
                break;
            case 17:
                pm.h3(new qo1(this.b, (Object) tLObject, this.c, (byte) 3));
                break;
            case 18:
                pm.h3(new ay1((s12) this.b, (h12) this.c, (byte) 8));
                break;
            case 19:
                pm.h3(new ay1((s12) this.b, (mkb) this.c, (byte) 9));
                break;
            case 20:
                u92 u92Var = (u92) this.b;
                s1e s1eVar = (s1e) this.c;
                t8d t8dVar = u92Var.I0;
                if (t8dVar != null) {
                    t8dVar.about = s1eVar.about;
                    u92Var.getMessagesStorage().r2(u92Var.I0, false);
                }
                pm.h3(new n92(u92Var, (byte) 2));
                break;
            case 21:
                pm.h3(new ay1((wa2) this.b, (bf[]) this.c, b2));
                break;
            case 22:
                ce2 ce2Var = (ce2) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.c;
                ce2Var.getClass();
                pm.h3(new wo1(ce2Var, jxbVar, tLObject, twoStepVerificationActivity, (byte) 9));
                break;
            case 23:
                pm.h3(new qo1(this.b, (Object) tLObject, this.c, (byte) 20));
                break;
            case 24:
                pm.h3(new sa2((mg2) this.b, (uh7) this.c, (byte) 17));
                break;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$2((Executor) this.b, (rjf) this.c, tLObject, jxbVar);
                break;
            case 26:
                uv2 uv2Var = (uv2) this.b;
                us8 us8Var = (us8) this.c;
                if (jxbVar == null) {
                    uv2Var.d0.clear();
                    uv2Var.c0.clear();
                    uv2Var.q0 = 0;
                    uv2Var.s = false;
                    uv2Var.e = false;
                    uv2Var.h = false;
                    uv2Var.b = false;
                    uv2Var.r = false;
                    uv2Var.w = "";
                    pm.h3(new kv2((Object) uv2Var, (Object) us8Var, (byte) (null == true ? 1 : 0)));
                    break;
                } else {
                    pm.h3(us8Var);
                    break;
                }
            case 27:
                uv2 uv2Var2 = (uv2) this.b;
                s8d s8dVar2 = (s8d) this.c;
                if (jxbVar == null) {
                    g8d g8dVar = (g8d) tLObject;
                    q9d q9dVar = s8dVar2.photo;
                    if (q9dVar != null && q9dVar.personal) {
                        for (int i2 = 0; i2 < g8dVar.users.size(); i2++) {
                            if (g8dVar.users.get(i2).id == s8dVar2.id) {
                                g8dVar.users.get(i2).photo = s8dVar2.photo;
                            }
                        }
                    }
                    uv2Var2.getMessagesController().d4(g8dVar, false);
                    for (int i3 = 0; i3 < g8dVar.users.size(); i3++) {
                        s8d s8dVar3 = g8dVar.users.get(i3);
                        if (s8dVar3.id == s8dVar2.id) {
                            Utilities.h.b(new kv2((Object) uv2Var2, (Object) s8dVar3, (byte) 1));
                            jub jubVar = new jub();
                            jubVar.user_id = s8dVar3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(jubVar);
                            uv2Var2.getMessagesStorage().i1(arrayList2, false);
                            if (!TextUtils.isEmpty(s8dVar3.phone)) {
                                uv2.m(0, s8dVar3.first_name, s8dVar3.last_name);
                                uv2Var2.getMessagesStorage().e(s8dVar3.phone, "");
                                rv2 rv2Var = (rv2) uv2Var2.d0.get(s8dVar3.phone);
                                if (rv2Var != null && (indexOf = rv2Var.g.indexOf(s8dVar3.phone)) != -1) {
                                    rv2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    pm.h3(new qo1(uv2Var2, g8dVar, s8dVar2, b2));
                    break;
                }
                break;
            case 28:
                uv2 uv2Var3 = (uv2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    pm.h3(new ov2(uv2Var3, editor, (Vector) tLObject, null == true ? 1 : 0));
                    break;
                }
                break;
            default:
                pm.h3(new ov2((by3) this.b, tLObject, (z77) this.c, b3));
                break;
        }
    }

    public /* synthetic */ ym(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
