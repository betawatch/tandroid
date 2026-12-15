// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class wgb extends k38 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ smb d;
    public final /* synthetic */ s83 e;
    public final /* synthetic */ imb f;

    public wgb(imb imbVar, Context context, smb smbVar, s83 s83Var) {
        this.f = imbVar;
        this.c = context;
        this.d = smbVar;
        this.e = s83Var;
    }

    @Override // k38
    public final void a(rsc rscVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        rscVar.removeView(frameLayout);
        hf8 hf8Var = (hf8) frameLayout.getChildAt(0);
        bm.E2(hf8Var);
        this.f.Q0.add(hf8Var);
    }

    @Override // k38
    public final int b() {
        imb imbVar = this.f;
        ArrayList arrayList = imbVar.y0;
        return arrayList != null ? arrayList.size() : imbVar.B0.size();
    }

    @Override // k38
    public final Object e(rsc rscVar, int i) {
        hf8 vgbVar;
        Context context = this.c;
        imb imbVar = this.f;
        xgb xgbVar = new xgb(imbVar, context);
        ArrayList arrayList = imbVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        smb smbVar = this.d;
        if (isEmpty) {
            vgbVar = new vgb(this, this.c, smbVar, imbVar.I0, this.e);
        } else {
            vgbVar = (hf8) arrayList.remove(0);
            vgbVar.P0.a.getImageReceiver().v0(true, true);
            if (vgbVar.F1 != null) {
                vgbVar.C1.y1();
                vgbVar.C1.setAlpha(1.0f - vgbVar.E3);
            }
            md9 md9Var = vgbVar.G1;
            if (md9Var != null) {
                md9Var.k();
            }
            md9 md9Var2 = vgbVar.S2;
            if (md9Var2 != null) {
                md9Var2.k();
            }
            r rVar = vgbVar.k2;
            if (rVar != null) {
                bm.E2(rVar);
                vgbVar.k2.m();
                vgbVar.k2 = null;
            }
            vgbVar.setActive(false);
            vgbVar.setIsVisible(false);
            vgbVar.m2 = false;
            vgbVar.p2.e(false, 0.0f);
            vgbVar.M0 = null;
            vgbVar.J2 = false;
            vgbVar.Z();
        }
        xgbVar.a = vgbVar;
        vgbVar.setAccount(imbVar.z0);
        vgbVar.setDelegate(imbVar.C0);
        vgbVar.setLongpressed(smbVar.a1);
        xgbVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = imbVar.y0;
        if (arrayList2 != null) {
            if (smbVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            xgbVar.c = arrayList3;
            xfb xfbVar = smbVar.O0;
            if ((xfbVar instanceof sfb) || (xfbVar instanceof zfb)) {
                db7 f = xfbVar.f(((Integer) arrayList3.get(0)).intValue());
                xgbVar.b = f == null ? imbVar.x0 : db7.B0(f.k);
            } else {
                xgbVar.b = imbVar.x0;
            }
        } else {
            xgbVar.c = null;
            xgbVar.b = ((Long) imbVar.B0.get(i)).longValue();
        }
        xgbVar.addView(vgbVar);
        vgbVar.requestLayout();
        rscVar.addView(xgbVar);
        return xgbVar;
    }

    @Override // k38
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
