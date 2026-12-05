// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yv implements tpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // tpc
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
                ((cw5) obj).I = i;
                break;
            case 2:
                d18 d18Var = (d18) obj;
                LinearLayout linearLayout = d18Var.d;
                tpc tpcVar = d18Var.c;
                if (tpcVar != null) {
                    tpcVar.a(i);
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
                ((cyb) obj).c0.invalidate();
                break;
        }
    }

    @Override // tpc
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
                cw5 cw5Var = (cw5) obj;
                xx0 xx0Var = cw5Var.e;
                xx0Var.b = f;
                xx0Var.c = i;
                xx0Var.invalidate();
                float measuredWidth2 = cw5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (cw5Var.I * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 2:
                d18 d18Var = (d18) obj;
                d18Var.h = i;
                d18Var.n = f;
                if (d18Var.d.getChildAt(i) != null) {
                    d18Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    d18Var.invalidate();
                    tpc tpcVar = d18Var.c;
                    if (tpcVar != null) {
                        tpcVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 3:
                oz8 oz8Var = (oz8) obj;
                if (!oz8Var.a && Math.abs(i - oz8Var.x) == 1) {
                    int i3 = oz8Var.x;
                    if (i > i3) {
                        oz8Var.i(0, 1, 1);
                    } else if (i < i3) {
                        oz8Var.i(1, 0, 0);
                        oz8Var.i(2, 0, -1);
                    }
                }
                int i4 = oz8Var.x;
                int i5 = oz8Var.y;
                oz8Var.x = i;
                oz8Var.y = i2;
                if (i4 != i || i5 != i2) {
                    oz8Var.I = true;
                    oz8Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 4:
                zaa zaaVar = (zaa) obj;
                if (zaaVar.x) {
                    taa taaVar = zaaVar.h;
                    taaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = taaVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            taaVar.N = null;
                        }
                        float f3 = (taaVar.s / 2.0f) + ((-taaVar.getMeasuredWidth()) / 2.0f) + ((r4 + taaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (taaVar.s / 2.0f) + ((-taaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + taaVar.n));
                        } else {
                            f2 = (taaVar.s / 2.0f) + ((-taaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + taaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            taaVar.e = f3;
                        } else {
                            taaVar.e = pl.T1(f3, f2, f);
                        }
                        taaVar.M = false;
                        taaVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // tpc
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                cw5 cw5Var = (cw5) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (cw5Var.L) {
                            cw5Var.L = false;
                        }
                        if (cw5Var.x != cw5Var.d.getCurrentItem()) {
                            cw5Var.x = cw5Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    cw5Var.L = true;
                    cw5Var.d.getCurrentItem();
                    cw5Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 2:
                d18 d18Var = (d18) obj;
                if (i == 0) {
                    d18Var.d(d18Var.e.getCurrentItem(), 0);
                }
                tpc tpcVar = d18Var.c;
                if (tpcVar != null) {
                    tpcVar.c(i);
                    break;
                }
                break;
            case 4:
                zaa zaaVar = (zaa) obj;
                if (i == 1) {
                    zaaVar.x = true;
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
