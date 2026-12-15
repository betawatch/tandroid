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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class y0c extends fg9 {
    public final Context c;
    public final /* synthetic */ a1c d;

    public y0c(a1c a1cVar, Context context) {
        this.d = a1cVar;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    @Override // lg9
    public final int b() {
        ArrayList arrayList = this.d.W0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // lg9
    public final int d(int i) {
        return 0;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        BlendMode blendMode;
        ka8 ka8Var = (ka8) hh9Var.a;
        a1c a1cVar = this.d;
        ka8Var.setPattern((TLRPC.TL_wallPaper) a1cVar.W0.get(i));
        ka8Var.getImageReceiver().p1 = new PorterDuffColorFilter(a1cVar.l1, a1cVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (a1cVar.b == 1) {
                int B0 = gyb.B0(gyb.Ae);
                long j = a1cVar.w.l;
                int i3 = (int) j;
                if (i3 != 0) {
                    i2 = i3;
                } else if (j == 0) {
                    i2 = B0;
                }
            } else if (a1cVar.D1 instanceof d7d) {
                i2 = a1cVar.e1;
            }
            if (i2 == 0 || a1cVar.n1 < 0.0f) {
                ka8Var.getImageReceiver().P(null);
                return;
            }
            ImageReceiver imageReceiver = a1cVar.z0.getImageReceiver();
            blendMode = BlendMode.SOFT_LIGHT;
            imageReceiver.P(blendMode);
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        x0c x0cVar = new x0c(this);
        ka8 ka8Var = new ka8(this.c);
        ka8Var.H = new RectF();
        int i3 = ilc.t0;
        ka8Var.K = i3;
        ka8Var.setRoundRadius(bm.M(6.0f));
        ka8Var.V = i2;
        ka8Var.U = x0cVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(ka8Var, null);
        ka8Var.I = radialProgress2;
        radialProgress2.o(bm.M(30.0f), bm.M(30.0f), bm.M(70.0f), bm.M(70.0f));
        ka8Var.R = new Paint(3);
        ka8Var.T = lt3.q(i3).k();
        ka8Var.setOutlineProvider(new sj((byte) 7));
        ka8Var.setClipToOutline(true);
        return new qf9(ka8Var);
    }
}
