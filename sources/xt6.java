// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_confirmSimBind;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt6 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ f38 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ xt6(iu6 iu6Var, TL_account.inputSimStatus inputsimstatus, TL_account.inputSimInfo inputsiminfo, String str, boolean z, String str2, TLMethod_account_confirmSimBind tLMethod_account_confirmSimBind) {
        this.e = iu6Var;
        this.f = inputsimstatus;
        this.g = inputsiminfo;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.h = tLMethod_account_confirmSimBind;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        int i;
        int i2;
        int i3;
        boolean[] zArr;
        byte b = 2;
        switch (this.a) {
            case 0:
                iu6 iu6Var = (iu6) this.e;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.f;
                TL_account.inputSimInfo inputsiminfo = (TL_account.inputSimInfo) this.g;
                String str2 = (String) this.b;
                boolean z = this.c;
                String str3 = (String) this.d;
                TLMethod_account_confirmSimBind tLMethod_account_confirmSimBind = (TLMethod_account_confirmSimBind) this.h;
                ev6 ev6Var = iu6Var.y0;
                if (tLObject instanceof TLRPC.Updates) {
                    i3 = ((e) ev6Var).currentAccount;
                    k4b n = k4b.n(i3);
                    str = str2;
                    Utilities.d.b(new qxa((Object) n, (inputsimstatus == null || (inputsimstatus.flags & 2) == 0) ? (inputsiminfo == null || (inputsiminfo.flags & 1) == 0) ? -1 : inputsiminfo.subscription_id : inputsimstatus.matched_subscription_id, tLObject, (Object) str2, (byte) 5));
                } else {
                    str = str2;
                    if (tL_error != null) {
                        i = ((e) ev6Var).currentAccount;
                        Utilities.d.b(new sta((byte) 8, (Object) k4b.n(i), (Object) tL_error, str));
                    }
                }
                if (!z || tL_error == null || !"SIM_BIND_STORE_FAILED".equals(tL_error.text)) {
                    cn.g3(new yt6(iu6Var, tL_error, tLMethod_account_confirmSimBind, b));
                    break;
                } else {
                    i2 = ((e) ev6Var).currentAccount;
                    k4b.n(i2).u(null);
                    cn.h3(new p75((Object) iu6Var, (Object) str3, (Object) inputsiminfo, (Object) inputsimstatus, (Object) str, (byte) 20), 2000L);
                    break;
                }
                break;
            case 1:
                cn.g3(new x37((cf7) this.e, (String) this.b, this.c, tLObject, (TLRPC.User) this.f, (String) this.d, (et7) this.g, (String) this.h, (byte) 4));
                break;
            default:
                eqa eqaVar = (eqa) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                TLMethod tLMethod = (TLMethod) this.g;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                qpa qpaVar = (qpa) this.h;
                boolean z2 = this.c;
                if (tL_error != null && ql4.r(tL_error.text)) {
                    int c = ql4.c(tL_error.text);
                    if (arrayList == null) {
                        if (qpaVar != null) {
                            if (!((c < 0 || (zArr = qpaVar.s) == null || c >= zArr.length) ? qpaVar.r : zArr[c])) {
                                if (c < 0) {
                                    qpaVar.r = true;
                                } else {
                                    boolean[] zArr2 = qpaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[qpaVar.x.size()];
                                        qpaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                cn.g3(new me5(eqaVar, tLMethod, c, qpaVar, arrayList2, z2, (byte) 3));
                                break;
                            }
                        }
                    } else {
                        ArrayList arrayList4 = new ArrayList(arrayList);
                        if (c >= 0) {
                            int i4 = 0;
                            while (i4 < arrayList4.size()) {
                                arrayList4.set(i4, c == i4 ? arrayList4.get(i4) : null);
                                i4++;
                            }
                        }
                        eqaVar.getFileRefController().u(new Object[]{tLMethod, arrayList2, arrayList3, arrayList4, qpaVar, Boolean.valueOf(z2)}, arrayList4);
                        break;
                    }
                }
                cn.g3(new poa(eqaVar, tL_error, tLObject, z2, arrayList2, arrayList3, tLMethod));
                break;
        }
    }

    public /* synthetic */ xt6(cf7 cf7Var, String str, boolean z, TLRPC.User user, String str2, et7 et7Var, String str3) {
        this.e = cf7Var;
        this.b = str;
        this.c = z;
        this.f = user;
        this.d = str2;
        this.g = et7Var;
        this.h = str3;
    }

    public /* synthetic */ xt6(eqa eqaVar, ArrayList arrayList, TLMethod tLMethod, ArrayList arrayList2, ArrayList arrayList3, qpa qpaVar, boolean z) {
        this.e = eqaVar;
        this.f = arrayList;
        this.g = tLMethod;
        this.b = arrayList2;
        this.d = arrayList3;
        this.h = qpaVar;
        this.c = z;
    }
}
