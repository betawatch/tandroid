// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xf2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg2 b;

    public /* synthetic */ xf2(mg2 mg2Var, byte b) {
        this.a = b;
        this.b = mg2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 1;
        mg2 mg2Var = this.b;
        switch (b) {
            case 0:
                b32 b32Var = mg2Var.N1;
                p22 p22Var = b32Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                io ioVar = mg2Var.P1;
                if (p22Var != chatAttachAlertPhotoLayout) {
                    ioVar.setText(jh6.M0(2131745187, null));
                    b32 b32Var2 = mg2Var.N1;
                    b32Var2.d1(b32Var2.p1);
                    break;
                } else {
                    ioVar.setText(jh6.M0(2131752097, null));
                    b32 b32Var3 = mg2Var.N1;
                    if (b32Var3.x1 == null) {
                        p22[] p22VarArr = b32Var3.F1;
                        Context context = b32Var3.getContext();
                        ewb ewbVar = b32Var3.a;
                        z32 z32Var = new z32(b32Var3, ewbVar, context);
                        z32Var.K = am.M(80.0f);
                        z32Var.N = (byte) 3;
                        bv bvVar = new bv(z32Var, context, ewbVar, (byte) 7);
                        z32Var.J = bvVar;
                        uz0 uz0Var = new uz0(z32Var, context);
                        z32Var.M = uz0Var;
                        bvVar.setAdapter(uz0Var);
                        bvVar.setClipToPadding(false);
                        bvVar.setItemAnimator(null);
                        bvVar.setLayoutAnimation(null);
                        bvVar.setVerticalScrollBarEnabled(false);
                        hxb.l(bvVar, 21, jwb.A5, ewbVar);
                        z32Var.addView(bvVar, b1f.c(-1.0f, -1));
                        z32Var.a(bvVar);
                        bvVar.setOnScrollListener(new y(z32Var, (byte) 18));
                        js0 js0Var = new js0(z32Var, z32Var.K, b2);
                        z32Var.L = js0Var;
                        js0Var.O = new js1(z32Var, b2);
                        bvVar.setLayoutManager(js0Var);
                        b32Var3.x1 = z32Var;
                        p22VarArr[13] = z32Var;
                        z32Var.setDelegate(new cx(b32Var3, (byte) 4));
                    }
                    b32Var3.d1(b32Var3.x1);
                    z32 z32Var2 = mg2Var.N1.x1;
                    boolean z = mg2Var.C1;
                    uz0 uz0Var2 = z32Var2.M;
                    ((ArrayList) uz0Var2.e).clear();
                    WallpapersListActivity.B0((ArrayList) uz0Var2.e, z);
                    uz0Var2.f();
                    break;
                }
            case 1:
                if (!mg2Var.E0()) {
                    mg2Var.dismiss();
                    break;
                } else {
                    mg2Var.I0(true);
                    mg2Var.P0(true);
                    break;
                }
            case 2:
                if (mg2Var.I1 == null) {
                    mg2Var.K0(!mg2Var.C1);
                    break;
                }
                break;
            default:
                mg2Var.z0(false);
                break;
        }
    }
}
