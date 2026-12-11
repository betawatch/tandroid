// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.CheckBox;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class y3d extends FrameLayout implements bwb {
    public int a;
    public boolean b;
    public final x3d[] c;
    public byte d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Drawable w;

    public y3d(Context context, int i) {
        super(context);
        this.b = true;
        this.d = (byte) 3;
        this.c = new x3d[i];
        final int i2 = 0;
        while (true) {
            x3d[] x3dVarArr = this.c;
            if (i2 >= x3dVarArr.length) {
                Paint paint = new Paint();
                this.n = paint;
                paint.setColor(855638016);
                this.r = new Paint(1);
                this.w = j10.e(context, R.drawable.background_selected);
                Paint paint2 = new Paint();
                this.s = paint2;
                paint2.setColor(jwb.x0(null, jwb.Ai, false));
                return;
            }
            final x3d x3dVar = new x3d(this, context);
            x3dVarArr[i2] = x3dVar;
            x3dVar.setClipToOutline(true);
            addView(x3dVar);
            x3dVar.setOnClickListener(new te((Object) this, (Object) x3dVar, i2, (byte) 22));
            x3dVar.setOnLongClickListener(new View.OnLongClickListener() { // from class: w3d
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    int i3 = i2;
                    return y3d.this.b(x3dVar.h, i3);
                }
            });
            i2++;
        }
    }

    public abstract void a(int i, Object obj);

    public boolean b(Object obj, int i) {
        return false;
    }

    public final void c(int i, boolean z, boolean z2) {
        x3d x3dVar = this.c[i];
        uc0 uc0Var = x3dVar.a;
        CheckBox checkBox = x3dVar.c;
        if (checkBox.getVisibility() != 0) {
            checkBox.setVisibility(0);
        }
        checkBox.b(z, z2);
        AnimatorSet animatorSet = x3dVar.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            x3dVar.f = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            x3dVar.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(uc0Var, "scaleX", z ? 0.8875f : 1.0f), ObjectAnimator.ofFloat(uc0Var, "scaleY", z ? 0.8875f : 1.0f));
            x3dVar.f.setDuration(200L);
            x3dVar.f.addListener(new z8a((byte) 15, x3dVar, z));
            x3dVar.f.start();
        } else {
            uc0Var.setScaleX(z ? 0.8875f : 1.0f);
            uc0Var.setScaleY(z ? 0.8875f : 1.0f);
        }
        x3dVar.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(int i, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        this.d = i;
        this.e = z;
        this.f = z2;
        int i2 = 0;
        while (true) {
            x3d[] x3dVarArr = this.c;
            if (i2 >= x3dVarArr.length) {
                return;
            }
            fqc fqcVar = null;
            if ((z || z2) && (i2 == 0 || i2 == i - 1)) {
                x3d x3dVar = x3dVarArr[i2];
                int M = am.M(16.0f);
                boolean z5 = i2 == 0;
                boolean z6 = i2 == i + (-1);
                rj rjVar = gqc.a;
                if ((z5 || z6) && (z || z2)) {
                    z3 = z;
                    z4 = z2;
                    fqcVar = new fqc(M, z5, z3, z6, z4);
                } else {
                    z3 = z;
                    z4 = z2;
                }
                x3dVar.setOutlineProvider(fqcVar);
            } else {
                x3dVarArr[i2].setOutlineProvider(null);
                z3 = z;
                z4 = z2;
            }
            x3dVarArr[i2].setVisibility(i2 < i ? 0 : 8);
            x3dVarArr[i2].clearAnimation();
            i2++;
            z = z3;
            z2 = z4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Object obj, int i, int i2, Object obj2) {
        this.h = i;
        x3d[] x3dVarArr = this.c;
        if (obj == null) {
            x3dVarArr[i2].setVisibility(8);
            x3dVarArr[i2].clearAnimation();
        } else {
            x3dVarArr[i2].setVisibility(0);
            x3dVarArr[i2].a(obj, obj2);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        for (int i = 0; i < this.d; i++) {
            this.c[i].invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.d == 1) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int M = am.M(12.0f);
        int M2 = this.e ? am.M(12.0f) : 0;
        for (int i5 = 0; i5 < this.d; i5++) {
            x3d[] x3dVarArr = this.c;
            int measuredWidth = x3dVarArr[i5].getMeasuredWidth();
            x3d x3dVar = x3dVarArr[i5];
            x3dVar.layout(M, M2, M + measuredWidth, x3dVar.getMeasuredHeight() + M2);
            M = gp9.w(3.0f, measuredWidth, M);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        if (this.d == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.a, TLObject.FLAG_30), zr8.B(3.0f, this.a, TLObject.FLAG_30));
            setPadding(0, 0, 0, am.M(3.0f));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int M = size - am.M(kq1.j(this.d, 1, 3, 24));
        int i4 = M / this.d;
        boolean z = this.h;
        int M2 = (z == 0 || z == 2 || z == 3) ? am.M(180.0f) : i4;
        setMeasuredDimension(size, am.M(this.f ? 12.0f : 3.0f) + (this.e ? am.M(12.0f) : 0) + M2);
        while (true) {
            byte b = this.d;
            if (i3 >= b) {
                return;
            }
            this.c[i3].measure(View.MeasureSpec.makeMeasureSpec(i3 == b + (-1) ? M : i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30));
            M -= i4;
            i3++;
        }
    }

    public void setSize(int i) {
        if (this.a != i) {
            this.a = i;
            requestLayout();
        }
    }

    @Override // bwb
    public final void updateColors() {
        try {
            this.s.setColor(jwb.x0(null, jwb.Ai, false));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
