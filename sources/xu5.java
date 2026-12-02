// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class xu5 extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public su5 a;
    public wu5 b;
    public vu5 c;
    public boolean d;

    public abstract View getButtonsLayout();

    public abstract uu5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(su5 su5Var) {
        this.a = su5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(vu5 vu5Var) {
        this.c = vu5Var;
        if (vu5Var != null) {
            boolean z = this.d;
            ns1 ns1Var = ((bw1) ((if9) vu5Var).b).a0;
            if (ns1Var != null) {
                ns1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(wu5 wu5Var) {
        this.b = wu5Var;
    }
}
