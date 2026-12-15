// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wh2 extends ob6 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // qg9
    public final void R(yj2 yj2Var, ch9 ch9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(yj2Var, ch9Var, v4Var);
                if (!((sl4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(yj2Var, ch9Var, v4Var);
                if (((etc) obj).W) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(yj2Var, ch9Var, v4Var);
                break;
        }
    }

    @Override // ob6
    public final int V0(ch9 ch9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((yjc) obj).j3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((hbc) obj).j3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(ch9Var);
    }

    @Override // ob6
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((h87) this.J).b.setTranslationY(bm.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // ob6, qg9
    public final int l0(int i, yj2 yj2Var, ch9 ch9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((gk4) obj).K.k()) {
                    i = 0;
                }
                return super.l0(i, yj2Var, ch9Var);
            case 4:
                kd9 kd9Var = (kd9) obj;
                xc9 xc9Var = kd9Var.b;
                if (i < 0 && kd9Var.C0 != 0.0f) {
                    float pullingLeftProgress = kd9Var.getPullingLeftProgress();
                    kd9Var.C0 += i;
                    if ((pullingLeftProgress > 1.0f) != (kd9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            xc9Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = kd9Var.C0;
                    if (f < 0.0f) {
                        i = (int) f;
                        kd9Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    n7a n7aVar = kd9Var.T;
                    if (n7aVar != null) {
                        n7aVar.invalidate();
                    }
                    xc9Var.invalidate();
                }
                int l0 = super.l0(i, yj2Var, ch9Var);
                if (i > 0 && l0 == 0 && xc9Var.getScrollState() == 1 && kd9Var.n()) {
                    ValueAnimator valueAnimator = kd9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        kd9Var.z0.cancel();
                    }
                    float pullingLeftProgress2 = kd9Var.getPullingLeftProgress();
                    kd9Var.C0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + kd9Var.C0;
                    if ((pullingLeftProgress2 > 1.0f) != (kd9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            xc9Var.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    n7a n7aVar2 = kd9Var.T;
                    if (n7aVar2 != null) {
                        n7aVar2.invalidate();
                    }
                    xc9Var.invalidate();
                }
                return l0;
            default:
                return super.l0(i, yj2Var, ch9Var);
        }
    }

    @Override // ob6, qg9
    public final int n0(int i, yj2 yj2Var, ch9 ch9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                ji2 ji2Var = (ji2) obj;
                if (ji2Var.R || ji2Var.O != 0 || ji2Var.F.size() != 0) {
                    break;
                }
                break;
            case 5:
                iua iuaVar = (iua) obj;
                if (i > 0 && iuaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((iuaVar.getHeight() - iuaVar.V) * 0.5f)));
                        float p = iuaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - iuaVar.V)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, yj2Var, ch9Var);
                            i2 += n0;
                            if (n0 < min) {
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
                break;
        }
        return super.n0(i, yj2Var, ch9Var);
    }

    @Override // qg9
    public final void u0(RecyclerView recyclerView, ch9 ch9Var, int i) {
        switch (this.I) {
            case 1:
                zj4 zj4Var = new zj4(this, recyclerView.getContext());
                zj4Var.a = i;
                v0(zj4Var);
                break;
            case 9:
                zsc zscVar = new zsc(this, recyclerView.getContext());
                zscVar.a = i;
                v0(zscVar);
                break;
            default:
                super.u0(recyclerView, ch9Var, i);
                break;
        }
    }

    @Override // ob6, qg9
    public final boolean x0() {
        switch (this.I) {
            case 1:
                return true;
            case 2:
            case 3:
            case 6:
                return false;
            case 4:
            case 5:
            default:
                return super.x0();
        }
    }

    @Override // ob6
    public final void y0(ch9 ch9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(ch9Var, iArr);
                break;
        }
    }

    public /* synthetic */ wh2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wh2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh2(yjc yjcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = yjcVar;
    }
}
