// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class wh2 extends cc6 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // ni9
    public final void R(yj2 yj2Var, zi9 zi9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(yj2Var, zi9Var, v4Var);
                if (!((ol4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(yj2Var, zi9Var, v4Var);
                if (((nwc) obj).W) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(yj2Var, zi9Var, v4Var);
                break;
        }
    }

    @Override // cc6
    public final int V0(zi9 zi9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((pmc) obj).i3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((ydc) obj).i3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(zi9Var);
    }

    @Override // cc6
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((l97) this.J).b.setTranslationY(bm.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // cc6, ni9
    public final int l0(int i, yj2 yj2Var, zi9 zi9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((ck4) obj).K.y()) {
                    i = 0;
                }
                return super.l0(i, yj2Var, zi9Var);
            case 4:
                hf9 hf9Var = (hf9) obj;
                cv cvVar = hf9Var.b;
                if (i < 0 && hf9Var.C0 != 0.0f) {
                    float pullingLeftProgress = hf9Var.getPullingLeftProgress();
                    hf9Var.C0 += i;
                    if ((pullingLeftProgress > 1.0f) != (hf9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            cvVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = hf9Var.C0;
                    if (f < 0.0f) {
                        i = (int) f;
                        hf9Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    k9a k9aVar = hf9Var.T;
                    if (k9aVar != null) {
                        k9aVar.invalidate();
                    }
                    cvVar.invalidate();
                }
                int l0 = super.l0(i, yj2Var, zi9Var);
                if (i > 0 && l0 == 0 && cvVar.getScrollState() == 1 && hf9Var.n()) {
                    ValueAnimator valueAnimator = hf9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        hf9Var.z0.cancel();
                    }
                    float pullingLeftProgress2 = hf9Var.getPullingLeftProgress();
                    hf9Var.C0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + hf9Var.C0;
                    if ((pullingLeftProgress2 > 1.0f) != (hf9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            cvVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    k9a k9aVar2 = hf9Var.T;
                    if (k9aVar2 != null) {
                        k9aVar2.invalidate();
                    }
                    cvVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, yj2Var, zi9Var);
        }
    }

    @Override // cc6, ni9
    public final int n0(int i, yj2 yj2Var, zi9 zi9Var) {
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
                bwa bwaVar = (bwa) obj;
                if (i > 0 && bwaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((bwaVar.getHeight() - bwaVar.V) * 0.5f)));
                        float p = bwaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - bwaVar.V)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, yj2Var, zi9Var);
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
        return super.n0(i, yj2Var, zi9Var);
    }

    @Override // ni9
    public final void u0(RecyclerView recyclerView, zi9 zi9Var, int i) {
        switch (this.I) {
            case 1:
                vj4 vj4Var = new vj4(this, recyclerView.getContext());
                vj4Var.a = i;
                v0(vj4Var);
                break;
            case 9:
                iwc iwcVar = new iwc(this, recyclerView.getContext());
                iwcVar.a = i;
                v0(iwcVar);
                break;
            default:
                super.u0(recyclerView, zi9Var, i);
                break;
        }
    }

    @Override // cc6, ni9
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

    @Override // cc6
    public final void y0(zi9 zi9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(zi9Var, iArr);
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
    public wh2(pmc pmcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = pmcVar;
    }
}
