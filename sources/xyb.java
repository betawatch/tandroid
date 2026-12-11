// default package

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.os.Build;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xyb extends xe9 {
    public final Context c;
    public final /* synthetic */ zyb d;

    public xyb(zyb zybVar, Context context) {
        this.d = zybVar;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    @Override // df9
    public final int b() {
        ArrayList arrayList = this.d.W0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // df9
    public final int d(int i) {
        return 0;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        BlendMode blendMode;
        c98 c98Var = (c98) zf9Var.a;
        zyb zybVar = this.d;
        c98Var.setPattern((TLRPC.TL_wallPaper) zybVar.W0.get(i));
        c98Var.getImageReceiver().p1 = new PorterDuffColorFilter(zybVar.l1, zybVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (zybVar.b == 1) {
                int D0 = jwb.D0(jwb.Ge);
                long j = zybVar.w.l;
                int i3 = (int) j;
                if (i3 != 0) {
                    i2 = i3;
                } else if (j == 0) {
                    i2 = D0;
                }
            } else if (zybVar.D1 instanceof w4d) {
                i2 = zybVar.e1;
            }
            if (i2 == 0 || zybVar.n1 < 0.0f) {
                c98Var.getImageReceiver().P(null);
                return;
            }
            ImageReceiver imageReceiver = zybVar.z0.getImageReceiver();
            blendMode = BlendMode.SOFT_LIGHT;
            imageReceiver.P(blendMode);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        wyb wybVar = new wyb(this);
        c98 c98Var = new c98(this.c);
        c98Var.H = new RectF();
        int i3 = djc.t0;
        c98Var.K = i3;
        c98Var.setRoundRadius(am.M(6.0f));
        c98Var.V = i2;
        c98Var.U = wybVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(c98Var, null);
        c98Var.I = radialProgress2;
        radialProgress2.p(am.M(30.0f), am.M(30.0f), am.M(70.0f), am.M(70.0f));
        c98Var.R = new Paint(3);
        c98Var.T = us3.q(i3).k();
        c98Var.setOutlineProvider(new rj((byte) 7));
        c98Var.setClipToOutline(true);
        return new ie9(c98Var);
    }
}
