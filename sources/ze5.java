// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ze5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dy7 b;

    public /* synthetic */ ze5(dy7 dy7Var, byte b) {
        this.a = b;
        this.b = dy7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        dy7 dy7Var = this.b;
        switch (b) {
            case 0:
                dy7Var.dismiss();
                break;
            default:
                dy7Var.dismiss();
                break;
        }
    }
}
