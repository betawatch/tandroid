// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class yk implements xu3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yk(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override // xu3
    public final void a(jxa jxaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.d;
        float f3 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                Runnable runnable = (Runnable) obj2;
                View view = (View) obj;
                if (runnable != null) {
                    runnable.run();
                }
                view.setTranslationX(f3);
                view.setTag(R.id.spring_tag, null);
                view.setTag(R.id.spring_was_translation_x_tag, null);
                break;
            default:
                qx4 qx4Var = (qx4) obj2;
                nx4 nx4Var = (nx4) obj;
                px4 px4Var = qx4Var.h1;
                if (!z) {
                    px4Var.setTranslationY(f3);
                    px4Var.L = false;
                    qx4Var.j1 = null;
                    qx4Var.k1 = null;
                    if (nx4Var != null) {
                        nx4Var.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ yk(qx4 qx4Var, float f, nx4 nx4Var) {
        this.c = qx4Var;
        this.b = f;
        this.d = nx4Var;
    }
}
