// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xv implements doc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // doc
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
                ((sv5) obj).I = i;
                break;
            case 2:
                vz7 vz7Var = (vz7) obj;
                LinearLayout linearLayout = vz7Var.d;
                doc docVar = vz7Var.c;
                if (docVar != null) {
                    docVar.a(i);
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

    @Override // doc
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
                sv5 sv5Var = (sv5) obj;
                wx0 wx0Var = sv5Var.e;
                wx0Var.b = f;
                wx0Var.c = i;
                wx0Var.invalidate();
                float measuredWidth2 = sv5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (sv5Var.I * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 2:
                vz7 vz7Var = (vz7) obj;
                vz7Var.h = i;
                vz7Var.n = f;
                if (vz7Var.d.getChildAt(i) != null) {
                    vz7Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    vz7Var.invalidate();
                    doc docVar = vz7Var.c;
                    if (docVar != null) {
                        docVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 3:
                fy8 fy8Var = (fy8) obj;
                if (!fy8Var.a && Math.abs(i - fy8Var.x) == 1) {
                    int i3 = fy8Var.x;
                    if (i > i3) {
                        fy8Var.i(0, 1, 1);
                    } else if (i < i3) {
                        fy8Var.i(1, 0, 0);
                        fy8Var.i(2, 0, -1);
                    }
                }
                int i4 = fy8Var.x;
                int i5 = fy8Var.y;
                fy8Var.x = i;
                fy8Var.y = i2;
                if (i4 != i || i5 != i2) {
                    fy8Var.I = true;
                    fy8Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 4:
                q9a q9aVar = (q9a) obj;
                if (q9aVar.x) {
                    k9a k9aVar = q9aVar.h;
                    k9aVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = k9aVar.N;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            k9aVar.N = null;
                        }
                        float f3 = (k9aVar.s / 2.0f) + ((-k9aVar.getMeasuredWidth()) / 2.0f) + ((r4 + k9aVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (k9aVar.s / 2.0f) + ((-k9aVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + k9aVar.n));
                        } else {
                            f2 = (k9aVar.s / 2.0f) + ((-k9aVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + k9aVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            k9aVar.e = f3;
                        } else {
                            k9aVar.e = ol.S1(f3, f2, f);
                        }
                        k9aVar.M = false;
                        k9aVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // doc
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                sv5 sv5Var = (sv5) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (sv5Var.L) {
                            sv5Var.L = false;
                        }
                        if (sv5Var.x != sv5Var.d.getCurrentItem()) {
                            sv5Var.x = sv5Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    sv5Var.L = true;
                    sv5Var.d.getCurrentItem();
                    sv5Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 2:
                vz7 vz7Var = (vz7) obj;
                if (i == 0) {
                    vz7Var.d(vz7Var.e.getCurrentItem(), 0);
                }
                doc docVar = vz7Var.c;
                if (docVar != null) {
                    docVar.c(i);
                    break;
                }
                break;
            case 4:
                q9a q9aVar = (q9a) obj;
                if (i == 1) {
                    q9aVar.x = true;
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
