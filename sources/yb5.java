// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class yb5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kt7 b;

    public /* synthetic */ yb5(kt7 kt7Var, byte b) {
        this.a = b;
        this.b = kt7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        kt7 kt7Var = this.b;
        switch (b) {
            case 0:
                kt7Var.dismiss();
                break;
            default:
                kt7Var.dismiss();
                break;
        }
    }
}
