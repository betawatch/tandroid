// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi8 implements loc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su6 b;

    public /* synthetic */ xi8(su6 su6Var, byte b) {
        this.a = b;
        this.b = su6Var;
    }

    @Override // loc
    public final void a(pj4 pj4Var) {
        byte b = this.a;
        su6 su6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                pj4Var.c(new pv2(su6Var));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                pj4Var.c(new pv2(su6Var));
                break;
        }
    }
}
