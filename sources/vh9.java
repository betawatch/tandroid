// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class vh9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni9 b;
    public final /* synthetic */ em0 c;

    public /* synthetic */ vh9(ni9 ni9Var, em0 em0Var, byte b) {
        this.a = b;
        this.b = ni9Var;
        this.c = em0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        em0 em0Var = this.c;
        ni9 ni9Var = this.b;
        switch (b) {
            case 0:
                View L1 = ni9Var.L1(em0Var);
                if (L1 instanceof wl9) {
                    wl9 wl9Var = (wl9) L1;
                    wl9Var.A();
                    wl9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                ni9Var.i3(em0Var);
                break;
            case 2:
                ni9Var.i3(em0Var);
                break;
            case 3:
                ni9Var.j3(em0Var);
                break;
            case 4:
                ni9Var.i3(em0Var);
                break;
            default:
                ni9Var.i3(em0Var);
                break;
        }
    }
}
