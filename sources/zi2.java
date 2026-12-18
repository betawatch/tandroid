// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zi2 extends ug6 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ Object J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zi2(ViewGroup viewGroup, byte b) {
        super(0, false);
        this.I = b;
        this.J = viewGroup;
    }

    @Override // nn9
    public final void R(bl2 bl2Var, zn9 zn9Var, v4 v4Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 2:
                super.R(bl2Var, zn9Var, v4Var);
                if (!((jp4) obj).isEnabled()) {
                    v4Var.p(false);
                    break;
                }
                break;
            case 9:
                super.R(bl2Var, zn9Var, v4Var);
                if (((o3d) obj).c0) {
                    v4Var.p(false);
                    break;
                }
                break;
            default:
                super.R(bl2Var, zn9Var, v4Var);
                break;
        }
    }

    @Override // ug6
    public final int V0(zn9 zn9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 7:
                if (!((qsc) obj).m3) {
                    break;
                } else {
                    break;
                }
            case 8:
                if (!((sjc) obj).m3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(zn9Var);
    }

    @Override // ug6
    public final void j1(boolean z) {
        switch (this.I) {
            case 3:
                super.j1(z);
                ((zd7) this.J).b.setTranslationY(cm.M(6.0f) * (z ? -1 : 1));
                break;
            default:
                super.j1(z);
                break;
        }
    }

    @Override // ug6, nn9
    public final int l0(int i, bl2 bl2Var, zn9 zn9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 1:
                if (((wn4) obj).N.h()) {
                    i = 0;
                }
                return super.l0(i, bl2Var, zn9Var);
            case 4:
                hk9 hk9Var = (hk9) obj;
                ev evVar = hk9Var.b;
                if (i < 0 && hk9Var.F0 != 0.0f) {
                    float pullingLeftProgress = hk9Var.getPullingLeftProgress();
                    hk9Var.F0 += i;
                    if ((pullingLeftProgress > 1.0f) != (hk9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            evVar.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                    float f = hk9Var.F0;
                    if (f < 0.0f) {
                        i = (int) f;
                        hk9Var.F0 = 0.0f;
                    } else {
                        i = 0;
                    }
                    gfa gfaVar = hk9Var.W;
                    if (gfaVar != null) {
                        gfaVar.invalidate();
                    }
                    evVar.invalidate();
                }
                int l0 = super.l0(i, bl2Var, zn9Var);
                if (i > 0 && l0 == 0 && evVar.getScrollState() == 1 && hk9Var.n()) {
                    ValueAnimator valueAnimator = hk9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        hk9Var.C0.cancel();
                    }
                    float pullingLeftProgress2 = hk9Var.getPullingLeftProgress();
                    hk9Var.F0 = (i * (pullingLeftProgress2 > 1.0f ? 0.05f : 0.6f)) + hk9Var.F0;
                    if ((pullingLeftProgress2 > 1.0f) != (hk9Var.getPullingLeftProgress() > 1.0f)) {
                        try {
                            evVar.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    gfa gfaVar2 = hk9Var.W;
                    if (gfaVar2 != null) {
                        gfaVar2.invalidate();
                    }
                    evVar.invalidate();
                }
                return l0;
            default:
                return super.l0(i, bl2Var, zn9Var);
        }
    }

    @Override // ug6, nn9
    public final int n0(int i, bl2 bl2Var, zn9 zn9Var) {
        byte b = this.I;
        Object obj = this.J;
        switch (b) {
            case 0:
                mj2 mj2Var = (mj2) obj;
                if (mj2Var.U || mj2Var.R != 0 || mj2Var.I.size() != 0) {
                    break;
                }
                break;
            case 5:
                e2b e2bVar = (e2b) obj;
                if (i > 0 && e2bVar.R != null) {
                    int i2 = 0;
                    while (i2 < i) {
                        int min = Math.min(i - i2, Math.max(1, Math.round((e2bVar.getHeight() - e2bVar.b0) * 0.5f)));
                        float p = e2bVar.p();
                        if (!Float.isInfinite(p)) {
                            min = Math.min(min, Math.max(0, Math.round(p - e2bVar.b0)));
                        }
                        if (min == 0) {
                            break;
                        } else {
                            int n0 = super.n0(min, bl2Var, zn9Var);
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
        return super.n0(i, bl2Var, zn9Var);
    }

    @Override // nn9
    public final void u0(RecyclerView recyclerView, zn9 zn9Var, int i) {
        switch (this.I) {
            case 1:
                pn4 pn4Var = new pn4(this, recyclerView.getContext());
                pn4Var.a = i;
                v0(pn4Var);
                break;
            case 9:
                j3d j3dVar = new j3d(this, recyclerView.getContext());
                j3dVar.a = i;
                v0(j3dVar);
                break;
            default:
                super.u0(recyclerView, zn9Var, i);
                break;
        }
    }

    @Override // ug6, nn9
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

    @Override // ug6
    public final void y0(zn9 zn9Var, int[] iArr) {
        switch (this.I) {
            case 6:
                iArr[1] = ((StickersActivity) this.J).a.getHeight();
                break;
            default:
                super.y0(zn9Var, iArr);
                break;
        }
    }

    public /* synthetic */ zi2(byte b, Object obj, boolean z) {
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zi2(Object obj, byte b) {
        super(1, false);
        this.I = b;
        this.J = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi2(qsc qscVar, int i) {
        super(i, false);
        this.I = (byte) 7;
        this.J = qscVar;
    }
}
