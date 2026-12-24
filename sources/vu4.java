// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fv4 b;

    public /* synthetic */ vu4(fv4 fv4Var, byte b) {
        this.a = b;
        this.b = fv4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        fv4 fv4Var = this.b;
        switch (b) {
            case 0:
                fv4Var.f();
                break;
            case 1:
                fv4Var.f();
                break;
            default:
                fv4Var.f();
                break;
        }
    }
}
