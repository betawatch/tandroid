// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class yv implements eoc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // eoc
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cw cwVar = (cw) obj;
                cwVar.x = i;
                cwVar.d.invalidate();
                break;
            case 1:
                ((uv5) obj).I = i;
                break;
            case 2:
                wz7 wz7Var = (wz7) obj;
                LinearLayout linearLayout = wz7Var.d;
                eoc eocVar = wz7Var.c;
                if (eocVar != null) {
                    eocVar.a(i);
                }
                int i2 = 0;
                while (i2 < linearLayout.getChildCount()) {
                    linearLayout.getChildAt(i2).setSelected(i2 == i);
                    i2++;
                }
                break;
            case 3:
            case 4:
                break;
            default:
                ((mwb) obj).c0.invalidate();
                break;
        }
    }

    @Override // eoc
    public final void b(float f, int i, int i2) {
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cw cwVar = (cw) obj;
                float measuredWidth = cwVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    cwVar.w = a10.c(cwVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    cwVar.d.invalidate();
                    break;
                }
                break;
            case 1:
                uv5 uv5Var = (uv5) obj;
                xx0 xx0Var = uv5Var.e;
                xx0Var.b = f;
                xx0Var.c = i;
                xx0Var.invalidate();
                float measuredWidth2 = uv5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (uv5Var.I * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 2:
                wz7 wz7Var = (wz7) obj;
                wz7Var.h = i;
                wz7Var.n = f;
                if (wz7Var.d.getChildAt(i) != null) {
                    wz7Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    wz7Var.invalidate();
                    eoc eocVar = wz7Var.c;
                    if (eocVar != null) {
                        eocVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 3:
                hy8 hy8Var = (hy8) obj;
                if (!hy8Var.a && Math.abs(i - hy8Var.x) == 1) {
                    int i3 = hy8Var.x;
                    if (i > i3) {
                        hy8Var.i(0, 1, 1);
                    } else if (i < i3) {
                        hy8Var.i(1, 0, 0);
                        hy8Var.i(2, 0, -1);
                    }
                }
                int i4 = hy8Var.x;
                int i5 = hy8Var.y;
                hy8Var.x = i;
                hy8Var.y = i2;
                if (i4 != i || i5 != i2) {
                    hy8Var.I = true;
                    hy8Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 4:
                r9a r9aVar = (r9a) obj;
                if (r9aVar.x) {
                    l9a l9aVar = r9aVar.h;
                    l9aVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = l9aVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            l9aVar.N = null;
                        }
                        float f3 = (l9aVar.s / 2.0f) + ((-l9aVar.getMeasuredWidth()) / 2.0f) + ((r4 + l9aVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (l9aVar.s / 2.0f) + ((-l9aVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + l9aVar.n));
                        } else {
                            f2 = (l9aVar.s / 2.0f) + ((-l9aVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + l9aVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            l9aVar.e = f3;
                        } else {
                            l9aVar.e = pl.T1(f3, f2, f);
                        }
                        l9aVar.M = false;
                        l9aVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // eoc
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                uv5 uv5Var = (uv5) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (uv5Var.L) {
                            uv5Var.L = false;
                        }
                        if (uv5Var.x != uv5Var.d.getCurrentItem()) {
                            uv5Var.x = uv5Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    uv5Var.L = true;
                    uv5Var.d.getCurrentItem();
                    uv5Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 2:
                wz7 wz7Var = (wz7) obj;
                if (i == 0) {
                    wz7Var.d(wz7Var.e.getCurrentItem(), 0);
                }
                eoc eocVar = wz7Var.c;
                if (eocVar != null) {
                    eocVar.c(i);
                    break;
                }
                break;
            case 4:
                r9a r9aVar = (r9a) obj;
                if (i == 1) {
                    r9aVar.x = true;
                    break;
                }
                break;
        }
    }

    private final void d(int i) {
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }

    private final void h(int i) {
    }

    private final void i(int i) {
    }

    private final void g(float f, int i, int i2) {
    }
}
