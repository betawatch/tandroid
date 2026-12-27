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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ysd extends on9 {
    public final Context c;
    public final /* synthetic */ atd d;

    public ysd(atd atdVar, Context context) {
        this.d = atdVar;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return false;
    }

    @Override // un9
    public final int b() {
        ArrayList arrayList = this.d.Z0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // un9
    public final int d(int i) {
        return 0;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        BlendMode blendMode;
        ih8 ih8Var = (ih8) qo9Var.a;
        atd atdVar = this.d;
        ih8Var.setPattern((TLRPC.TL_wallPaper) atdVar.Z0.get(i));
        ih8Var.getImageReceiver().r1 = new PorterDuffColorFilter(atdVar.o1, atdVar.x1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (atdVar.b == 1) {
                int C0 = fqd.C0(fqd.Ae);
                long j = atdVar.w.l;
                int i3 = (int) j;
                if (i3 != 0) {
                    i2 = i3;
                } else if (j == 0) {
                    i2 = C0;
                }
            } else if (atdVar.G1 instanceof r1f) {
                i2 = atdVar.h1;
            }
            if (i2 == 0 || atdVar.q1 < 0.0f) {
                ih8Var.getImageReceiver().O(null);
                return;
            }
            ImageReceiver imageReceiver = atdVar.C0.getImageReceiver();
            blendMode = BlendMode.SOFT_LIGHT;
            imageReceiver.O(blendMode);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.M1;
        xsd xsdVar = new xsd(this);
        ih8 ih8Var = new ih8(this.c);
        ih8Var.K = new RectF();
        int i3 = aee.w0;
        ih8Var.N = i3;
        ih8Var.setRoundRadius(an.M(6.0f));
        ih8Var.b0 = i2;
        ih8Var.a0 = xsdVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(ih8Var, null);
        ih8Var.L = radialProgress2;
        radialProgress2.o(an.M(30.0f), an.M(30.0f), an.M(70.0f), an.M(70.0f));
        ih8Var.U = new Paint(3);
        ih8Var.W = bx3.q(i3).k();
        ih8Var.setOutlineProvider(new sk((byte) 5));
        ih8Var.setClipToOutline(true);
        return new zm9(ih8Var);
    }
}
