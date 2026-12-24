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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class v58 extends LinearLayout {
    public final fd9[] a;
    public u58 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    /* JADX WARN: Multi-variable type inference failed */
    public v58(Context context, boolean z) {
        super(context);
        List list = b21.a;
        this.a = new fd9[list.size() + 2];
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
            List list2 = b21.a;
            if (i >= list2.size() + 2) {
                return;
            }
            fd9[] fd9VarArr = this.a;
            Object[] objArr = i == 0;
            Object[] objArr2 = i == list2.size() + 1;
            fd9 fd9Var = new fd9(getContext());
            fd9Var.setPadding(bm.M(objArr != false ? 0.0f : 8.0f), bm.M(8.0f), bm.M(objArr2 != false ? 0.0f : 8.0f), bm.M(8.0f));
            fd9Var.setLayoutParams(n6f.l(1.0f, 0, 40));
            fd9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            fd9VarArr[i2] = fd9Var;
            if (i == 0) {
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: s58
                    public final /* synthetic */ v58 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        v58 v58Var = this.b;
                        switch (b3) {
                            case 0:
                                v58Var.b.a();
                                break;
                            default:
                                v58Var.b.z();
                                break;
                        }
                    }
                });
            } else if (i > 0 && i <= list2.size()) {
                b21 b21Var = (b21) list2.get(i - 1);
                if (z || !(b21Var instanceof v11)) {
                    this.a[i2].f(b21Var.d(), 28, 28, null);
                    this.a[i2].setOnClickListener(new ue((Object) this, i2, (Object) b21Var, (byte) 11));
                } else {
                    i++;
                }
            } else if (i == list2.size() + 1) {
                this.a[i2].setImageResource(R.drawable.msg_add);
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: s58
                    public final /* synthetic */ v58 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        v58 v58Var = this.b;
                        switch (b3) {
                            case 0:
                                v58Var.b.a();
                                break;
                            default:
                                v58Var.b.z();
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
            fd9[] fd9VarArr = this.a;
            if (i < fd9VarArr.length) {
                if (this.r == null || this.h != i) {
                    fd9 fd9Var = fd9VarArr[i];
                    byte b = 0;
                    if (fd9Var != null) {
                        Drawable drawable = fd9Var.getDrawable();
                        if (drawable instanceof cd9) {
                            cd9 cd9Var = (cd9) drawable;
                            cd9Var.I(0);
                            cd9Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            bm.P3(fd9VarArr[this.d + 1], R.drawable.msg_add);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(a73.f);
                        this.r.addUpdateListener(new hg6(this, (byte) 9));
                        this.r.addListener(new t58(this, b));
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
                            post(new gd(childAt, (byte) 3));
                            return true;
                        }
                    } else if (this.f != i) {
                        a(i);
                        post(new gd(childAt, (byte) 3));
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
        fd9[] fd9VarArr = this.a;
        fd9 fd9Var = fd9VarArr[i];
        int i2 = this.h;
        fd9 fd9Var2 = i2 != -1 ? fd9VarArr[i2] : null;
        float f = 0.0f;
        float f2 = fd9Var2 != null ? this.n : 0.0f;
        float f3 = 1.0f;
        if (f2 > 0.25f && f2 < 0.75f) {
            f3 = (f2 <= 0.25f || f2 >= 0.5f) ? ho4.y(0.75f, f2, 0.25f, 1.0f) : (0.5f - f2) / 0.25f;
        }
        float M = (bm.M(3.0f) * f3) + (Math.min((fd9Var.getWidth() - fd9Var.getPaddingLeft()) - fd9Var.getPaddingRight(), (fd9Var.getHeight() - fd9Var.getPaddingTop()) - fd9Var.getPaddingBottom()) / 2.0f) + bm.M(3.0f);
        float width = (fd9Var.getWidth() / 2.0f) + fd9Var.getX();
        int i3 = this.f;
        int i4 = this.d;
        float M2 = (i3 == i4 + 1 ? bm.M(4.0f) : 0.0f) + width;
        float width2 = fd9Var2 != null ? (fd9Var2.getWidth() / 2.0f) + fd9Var2.getX() : 0.0f;
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f = bm.M(4.0f);
        }
        canvas.drawCircle(bm.V1(M2, width2 + f, f2), (fd9Var.getHeight() / 2.0f) + fd9Var.getY(), M, this.c);
    }

    public void setDelegate(u58 u58Var) {
        this.b = u58Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            bm.P3(this.a[this.d + 1], R.drawable.msg_add);
        }
        invalidate();
    }
}
