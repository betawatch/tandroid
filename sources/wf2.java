// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wf2 extends l86 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wf2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // cc9
    public final void R(xh2 xh2Var, oc9 oc9Var, x4 x4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(xh2Var, oc9Var, x4Var);
                if (!((ak4) obj).isEnabled()) {
                    x4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(xh2Var, oc9Var, x4Var);
                if (((trf) obj).c0) {
                    x4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(xh2Var, oc9Var, x4Var);
                break;
        }
    }

    @Override // l86
    public final int V0(oc9 oc9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((pgf) obj).l3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((o7f) obj).l3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(oc9Var);
    }

    @Override // l86
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((l57) this.J).b.setTranslationY(pm.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // l86, cc9
    public final int l0(int i, xh2 xh2Var, oc9 oc9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((qi4) obj).N.F()) {
                    i = 0;
                }
                return super.l0(i, xh2Var, oc9Var);
            case 4:
                c99 c99Var = (c99) obj;
                u98 u98Var = c99Var.b;
                if (i < 0 && c99Var.F0 != 0.0f) {
                    float pullingLeftProgress = c99Var.getPullingLeftProgress();
                    c99Var.F0 += i;
                    if ((pullingLeftProgress > 1.0f) != (c99Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            u98Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = c99Var.F0;
                    if (f < 0.0f) {
                        i = (int) f;
                        c99Var.F0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    o2a o2aVar = c99Var.W;
                    if (o2aVar != null) {
                        o2aVar.invalidate();
                    }
                    u98Var.invalidate();
                }
                int l0 = super.l0(i, xh2Var, oc9Var);
                if (i > 0 && l0 == 0 && u98Var.getScrollState() == 1 && c99Var.n()) {
                    ValueAnimator valueAnimator = c99Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        c99Var.C0.cancel();
                    }
                    float pullingLeftProgress2 = c99Var.getPullingLeftProgress();
                    c99Var.F0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + c99Var.F0;
                    if ((pullingLeftProgress2 > 1.0f) != (c99Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            u98Var.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    o2a o2aVar2 = c99Var.W;
                    if (o2aVar2 != null) {
                        o2aVar2.invalidate();
                    }
                    u98Var.invalidate();
                }
                return l0;
            default:
                return super.l0(i, xh2Var, oc9Var);
        }
    }

    @Override // l86, cc9
    public final int n0(int i, xh2 xh2Var, oc9 oc9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                ig2 ig2Var = (ig2) obj;
                if (ig2Var.U || ig2Var.R != 0 || ig2Var.I.size() != 0) {
                    break;
                }
                break;
            case 5:
                ona onaVar = (ona) obj;
                if (i > 0 && onaVar.R != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((onaVar.getHeight() - onaVar.b0) * 0.5f)));
                        float p = onaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - onaVar.b0)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, xh2Var, oc9Var);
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
        return super.n0(i, xh2Var, oc9Var);
    }

    @Override // cc9
    public final void u0(RecyclerView recyclerView, oc9 oc9Var, int i) {
        switch (this.I) {
            case 1:
                ji4 ji4Var = new ji4(this, recyclerView.getContext());
                ji4Var.a = i;
                v0(ji4Var);
                break;
            case 9:
                orf orfVar = new orf(this, recyclerView.getContext());
                orfVar.a = i;
                v0(orfVar);
                break;
            default:
                super.u0(recyclerView, oc9Var, i);
                break;
        }
    }

    @Override // l86, cc9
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

    @Override // l86
    public final void y0(oc9 oc9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(oc9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wf2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    public /* synthetic */ wf2(Object obj, byte b, boolean z) {
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf2(pgf pgfVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = pgfVar;
    }
}
