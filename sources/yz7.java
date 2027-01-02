// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class yz7 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q08 b;

    public /* synthetic */ yz7(q08 q08Var, byte b) {
        this.a = b;
        this.b = q08Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        q08 q08Var = this.b;
        switch (b) {
            case 0:
                q08Var.s0(false);
                break;
            default:
                q08Var.s0(false);
                break;
        }
    }
}
