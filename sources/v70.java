// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v70 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mo8 b;

    public /* synthetic */ v70(mo8 mo8Var, byte b) {
        this.a = b;
        this.b = mo8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        mo8 mo8Var = this.b;
        switch (b) {
            case 0:
                mo8Var.b(true);
                break;
            case 1:
                mo8Var.b(true);
                break;
            case 2:
                mo8Var.b(true);
                break;
            default:
                mo8Var.b(true);
                break;
        }
    }
}
