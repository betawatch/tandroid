// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wh2 extends nb6 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // pg9
    public final void R(yj2 yj2Var, bh9 bh9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(yj2Var, bh9Var, v4Var);
                if (!((rl4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(yj2Var, bh9Var, v4Var);
                if (((ctc) obj).W) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(yj2Var, bh9Var, v4Var);
                break;
        }
    }

    @Override // nb6
    public final int V0(bh9 bh9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((wjc) obj).j3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((fbc) obj).j3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(bh9Var);
    }

    @Override // nb6
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((g87) this.J).b.setTranslationY(bm.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // nb6, pg9
    public final int l0(int i, yj2 yj2Var, bh9 bh9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((fk4) obj).K.k()) {
                    i = 0;
                }
                return super.l0(i, yj2Var, bh9Var);
            case 4:
                jd9 jd9Var = (jd9) obj;
                wc9 wc9Var = jd9Var.b;
                if (i < 0 && jd9Var.C0 != 0.0f) {
                    float pullingLeftProgress = jd9Var.getPullingLeftProgress();
                    jd9Var.C0 += i;
                    if ((pullingLeftProgress > 1.0f) != (jd9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            wc9Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = jd9Var.C0;
                    if (f < 0.0f) {
                        i = (int) f;
                        jd9Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    m7a m7aVar = jd9Var.T;
                    if (m7aVar != null) {
                        m7aVar.invalidate();
                    }
                    wc9Var.invalidate();
                }
                int l0 = super.l0(i, yj2Var, bh9Var);
                if (i > 0 && l0 == 0 && wc9Var.getScrollState() == 1 && jd9Var.n()) {
                    ValueAnimator valueAnimator = jd9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        jd9Var.z0.cancel();
                    }
                    float pullingLeftProgress2 = jd9Var.getPullingLeftProgress();
                    jd9Var.C0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + jd9Var.C0;
                    if ((pullingLeftProgress2 > 1.0f) != (jd9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            wc9Var.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    m7a m7aVar2 = jd9Var.T;
                    if (m7aVar2 != null) {
                        m7aVar2.invalidate();
                    }
                    wc9Var.invalidate();
                }
                return l0;
            default:
                return super.l0(i, yj2Var, bh9Var);
        }
    }

    @Override // nb6, pg9
    public final int n0(int i, yj2 yj2Var, bh9 bh9Var) {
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
                hua huaVar = (hua) obj;
                if (i > 0 && huaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((huaVar.getHeight() - huaVar.V) * 0.5f)));
                        float p = huaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - huaVar.V)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, yj2Var, bh9Var);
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
        return super.n0(i, yj2Var, bh9Var);
    }

    @Override // pg9
    public final void u0(RecyclerView recyclerView, bh9 bh9Var, int i) {
        switch (this.I) {
            case 1:
                yj4 yj4Var = new yj4(this, recyclerView.getContext());
                yj4Var.a = i;
                v0(yj4Var);
                break;
            case 9:
                xsc xscVar = new xsc(this, recyclerView.getContext());
                xscVar.a = i;
                v0(xscVar);
                break;
            default:
                super.u0(recyclerView, bh9Var, i);
                break;
        }
    }

    @Override // nb6, pg9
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

    @Override // nb6
    public final void y0(bh9 bh9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(bh9Var, iArr);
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
    public wh2(wjc wjcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = wjcVar;
    }
}
