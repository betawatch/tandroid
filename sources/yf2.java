// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yf2 extends e76 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yf2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // fb9
    public final void R(xh2 xh2Var, rb9 rb9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(xh2Var, rb9Var, v4Var);
                if (!((vi4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(xh2Var, rb9Var, v4Var);
                if (((tmc) obj).W) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(xh2Var, rb9Var, v4Var);
                break;
        }
    }

    @Override // e76
    public final int V0(rb9 rb9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((odc) obj).i3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((x4c) obj).i3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(rb9Var);
    }

    @Override // e76
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((h47) this.J).b.setTranslationY(hl.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // e76, fb9
    public final int l0(int i, xh2 xh2Var, rb9 rb9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((ih4) obj).K.i()) {
                    i = 0;
                }
                return super.l0(i, xh2Var, rb9Var);
            case 4:
                w79 w79Var = (w79) obj;
                fu fuVar = w79Var.b;
                if (i < 0 && w79Var.C0 != 0.0f) {
                    float pullingLeftProgress = w79Var.getPullingLeftProgress();
                    w79Var.C0 += i;
                    if ((pullingLeftProgress > 1.0f) != (w79Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            fuVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = w79Var.C0;
                    if (f < 0.0f) {
                        i = (int) f;
                        w79Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    st stVar = w79Var.T;
                    if (stVar != null) {
                        stVar.invalidate();
                    }
                    fuVar.invalidate();
                }
                int l0 = super.l0(i, xh2Var, rb9Var);
                if (i > 0 && l0 == 0 && fuVar.getScrollState() == 1 && w79Var.n()) {
                    ValueAnimator valueAnimator = w79Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        w79Var.z0.cancel();
                    }
                    float pullingLeftProgress2 = w79Var.getPullingLeftProgress();
                    w79Var.C0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + w79Var.C0;
                    if ((pullingLeftProgress2 > 1.0f) != (w79Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            fuVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    st stVar2 = w79Var.T;
                    if (stVar2 != null) {
                        stVar2.invalidate();
                    }
                    fuVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, xh2Var, rb9Var);
        }
    }

    @Override // e76, fb9
    public final int n0(int i, xh2 xh2Var, rb9 rb9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                lg2 lg2Var = (lg2) obj;
                if (lg2Var.R || lg2Var.O != 0 || lg2Var.F.size() != 0) {
                    break;
                }
                break;
            case 5:
                poa poaVar = (poa) obj;
                if (i > 0 && poaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((poaVar.getHeight() - poaVar.V) * 0.5f)));
                        float p = poaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - poaVar.V)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, xh2Var, rb9Var);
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
        return super.n0(i, xh2Var, rb9Var);
    }

    @Override // fb9
    public final void u0(RecyclerView recyclerView, rb9 rb9Var, int i) {
        switch (this.I) {
            case 1:
                bh4 bh4Var = new bh4(this, recyclerView.getContext());
                bh4Var.a = i;
                v0(bh4Var);
                break;
            case 9:
                omc omcVar = new omc(this, recyclerView.getContext());
                omcVar.a = i;
                v0(omcVar);
                break;
            default:
                super.u0(recyclerView, rb9Var, i);
                break;
        }
    }

    @Override // e76, fb9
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

    @Override // e76
    public final void y0(rb9 rb9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(rb9Var, iArr);
                break;
        }
    }

    public /* synthetic */ yf2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yf2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf2(odc odcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = odcVar;
    }
}
