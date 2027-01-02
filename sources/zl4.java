// default package

import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class zl4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm4 b;

    public /* synthetic */ zl4(jm4 jm4Var, byte b) {
        this.a = b;
        this.b = jm4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        jm4 jm4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = jm4Var.o;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    jm4Var.o.setImageDrawable(null);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = jm4Var.o;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    jm4Var.o.setImageDrawable(null);
                    break;
                }
                break;
            case 2:
                if (jm4Var.b() && jm4Var.c()) {
                    float f = jm4Var.T[0];
                    if (jm4Var.b.y(f >= ((float) jm4Var.B) * 0.5f, f, jm4Var.K) && !jm4Var.y) {
                        jm4Var.y = true;
                        jm4Var.q(true);
                        if (!jm4Var.A) {
                            jm4Var.A = true;
                            pm.i3(jm4Var.W, 1500L);
                            break;
                        }
                    }
                }
                break;
            case 3:
                pm.h3(new zl4(jm4Var, objArr == true ? 1 : 0));
                break;
            default:
                jm4Var.getClass();
                pm.h3(new zl4(jm4Var, b2));
                break;
        }
    }
}
