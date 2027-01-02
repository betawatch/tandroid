// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class y7b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e9b b;

    public /* synthetic */ y7b(e9b e9bVar, byte b) {
        this.a = b;
        this.b = e9bVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        e9b e9bVar = this.b;
        switch (b) {
            case 0:
                e9bVar.b1.x(3, false);
                e9bVar.u0 = null;
                break;
            default:
                u8b u8bVar = e9bVar.b1;
                if (u8bVar != null) {
                    u8bVar.x(4, false);
                    break;
                }
                break;
        }
    }
}
