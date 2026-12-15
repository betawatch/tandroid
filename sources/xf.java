// default package

import android.app.Activity;
import android.content.DialogInterface;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xf implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xf(Object obj, Object obj2, Object obj3, byte b) {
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
                bm.w1((ck) obj3);
                if (eVar != null) {
                    bm.Y2(activity, eVar.getClassGuid());
                    break;
                }
                break;
            case 1:
                ((cnc) obj3).a(Integer.valueOf(((vi) obj).getValue() + (((ti) obj2).getValue() * 60)));
                break;
            case 2:
                e eVar2 = (e) obj2;
                Activity activity2 = (Activity) obj;
                bm.w1((a00) obj3);
                if (eVar2 != null) {
                    bm.Y2(activity2, eVar2.getClassGuid());
                    break;
                }
                break;
            case 3:
                cs0 cs0Var = (cs0) obj3;
                boolean[] zArr = (boolean[]) obj2;
                hv0 hv0Var = (hv0) obj;
                cs0Var.getClass();
                if (!zArr[0]) {
                    cs0Var.d = true;
                    cs0Var.e = false;
                    cs0Var.j();
                    Iterator it = cs0Var.f.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    zArr[0] = true;
                    hv0Var.a(Boolean.TRUE, Boolean.FALSE);
                    break;
                }
                break;
            case 4:
                zw0 zw0Var = (zw0) obj3;
                ww0 ww0Var = (ww0) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    zw0Var.u(ww0Var, "popup_closed", new JSONObject());
                }
                zw0Var.d0 = null;
                zw0Var.f0 = System.currentTimeMillis();
                break;
            case 5:
                int i = ChatActivityEnterView.U7;
                ((oc) obj2).Q.remove((i02) obj);
                ((ChatActivityEnterView) obj3).M0 = null;
                break;
            case 6:
                mo6 mo6Var = (mo6) obj3;
                boolean[] zArr2 = (boolean[]) obj;
                if (mo6Var.d0 == ((de) obj2)) {
                    mo6Var.d0 = null;
                }
                if (!zArr2[0] && mo6Var.o()) {
                    mo6Var.t(false);
                    break;
                }
                break;
            default:
                boolean[] zArr3 = (boolean[]) obj2;
                cnc cncVar = (cnc) obj;
                if (!((boolean[]) obj3)[0] && !zArr3[0]) {
                    zArr3[0] = true;
                    cncVar.a("USER_DECLINED");
                    break;
                }
                break;
        }
    }
}
