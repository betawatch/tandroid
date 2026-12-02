// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class yz7 extends LinearLayout {
    public final w69[] a;
    public xz7 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    /* JADX WARN: Multi-variable type inference failed */
    public yz7(Context context, boolean z) {
        super(context);
        List list = h11.a;
        this.a = new w69[list.size() + 2];
        final byte b = 1;
        Paint paint = new Paint(1);
        this.c = paint;
        this.f = 1;
        this.h = -1;
        this.n = 0.0f;
        final byte b2 = 0;
        setOrientation(0);
        setGravity(16);
        setWillNotDraw(false);
        setClipToPadding(false);
        paint.setColor(822083583);
        this.d = list.size() - (!z ? 1 : 0);
        int i = 0;
        int i2 = 0;
        while (true) {
            List list2 = h11.a;
            if (i >= list2.size() + 2) {
                return;
            }
            w69[] w69VarArr = this.a;
            Object[] objArr = i == 0;
            Object[] objArr2 = i == list2.size() + 1;
            w69 w69Var = new w69(getContext());
            w69Var.setPadding(gl.M(objArr != false ? 0.0f : 8.0f), gl.M(8.0f), gl.M(objArr2 != false ? 0.0f : 8.0f), gl.M(8.0f));
            w69Var.setLayoutParams(vxe.l(1.0f, 0, 40));
            w69Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            w69VarArr[i2] = w69Var;
            if (i == 0) {
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: wz7
                    public final /* synthetic */ yz7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        yz7 yz7Var = this.b;
                        switch (b3) {
                            case 0:
                                yz7Var.b.a();
                                break;
                            default:
                                yz7Var.b.z();
                                break;
                        }
                    }
                });
            } else if (i > 0 && i <= list2.size()) {
                h11 h11Var = (h11) list2.get(i - 1);
                if (z || !(h11Var instanceof b11)) {
                    this.a[i2].f(h11Var.d(), 28, 28, null);
                    this.a[i2].setOnClickListener(new zd((Object) this, i2, (Object) h11Var, (byte) 11));
                } else {
                    i++;
                }
            } else if (i == list2.size() + 1) {
                this.a[i2].setImageResource(R.drawable.msg_add);
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: wz7
                    public final /* synthetic */ yz7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        yz7 yz7Var = this.b;
                        switch (b3) {
                            case 0:
                                yz7Var.b.a();
                                break;
                            default:
                                yz7Var.b.z();
                                break;
                        }
                    }
                });
            }
            addView(this.a[i2]);
            i2++;
            i++;
        }
    }

    public final void a(int i) {
        if (i >= 0) {
            w69[] w69VarArr = this.a;
            if (i < w69VarArr.length) {
                if (this.r == null || this.h != i) {
                    w69 w69Var = w69VarArr[i];
                    if (w69Var != null) {
                        Drawable drawable = w69Var.getDrawable();
                        if (drawable instanceof t69) {
                            t69 t69Var = (t69) drawable;
                            t69Var.H(0);
                            t69Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            gl.M3(w69VarArr[this.d + 1], R.drawable.msg_add);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(q53.f);
                        this.r.addUpdateListener(new ws7(this, (byte) 2));
                        this.r.addListener(new fd5((Object) this, (byte) 23));
                        this.r.start();
                    }
                }
            }
        }
    }

    public final void b(int i) {
        a(i);
        this.b.w().i(i - 1, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2 || motionEvent.getAction() == 1) {
            float x = motionEvent.getX();
            motionEvent.getY();
            for (int i = 1; i < getChildCount() - 1; i++) {
                View childAt = getChildAt(i);
                if (x >= childAt.getLeft() && x <= childAt.getRight()) {
                    if (this.r != null) {
                        if (this.h != i) {
                            a(i);
                            post(new uc(childAt, (byte) 3));
                            return true;
                        }
                    } else if (this.f != i) {
                        a(i);
                        post(new uc(childAt, (byte) 3));
                        return true;
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.f;
        w69[] w69VarArr = this.a;
        w69 w69Var = w69VarArr[i];
        int i2 = this.h;
        w69 w69Var2 = i2 != -1 ? w69VarArr[i2] : null;
        float f = 0.0f;
        float f2 = w69Var2 != null ? this.n : 0.0f;
        float f3 = 1.0f;
        if (f2 > 0.25f && f2 < 0.75f) {
            f3 = (f2 <= 0.25f || f2 >= 0.5f) ? nf4.y(0.75f, f2, 0.25f, 1.0f) : (0.5f - f2) / 0.25f;
        }
        float M = (gl.M(3.0f) * f3) + (Math.min((w69Var.getWidth() - w69Var.getPaddingLeft()) - w69Var.getPaddingRight(), (w69Var.getHeight() - w69Var.getPaddingTop()) - w69Var.getPaddingBottom()) / 2.0f) + gl.M(3.0f);
        float width = (w69Var.getWidth() / 2.0f) + w69Var.getX();
        int i3 = this.f;
        int i4 = this.d;
        float M2 = (i3 == i4 + 1 ? gl.M(4.0f) : 0.0f) + width;
        float width2 = w69Var2 != null ? (w69Var2.getWidth() / 2.0f) + w69Var2.getX() : 0.0f;
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f = gl.M(4.0f);
        }
        canvas.drawCircle(gl.S1(M2, width2 + f, f2), (w69Var.getHeight() / 2.0f) + w69Var.getY(), M, this.c);
    }

    public void setDelegate(xz7 xz7Var) {
        this.b = xz7Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            gl.M3(this.a[this.d + 1], R.drawable.msg_add);
        }
        invalidate();
    }
}
