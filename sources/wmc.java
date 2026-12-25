// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wmc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wmc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        TLRPC.Chat chat;
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((onc) obj).dismiss();
                break;
            case 1:
                wx1 wx1Var = ((vu1) obj).H;
                if (wx1Var.getUserConfig().p() || ((chat = wx1Var.e) != null && chat.autotranslation)) {
                    wx1Var.getMessagesController().o4.L(wx1Var.a(), !r6.B(r2));
                } else {
                    i = ((e) wx1Var).currentAccount;
                    cq7.w1(i).c4.edit().putInt("dialog_show_translate_count" + wx1Var.a(), 14).commit();
                    wx1Var.showDialog(new a19((e) wx1Var, 13, false));
                }
                wx1Var.Od(true);
                break;
            case 2:
                ((vtc) obj).dismiss();
                break;
            case 3:
                k31.w((Activity) obj, "https://fragment.com/", false);
                break;
            case 4:
                ((vbd) obj).dismiss();
                break;
            case 5:
                ded dedVar = (ded) obj;
                if (!dedVar.y && dedVar.r && !dedVar.h.b()) {
                    dedVar.h.setProgress(0.0f);
                    dedVar.h.d();
                    break;
                }
                break;
            case 6:
                ((ufd) obj).b(!r5.H);
                break;
            case 7:
                fgd fgdVar = ((jgd) obj).c;
                fgdVar.requestFocus();
                cn.I3(fgdVar);
                break;
            case 8:
                ((gbd) obj).run();
                break;
            default:
                vjd vjdVar = (vjd) obj;
                vjdVar.a.c(!r6.b(), true);
                vjdVar.c.setEnabled(vjdVar.a.b());
                vjdVar.c.animate().alpha(vjdVar.a.b() ? 1.0f : 0.5f).start();
                break;
        }
    }
}
