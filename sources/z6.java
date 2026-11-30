// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a8 b;

    public /* synthetic */ z6(a8 a8Var, byte b) {
        this.a = b;
        this.b = a8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        a8 a8Var = this.b;
        switch (b) {
            case 0:
                a8Var.b();
                break;
            default:
                a8Var.b();
                break;
        }
    }
}
