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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class w9c extends tn9 {
    public final Context c;
    public final /* synthetic */ y9c d;

    public w9c(y9c y9cVar, Context context) {
        this.d = y9cVar;
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    @Override // zn9
    public final int b() {
        ArrayList arrayList = this.d.Z0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // zn9
    public final int d(int i) {
        return 0;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        BlendMode blendMode;
        nh8 nh8Var = (nh8) vo9Var.a;
        y9c y9cVar = this.d;
        nh8Var.setPattern((TLRPC.TL_wallPaper) y9cVar.Z0.get(i));
        nh8Var.getImageReceiver().r1 = new PorterDuffColorFilter(y9cVar.o1, y9cVar.x1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (y9cVar.b == 1) {
                int C0 = d7c.C0(d7c.Ae);
                long j = y9cVar.w.l;
                int i3 = (int) j;
                if (i3 != 0) {
                    i2 = i3;
                } else if (j == 0) {
                    i2 = C0;
                }
            } else if (y9cVar.G1 instanceof qid) {
                i2 = y9cVar.h1;
            }
            if (i2 == 0 || y9cVar.q1 < 0.0f) {
                nh8Var.getImageReceiver().O(null);
                return;
            }
            ImageReceiver imageReceiver = y9cVar.C0.getImageReceiver();
            blendMode = BlendMode.SOFT_LIGHT;
            imageReceiver.O(blendMode);
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.M1;
        v9c v9cVar = new v9c(this);
        nh8 nh8Var = new nh8(this.c);
        nh8Var.K = new RectF();
        int i3 = yuc.w0;
        nh8Var.N = i3;
        nh8Var.setRoundRadius(cn.M(6.0f));
        nh8Var.b0 = i2;
        nh8Var.a0 = v9cVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(nh8Var, null);
        nh8Var.L = radialProgress2;
        radialProgress2.o(cn.M(30.0f), cn.M(30.0f), cn.M(70.0f), cn.M(70.0f));
        nh8Var.U = new Paint(3);
        nh8Var.W = gx3.q(i3).k();
        nh8Var.setOutlineProvider(new tk((byte) 5));
        nh8Var.setClipToOutline(true);
        return new en9(nh8Var);
    }
}
