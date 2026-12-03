// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x75 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mp7 b;

    public /* synthetic */ x75(mp7 mp7Var, byte b) {
        this.a = b;
        this.b = mp7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        mp7 mp7Var = this.b;
        switch (b) {
            case 0:
                mp7Var.dismiss();
                break;
            default:
                mp7Var.dismiss();
                break;
        }
    }
}
