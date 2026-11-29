// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x70 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl8 b;

    public /* synthetic */ x70(rl8 rl8Var, byte b) {
        this.a = b;
        this.b = rl8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rl8 rl8Var = this.b;
        switch (b) {
            case 0:
                rl8Var.b(true);
                break;
            case 1:
                rl8Var.b(true);
                break;
            case 2:
                rl8Var.b(true);
                break;
            default:
                rl8Var.b(true);
                break;
        }
    }
}
