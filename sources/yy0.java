// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class yy0 extends wz0 {
    public final LinearLayout O1;
    public FrameLayout P1;
    public o61 Q1;

    public yy0(Context context, cyb cybVar) {
        super(context, null, false, false, cybVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.O1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override // wz0
    public final fg9 B0(gg9 gg9Var) {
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
