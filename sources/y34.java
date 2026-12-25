// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class y34 extends v34 {
    public kk9 i;
    public kk9 j;
    public int k;
    public final io l;
    public Timer m;
    public final btb n;
    public final ArrayList o;
    public final /* synthetic */ z34 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y34(z34 z34Var) {
        super(z34Var);
        ArrayList arrayList;
        this.p = z34Var;
        this.i = new kk9(z34Var);
        this.j = new kk9(z34Var);
        this.l = new io(z34Var);
        this.n = new btb(z34Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = cn.M(44.0f);
        this.c = cn.M(36.0f);
        b44 b44Var = z34Var.f;
        int i = b44.B1;
        ArrayList arrayList2 = i57.e0(b44Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(pl9.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new b53((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((pl9) this.o.get(this.k));
        }
        this.l.f(true, 1.0f);
    }

    @Override // v34
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - cn.M(4.0f);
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
        btb btbVar = this.n;
        btbVar.setBounds(i, i2, i3, i4);
        btbVar.draw(canvas);
        float M2 = cn.M(30.0f);
        Rect rect = cn.Q;
        float f8 = M2 / 2.0f;
        rect.set((int) (rectF.centerX() - f8), (int) (rectF.centerY() - f8), (int) (rectF.centerX() + f8), (int) (rectF.centerY() + f8));
        float f9 = this.l.f(false, 1.0f);
        this.j.c(rect);
        this.i.c(rect);
        if (f9 == 1.0f) {
            this.i.a(canvas);
        } else {
            canvas.save();
            float f10 = 1.0f - f9;
            canvas.scale(f10, f10, rectF.centerX(), rectF.top);
            kk9 kk9Var = this.j;
            kk9Var.h = f10;
            kk9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f9, f9, rectF.centerX(), rectF.bottom);
            kk9 kk9Var2 = this.i;
            kk9Var2.h = f9;
            kk9Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // v34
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
            timer2.schedule(new x34(this, (byte) 0), 2000L, 2000L);
        }
    }
}
