// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xk4 extends dg9 {
    public final Context c;
    public final /* synthetic */ zk4 d;

    public xk4(zk4 zk4Var, Context context) {
        this.d = zk4Var;
        this.c = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return false;
    }

    @Override // jg9
    public final int b() {
        zk4 zk4Var = this.d;
        if (zk4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / zk4Var.s)) + (!zk4Var.O ? 1 : 0);
    }

    @Override // jg9
    public final int d(int i) {
        zk4 zk4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) zk4Var.f.size()) / ((float) zk4Var.s)))) ? 0 : 1;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        zk4 zk4Var = this.d;
        rk4 rk4Var = zk4Var.T;
        ArrayList arrayList = zk4Var.f;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / zk4Var.s);
                    byte b = zk4Var.s;
                    ((ro4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            ki3 ki3Var = (ki3) view;
            ki3Var.s2 = i != b() - 1;
            bb7 bb7Var = (bb7) arrayList.get(i);
            boolean z = ki3Var.getMessage() != null && ki3Var.getMessage().f1() == bb7Var.f1();
            ki3Var.O = zk4Var.q0;
            ki3Var.d0(bb7.B0(bb7Var.k), bb7Var, bb7Var.k.date, false, false);
            if (!zk4Var.p0.u()) {
                ki3Var.c0(false, z);
                return;
            }
            int f1 = bb7Var.f1();
            rk4Var.a = bb7.B0(bb7Var.k);
            rk4Var.b = f1;
            ki3Var.c0(zk4Var.p0.b(rk4Var), z);
            return;
        }
        vsa vsaVar = (vsa) view;
        vsaVar.setItemsCount(zk4Var.s);
        vsaVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = zk4Var.s;
            if (i3 >= b2) {
                vsaVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                bb7 bb7Var2 = (bb7) arrayList.get(i4);
                vsaVar.c(i3, arrayList.indexOf(bb7Var2), bb7Var2);
                if (zk4Var.p0.u()) {
                    int f12 = bb7Var2.f1();
                    rk4Var.a = bb7.B0(bb7Var2.k);
                    rk4Var.b = f12;
                    vsaVar.b(i3, zk4Var.p0.b(rk4Var), true);
                } else {
                    vsaVar.b(i3, false, true);
                }
            } else {
                vsaVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [mk4, ro4] */
    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        byte b = 1;
        Context context = this.c;
        if (i == 0) {
            vsa vsaVar = new vsa(context);
            Paint paint = new Paint();
            vsaVar.n = paint;
            vsaVar.s = glc.t0;
            vsaVar.r = true;
            paint.setColor(eyb.v0(null, eyb.ui, false));
            vsaVar.b = new bb7[6];
            vsaVar.a = new ssa[6];
            vsaVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                vsaVar.a[i2] = new ssa(vsaVar, context);
                vsaVar.addView(vsaVar.a[i2]);
                vsaVar.a[i2].setVisibility(4);
                vsaVar.a[i2].setTag(Integer.valueOf(i2));
                vsaVar.a[i2].setOnClickListener(new nra(vsaVar, b));
                vsaVar.a[i2].setOnLongClickListener(new yt(vsaVar, (byte) 17));
            }
            vsaVar.setDelegate(new pd3(this, (byte) 5));
            frameLayout = vsaVar;
        } else if (i != 2) {
            ?? mk4Var = new mk4((byte) 1, context, this);
            mk4Var.setIsSingleCell(true);
            mk4Var.setViewType(2);
            frameLayout = mk4Var;
        } else {
            FrameLayout vb5Var = new vb5(context, null);
            vb5Var.setBackgroundColor(eyb.v0(null, eyb.Y6, false) & (-218103809));
            frameLayout = vb5Var;
        }
        return e37.h(frameLayout, frameLayout, -1, -2);
    }
}
