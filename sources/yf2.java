// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ng2 b;

    public /* synthetic */ yf2(ng2 ng2Var, byte b) {
        this.a = b;
        this.b = ng2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 1;
        ng2 ng2Var = this.b;
        switch (b) {
            case 0:
                f32 f32Var = ng2Var.N1;
                t22 t22Var = f32Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f32Var.p1;
                io ioVar = ng2Var.P1;
                if (t22Var != chatAttachAlertPhotoLayout) {
                    ioVar.setText(kh6.M0(2131745201, null));
                    f32 f32Var2 = ng2Var.N1;
                    f32Var2.d1(f32Var2.p1);
                    break;
                } else {
                    ioVar.setText(kh6.M0(2131752096, null));
                    f32 f32Var3 = ng2Var.N1;
                    if (f32Var3.x1 == null) {
                        t22[] t22VarArr = f32Var3.F1;
                        Context context = f32Var3.getContext();
                        iwb iwbVar = f32Var3.a;
                        d42 d42Var = new d42(f32Var3, iwbVar, context);
                        d42Var.K = bm.M(80.0f);
                        d42Var.N = (byte) 3;
                        cv cvVar = new cv(d42Var, context, iwbVar, (byte) 7);
                        d42Var.J = cvVar;
                        uz0 uz0Var = new uz0(d42Var, context);
                        d42Var.M = uz0Var;
                        cvVar.setAdapter(uz0Var);
                        cvVar.setClipToPadding(false);
                        cvVar.setItemAnimator(null);
                        cvVar.setLayoutAnimation(null);
                        cvVar.setVerticalScrollBarEnabled(false);
                        lxb.l(cvVar, 21, nwb.A5, iwbVar);
                        d42Var.addView(cvVar, k1f.c(-1.0f, -1));
                        d42Var.a(cvVar);
                        cvVar.setOnScrollListener(new y(d42Var, (byte) 18));
                        is0 is0Var = new is0(d42Var, d42Var.K, b2);
                        d42Var.L = is0Var;
                        is0Var.O = new ls1(d42Var, b2);
                        cvVar.setLayoutManager(is0Var);
                        f32Var3.x1 = d42Var;
                        t22VarArr[13] = d42Var;
                        d42Var.setDelegate(new dx(f32Var3, (byte) 4));
                    }
                    f32Var3.d1(f32Var3.x1);
                    d42 d42Var2 = ng2Var.N1.x1;
                    boolean z = ng2Var.C1;
                    uz0 uz0Var2 = d42Var2.M;
                    ((ArrayList) uz0Var2.e).clear();
                    WallpapersListActivity.A0((ArrayList) uz0Var2.e, z);
                    uz0Var2.f();
                    break;
                }
            case 1:
                if (!ng2Var.E0()) {
                    ng2Var.dismiss();
                    break;
                } else {
                    ng2Var.I0(true);
                    ng2Var.P0(true);
                    break;
                }
            case 2:
                if (ng2Var.I1 == null) {
                    ng2Var.K0(!ng2Var.C1);
                    break;
                }
                break;
            default:
                ng2Var.z0(false);
                break;
        }
    }
}
