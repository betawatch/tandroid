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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class w28 extends LinearLayout {
    public final ca9[] a;
    public v28 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    /* JADX WARN: Multi-variable type inference failed */
    public w28(Context context, boolean z) {
        super(context);
        List list = e21.a;
        this.a = new ca9[list.size() + 2];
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
            List list2 = e21.a;
            if (i >= list2.size() + 2) {
                return;
            }
            ca9[] ca9VarArr = this.a;
            Object[] objArr = i == 0;
            Object[] objArr2 = i == list2.size() + 1;
            ca9 ca9Var = new ca9(getContext());
            ca9Var.setPadding(am.M(objArr != false ? 0.0f : 8.0f), am.M(8.0f), am.M(objArr2 != false ? 0.0f : 8.0f), am.M(8.0f));
            ca9Var.setLayoutParams(b1f.l(1.0f, 0, 40));
            ca9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ca9VarArr[i2] = ca9Var;
            if (i == 0) {
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: u28
                    public final /* synthetic */ w28 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        w28 w28Var = this.b;
                        switch (b3) {
                            case 0:
                                w28Var.b.a();
                                break;
                            default:
                                w28Var.b.z();
                                break;
                        }
                    }
                });
            } else if (i > 0 && i <= list2.size()) {
                e21 e21Var = (e21) list2.get(i - 1);
                if (z || !(e21Var instanceof y11)) {
                    this.a[i2].f(e21Var.d(), 28, 28, null);
                    this.a[i2].setOnClickListener(new te((Object) this, i2, (Object) e21Var, (byte) 11));
                } else {
                    i++;
                }
            } else if (i == list2.size() + 1) {
                this.a[i2].setImageResource(R.drawable.msg_add);
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: u28
                    public final /* synthetic */ w28 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        w28 w28Var = this.b;
                        switch (b3) {
                            case 0:
                                w28Var.b.a();
                                break;
                            default:
                                w28Var.b.z();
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
            ca9[] ca9VarArr = this.a;
            if (i < ca9VarArr.length) {
                if (this.r == null || this.h != i) {
                    ca9 ca9Var = ca9VarArr[i];
                    if (ca9Var != null) {
                        Drawable drawable = ca9Var.getDrawable();
                        if (drawable instanceof z99) {
                            z99 z99Var = (z99) drawable;
                            z99Var.I(0);
                            z99Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            am.O3(ca9VarArr[this.d + 1], R.drawable.msg_add);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(r63.f);
                        this.r.addUpdateListener(new ue6(this, (byte) 8));
                        this.r.addListener(new ax4((Object) this, (byte) 29));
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
                            post(new fd(childAt, (byte) 3));
                            return true;
                        }
                    } else if (this.f != i) {
                        a(i);
                        post(new fd(childAt, (byte) 3));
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
        ca9[] ca9VarArr = this.a;
        ca9 ca9Var = ca9VarArr[i];
        int i2 = this.h;
        ca9 ca9Var2 = i2 != -1 ? ca9VarArr[i2] : null;
        float f = 0.0f;
        float f2 = ca9Var2 != null ? this.n : 0.0f;
        float f3 = 1.0f;
        if (f2 > 0.25f && f2 < 0.75f) {
            f3 = (f2 <= 0.25f || f2 >= 0.5f) ? ah4.x(0.75f, f2, 0.25f, 1.0f) : (0.5f - f2) / 0.25f;
        }
        float M = (am.M(3.0f) * f3) + (Math.min((ca9Var.getWidth() - ca9Var.getPaddingLeft()) - ca9Var.getPaddingRight(), (ca9Var.getHeight() - ca9Var.getPaddingTop()) - ca9Var.getPaddingBottom()) / 2.0f) + am.M(3.0f);
        float width = (ca9Var.getWidth() / 2.0f) + ca9Var.getX();
        int i3 = this.f;
        int i4 = this.d;
        float M2 = (i3 == i4 + 1 ? am.M(4.0f) : 0.0f) + width;
        float width2 = ca9Var2 != null ? (ca9Var2.getWidth() / 2.0f) + ca9Var2.getX() : 0.0f;
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f = am.M(4.0f);
        }
        canvas.drawCircle(am.U1(M2, width2 + f, f2), (ca9Var.getHeight() / 2.0f) + ca9Var.getY(), M, this.c);
    }

    public void setDelegate(v28 v28Var) {
        this.b = v28Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            am.O3(this.a[this.d + 1], R.drawable.msg_add);
        }
        invalidate();
    }
}
