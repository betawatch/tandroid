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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xx7 extends LinearLayout {
    public final t49[] a;
    public wx7 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    /* JADX WARN: Multi-variable type inference failed */
    public xx7(Context context, boolean z) {
        super(context);
        List list = v11.a;
        this.a = new t49[list.size() + 2];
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
            List list2 = v11.a;
            if (i >= list2.size() + 2) {
                return;
            }
            t49[] t49VarArr = this.a;
            Object[] objArr = i == 0;
            Object[] objArr2 = i == list2.size() + 1;
            t49 t49Var = new t49(getContext());
            t49Var.setPadding(hm.L(objArr != false ? 0.0f : 8.0f), hm.L(8.0f), hm.L(objArr2 != false ? 0.0f : 8.0f), hm.L(8.0f));
            t49Var.setLayoutParams(dve.l(1.0f, 0, 40));
            t49Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            t49VarArr[i2] = t49Var;
            if (i == 0) {
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: vx7
                    public final /* synthetic */ xx7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        xx7 xx7Var = this.b;
                        switch (b3) {
                            case 0:
                                xx7Var.b.a();
                                break;
                            default:
                                xx7Var.b.z();
                                break;
                        }
                    }
                });
            } else if (i > 0 && i <= list2.size()) {
                v11 v11Var = (v11) list2.get(i - 1);
                if (z || !(v11Var instanceof p11)) {
                    this.a[i2].f(v11Var.d(), 28, 28, null);
                    this.a[i2].setOnClickListener(new af((Object) this, i2, (Object) v11Var, (byte) 11));
                } else {
                    i++;
                }
            } else if (i == list2.size() + 1) {
                this.a[i2].setImageResource(R.drawable.msg_add);
                this.a[i2].setOnClickListener(new View.OnClickListener(this) { // from class: vx7
                    public final /* synthetic */ xx7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        xx7 xx7Var = this.b;
                        switch (b3) {
                            case 0:
                                xx7Var.b.a();
                                break;
                            default:
                                xx7Var.b.z();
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
            t49[] t49VarArr = this.a;
            if (i < t49VarArr.length) {
                if (this.r == null || this.h != i) {
                    t49 t49Var = t49VarArr[i];
                    if (t49Var != null) {
                        Drawable drawable = t49Var.getDrawable();
                        if (drawable instanceof q49) {
                            q49 q49Var = (q49) drawable;
                            q49Var.H(0);
                            q49Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        byte b = 1;
                        if (this.e) {
                            this.e = false;
                            hm.L3(t49VarArr[this.d + 1], R.drawable.msg_add);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(r53.f);
                        this.r.addUpdateListener(new fx7(this, b));
                        this.r.addListener(new zb5(this, (byte) 23));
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
                            post(new vd(childAt, (byte) 3));
                            return true;
                        }
                    } else if (this.f != i) {
                        a(i);
                        post(new vd(childAt, (byte) 3));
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
        t49[] t49VarArr = this.a;
        t49 t49Var = t49VarArr[i];
        int i2 = this.h;
        t49 t49Var2 = i2 != -1 ? t49VarArr[i2] : null;
        float f = 0.0f;
        float f2 = t49Var2 != null ? this.n : 0.0f;
        float f3 = 1.0f;
        if (f2 > 0.25f && f2 < 0.75f) {
            f3 = (f2 <= 0.25f || f2 >= 0.5f) ? te4.x(0.75f, f2, 0.25f, 1.0f) : (0.5f - f2) / 0.25f;
        }
        float L = (hm.L(3.0f) * f3) + (Math.min((t49Var.getWidth() - t49Var.getPaddingLeft()) - t49Var.getPaddingRight(), (t49Var.getHeight() - t49Var.getPaddingTop()) - t49Var.getPaddingBottom()) / 2.0f) + hm.L(3.0f);
        float width = (t49Var.getWidth() / 2.0f) + t49Var.getX();
        int i3 = this.f;
        int i4 = this.d;
        float L2 = (i3 == i4 + 1 ? hm.L(4.0f) : 0.0f) + width;
        float width2 = t49Var2 != null ? (t49Var2.getWidth() / 2.0f) + t49Var2.getX() : 0.0f;
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f = hm.L(4.0f);
        }
        canvas.drawCircle(hm.R1(L2, width2 + f, f2), (t49Var.getHeight() / 2.0f) + t49Var.getY(), L, this.c);
    }

    public void setDelegate(wx7 wx7Var) {
        this.b = wx7Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            hm.L3(this.a[this.d + 1], R.drawable.msg_add);
        }
        invalidate();
    }
}
