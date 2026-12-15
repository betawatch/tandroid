// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wh2 extends qb6 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wh2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // sg9
    public final void R(yj2 yj2Var, eh9 eh9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(yj2Var, eh9Var, v4Var);
                if (!((sl4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(yj2Var, eh9Var, v4Var);
                if (((gtc) obj).W) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(yj2Var, eh9Var, v4Var);
                break;
        }
    }

    @Override // qb6
    public final int V0(eh9 eh9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((akc) obj).j3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((jbc) obj).j3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(eh9Var);
    }

    @Override // qb6
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((j87) this.J).b.setTranslationY(bm.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // qb6, sg9
    public final int l0(int i, yj2 yj2Var, eh9 eh9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((gk4) obj).K.k()) {
                    i = 0;
                }
                return super.l0(i, yj2Var, eh9Var);
            case 4:
                md9 md9Var = (md9) obj;
                zc9 zc9Var = md9Var.b;
                if (i < 0 && md9Var.C0 != 0.0f) {
                    float pullingLeftProgress = md9Var.getPullingLeftProgress();
                    md9Var.C0 += i;
                    if ((pullingLeftProgress > 1.0f) != (md9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            zc9Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = md9Var.C0;
                    if (f < 0.0f) {
                        i = (int) f;
                        md9Var.C0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    p7a p7aVar = md9Var.T;
                    if (p7aVar != null) {
                        p7aVar.invalidate();
                    }
                    zc9Var.invalidate();
                }
                int l0 = super.l0(i, yj2Var, eh9Var);
                if (i > 0 && l0 == 0 && zc9Var.getScrollState() == 1 && md9Var.n()) {
                    ValueAnimator valueAnimator = md9Var.z0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        md9Var.z0.cancel();
                    }
                    float pullingLeftProgress2 = md9Var.getPullingLeftProgress();
                    md9Var.C0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + md9Var.C0;
                    if ((pullingLeftProgress2 > 1.0f) != (md9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            zc9Var.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    p7a p7aVar2 = md9Var.T;
                    if (p7aVar2 != null) {
                        p7aVar2.invalidate();
                    }
                    zc9Var.invalidate();
                }
                return l0;
            default:
                return super.l0(i, yj2Var, eh9Var);
        }
    }

    @Override // qb6, sg9
    public final int n0(int i, yj2 yj2Var, eh9 eh9Var) {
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
                kua kuaVar = (kua) obj;
                if (i > 0 && kuaVar.O != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((kuaVar.getHeight() - kuaVar.V) * 0.5f)));
                        float p = kuaVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - kuaVar.V)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, yj2Var, eh9Var);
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
        return super.n0(i, yj2Var, eh9Var);
    }

    @Override // sg9
    public final void u0(RecyclerView recyclerView, eh9 eh9Var, int i) {
        switch (this.I) {
            case 1:
                zj4 zj4Var = new zj4(this, recyclerView.getContext());
                zj4Var.a = i;
                v0(zj4Var);
                break;
            case 9:
                btc btcVar = new btc(this, recyclerView.getContext());
                btcVar.a = i;
                v0(btcVar);
                break;
            default:
                super.u0(recyclerView, eh9Var, i);
                break;
        }
    }

    @Override // qb6, sg9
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

    @Override // qb6
    public final void y0(eh9 eh9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(eh9Var, iArr);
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
    public wh2(akc akcVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = akcVar;
    }
}
