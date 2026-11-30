// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xf2 extends a66 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xf2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // y99
    public final void R(wh2 wh2Var, ka9 ka9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(wh2Var, ka9Var, v4Var);
                if (!((oi4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(wh2Var, ka9Var, v4Var);
                if (((llc) obj).W) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(wh2Var, ka9Var, v4Var);
                break;
        }
    }

    @Override // a66
    public final int V0(ka9 ka9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((hcc) obj).i3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((q3c) obj).i3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(ka9Var);
    }

    @Override // a66
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((f37) this.J).b.setTranslationY(gl.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // a66, y99
    public final int l0(int i, wh2 wh2Var, ka9 ka9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((ch4) obj).K.i()) {
                    i = 0;
                }
                return super.l0(i, wh2Var, ka9Var);
            case 4:
                q69 q69Var = (q69) obj;
                fu fuVar = q69Var.b;
                if (i < 0 && q69Var.C0 != 0.0f) {
                    float pullingLeftProgress = q69Var.getPullingLeftProgress();
                    q69Var.C0 += i;
                    if ((pullingLeftProgress > 1.0f) != (q69Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            fuVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = q69Var.C0;
                    if (f < 0.0f) {
                        i = (int) f;
                        q69Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    st stVar = q69Var.T;
                    if (stVar != null) {
                        stVar.invalidate();
                    }
                    fuVar.invalidate();
                }
                int l0 = super.l0(i, wh2Var, ka9Var);
                if (i > 0 && l0 == 0 && fuVar.getScrollState() == 1 && q69Var.n()) {
                    ValueAnimator valueAnimator = q69Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        q69Var.z0.cancel();
                    }
                    float pullingLeftProgress2 = q69Var.getPullingLeftProgress();
                    q69Var.C0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + q69Var.C0;
                    if ((pullingLeftProgress2 > 1.0f) != (q69Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            fuVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    st stVar2 = q69Var.T;
                    if (stVar2 != null) {
                        stVar2.invalidate();
                    }
                    fuVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, wh2Var, ka9Var);
        }
    }

    @Override // a66, y99
    public final int n0(int i, wh2 wh2Var, ka9 ka9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                kg2 kg2Var = (kg2) obj;
                if (kg2Var.R || kg2Var.O != 0 || kg2Var.F.size() != 0) {
                    break;
                }
                break;
            case 5:
                ina inaVar = (ina) obj;
                if (i > 0 && inaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((inaVar.getHeight() - inaVar.V) * 0.5f)));
                        float p = inaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - inaVar.V)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, wh2Var, ka9Var);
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
        return super.n0(i, wh2Var, ka9Var);
    }

    @Override // y99
    public final void u0(RecyclerView recyclerView, ka9 ka9Var, int i) {
        switch (this.I) {
            case 1:
                vg4 vg4Var = new vg4(this, recyclerView.getContext());
                vg4Var.a = i;
                v0(vg4Var);
                break;
            case 9:
                glc glcVar = new glc(this, recyclerView.getContext());
                glcVar.a = i;
                v0(glcVar);
                break;
            default:
                super.u0(recyclerView, ka9Var, i);
                break;
        }
    }

    @Override // a66, y99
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

    @Override // a66
    public final void y0(ka9 ka9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(ka9Var, iArr);
                break;
        }
    }

    public /* synthetic */ xf2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xf2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xf2(hcc hccVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = hccVar;
    }
}
