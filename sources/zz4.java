// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d05 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ zz4(d05 d05Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = d05Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        d05 d05Var = this.b;
        switch (b) {
            case 0:
                d05Var.c(runnable);
                break;
            default:
                d05Var.c(runnable);
                break;
        }
    }
}
