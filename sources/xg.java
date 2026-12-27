// default package

import android.app.Activity;
import android.content.DialogInterface;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xg(Object obj, Object obj2, Object obj3, byte b) {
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
                an.x1((cl) obj3);
                if (eVar != null) {
                    an.a3(activity, eVar.getClassGuid());
                    break;
                }
                break;
            case 1:
                ((ege) obj3).a(Integer.valueOf(((vj) obj).getValue() + (((tj) obj2).getValue() * 60)));
                break;
            case 2:
                e eVar2 = (e) obj2;
                Activity activity2 = (Activity) obj;
                an.x1((e10) obj3);
                if (eVar2 != null) {
                    an.a3(activity2, eVar2.getClassGuid());
                    break;
                }
                break;
            case 3:
                nt0 nt0Var = (nt0) obj3;
                boolean[] zArr = (boolean[]) obj2;
                pw0 pw0Var = (pw0) obj;
                nt0Var.getClass();
                if (!zArr[0]) {
                    nt0Var.d = true;
                    nt0Var.e = false;
                    nt0Var.j();
                    Iterator it = nt0Var.f.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    zArr[0] = true;
                    pw0Var.a(Boolean.TRUE, Boolean.FALSE);
                    break;
                }
                break;
            case 4:
                hy0 hy0Var = (hy0) obj3;
                ey0 ey0Var = (ey0) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    hy0Var.u(ey0Var, "popup_closed", new JSONObject());
                }
                hy0Var.g0 = null;
                hy0Var.i0 = System.currentTimeMillis();
                break;
            case 5:
                float f = ChatActivityEnterView.s9;
                ((qd) obj2).Q.remove((y12) obj);
                ((ChatActivityEnterView) obj3).P0 = null;
                break;
            case 6:
                uu6 uu6Var = (uu6) obj3;
                boolean[] zArr2 = (boolean[]) obj;
                if (uu6Var.i0 == ((df) obj2)) {
                    uu6Var.i0 = null;
                }
                if (!zArr2[0] && uu6Var.o()) {
                    uu6Var.t(false);
                    break;
                }
                break;
            default:
                boolean[] zArr3 = (boolean[]) obj2;
                ege egeVar = (ege) obj;
                if (!((boolean[]) obj3)[0] && !zArr3[0]) {
                    zArr3[0] = true;
                    egeVar.a("USER_DECLINED");
                    break;
                }
                break;
        }
    }
}
