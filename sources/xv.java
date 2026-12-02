// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class xv implements eoc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // eoc
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bw bwVar = (bw) obj;
                bwVar.x = i;
                bwVar.d.invalidate();
                break;
            case 1:
                ((tv5) obj).I = i;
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
                ((nwb) obj).c0.invalidate();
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
                bw bwVar = (bw) obj;
                float measuredWidth = bwVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    bwVar.w = z00.c(bwVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    bwVar.d.invalidate();
                    break;
                }
                break;
            case 1:
                tv5 tv5Var = (tv5) obj;
                wx0 wx0Var = tv5Var.e;
                wx0Var.b = f;
                wx0Var.c = i;
                wx0Var.invalidate();
                float measuredWidth2 = tv5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (tv5Var.I * measuredWidth2)) / measuredWidth2);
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
                gy8 gy8Var = (gy8) obj;
                if (!gy8Var.a && Math.abs(i - gy8Var.x) == 1) {
                    int i3 = gy8Var.x;
                    if (i > i3) {
                        gy8Var.i(0, 1, 1);
                    } else if (i < i3) {
                        gy8Var.i(1, 0, 0);
                        gy8Var.i(2, 0, -1);
                    }
                }
                int i4 = gy8Var.x;
                int i5 = gy8Var.y;
                gy8Var.x = i;
                gy8Var.y = i2;
                if (i4 != i || i5 != i2) {
                    gy8Var.I = true;
                    gy8Var.postInvalidateOnAnimation();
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
                            l9aVar.e = ol.S1(f3, f2, f);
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
                tv5 tv5Var = (tv5) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (tv5Var.L) {
                            tv5Var.L = false;
                        }
                        if (tv5Var.x != tv5Var.d.getCurrentItem()) {
                            tv5Var.x = tv5Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    tv5Var.L = true;
                    tv5Var.d.getCurrentItem();
                    tv5Var.d.getMeasuredWidth();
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
