// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zv1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ fq7 c;

    public /* synthetic */ zv1(fq7 fq7Var, boolean z, byte b) {
        this.a = b;
        this.c = fq7Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        fq7 fq7Var = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) fq7Var;
                float f = ChatActivityEnterView.s9;
                boolean z2 = qd.b(chatActivityEnterView.U, chatActivityEnterView.m()) != null;
                if (z2 || z) {
                    pm.i3(new hv1(chatActivityEnterView, z2, b2), 180L);
                    break;
                }
            default:
                e9b e9bVar = (e9b) fq7Var;
                e9bVar.E2 = false;
                e9bVar.b1.x(7, true);
                if (z) {
                    e9bVar.p(true);
                    break;
                }
                break;
        }
    }
}
