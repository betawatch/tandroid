// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class yy0 extends wz0 {
    public final LinearLayout O1;
    public FrameLayout P1;
    public o61 Q1;

    public yy0(Context context, yxb yxbVar) {
        super(context, null, false, false, yxbVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.O1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override // wz0
    public final cg9 B0(dg9 dg9Var) {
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
