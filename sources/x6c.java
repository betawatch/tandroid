// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class x6c extends qfc {
    public final no3 n3;
    public final tm o3;
    public final tm p3;
    public final RectF q3;
    public final Paint r3;
    public final tm s3;
    public Drawable t3;
    public int u3;
    public final Paint v3;
    public final /* synthetic */ j7c w3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6c(j7c j7cVar, Activity activity, int i, w6c w6cVar, r6c r6cVar, r6c r6cVar2, stb stbVar) {
        super(activity, i, 0, false, w6cVar, r6cVar, r6cVar2, stbVar);
        this.w3 = j7cVar;
        this.n3 = new no3((byte) 8);
        j63 j63Var = j63.h;
        this.o3 = new tm(320L, this, j63Var);
        this.p3 = new tm(320L, this, j63Var);
        this.q3 = new RectF();
        this.r3 = new Paint(1);
        this.s3 = new tm(420L, this, j63Var);
        this.v3 = new Paint(1);
    }

    @Override // mc9
    public final Integer a1(int i) {
        return 0;
    }

    @Override // qfc, mc9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        int i;
        boolean z;
        float d = this.o3.d(canScrollHorizontally(-1));
        float d2 = this.p3.d(canScrollHorizontally(1));
        int i2 = (d > 0.0f ? 1 : (d == 0.0f ? 0 : -1));
        boolean z2 = i2 > 0 || d2 > 0.0f;
        if (z2) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), es7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        float width = getWidth();
        float f4 = 0.0f;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof e7c) {
                e7c e7cVar = (e7c) childAt;
                if (e7cVar.s) {
                    if (width > e7cVar.getX()) {
                        width = e7cVar.getX();
                        RecyclerView.S(e7cVar);
                    }
                    if (f4 < e7cVar.getX() + e7cVar.getWidth()) {
                        f4 = e7cVar.getX() + e7cVar.getWidth();
                        RecyclerView.S(e7cVar);
                    }
                }
            }
        }
        stb stbVar = this.o2;
        if (f4 > width) {
            int p1 = xtb.p1(0.06f, xtb.v0(xtb.G6, stbVar));
            Paint paint = this.v3;
            paint.setColor(p1);
            RectF rectF = ol.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + ol.M(1.0f), (getHeight() - ol.M(28.0f)) / 2.0f, f4 - ol.M(1.0f), (ol.M(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, ol.M(14.0f), ol.M(14.0f), paint);
            if (this.t3 == null) {
                this.t3 = getContext().getResources().getDrawable(R.drawable.msg_limit_pin).mutate();
            }
            int v0 = xtb.v0(xtb.b9, stbVar);
            if (this.u3 != v0) {
                Drawable drawable = this.t3;
                this.u3 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            this.t3.setBounds((int) (ol.M(-17.0f) + f4), (int) (rectF.top + ol.M(10.0f)), (int) (f4 + ol.M(-7.0f)), (int) (rectF.top + ol.M(20.0f)));
            this.t3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        j7c j7cVar = this.w3;
        long j = j7cVar.L;
        long j2 = j7cVar.f0;
        tm tmVar = this.s3;
        if (j != j2) {
            j7cVar.M = j;
            tmVar.e(true, 0.0f);
        }
        j7cVar.L = j7cVar.f0;
        e7c e7cVar2 = null;
        e7c e7cVar3 = null;
        int i4 = 0;
        while (i4 < getChildCount()) {
            View childAt2 = getChildAt(i4);
            if (childAt2 instanceof e7c) {
                e7c e7cVar4 = (e7c) childAt2;
                if (!e7cVar4.y) {
                    i = i2;
                    if (e7cVar4.getTopicId() == j7cVar.f0) {
                        e7cVar2 = e7cVar4;
                    }
                    z = z2;
                    if (e7cVar4.getTopicId() == j7cVar.M) {
                        e7cVar3 = e7cVar4;
                    }
                    i4++;
                    i2 = i;
                    z2 = z;
                }
            }
            i = i2;
            z = z2;
            i4++;
            i2 = i;
            z2 = z;
        }
        int i5 = i2;
        boolean z3 = z2;
        if (e7cVar2 != null) {
            float x = e7cVar2.getX() + ol.M(f);
            float y = e7cVar2.getY() + ol.M(4.0f);
            float x2 = (e7cVar2.getX() + e7cVar2.getWidth()) - ol.M(f);
            float y2 = (e7cVar2.getY() + getHeight()) - ol.M(4.0f);
            RectF rectF2 = this.q3;
            rectF2.set(x, y, x2, y2);
            if (e7cVar3 != null) {
                RectF rectF3 = ol.P;
                rectF3.set(e7cVar3.getX() + ol.M(f), e7cVar3.getY() + ol.M(4.0f), (e7cVar3.getX() + e7cVar3.getWidth()) - ol.M(f), (e7cVar3.getY() + getHeight()) - ol.M(4.0f));
                ol.W1(tmVar.e(false, f), rectF3, rectF2, rectF2);
            }
            int o = lo2.o(xtb.v0(xtb.Fi, stbVar), 31);
            Paint paint2 = this.r3;
            paint2.setColor(o);
            canvas2.drawRoundRect(rectF2, ol.M(f2), ol.M(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            no3 no3Var = this.n3;
            if (i5 > 0) {
                RectF rectF4 = ol.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, ol.M(12.0f), getHeight());
                no3Var.r(canvas2, rectF4, 0, d);
            } else {
                f3 = 0.0f;
            }
            if (d2 > f3) {
                RectF rectF5 = ol.P;
                rectF5.set(getWidth() - ol.M(12.0f), f3, getWidth(), getHeight());
                no3Var.r(canvas2, rectF5, 2, d2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}
