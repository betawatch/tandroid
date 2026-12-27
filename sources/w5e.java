// default package

import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w5e implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w5e(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((o6e) obj).dismiss();
                break;
            case 1:
                qx1 qx1Var = ((pu1) obj).H;
                if (qx1Var.getMessagesController().o4.p(qx1Var.a())) {
                    qx1Var.getMessagesController().o4.M(qx1Var.a(), !r6.C(r2));
                } else {
                    i = ((e) qx1Var).currentAccount;
                    wp7.w1(i).c4.edit().putInt("dialog_show_translate_count" + qx1Var.a(), 14).commit();
                    qx1Var.showDialog(new w09((e) qx1Var, 13, false));
                }
                qx1Var.Sd(true);
                break;
            case 2:
                ((wce) obj).dismiss();
                break;
            case 3:
                f31.w((Activity) obj, "https://fragment.com/", false);
                break;
            case 4:
                ((yue) obj).dismiss();
                break;
            case 5:
                gxe gxeVar = (gxe) obj;
                if (!gxeVar.y && gxeVar.r && !gxeVar.h.b()) {
                    gxeVar.h.setProgress(0.0f);
                    gxeVar.h.d();
                    break;
                }
                break;
            case 6:
                ((wye) obj).b(!r5.H);
                break;
            case 7:
                ize izeVar = ((mze) obj).c;
                izeVar.requestFocus();
                an.J3(izeVar);
                break;
            case 8:
                ((jue) obj).run();
                break;
            default:
                w2f w2fVar = (w2f) obj;
                w2fVar.a.c(!r6.b(), true);
                w2fVar.c.setEnabled(w2fVar.a.b());
                w2fVar.c.animate().alpha(w2fVar.a.b() ? 1.0f : 0.5f).start();
                break;
        }
    }
}
