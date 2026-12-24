// default package

import android.app.Activity;
import android.content.DialogInterface;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yg implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yg(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                e eVar = (e) obj2;
                Activity activity = (Activity) obj;
                cn.x1((dl) obj3);
                if (eVar != null) {
                    cn.Z2(activity, eVar.getClassGuid());
                    break;
                }
                break;
            case 1:
                ((kyc) obj3).a(Integer.valueOf(((wj) obj).getValue() + (((uj) obj2).getValue() * 60)));
                break;
            case 2:
                e eVar2 = (e) obj2;
                Activity activity2 = (Activity) obj;
                cn.x1((g10) obj3);
                if (eVar2 != null) {
                    cn.Z2(activity2, eVar2.getClassGuid());
                    break;
                }
                break;
            case 3:
                st0 st0Var = (st0) obj3;
                boolean[] zArr = (boolean[]) obj2;
                uw0 uw0Var = (uw0) obj;
                st0Var.getClass();
                if (!zArr[0]) {
                    st0Var.d = true;
                    st0Var.e = false;
                    st0Var.j();
                    Iterator it = st0Var.f.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    zArr[0] = true;
                    uw0Var.a(Boolean.TRUE, Boolean.FALSE);
                    break;
                }
                break;
            case 4:
                my0 my0Var = (my0) obj3;
                jy0 jy0Var = (jy0) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    my0Var.u(jy0Var, "popup_closed", new JSONObject());
                }
                my0Var.g0 = null;
                my0Var.i0 = System.currentTimeMillis();
                break;
            case 5:
                float f = ChatActivityEnterView.s9;
                ((qd) obj2).Q.remove((g22) obj);
                ((ChatActivityEnterView) obj3).P0 = null;
                break;
            case 6:
                dv6 dv6Var = (dv6) obj3;
                boolean[] zArr2 = (boolean[]) obj;
                if (dv6Var.i0 == ((ef) obj2)) {
                    dv6Var.i0 = null;
                }
                if (!zArr2[0] && dv6Var.o()) {
                    dv6Var.t(false);
                    break;
                }
                break;
            default:
                boolean[] zArr3 = (boolean[]) obj2;
                kyc kycVar = (kyc) obj;
                if (!((boolean[]) obj3)[0] && !zArr3[0]) {
                    zArr3[0] = true;
                    kycVar.a("USER_DECLINED");
                    break;
                }
                break;
        }
    }
}
