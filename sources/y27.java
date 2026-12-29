// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class y27 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i37 b;

    public /* synthetic */ y27(i37 i37Var, byte b) {
        this.a = b;
        this.b = i37Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        i37 i37Var = this.b;
        switch (b) {
            case 0:
                i37Var.dismiss();
                break;
            default:
                if (i37Var.r.g()) {
                    i37Var.f.getClass();
                    x37.j(2);
                }
                i37Var.dismiss();
                break;
        }
    }
}
