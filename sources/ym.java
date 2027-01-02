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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
    public final void run(TLObject tLObject, bvb bvbVar) {
        int indexOf;
        byte b = 11;
        byte b2 = 29;
        byte b3 = 18;
        switch (this.a) {
            case 0:
                an anVar = (an) this.b;
                jq7.f(anVar.e).d(new zm(anVar, (ArrayList) this.c, tLObject, null == true ? 1 : 0));
                break;
            case 1:
                pm.h3(new ar6((d40) this.b, (bf) this.c, tLObject, b));
                break;
            case 2:
                pm.h3(new ar6(tLObject, (rd7) this.b, (c2a) this.c));
                break;
            case 3:
                rd7 rd7Var = (rd7) this.b;
                m55 m55Var = (m55) this.c;
                if (tLObject instanceof jid) {
                    jid jidVar = (jid) tLObject;
                    rd7Var.o4(jidVar.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jidVar.users.size(); i++) {
                        w8d w8dVar = jidVar.users.get(i);
                        if (!w8dVar.self && !hif.z(w8dVar) && !hif.C(w8dVar.id)) {
                            arrayList.add(w8dVar);
                        }
                    }
                    pm.h3(new d20(m55Var, arrayList, (byte) 14));
                    break;
                }
                break;
            case 4:
                pm.h3(new v97(tLObject, (ArrayList) this.c, (String) this.b, bvbVar, (byte) 12));
                break;
            case 5:
                pm.h3(new ar6((byte) 26, this.b, this.c, tLObject));
                break;
            case 6:
                pm.h3(new v97((cu0) this.b, tLObject, (String) this.c, bvbVar, (byte) 13));
                break;
            case 7:
                pm.h3(new ar6((byte) 27, this.b, this.c, tLObject));
                break;
            case 8:
                pm.h3(new vv0((r51) this.b, tLObject, (cib) this.c, (byte) 7));
                break;
            case 9:
                pm.h3(new v97((k91) this.b, bvbVar, tLObject, (Calendar) this.c, (byte) 19));
                break;
            case 10:
                gh1 gh1Var = (gh1) this.b;
                bf bfVar = (bf) this.c;
                gh1Var.getClass();
                pm.h3(new vv0(gh1Var, tLObject, bfVar, b3));
                break;
            case 11:
                pm.h3(new vv0((ki1) this.b, tLObject, (dve) this.c, (byte) 19));
                break;
            case 12:
                pm.h3(new vv0((zj1) this.b, tLObject, (Activity) this.c, (byte) 22));
                break;
            case 13:
                pm.h3(new vv0((ku1) this.b, tLObject, (w8d) this.c, (byte) 28));
                break;
            case 14:
                ku1 ku1Var = (ku1) this.b;
                ife ifeVar = (ife) this.c;
                ku1Var.getClass();
                if (bvbVar == null) {
                    ku1Var.getMessagesController().d4((k8d) tLObject, false);
                    pm.h3(new qi1(ku1Var, ifeVar, b));
                    break;
                } else if (bvbVar.text != null) {
                    pm.h3(new qi1(ku1Var, bvbVar, (byte) 12));
                    break;
                }
                break;
            case 15:
                pm.h3(new v97((ku1) this.b, tLObject, bvbVar, (hg7) this.c, (byte) 29));
                break;
            case 16:
                ku1 ku1Var2 = (ku1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ku1Var2.getClass();
                if (tLObject instanceof und) {
                    und undVar = (und) tLObject;
                    pm.h3(new gm1(ku1Var2, !undVar.messages.isEmpty() ? ((und) tLObject2).offset_id_offset - undVar.offset_id_offset : ((und) tLObject2).offset_id_offset, (byte) 4));
                    break;
                }
                break;
            case 17:
                pm.h3(new jo1(this.b, (Object) tLObject, this.c, (byte) 3));
                break;
            case 18:
                pm.h3(new nx1((f12) this.b, (u02) this.c, (byte) 8));
                break;
            case 19:
                pm.h3(new nx1((f12) this.b, (efb) this.c, (byte) 9));
                break;
            case 20:
                b92 b92Var = (b92) this.b;
                x1e x1eVar = (x1e) this.c;
                x8d x8dVar = b92Var.I0;
                if (x8dVar != null) {
                    x8dVar.about = x1eVar.about;
                    b92Var.getMessagesStorage().r2(b92Var.I0, false);
                }
                pm.h3(new u82(b92Var, (byte) 2));
                break;
            case 21:
                pm.h3(new nx1((ba2) this.b, (bf[]) this.c, b2));
                break;
            case 22:
                hd2 hd2Var = (hd2) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.c;
                hd2Var.getClass();
                pm.h3(new po1(hd2Var, bvbVar, tLObject, twoStepVerificationActivity, (byte) 9));
                break;
            case 23:
                pm.h3(new jo1(this.b, (Object) tLObject, this.c, (byte) 20));
                break;
            case 24:
                pm.h3(new x92((rf2) this.b, (ff7) this.c, (byte) 17));
                break;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$2((Executor) this.b, (qjf) this.c, tLObject, bvbVar);
                break;
            case 26:
                wu2 wu2Var = (wu2) this.b;
                rp8 rp8Var = (rp8) this.c;
                if (bvbVar == null) {
                    wu2Var.d0.clear();
                    wu2Var.c0.clear();
                    wu2Var.q0 = 0;
                    wu2Var.s = false;
                    wu2Var.e = false;
                    wu2Var.h = false;
                    wu2Var.b = false;
                    wu2Var.r = false;
                    wu2Var.w = "";
                    pm.h3(new mu2((Object) wu2Var, (Object) rp8Var, (byte) (null == true ? 1 : 0)));
                    break;
                } else {
                    pm.h3(rp8Var);
                    break;
                }
            case 27:
                wu2 wu2Var2 = (wu2) this.b;
                w8d w8dVar2 = (w8d) this.c;
                if (bvbVar == null) {
                    k8d k8dVar = (k8d) tLObject;
                    u9d u9dVar = w8dVar2.photo;
                    if (u9dVar != null && u9dVar.personal) {
                        for (int i2 = 0; i2 < k8dVar.users.size(); i2++) {
                            if (k8dVar.users.get(i2).id == w8dVar2.id) {
                                k8dVar.users.get(i2).photo = w8dVar2.photo;
                            }
                        }
                    }
                    wu2Var2.getMessagesController().d4(k8dVar, false);
                    for (int i3 = 0; i3 < k8dVar.users.size(); i3++) {
                        w8d w8dVar3 = k8dVar.users.get(i3);
                        if (w8dVar3.id == w8dVar2.id) {
                            Utilities.h.b(new mu2((Object) wu2Var2, (Object) w8dVar3, (byte) 1));
                            ppb ppbVar = new ppb();
                            ppbVar.user_id = w8dVar3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(ppbVar);
                            wu2Var2.getMessagesStorage().i1(arrayList2, false);
                            if (!TextUtils.isEmpty(w8dVar3.phone)) {
                                wu2.m(0, w8dVar3.first_name, w8dVar3.last_name);
                                wu2Var2.getMessagesStorage().e(w8dVar3.phone, "");
                                tu2 tu2Var = (tu2) wu2Var2.d0.get(w8dVar3.phone);
                                if (tu2Var != null && (indexOf = tu2Var.g.indexOf(w8dVar3.phone)) != -1) {
                                    tu2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    pm.h3(new jo1(wu2Var2, k8dVar, w8dVar2, b2));
                    break;
                }
                break;
            case 28:
                wu2 wu2Var3 = (wu2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    pm.h3(new qu2(wu2Var3, editor, (Vector) tLObject, null == true ? 1 : 0));
                    break;
                }
                break;
            default:
                pm.h3(new qu2((pw3) this.b, tLObject, (n57) this.c, b3));
                break;
        }
    }

    public /* synthetic */ ym(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
