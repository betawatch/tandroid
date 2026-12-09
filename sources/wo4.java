// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wo4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gp4 b;

    public /* synthetic */ wo4(gp4 gp4Var, byte b) {
        this.a = b;
        this.b = gp4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        gp4 gp4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = gp4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    gp4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = gp4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    gp4Var.n.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (gp4Var.b() && gp4Var.c()) {
                    float f = gp4Var.S[0];
                    if (gp4Var.b.J(f >= ((float) gp4Var.A) * 0.5f, f, gp4Var.J) && !gp4Var.x) {
                        gp4Var.x = true;
                        gp4Var.q(true);
                        if (!gp4Var.z) {
                            gp4Var.z = true;
                            bm.g3(gp4Var.V, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                bm.f3(new wo4(gp4Var, objArr == true ? 1 : 0));
                break;
            default:
                gp4Var.getClass();
                bm.f3(new wo4(gp4Var, b2));
                break;
        }
    }
}
