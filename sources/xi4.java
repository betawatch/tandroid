// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class xi4 extends tb9 {
    public final Context c;
    public final /* synthetic */ zi4 d;

    public xi4(zi4 zi4Var, Context context) {
        this.d = zi4Var;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    @Override // cc9
    public final int b() {
        zi4 zi4Var = this.d;
        if (zi4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / zi4Var.s)) + (!zi4Var.O ? 1 : 0);
    }

    @Override // cc9
    public final int d(int i) {
        zi4 zi4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) zi4Var.f.size()) / ((float) zi4Var.s)))) ? 0 : 1;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        zi4 zi4Var = this.d;
        ri4 ri4Var = zi4Var.T;
        ArrayList arrayList = zi4Var.f;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / zi4Var.s);
                    byte b = zi4Var.s;
                    ((rm4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            tg3 tg3Var = (tg3) view;
            tg3Var.t2 = i != b() - 1;
            z77 z77Var = (z77) arrayList.get(i);
            boolean z = tg3Var.getMessage() != null && tg3Var.getMessage().e1() == z77Var.e1();
            tg3Var.P = zi4Var.q0;
            tg3Var.e0(z77.B0(z77Var.k), z77Var, z77Var.k.date, false, false);
            if (!zi4Var.p0.j0()) {
                tg3Var.d0(false, z);
                return;
            }
            int e1 = z77Var.e1();
            ri4Var.a = z77.B0(z77Var.k);
            ri4Var.b = e1;
            tg3Var.d0(zi4Var.p0.f(ri4Var), z);
            return;
        }
        koa koaVar = (koa) view;
        koaVar.setItemsCount(zi4Var.s);
        koaVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = zi4Var.s;
            if (i3 >= b2) {
                koaVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                z77 z77Var2 = (z77) arrayList.get(i4);
                koaVar.c(i3, arrayList.indexOf(z77Var2), z77Var2);
                if (zi4Var.p0.j0()) {
                    int e12 = z77Var2.e1();
                    ri4Var.a = z77.B0(z77Var2.k);
                    ri4Var.b = e12;
                    koaVar.b(i3, zi4Var.p0.f(ri4Var), true);
                } else {
                    koaVar.b(i3, false, true);
                }
            } else {
                koaVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [mi4, rm4] */
    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            koa koaVar = new koa(context);
            Paint paint = new Paint();
            koaVar.n = paint;
            koaVar.s = dgc.t0;
            koaVar.r = true;
            paint.setColor(etb.w0(null, etb.Ci, false));
            koaVar.b = new z77[6];
            koaVar.a = new goa[6];
            koaVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                koaVar.a[i2] = new goa(koaVar, context);
                koaVar.addView(koaVar.a[i2]);
                koaVar.a[i2].setVisibility(4);
                koaVar.a[i2].setTag(Integer.valueOf(i2));
                koaVar.a[i2].setOnClickListener(new is8(koaVar, (byte) 27));
                koaVar.a[i2].setOnLongClickListener(new xs(koaVar, (byte) 17));
            }
            koaVar.setDelegate(new eo3(this, (byte) 3));
            frameLayout = koaVar;
        } else if (i != 2) {
            ?? mi4Var = new mi4((byte) 1, context, this);
            mi4Var.setIsSingleCell(true);
            mi4Var.setViewType(2);
            frameLayout = mi4Var;
        } else {
            FrameLayout m85Var = new m85(context, null);
            m85Var.setBackgroundColor(etb.w0(null, etb.e7, false) & (-218103809));
            frameLayout = m85Var;
        }
        return rw6.h(frameLayout, frameLayout, -1, -2);
    }
}
