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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class yac extends pjc {
    public final jp3 o3;
    public final gn p3;
    public final gn q3;
    public final RectF r3;
    public final Paint s3;
    public final gn t3;
    public Drawable u3;
    public int v3;
    public final Paint w3;
    public final /* synthetic */ kbc x3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yac(kbc kbcVar, Activity activity, int i, xac xacVar, rac racVar, rac racVar2, rxb rxbVar) {
        super(activity, i, 0, false, xacVar, racVar, racVar2, rxbVar);
        this.x3 = kbcVar;
        this.o3 = new jp3((byte) 8);
        f73 f73Var = f73.h;
        this.p3 = new gn(320L, this, f73Var);
        this.q3 = new gn(320L, this, f73Var);
        this.r3 = new RectF();
        this.s3 = new Paint(1);
        this.t3 = new gn(420L, this, f73Var);
        this.w3 = new Paint(1);
    }

    @Override // ag9
    public final Integer c1(int i) {
        return 0;
    }

    @Override // pjc, ag9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        int i;
        boolean z;
        float d = this.p3.d(canScrollHorizontally(-1));
        float d2 = this.q3.d(canScrollHorizontally(1));
        int i2 = (d > 0.0f ? 1 : (d == 0.0f ? 0 : -1));
        boolean z2 = i2 > 0 || d2 > 0.0f;
        if (z2) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ov7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        float width = getWidth();
        float f4 = 0.0f;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof fbc) {
                fbc fbcVar = (fbc) childAt;
                if (fbcVar.s) {
                    if (width > fbcVar.getX()) {
                        width = fbcVar.getX();
                        RecyclerView.T(fbcVar);
                    }
                    if (f4 < fbcVar.getX() + fbcVar.getWidth()) {
                        f4 = fbcVar.getX() + fbcVar.getWidth();
                        RecyclerView.T(fbcVar);
                    }
                }
            }
        }
        rxb rxbVar = this.o2;
        if (f4 > width) {
            int p1 = vxb.p1(0.06f, vxb.u0(vxb.A6, rxbVar));
            Paint paint = this.w3;
            paint.setColor(p1);
            RectF rectF = bm.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + bm.M(1.0f), (getHeight() - bm.M(28.0f)) / 2.0f, f4 - bm.M(1.0f), (bm.M(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, bm.M(14.0f), bm.M(14.0f), paint);
            if (this.u3 == null) {
                this.u3 = getContext().getResources().getDrawable(R.drawable.msg_limit_pin).mutate();
            }
            int u0 = vxb.u0(vxb.V8, rxbVar);
            if (this.v3 != u0) {
                Drawable drawable = this.u3;
                this.v3 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            this.u3.setBounds((int) (bm.M(-17.0f) + f4), (int) (rectF.top + bm.M(10.0f)), (int) (f4 + bm.M(-7.0f)), (int) (rectF.top + bm.M(20.0f)));
            this.u3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        kbc kbcVar = this.x3;
        long j = kbcVar.L;
        long j2 = kbcVar.f0;
        gn gnVar = this.t3;
        if (j != j2) {
            kbcVar.M = j;
            gnVar.e(true, 0.0f);
        }
        kbcVar.L = kbcVar.f0;
        fbc fbcVar2 = null;
        fbc fbcVar3 = null;
        int i4 = 0;
        while (i4 < getChildCount()) {
            View childAt2 = getChildAt(i4);
            if (childAt2 instanceof fbc) {
                fbc fbcVar4 = (fbc) childAt2;
                if (!fbcVar4.y) {
                    i = i2;
                    if (fbcVar4.getTopicId() == kbcVar.f0) {
                        fbcVar2 = fbcVar4;
                    }
                    z = z2;
                    if (fbcVar4.getTopicId() == kbcVar.M) {
                        fbcVar3 = fbcVar4;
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
        if (fbcVar2 != null) {
            float x = fbcVar2.getX() + bm.M(f);
            float y = fbcVar2.getY() + bm.M(4.0f);
            float x2 = (fbcVar2.getX() + fbcVar2.getWidth()) - bm.M(f);
            float y2 = (fbcVar2.getY() + getHeight()) - bm.M(4.0f);
            RectF rectF2 = this.r3;
            rectF2.set(x, y, x2, y2);
            if (fbcVar3 != null) {
                RectF rectF3 = bm.P;
                rectF3.set(fbcVar3.getX() + bm.M(f), fbcVar3.getY() + bm.M(4.0f), (fbcVar3.getX() + fbcVar3.getWidth()) - bm.M(f), (fbcVar3.getY() + getHeight()) - bm.M(4.0f));
                bm.Y1(gnVar.e(false, f), rectF3, rectF2, rectF2);
            }
            int o = hp2.o(vxb.u0(vxb.xi, rxbVar), 31);
            Paint paint2 = this.s3;
            paint2.setColor(o);
            canvas2.drawRoundRect(rectF2, bm.M(f2), bm.M(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            jp3 jp3Var = this.o3;
            if (i5 > 0) {
                RectF rectF4 = bm.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, bm.M(12.0f), getHeight());
                jp3Var.q(canvas2, rectF4, 0, d);
            } else {
                f3 = 0.0f;
            }
            if (d2 > f3) {
                RectF rectF5 = bm.P;
                rectF5.set(getWidth() - bm.M(12.0f), f3, getWidth(), getHeight());
                jp3Var.q(canvas2, rectF5, 2, d2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}
