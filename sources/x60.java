// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x60 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rm8 b;

    public /* synthetic */ x60(rm8 rm8Var, byte b) {
        this.a = b;
        this.b = rm8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rm8 rm8Var = this.b;
        switch (b) {
            case 0:
                rm8Var.b(true);
                break;
            case 1:
                rm8Var.b(true);
                break;
            case 2:
                rm8Var.b(true);
                break;
            default:
                rm8Var.b(true);
                break;
        }
    }
}
