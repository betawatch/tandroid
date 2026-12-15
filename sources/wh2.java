// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wh2 extends lb6 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // mg9
    public final void R(yj2 yj2Var, yg9 yg9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(yj2Var, yg9Var, v4Var);
                if (!((pl4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(yj2Var, yg9Var, v4Var);
                if (((usc) obj).W) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(yj2Var, yg9Var, v4Var);
                break;
        }
    }

    @Override // lb6
    public final int V0(yg9 yg9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((pjc) obj).j3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((yac) obj).j3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(yg9Var);
    }

    @Override // lb6
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((d87) this.J).b.setTranslationY(bm.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // lb6, mg9
    public final int l0(int i, yj2 yj2Var, yg9 yg9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((dk4) obj).K.k()) {
                    i = 0;
                }
                return super.l0(i, yj2Var, yg9Var);
            case 4:
                gd9 gd9Var = (gd9) obj;
                tc9 tc9Var = gd9Var.b;
                if (i < 0 && gd9Var.C0 != 0.0f) {
                    float pullingLeftProgress = gd9Var.getPullingLeftProgress();
                    gd9Var.C0 += i;
                    if ((pullingLeftProgress > 1.0f) != (gd9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            tc9Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = gd9Var.C0;
                    if (f < 0.0f) {
                        i = (int) f;
                        gd9Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    j7a j7aVar = gd9Var.T;
                    if (j7aVar != null) {
                        j7aVar.invalidate();
                    }
                    tc9Var.invalidate();
                }
                int l0 = super.l0(i, yj2Var, yg9Var);
                if (i > 0 && l0 == 0 && tc9Var.getScrollState() == 1 && gd9Var.n()) {
                    ValueAnimator valueAnimator = gd9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        gd9Var.z0.cancel();
                    }
                    float pullingLeftProgress2 = gd9Var.getPullingLeftProgress();
                    gd9Var.C0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + gd9Var.C0;
                    if ((pullingLeftProgress2 > 1.0f) != (gd9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            tc9Var.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    j7a j7aVar2 = gd9Var.T;
                    if (j7aVar2 != null) {
                        j7aVar2.invalidate();
                    }
                    tc9Var.invalidate();
                }
                return l0;
            default:
                return super.l0(i, yj2Var, yg9Var);
        }
    }

    @Override // lb6, mg9
    public final int n0(int i, yj2 yj2Var, yg9 yg9Var) {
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
                eua euaVar = (eua) obj;
                if (i > 0 && euaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((euaVar.getHeight() - euaVar.V) * 0.5f)));
                        float p = euaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - euaVar.V)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, yj2Var, yg9Var);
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
        return super.n0(i, yj2Var, yg9Var);
    }

    @Override // mg9
    public final void u0(RecyclerView recyclerView, yg9 yg9Var, int i) {
        switch (this.I) {
            case 1:
                wj4 wj4Var = new wj4(this, recyclerView.getContext());
                wj4Var.a = i;
                v0(wj4Var);
                break;
            case 9:
                psc pscVar = new psc(this, recyclerView.getContext());
                pscVar.a = i;
                v0(pscVar);
                break;
            default:
                super.u0(recyclerView, yg9Var, i);
                break;
        }
    }

    @Override // lb6, mg9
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

    @Override // lb6
    public final void y0(yg9 yg9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(yg9Var, iArr);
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
    public wh2(pjc pjcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = pjcVar;
    }
}
