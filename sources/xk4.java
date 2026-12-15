// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xk4 extends fg9 {
    public final Context c;
    public final /* synthetic */ zk4 d;

    public xk4(zk4 zk4Var, Context context) {
        this.d = zk4Var;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    @Override // lg9
    public final int b() {
        zk4 zk4Var = this.d;
        if (zk4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / zk4Var.s)) + (!zk4Var.O ? 1 : 0);
    }

    @Override // lg9
    public final int d(int i) {
        zk4 zk4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) zk4Var.f.size()) / ((float) zk4Var.s)))) ? 0 : 1;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        zk4 zk4Var = this.d;
        rk4 rk4Var = zk4Var.T;
        ArrayList arrayList = zk4Var.f;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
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
            db7 db7Var = (db7) arrayList.get(i);
            boolean z = ki3Var.getMessage() != null && ki3Var.getMessage().f1() == db7Var.f1();
            ki3Var.O = zk4Var.q0;
            ki3Var.d0(db7.B0(db7Var.k), db7Var, db7Var.k.date, false, false);
            if (!zk4Var.p0.u()) {
                ki3Var.c0(false, z);
                return;
            }
            int f1 = db7Var.f1();
            rk4Var.a = db7.B0(db7Var.k);
            rk4Var.b = f1;
            ki3Var.c0(zk4Var.p0.b(rk4Var), z);
            return;
        }
        xsa xsaVar = (xsa) view;
        xsaVar.setItemsCount(zk4Var.s);
        xsaVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = zk4Var.s;
            if (i3 >= b2) {
                xsaVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                db7 db7Var2 = (db7) arrayList.get(i4);
                xsaVar.c(i3, arrayList.indexOf(db7Var2), db7Var2);
                if (zk4Var.p0.u()) {
                    int f12 = db7Var2.f1();
                    rk4Var.a = db7.B0(db7Var2.k);
                    rk4Var.b = f12;
                    xsaVar.b(i3, zk4Var.p0.b(rk4Var), true);
                } else {
                    xsaVar.b(i3, false, true);
                }
            } else {
                xsaVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [mk4, ro4] */
    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        byte b = 1;
        Context context = this.c;
        if (i == 0) {
            xsa xsaVar = new xsa(context);
            Paint paint = new Paint();
            xsaVar.n = paint;
            xsaVar.s = ilc.t0;
            xsaVar.r = true;
            paint.setColor(gyb.v0(null, gyb.ui, false));
            xsaVar.b = new db7[6];
            xsaVar.a = new usa[6];
            xsaVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                xsaVar.a[i2] = new usa(xsaVar, context);
                xsaVar.addView(xsaVar.a[i2]);
                xsaVar.a[i2].setVisibility(4);
                xsaVar.a[i2].setTag(Integer.valueOf(i2));
                xsaVar.a[i2].setOnClickListener(new pra(xsaVar, b));
                xsaVar.a[i2].setOnLongClickListener(new yt(xsaVar, (byte) 17));
            }
            xsaVar.setDelegate(new pd3(this, (byte) 5));
            frameLayout = xsaVar;
        } else if (i != 2) {
            ?? mk4Var = new mk4((byte) 1, context, this);
            mk4Var.setIsSingleCell(true);
            mk4Var.setViewType(2);
            frameLayout = mk4Var;
        } else {
            FrameLayout yb5Var = new yb5(context, null);
            yb5Var.setBackgroundColor(gyb.v0(null, gyb.Y6, false) & (-218103809));
            frameLayout = yb5Var;
        }
        return g37.h(frameLayout, frameLayout, -1, -2);
    }
}
