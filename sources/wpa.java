// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wpa extends qd2 {
    public final /* synthetic */ byte Nd = 1;

    public /* synthetic */ wpa(Context context, int i) {
        super(context, i);
    }

    @Override // qd2
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.Nd) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = ul.M(24.0f);
                } else {
                    i = ul.q.x;
                    M = ul.M(24.0f);
                }
                return i - M;
            default:
                return super.getParentWidth();
        }
    }

    @Override // android.view.View
    public final boolean isPressed() {
        byte b = this.Nd;
        return false;
    }

    public /* synthetic */ wpa(Context context, int i, boolean z, f27 f27Var, nvb nvbVar) {
        super(context, i, z, f27Var, nvbVar);
    }
}
