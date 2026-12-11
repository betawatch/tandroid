// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class yy0 extends wz0 {
    public final LinearLayout O1;
    public FrameLayout P1;
    public l61 Q1;

    public yy0(Context context, ewb ewbVar) {
        super(context, null, false, false, ewbVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.O1 = linearLayout;
        linearLayout.setOrientation(1);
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
