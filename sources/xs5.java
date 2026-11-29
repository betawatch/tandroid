// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class xs5 extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public ss5 a;
    public ws5 b;
    public vs5 c;
    public boolean d;

    public abstract View getButtonsLayout();

    public abstract us5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(ss5 ss5Var) {
        this.a = ss5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(vs5 vs5Var) {
        this.c = vs5Var;
        if (vs5Var != null) {
            boolean z = this.d;
            ns1 ns1Var = ((zv1) ((rk6) vs5Var).b).a0;
            if (ns1Var != null) {
                ns1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(ws5 ws5Var) {
        this.b = ws5Var;
    }
}
