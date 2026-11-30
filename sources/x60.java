// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x60 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hl8 b;

    public /* synthetic */ x60(hl8 hl8Var, byte b) {
        this.a = b;
        this.b = hl8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        hl8 hl8Var = this.b;
        switch (b) {
            case 0:
                hl8Var.b(true);
                break;
            case 1:
                hl8Var.b(true);
                break;
            case 2:
                hl8Var.b(true);
                break;
            default:
                hl8Var.b(true);
                break;
        }
    }
}
