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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        byte b = 27;
        byte b2 = 18;
        byte b3 = 29;
        switch (this.a) {
            case 0:
                ym ymVar = (ym) this.b;
                ex7.f(ymVar.e).d(new xm(ymVar, (ArrayList) this.c, tLObject, null == true ? 1 : 0));
                break;
            case 1:
                nm.h3(new qz6(this.b, this.c, (Object) tLObject, (byte) 11));
                break;
            case 2:
                nm.h3(new qz6(tLObject, (mk7) this.b, (nca) this.c));
                break;
            case 3:
                mk7 mk7Var = (mk7) this.b;
                ca5 ca5Var = (ca5) this.c;
                if (tLObject instanceof dad) {
                    dad dadVar = (dad) tLObject;
                    mk7Var.o4(dadVar.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < dadVar.users.size(); i++) {
                        k2d k2dVar = dadVar.users.get(i);
                        if (!k2dVar.self && !faf.z(k2dVar) && !faf.C(k2dVar.id)) {
                            arrayList.add(k2dVar);
                        }
                    }
                    nm.h3(new j20(ca5Var, arrayList, (byte) 14));
                    break;
                }
                break;
            case 4:
                nm.h3(new jg7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                break;
            case 5:
                nm.h3(new qz6((byte) 26, this.b, this.c, tLObject));
                break;
            case 6:
                nm.h3(new jg7((qu0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                break;
            case 7:
                nm.h3(new qz6(b, (boolean[]) this.b, (hv0) this.c, tLObject));
                break;
            case 8:
                nm.h3(new kw0((j61) this.b, tLObject, (eub) this.c, (byte) 7));
                break;
            case 9:
                nm.h3(new jg7((ea1) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                break;
            case 10:
                bi1 bi1Var = (bi1) this.b;
                ze zeVar = (ze) this.c;
                bi1Var.getClass();
                nm.h3(new kw0(bi1Var, tLObject, zeVar, b2));
                break;
            case 11:
                nm.h3(new kw0((ij1) this.b, tLObject, (xle) this.c, (byte) 19));
                break;
            case 12:
                nm.h3(new kw0((zk1) this.b, tLObject, (Activity) this.c, (byte) 22));
                break;
            case 13:
                yv1 yv1Var = (yv1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                yv1Var.getClass();
                if (tLObject instanceof ifd) {
                    ifd ifdVar = (ifd) tLObject;
                    nm.h3(new gn1(yv1Var, !ifdVar.messages.isEmpty() ? ((ifd) tLObject2).offset_id_offset - ifdVar.offset_id_offset : ((ifd) tLObject2).offset_id_offset, (byte) 5));
                    break;
                }
                break;
            case 14:
                nm.h3(new kw0((yv1) this.b, tLObject, (k2d) this.c, b));
                break;
            case 15:
                yv1 yv1Var2 = (yv1) this.b;
                z5e z5eVar = (z5e) this.c;
                yv1Var2.getClass();
                if (tL_error == null) {
                    yv1Var2.getMessagesController().d4((y1d) tLObject, false);
                    nm.h3(new oj1(yv1Var2, z5eVar, (byte) 12));
                    break;
                } else if (tL_error.text != null) {
                    nm.h3(new oj1(yv1Var2, tL_error, (byte) 13));
                    break;
                }
                break;
            case 16:
                nm.h3(new qp1((yv1) this.b, tLObject, tL_error, (cn7) this.c, (byte) 0));
                break;
            case 17:
                nm.h3(new ip1(this.b, (Object) tLObject, this.c, (byte) 3));
                break;
            case 18:
                nm.h3(new bz1((w22) this.b, (l22) this.c, (byte) 8));
                break;
            case 19:
                nm.h3(new bz1((w22) this.b, (wrb) this.c, (byte) 9));
                break;
            case 20:
                bb2 bb2Var = (bb2) this.b;
                qsd qsdVar = (qsd) this.c;
                l2d l2dVar = bb2Var.I0;
                if (l2dVar != null) {
                    l2dVar.about = qsdVar.about;
                    bb2Var.getMessagesStorage().r2(bb2Var.I0, false);
                }
                nm.h3(new ua2(bb2Var, (byte) 1));
                break;
            case 21:
                nm.h3(new bz1((ec2) this.b, (ze[]) this.c, b3));
                break;
            case 22:
                mf2 mf2Var = (mf2) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.c;
                mf2Var.getClass();
                nm.h3(new qp1(mf2Var, tL_error, tLObject, twoStepVerificationActivity, false, (byte) 9));
                break;
            case 23:
                nm.h3(new ip1(this.b, (Object) tLObject, this.c, (byte) 20));
                break;
            case 24:
                nm.h3(new ac2((zh2) this.b, (yl7) this.c, (byte) 17));
                break;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$2((Executor) this.b, (nbf) this.c, tLObject, tL_error);
                break;
            case 26:
                jx2 jx2Var = (jx2) this.b;
                ux8 ux8Var = (ux8) this.c;
                if (tL_error == null) {
                    jx2Var.d0.clear();
                    jx2Var.c0.clear();
                    jx2Var.q0 = 0;
                    jx2Var.s = false;
                    jx2Var.e = false;
                    jx2Var.h = false;
                    jx2Var.b = false;
                    jx2Var.r = false;
                    jx2Var.w = "";
                    nm.h3(new ac2(jx2Var, ux8Var, b3));
                    break;
                } else {
                    nm.h3(ux8Var);
                    break;
                }
            case 27:
                jx2 jx2Var2 = (jx2) this.b;
                k2d k2dVar2 = (k2d) this.c;
                if (tL_error == null) {
                    y1d y1dVar = (y1d) tLObject;
                    TLRPC.UserProfilePhoto userProfilePhoto = k2dVar2.photo;
                    if (userProfilePhoto != null && userProfilePhoto.personal) {
                        for (int i2 = 0; i2 < y1dVar.users.size(); i2++) {
                            if (y1dVar.users.get(i2).id == k2dVar2.id) {
                                y1dVar.users.get(i2).photo = k2dVar2.photo;
                            }
                        }
                    }
                    jx2Var2.getMessagesController().d4(y1dVar, false);
                    for (int i3 = 0; i3 < y1dVar.users.size(); i3++) {
                        k2d k2dVar3 = y1dVar.users.get(i3);
                        if (k2dVar3.id == k2dVar2.id) {
                            Utilities.h.b(new zw2((Object) jx2Var2, (Object) k2dVar3, (byte) (null == true ? 1 : 0)));
                            zzb zzbVar = new zzb();
                            zzbVar.user_id = k2dVar3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(zzbVar);
                            jx2Var2.getMessagesStorage().i1(arrayList2, false);
                            if (!TextUtils.isEmpty(k2dVar3.phone)) {
                                jx2.m(0, k2dVar3.first_name, k2dVar3.last_name);
                                jx2Var2.getMessagesStorage().e(k2dVar3.phone, "");
                                gx2 gx2Var = (gx2) jx2Var2.d0.get(k2dVar3.phone);
                                if (gx2Var != null && (indexOf = gx2Var.g.indexOf(k2dVar3.phone)) != -1) {
                                    gx2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    nm.h3(new ip1(jx2Var2, y1dVar, k2dVar2, b3));
                    break;
                }
                break;
            case 28:
                jx2 jx2Var3 = (jx2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    nm.h3(new ex2(jx2Var3, editor, (Vector) tLObject, null == true ? 1 : 0));
                    break;
                }
                break;
            default:
                nm.h3(new ex2((sz3) this.b, tLObject, (dc7) this.c, b2));
                break;
        }
    }

    public /* synthetic */ wm(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
