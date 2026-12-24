// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vp4 extends to9 {
    public final Context c;
    public final /* synthetic */ xp4 d;

    public vp4(xp4 xp4Var, Context context) {
        this.d = xp4Var;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    @Override // zo9
    public final int b() {
        xp4 xp4Var = this.d;
        if (xp4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / xp4Var.s)) + (!xp4Var.R ? 1 : 0);
    }

    @Override // zo9
    public final int d(int i) {
        xp4 xp4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) xp4Var.f.size()) / ((float) xp4Var.s)))) ? 0 : 1;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        xp4 xp4Var = this.d;
        op4 op4Var = xp4Var.W;
        ArrayList arrayList = xp4Var.f;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / xp4Var.s);
                    byte b = xp4Var.s;
                    ((pt4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            cm3 cm3Var = (cm3) view;
            cm3Var.v2 = i != b() - 1;
            fi7 fi7Var = (fi7) arrayList.get(i);
            boolean z = cm3Var.getMessage() != null && cm3Var.getMessage().i1() == fi7Var.i1();
            cm3Var.R = xp4Var.t0;
            cm3Var.b0(fi7.E0(fi7Var.k), fi7Var, fi7Var.k.date, false, false);
            if (!xp4Var.s0.r()) {
                cm3Var.a0(false, z);
                return;
            }
            int i1 = fi7Var.i1();
            op4Var.a = fi7.E0(fi7Var.k);
            op4Var.b = i1;
            cm3Var.a0(xp4Var.s0.b(op4Var), z);
            return;
        }
        e2b e2bVar = (e2b) view;
        e2bVar.setItemsCount(xp4Var.s);
        e2bVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = xp4Var.s;
            if (i3 >= b2) {
                e2bVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                fi7 fi7Var2 = (fi7) arrayList.get(i4);
                e2bVar.c(i3, arrayList.indexOf(fi7Var2), fi7Var2);
                if (xp4Var.s0.r()) {
                    int i12 = fi7Var2.i1();
                    op4Var.a = fi7.E0(fi7Var2.k);
                    op4Var.b = i12;
                    e2bVar.b(i3, xp4Var.s0.b(op4Var), true);
                } else {
                    e2bVar.b(i3, false, true);
                }
            } else {
                e2bVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v7, types: [jp4, pt4] */
    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            e2b e2bVar = new e2b(context);
            Paint paint = new Paint();
            e2bVar.n = paint;
            e2bVar.s = hwc.w0;
            e2bVar.r = true;
            paint.setColor(l8c.v0(null, l8c.ui, false));
            e2bVar.b = new fi7[6];
            e2bVar.a = new b2b[6];
            e2bVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                e2bVar.a[i2] = new b2b(e2bVar, context);
                e2bVar.addView(e2bVar.a[i2]);
                e2bVar.a[i2].setVisibility(4);
                e2bVar.a[i2].setTag(Integer.valueOf(i2));
                e2bVar.a[i2].setOnClickListener(new rxa(e2bVar, (byte) 3));
                e2bVar.a[i2].setOnLongClickListener(new av(e2bVar, (byte) 18));
            }
            e2bVar.setDelegate(new up4(this, (byte) 0));
            frameLayout = e2bVar;
        } else if (i != 2) {
            ?? jp4Var = new jp4((byte) 1, context, this);
            jp4Var.setIsSingleCell(true);
            jp4Var.setViewType(2);
            frameLayout = jp4Var;
        } else {
            FrameLayout vh5Var = new vh5(context, null);
            vh5Var.setBackgroundColor(l8c.v0(null, l8c.Y6, false) & (-218103809));
            frameLayout = vh5Var;
        }
        return yz6.g(frameLayout, frameLayout, -1, -2);
    }
}
