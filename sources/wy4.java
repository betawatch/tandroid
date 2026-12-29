// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xy4 b;
    public final /* synthetic */ zy4 c;

    public /* synthetic */ wy4(xy4 xy4Var, zy4 zy4Var, byte b) {
        this.a = b;
        this.b = xy4Var;
        this.c = zy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zy4 zy4Var = this.c;
        xy4 xy4Var = this.b;
        switch (b) {
            case 0:
                ov ovVar = xy4Var.c.d;
                ovVar.getClass();
                int U = RecyclerView.U(zy4Var);
                if (U != -1) {
                    qg9 qg9Var = ovVar.X0;
                    if (qg9Var == null) {
                        rg9 rg9Var = ovVar.Y0;
                        if (rg9Var != null) {
                            rg9Var.e(0.0f, 0.0f, U, zy4Var);
                            break;
                        }
                    } else {
                        qg9Var.f(U, zy4Var);
                        break;
                    }
                }
                break;
            default:
                ov ovVar2 = xy4Var.c.d;
                ovVar2.getClass();
                int U2 = RecyclerView.U(zy4Var);
                if (U2 != -1) {
                    sg9 sg9Var = ovVar2.Z0;
                    if (sg9Var == null) {
                        tg9 tg9Var = ovVar2.a1;
                        if (tg9Var != null) {
                            tg9Var.e(0.0f, 0.0f, U2, zy4Var);
                            break;
                        }
                    } else {
                        sg9Var.f(U2, zy4Var);
                        break;
                    }
                }
                break;
        }
    }
}
