// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wk4 extends cg9 {
    public final Context c;
    public final /* synthetic */ yk4 d;

    public wk4(yk4 yk4Var, Context context) {
        this.d = yk4Var;
        this.c = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return false;
    }

    @Override // ig9
    public final int b() {
        yk4 yk4Var = this.d;
        if (yk4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / yk4Var.s)) + (!yk4Var.O ? 1 : 0);
    }

    @Override // ig9
    public final int d(int i) {
        yk4 yk4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) yk4Var.f.size()) / ((float) yk4Var.s)))) ? 0 : 1;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        yk4 yk4Var = this.d;
        qk4 qk4Var = yk4Var.T;
        ArrayList arrayList = yk4Var.f;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / yk4Var.s);
                    byte b = yk4Var.s;
                    ((qo4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            ki3 ki3Var = (ki3) view;
            ki3Var.s2 = i != b() - 1;
            ab7 ab7Var = (ab7) arrayList.get(i);
            boolean z = ki3Var.getMessage() != null && ki3Var.getMessage().f1() == ab7Var.f1();
            ki3Var.O = yk4Var.q0;
            ki3Var.d0(ab7.B0(ab7Var.k), ab7Var, ab7Var.k.date, false, false);
            if (!yk4Var.p0.u()) {
                ki3Var.c0(false, z);
                return;
            }
            int f1 = ab7Var.f1();
            qk4Var.a = ab7.B0(ab7Var.k);
            qk4Var.b = f1;
            ki3Var.c0(yk4Var.p0.b(qk4Var), z);
            return;
        }
        usa usaVar = (usa) view;
        usaVar.setItemsCount(yk4Var.s);
        usaVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = yk4Var.s;
            if (i3 >= b2) {
                usaVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                ab7 ab7Var2 = (ab7) arrayList.get(i4);
                usaVar.c(i3, arrayList.indexOf(ab7Var2), ab7Var2);
                if (yk4Var.p0.u()) {
                    int f12 = ab7Var2.f1();
                    qk4Var.a = ab7.B0(ab7Var2.k);
                    qk4Var.b = f12;
                    usaVar.b(i3, yk4Var.p0.b(qk4Var), true);
                } else {
                    usaVar.b(i3, false, true);
                }
            } else {
                usaVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [lk4, qo4] */
    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        byte b = 1;
        Context context = this.c;
        if (i == 0) {
            usa usaVar = new usa(context);
            Paint paint = new Paint();
            usaVar.n = paint;
            usaVar.s = dlc.t0;
            usaVar.r = true;
            paint.setColor(cyb.v0(null, cyb.ui, false));
            usaVar.b = new ab7[6];
            usaVar.a = new rsa[6];
            usaVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                usaVar.a[i2] = new rsa(usaVar, context);
                usaVar.addView(usaVar.a[i2]);
                usaVar.a[i2].setVisibility(4);
                usaVar.a[i2].setTag(Integer.valueOf(i2));
                usaVar.a[i2].setOnClickListener(new mra(usaVar, b));
                usaVar.a[i2].setOnLongClickListener(new yt(usaVar, (byte) 17));
            }
            usaVar.setDelegate(new pd3(this, (byte) 5));
            frameLayout = usaVar;
        } else if (i != 2) {
            ?? lk4Var = new lk4((byte) 1, context, this);
            lk4Var.setIsSingleCell(true);
            lk4Var.setViewType(2);
            frameLayout = lk4Var;
        } else {
            FrameLayout ub5Var = new ub5(context, null);
            ub5Var.setBackgroundColor(cyb.v0(null, cyb.Y6, false) & (-218103809));
            frameLayout = ub5Var;
        }
        return d37.h(frameLayout, frameLayout, -1, -2);
    }
}
