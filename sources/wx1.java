// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wx1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ zu7 c;

    public /* synthetic */ wx1(zu7 zu7Var, boolean z, byte b) {
        this.a = b;
        this.c = zu7Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        zu7 zu7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) zu7Var;
                int i = ChatActivityEnterView.W7;
                boolean z2 = qc.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null;
                if (z2 || z) {
                    bm.g3(new gx1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                gkb gkbVar = (gkb) zu7Var;
                gkbVar.B2 = false;
                gkbVar.Y0.x(7, true);
                if (z) {
                    gkbVar.p(true);
                    break;
                }
                break;
        }
    }
}
