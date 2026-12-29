// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ig2 b;

    public /* synthetic */ vf2(ig2 ig2Var, byte b) {
        this.a = b;
        this.b = ig2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        ig2 ig2Var = this.b;
        switch (b) {
            case 0:
                w22 w22Var = ig2Var.Q1;
                k22 k22Var = w22Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.s1;
                vo voVar = ig2Var.S1;
                if (k22Var != chatAttachAlertPhotoLayout) {
                    voVar.setText(fj6.M0(2131745060, null));
                    w22 w22Var2 = ig2Var.Q1;
                    w22Var2.d1(w22Var2.s1);
                    break;
                } else {
                    voVar.setText(fj6.M0(2131752061, null));
                    w22 w22Var3 = ig2Var.Q1;
                    if (w22Var3.A1 == null) {
                        k22[] k22VarArr = w22Var3.I1;
                        Context context = w22Var3.getContext();
                        ule uleVar = w22Var3.a;
                        u32 u32Var = new u32(w22Var3, uleVar, context);
                        u32Var.N = nm.M(80.0f);
                        u32Var.Q = (byte) 3;
                        ov ovVar = new ov(u32Var, context, uleVar, (byte) 7);
                        u32Var.M = ovVar;
                        zq0 zq0Var = new zq0(u32Var, context);
                        u32Var.P = zq0Var;
                        ovVar.setAdapter(zq0Var);
                        ovVar.setClipToPadding(false);
                        ovVar.setItemAnimator(null);
                        ovVar.setLayoutAnimation(null);
                        ovVar.setVerticalScrollBarEnabled(false);
                        ane.l(ovVar, 21, yle.u5, uleVar);
                        u32Var.addView(ovVar, euh.c(-1.0f, -1));
                        u32Var.a(ovVar);
                        ovVar.setOnScrollListener(new x(u32Var, (byte) 19));
                        s32 s32Var = new s32(u32Var, u32Var.N, b2);
                        u32Var.O = s32Var;
                        s32Var.O = new ts0(u32Var, (byte) 2);
                        ovVar.setLayoutManager(s32Var);
                        w22Var3.A1 = u32Var;
                        k22VarArr[13] = u32Var;
                        u32Var.setDelegate(new px(w22Var3, (byte) 4));
                    }
                    w22Var3.d1(w22Var3.A1);
                    u32 u32Var2 = ig2Var.Q1.A1;
                    boolean z = ig2Var.F1;
                    zq0 zq0Var2 = u32Var2.P;
                    ((ArrayList) zq0Var2.d).clear();
                    WallpapersListActivity.I0((ArrayList) zq0Var2.d, z);
                    zq0Var2.f();
                    break;
                }
            case 1:
                if (!ig2Var.F0()) {
                    ig2Var.dismiss();
                    break;
                } else {
                    ig2Var.J0(true);
                    ig2Var.Q0(true);
                    break;
                }
            case 2:
                if (ig2Var.L1 == null) {
                    ig2Var.L0(!ig2Var.F1);
                    break;
                }
                break;
            default:
                ig2Var.A0(false);
                break;
        }
    }
}
