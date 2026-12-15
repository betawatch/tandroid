// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vm8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wm8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ vm8(wm8 wm8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = wm8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        wm8 wm8Var = this.b;
        switch (b) {
            case 0:
                nva nvaVar = wm8Var.d;
                if (nvaVar.I) {
                    wm8Var.I = runnable;
                    nvaVar.a(true);
                    break;
                }
                break;
            default:
                nva nvaVar2 = wm8Var.d;
                if (nvaVar2.I) {
                    wm8Var.I = runnable;
                    nvaVar2.a(true);
                    break;
                }
                break;
        }
    }
}
