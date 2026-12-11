// default package

import android.app.Activity;
import android.content.DialogInterface;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wf(Object obj, Object obj2, Object obj3, byte b) {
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
                am.w1((bk) obj3);
                if (eVar != null) {
                    am.Y2(activity, eVar.getClassGuid());
                    break;
                }
                break;
            case 1:
                ((xkc) obj3).a(Integer.valueOf(((ui) obj).getValue() + (((si) obj2).getValue() * 60)));
                break;
            case 2:
                e eVar2 = (e) obj2;
                Activity activity2 = (Activity) obj;
                am.w1((zz) obj3);
                if (eVar2 != null) {
                    am.Y2(activity2, eVar2.getClassGuid());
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
                int i = ChatActivityEnterView.W7;
                ((nc) obj2).Q.remove((i02) obj);
                ((ChatActivityEnterView) obj3).M0 = null;
                break;
            case 6:
                mn6 mn6Var = (mn6) obj3;
                boolean[] zArr2 = (boolean[]) obj;
                if (mn6Var.d0 == ((ce) obj2)) {
                    mn6Var.d0 = null;
                }
                if (!zArr2[0] && mn6Var.o()) {
                    mn6Var.t(false);
                    break;
                }
                break;
            default:
                boolean[] zArr3 = (boolean[]) obj2;
                xkc xkcVar = (xkc) obj;
                if (!((boolean[]) obj3)[0] && !zArr3[0]) {
                    zArr3[0] = true;
                    xkcVar.a("USER_DECLINED");
                    break;
                }
                break;
        }
    }
}
