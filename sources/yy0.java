// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class yy0 extends wz0 {
    public final LinearLayout O1;
    public FrameLayout P1;
    public o61 Q1;

    public yy0(Context context, rxb rxbVar) {
        super(context, null, false, false, rxbVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.O1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override // wz0
    public final zf9 B0(ag9 ag9Var) {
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
