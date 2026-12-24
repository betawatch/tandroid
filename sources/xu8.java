// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xu8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yu8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ xu8(yu8 yu8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = yu8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        yu8 yu8Var = this.b;
        switch (b) {
            case 0:
                e5b e5bVar = yu8Var.d;
                if (e5bVar.L) {
                    yu8Var.L = runnable;
                    e5bVar.a(true);
                    break;
                }
                break;
            default:
                e5b e5bVar2 = yu8Var.d;
                if (e5bVar2.L) {
                    yu8Var.L = runnable;
                    e5bVar2.a(true);
                    break;
                }
                break;
        }
    }
}
