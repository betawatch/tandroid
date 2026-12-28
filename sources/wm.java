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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wm(String str, ArrayList arrayList) {
        this.a = (byte) 4;
        this.c = arrayList;
        this.b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int indexOf;
        byte b = 26;
        byte b2 = 29;
        byte b3 = 17;
        switch (this.a) {
            case 0:
                ym ymVar = (ym) this.b;
                yv7.f(ymVar.e).d(new xm(ymVar, (ArrayList) this.c, tLObject, null == true ? 1 : 0));
                break;
            case 1:
                nm.h3(new jy6(this.b, this.c, (Object) tLObject, (byte) 10));
                break;
            case 2:
                nm.h3(new jy6(tLObject, (gj7) this.b, (taa) this.c));
                break;
            case 3:
                gj7 gj7Var = (gj7) this.b;
                aa5 aa5Var = (aa5) this.c;
                if (tLObject instanceof j7d) {
                    j7d j7dVar = (j7d) tLObject;
                    gj7Var.q4(j7dVar.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < j7dVar.users.size(); i++) {
                        qzc qzcVar = j7dVar.users.get(i);
                        if (!qzcVar.self && !n6f.z(qzcVar) && !n6f.C(qzcVar.id)) {
                            arrayList.add(qzcVar);
                        }
                    }
                    nm.h3(new j20(aa5Var, arrayList, (byte) 14));
                    break;
                }
                break;
            case 4:
                nm.h3(new cf7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                break;
            case 5:
                nm.h3(new jy6(this.b, tLObject, this.c, (byte) 25));
                break;
            case 6:
                nm.h3(new cf7((qu0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                break;
            case 7:
                nm.h3(new jy6(this.b, tLObject, this.c, b));
                break;
            case 8:
                nm.h3(new fx0((i61) this.b, tLObject, (wrb) this.c, (byte) 6));
                break;
            case 9:
                nm.h3(new cf7((da1) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                break;
            case 10:
                ai1 ai1Var = (ai1) this.b;
                ze zeVar = (ze) this.c;
                ai1Var.getClass();
                nm.h3(new fx0(ai1Var, tLObject, zeVar, b3));
                break;
            case 11:
                nm.h3(new fx0((hj1) this.b, tLObject, (zie) this.c, (byte) 18));
                break;
            case 12:
                nm.h3(new fx0((yk1) this.b, tLObject, (Activity) this.c, (byte) 21));
                break;
            case 13:
                yv1 yv1Var = (yv1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                yv1Var.getClass();
                if (tLObject instanceof pcd) {
                    pcd pcdVar = (pcd) tLObject;
                    nm.h3(new fn1(yv1Var, !pcdVar.messages.isEmpty() ? ((pcd) tLObject2).offset_id_offset - pcdVar.offset_id_offset : ((pcd) tLObject2).offset_id_offset, (byte) 5));
                    break;
                }
                break;
            case 14:
                nm.h3(new fx0((yv1) this.b, tLObject, (qzc) this.c, b));
                break;
            case 15:
                nm.h3(new cf7((yv1) this.b, tLObject, tL_error, (xl7) this.c, (byte) 29));
                break;
            case 16:
                yv1 yv1Var2 = (yv1) this.b;
                c3e c3eVar = (c3e) this.c;
                yv1Var2.getClass();
                if (tL_error == null) {
                    yv1Var2.getMessagesController().f4((ezc) tLObject, false);
                    nm.h3(new nj1(yv1Var2, c3eVar, (byte) 12));
                    break;
                } else if (tL_error.text != null) {
                    nm.h3(new nj1(yv1Var2, tL_error, (byte) 13));
                    break;
                }
                break;
            case 17:
                nm.h3(new up1((du1) this.b, tLObject, (xa7) this.c, (byte) 2));
                break;
            case 18:
                nm.h3(new az1((v22) this.b, (k22) this.c, (byte) 8));
                break;
            case 19:
                nm.h3(new az1((v22) this.b, (ppb) this.c, (byte) 9));
                break;
            case 20:
                ab2 ab2Var = (ab2) this.b;
                vpd vpdVar = (vpd) this.c;
                rzc rzcVar = ab2Var.I0;
                if (rzcVar != null) {
                    rzcVar.about = vpdVar.about;
                    ab2Var.getMessagesStorage().q2(ab2Var.I0, false);
                }
                nm.h3(new ta2(ab2Var, (byte) 1));
                break;
            case 21:
                nm.h3(new az1((dc2) this.b, (ze[]) this.c, b2));
                break;
            case 22:
                lf2 lf2Var = (lf2) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.c;
                lf2Var.getClass();
                nm.h3(new mp1(lf2Var, tL_error, tLObject, twoStepVerificationActivity, (byte) 9));
                break;
            case 23:
                nm.h3(new up1((fg2) this.b, tLObject, (zie) this.c, (byte) 19));
                break;
            case 24:
                nm.h3(new zb2((yh2) this.b, (sk7) this.c, b3));
                break;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$2((Executor) this.b, (w7f) this.c, tLObject, tL_error);
                break;
            case 26:
                hx2 hx2Var = (hx2) this.b;
                cw8 cw8Var = (cw8) this.c;
                if (tL_error == null) {
                    hx2Var.d0.clear();
                    hx2Var.c0.clear();
                    hx2Var.q0 = 0;
                    hx2Var.s = false;
                    hx2Var.e = false;
                    hx2Var.h = false;
                    hx2Var.b = false;
                    hx2Var.r = false;
                    hx2Var.w = "";
                    nm.h3(new zb2(hx2Var, cw8Var, b2));
                    break;
                } else {
                    nm.h3(cw8Var);
                    break;
                }
            case 27:
                hx2 hx2Var2 = (hx2) this.b;
                qzc qzcVar2 = (qzc) this.c;
                if (tL_error == null) {
                    ezc ezcVar = (ezc) tLObject;
                    TLRPC.UserProfilePhoto userProfilePhoto = qzcVar2.photo;
                    if (userProfilePhoto != null && userProfilePhoto.personal) {
                        for (int i2 = 0; i2 < ezcVar.users.size(); i2++) {
                            if (ezcVar.users.get(i2).id == qzcVar2.id) {
                                ezcVar.users.get(i2).photo = qzcVar2.photo;
                            }
                        }
                    }
                    hx2Var2.getMessagesController().f4(ezcVar, false);
                    for (int i3 = 0; i3 < ezcVar.users.size(); i3++) {
                        qzc qzcVar3 = ezcVar.users.get(i3);
                        if (qzcVar3.id == qzcVar2.id) {
                            Utilities.h.b(new yw2((Object) hx2Var2, (Object) qzcVar3, (byte) (null == true ? 1 : 0)));
                            rxb rxbVar = new rxb();
                            rxbVar.user_id = qzcVar3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(rxbVar);
                            hx2Var2.getMessagesStorage().h1(arrayList2, false);
                            if (!TextUtils.isEmpty(qzcVar3.phone)) {
                                hx2.m(0, qzcVar3.first_name, qzcVar3.last_name);
                                hx2Var2.getMessagesStorage().e(qzcVar3.phone, "");
                                ex2 ex2Var = (ex2) hx2Var2.d0.get(qzcVar3.phone);
                                if (ex2Var != null && (indexOf = ex2Var.g.indexOf(qzcVar3.phone)) != -1) {
                                    ex2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    nm.h3(new up1(hx2Var2, ezcVar, qzcVar2, (byte) 28));
                    break;
                }
                break;
            case 28:
                hx2 hx2Var3 = (hx2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    nm.h3(new up1(hx2Var3, editor, (Vector) tLObject, b2));
                    break;
                }
                break;
            default:
                nm.h3(new u03((rz3) this.b, tLObject, (xa7) this.c, b3));
                break;
        }
    }

    public /* synthetic */ wm(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
