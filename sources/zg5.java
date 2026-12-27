// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zg5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jh5 b;

    public /* synthetic */ zg5(jh5 jh5Var, byte b) {
        this.a = b;
        this.b = jh5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jh5 jh5Var = this.b;
        switch (b) {
            case 0:
                if (!jh5Var.a() && !jh5Var.d) {
                    jh5Var.d = false;
                    if (!jh5Var.f) {
                        jh5Var.f = true;
                        jh5Var.b.c();
                    }
                    if (!jh5Var.e) {
                        jh5Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!jh5Var.a() && !jh5Var.d) {
                    jh5Var.d = false;
                    if (!jh5Var.f) {
                        jh5Var.f = true;
                        jh5Var.b.c();
                    }
                    if (!jh5Var.e) {
                        jh5Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
