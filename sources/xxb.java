// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xxb implements q8 {
    public final int a;
    public final fc2 b;
    public final z6c c;
    public final vi9 d;
    public TL_account.TL_birthday e;
    public t3c f;
    public t3c[] g;
    public t3c[] h;
    public boolean i;
    public t3c j;
    public final RectF k = new RectF();
    public final Paint l = new Paint(1);
    public final t71 m;

    public xxb(int i, fc2 fc2Var, z6c z6cVar) {
        this.a = i;
        this.b = fc2Var;
        this.c = z6cVar;
        vi9 vi9Var = new vi9(R.raw.cake, cn.M(66.0f), cn.M(66.0f), true, null);
        this.d = vi9Var;
        vi9Var.D(false);
        this.m = new t71(fc2Var);
    }

    @Override // q8
    public final void b(Canvas canvas) {
        int M = cn.M(66.0f);
        int width = (int) getWidth();
        int i = (width - M) / 2;
        int M2 = cn.M(9.0f) + M;
        vi9 vi9Var = this.d;
        vi9Var.setBounds(i, cn.M(9.0f), i + M, M2);
        vi9Var.draw(canvas);
        t3c t3cVar = this.f;
        float f = width;
        t3cVar.c((f - t3cVar.j()) / 2.0f, cn.M(15.0f) + M, 1.0f, -1, canvas);
        int h = (int) (this.f.h() + cn.M(15.0f) + M + cn.M(17.0f));
        int i2 = 0;
        for (int i3 = 0; i3 < this.g.length; i3++) {
            i2 = (int) (Math.max(this.g[i3].j(), this.h[i3].j()) + cn.M(9.0f) + cn.M(9.0f) + i2);
        }
        int i4 = (width - i2) / 2;
        int i5 = 0;
        int i6 = i4;
        while (i5 < this.g.length) {
            float max = Math.max(this.g[i5].j(), this.h[i5].j()) + cn.M(9.0f) + cn.M(9.0f);
            float f2 = i6;
            float f3 = (max / 2.0f) + f2;
            int i7 = (int) (f2 + max);
            t3c t3cVar2 = this.g[i5];
            t3cVar2.c(f3 - (t3cVar2.j() / 2.0f), h, 0.75f, -1, canvas);
            t3c t3cVar3 = this.h[i5];
            t3cVar3.c(f3 - (t3cVar3.j() / 2.0f), cn.M(16.0f) + h, 1.0f, -1, canvas);
            i5++;
            i6 = i7;
        }
        if (this.i) {
            int M3 = cn.M(38.0f) + h;
            canvas.save();
            float j = this.j.j() + cn.M(26.0f);
            float M4 = cn.M(30.0f);
            float f4 = M3;
            RectF rectF = this.k;
            rectF.set((f - j) / 2.0f, f4, (f + j) / 2.0f, f4 + M4);
            float a = this.m.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f5 = M4 / 2.0f;
            canvas.drawRoundRect(rectF, f5, f5, this.l);
            this.j.c(cn.M(13.0f) + rectF.left, rectF.centerY(), 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    @Override // q8
    public final void c() {
        this.d.N(null);
    }

    @Override // q8
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // q8
    public final float f(int i) {
        return cn.M(4.0f);
    }

    @Override // q8
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean contains = this.k.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        int action = motionEvent.getAction();
        t71 t71Var = this.m;
        if (action == 0) {
            t71Var.c(contains);
        } else if (motionEvent.getAction() != 2) {
            if (motionEvent.getAction() == 1) {
                if (t71Var.i) {
                    el.l(this.b.getContext(), uo6.M0(2131751595, null), uo6.M0(2131751594, null), this.e, new yw9(this, (byte) 23), null, true, false, this.c).v1();
                }
                t71Var.c(false);
            } else if (motionEvent.getAction() == 3) {
                t71Var.c(false);
            }
        }
        return t71Var.i;
    }

    @Override // q8
    public final float getHeight() {
        return cn.M(140.0f) + ((int) this.f.h()) + (this.i ? cn.M(40.0f) : 0);
    }

    @Override // q8
    public final float getWidth() {
        return cn.M(174.0f);
    }

    @Override // q8
    public final void h() {
        this.d.N(this.b);
    }

    @Override // q8
    public final boolean i() {
        return true;
    }

    @Override // q8
    public final int j() {
        return cn.M(8.0f);
    }

    @Override // q8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, cn.M(16.0f), cn.M(16.0f), paint);
    }

    @Override // q8
    public final void e(Canvas canvas) {
    }
}
