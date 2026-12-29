// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class y68 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q78 b;

    public /* synthetic */ y68(q78 q78Var, byte b) {
        this.a = b;
        this.b = q78Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        q78 q78Var = this.b;
        switch (b) {
            case 0:
                q78Var.s0(false);
                break;
            default:
                q78Var.s0(false);
                break;
        }
    }
}
