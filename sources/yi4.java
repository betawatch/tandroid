// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yi4 extends sb9 {
    public final Context c;
    public final /* synthetic */ aj4 d;

    public yi4(aj4 aj4Var, Context context) {
        this.d = aj4Var;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    @Override // bc9
    public final int b() {
        aj4 aj4Var = this.d;
        if (aj4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / aj4Var.s)) + (!aj4Var.O ? 1 : 0);
    }

    @Override // bc9
    public final int d(int i) {
        aj4 aj4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) aj4Var.f.size()) / ((float) aj4Var.s)))) ? 0 : 1;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        aj4 aj4Var = this.d;
        si4 si4Var = aj4Var.T;
        ArrayList arrayList = aj4Var.f;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / aj4Var.s);
                    byte b = aj4Var.s;
                    ((sm4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            tg3 tg3Var = (tg3) view;
            tg3Var.t2 = i != b() - 1;
            a87 a87Var = (a87) arrayList.get(i);
            boolean z = tg3Var.getMessage() != null && tg3Var.getMessage().e1() == a87Var.e1();
            tg3Var.P = aj4Var.q0;
            tg3Var.e0(a87.B0(a87Var.k), a87Var, a87Var.k.date, false, false);
            if (!aj4Var.p0.j0()) {
                tg3Var.d0(false, z);
                return;
            }
            int e1 = a87Var.e1();
            si4Var.a = a87.B0(a87Var.k);
            si4Var.b = e1;
            tg3Var.d0(aj4Var.p0.f(si4Var), z);
            return;
        }
        joa joaVar = (joa) view;
        joaVar.setItemsCount(aj4Var.s);
        joaVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = aj4Var.s;
            if (i3 >= b2) {
                joaVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                a87 a87Var2 = (a87) arrayList.get(i4);
                joaVar.c(i3, arrayList.indexOf(a87Var2), a87Var2);
                if (aj4Var.p0.j0()) {
                    int e12 = a87Var2.e1();
                    si4Var.a = a87.B0(a87Var2.k);
                    si4Var.b = e12;
                    joaVar.b(i3, aj4Var.p0.f(si4Var), true);
                } else {
                    joaVar.b(i3, false, true);
                }
            } else {
                joaVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [ni4, sm4] */
    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            joa joaVar = new joa(context);
            Paint paint = new Paint();
            joaVar.n = paint;
            joaVar.s = bgc.t0;
            joaVar.r = true;
            paint.setColor(ctb.w0(null, ctb.Ci, false));
            joaVar.b = new a87[6];
            joaVar.a = new foa[6];
            joaVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                joaVar.a[i2] = new foa(joaVar, context);
                joaVar.addView(joaVar.a[i2]);
                joaVar.a[i2].setVisibility(4);
                joaVar.a[i2].setTag(Integer.valueOf(i2));
                joaVar.a[i2].setOnClickListener(new gs8(joaVar, (byte) 27));
                joaVar.a[i2].setOnLongClickListener(new xs(joaVar, (byte) 17));
            }
            joaVar.setDelegate(new fo3(this, (byte) 3));
            frameLayout = joaVar;
        } else if (i != 2) {
            ?? ni4Var = new ni4((byte) 1, context, this);
            ni4Var.setIsSingleCell(true);
            ni4Var.setViewType(2);
            frameLayout = ni4Var;
        } else {
            FrameLayout n85Var = new n85(context, null);
            n85Var.setBackgroundColor(ctb.w0(null, ctb.e7, false) & (-218103809));
            frameLayout = n85Var;
        }
        return sw6.h(frameLayout, frameLayout, -1, -2);
    }
}
