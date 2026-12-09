// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class yy0 extends wz0 {
    public final LinearLayout O1;
    public FrameLayout P1;
    public l61 Q1;

    public yy0(Context context, iwb iwbVar) {
        super(context, null, false, false, iwbVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.O1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override // wz0
    public final gf9 B0(hf9 hf9Var) {
        return new wy0(this, (byte) 0);
    }

    @Override // wz0
    public final CharSequence E0() {
        return null;
    }

    @Override // vy0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.k1.setTitle(charSequence);
    }
}
