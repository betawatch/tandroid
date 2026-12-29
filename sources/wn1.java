// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ wn1(yv1 yv1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                yv1 yv1Var = this.b;
                if (yv1Var.getParentActivity() != null && yv1Var.getParentActivity() != null) {
                    new f24(yv1Var, yv1Var.getParentActivity(), yv1Var.Na, this.c).show();
                    yv1Var.T5(true);
                    break;
                }
                break;
            default:
                yv1 yv1Var2 = this.b;
                br1 br1Var = new br1(yv1Var2, yv1Var2, yv1Var2.getParentActivity(), yv1Var2.Na, this.c, (byte) 1);
                boolean g8 = yv1Var2.g8();
                br1Var.j0 = g8;
                br1Var.h = g8;
                br1Var.q0 = false;
                yv1Var2.T5(false);
                yv1Var2.showDialog(br1Var);
                break;
        }
    }
}
