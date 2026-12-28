// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class zta extends yta {
    public final vta H;
    public final wh0 I;
    public float J;
    public float K;
    public float L;
    public View M;
    public boolean N;

    public zta(vta vtaVar, di0 di0Var, wie wieVar, wh0 wh0Var) {
        super(vtaVar, di0Var, wieVar);
        this.H = vtaVar;
        this.I = wh0Var;
    }

    @Override // yta, s87
    public final boolean c(r7 r7Var, RectF rectF) {
        float width = this.M.getWidth() / 2.0f;
        float M = nm.M(40.0f) / 2.0f;
        float height = this.N ? 0.0f : this.M.getHeight() - nm.M(40.0f);
        rectF.set(width - M, height, width + M, nm.M(40.0f) + height);
        return true;
    }

    @Override // yta, s87
    public final int getMenuExtraBelow() {
        return -nm.M(46.0f);
    }

    @Override // yta, s87
    public final int getMenuLiftedClipTop() {
        return ((cof) this.I.b).Q0().intValue();
    }

    @Override // yta, s87
    public final View getMenuLiftedView() {
        return this.M;
    }

    @Override // yta, s87
    public final int getMenuShiftY() {
        return nm.M(46.0f);
    }

    @Override // yta, s87
    public final View getMenuView() {
        return null;
    }

    @Override // yta, s87
    public final float j(RectF rectF) {
        rectF.set(this.J, this.K, this.M.getWidth() - this.J, this.M.getHeight() - this.K);
        return this.L;
    }

    @Override // yta, s87
    public final boolean k() {
        return this.N;
    }

    @Override // yta
    public final void e(View view, boolean z) {
    }
}
