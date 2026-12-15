// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class vz3 extends sz3 {
    public oc9 i;
    public oc9 j;
    public int k;
    public final gn l;
    public Timer m;
    public final ujb n;
    public final ArrayList o;
    public final /* synthetic */ wz3 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz3(wz3 wz3Var) {
        super(wz3Var);
        ArrayList arrayList;
        this.p = wz3Var;
        this.i = new oc9(wz3Var);
        this.j = new oc9(wz3Var);
        this.l = new gn(wz3Var);
        this.n = new ujb(wz3Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = bm.M(44.0f);
        this.c = bm.M(36.0f);
        yz3 yz3Var = wz3Var.f;
        int i = yz3.y1;
        ArrayList arrayList2 = my6.d0(yz3Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(ud9.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new v23((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((ud9) this.o.get(this.k));
        }
        this.l.e(true, 1.0f);
    }

    @Override // sz3
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - bm.M(4.0f);
        float f3 = (int) f;
        float f4 = (int) M;
        float f5 = this.b;
        float f6 = (int) (f + f5);
        float f7 = (int) (M + f5);
        RectF rectF = this.f;
        rectF.set(f3, f4, f6, f7);
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int i3 = (int) rectF.right;
        int i4 = (int) rectF.bottom;
        ujb ujbVar = this.n;
        ujbVar.setBounds(i, i2, i3, i4);
        ujbVar.draw(canvas);
        float M2 = bm.M(30.0f);
        Rect rect = bm.Q;
        float f8 = M2 / 2.0f;
        rect.set((int) (rectF.centerX() - f8), (int) (rectF.centerY() - f8), (int) (rectF.centerX() + f8), (int) (rectF.centerY() + f8));
        float e = this.l.e(false, 1.0f);
        this.j.c(rect);
        this.i.c(rect);
        if (e == 1.0f) {
            this.i.a(canvas);
        } else {
            canvas.save();
            float f9 = 1.0f - e;
            canvas.scale(f9, f9, rectF.centerX(), rectF.top);
            oc9 oc9Var = this.j;
            oc9Var.h = f9;
            oc9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e, e, rectF.centerX(), rectF.bottom);
            oc9 oc9Var2 = this.i;
            oc9Var2.h = e;
            oc9Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // sz3
    public final void b(boolean z) {
        this.i.b(z);
        this.j.b(z);
        Timer timer = this.m;
        if (timer != null) {
            timer.cancel();
            this.m = null;
        }
        if (z) {
            Timer timer2 = new Timer();
            this.m = timer2;
            timer2.schedule(new uz3(this, (byte) 0), 2000L, 2000L);
        }
    }
}
