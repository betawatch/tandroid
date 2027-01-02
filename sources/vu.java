// default package

import android.content.DialogInterface;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;

    public /* synthetic */ vu(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.o0 = null;
                break;
            default:
                lVar.c.f(true);
                break;
        }
    }
}
