// default package

import android.app.Activity;
import android.content.DialogInterface;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                pm.x1((rk) obj3);
                if (eVar != null) {
                    pm.a3(activity, eVar.getClassGuid());
                    break;
                }
                break;
            case 1:
                ((xjf) obj3).a(Integer.valueOf(((oj) obj).getValue() + (((mj) obj2).getValue() * 60)));
                break;
            case 2:
                e eVar2 = (e) obj2;
                Activity activity2 = (Activity) obj;
                pm.x1((k00) obj3);
                if (eVar2 != null) {
                    pm.a3(activity2, eVar2.getClassGuid());
                    break;
                }
                break;
            case 3:
                ds0 ds0Var = (ds0) obj3;
                boolean[] zArr = (boolean[]) obj2;
                av0 av0Var = (av0) obj;
                ds0Var.getClass();
                if (!zArr[0]) {
                    ds0Var.d = true;
                    ds0Var.e = false;
                    ds0Var.j();
                    Iterator it = ds0Var.f.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    zArr[0] = true;
                    av0Var.a(Boolean.TRUE, Boolean.FALSE);
                    break;
                }
                break;
            case 4:
                sw0 sw0Var = (sw0) obj3;
                qw0 qw0Var = (qw0) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    sw0Var.u(qw0Var, "popup_closed", new JSONObject());
                }
                sw0Var.g0 = null;
                sw0Var.i0 = System.currentTimeMillis();
                break;
            case 5:
                float f = ChatActivityEnterView.s9;
                ((od) obj2).Q.remove((oy1) obj);
                ((ChatActivityEnterView) obj3).P0 = null;
                break;
            case 6:
                oj6 oj6Var = (oj6) obj3;
                boolean[] zArr2 = (boolean[]) obj;
                if (oj6Var.j0 == ((bf) obj2)) {
                    oj6Var.j0 = null;
                }
                if (!zArr2[0] && oj6Var.o()) {
                    oj6Var.t(false);
                    break;
                }
                break;
            default:
                boolean[] zArr3 = (boolean[]) obj2;
                xjf xjfVar = (xjf) obj;
                if (!((boolean[]) obj3)[0] && !zArr3[0]) {
                    zArr3[0] = true;
                    xjfVar.a("USER_DECLINED");
                    break;
                }
                break;
        }
    }
}
