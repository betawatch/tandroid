// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xad extends dy7 {
    public final /* synthetic */ ViewGroup V1;
    public final /* synthetic */ View[] W1;
    public final /* synthetic */ Context X1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xad(Context context, ViewGroup viewGroup, f6c f6cVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, f6cVar);
        this.V1 = viewGroup2;
        this.W1 = viewArr;
        this.X1 = context2;
    }

    @Override // dy7, k01
    public final void J0(float f) {
        super.J0(f);
        if (this.V1 instanceof p3d) {
            this.t0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override // k01
    public final boolean P0() {
        return !(this.V1 instanceof p3d);
    }

    @Override // dy7
    public final int T0() {
        return j6c.u0(j6c.X5, this.K0);
    }

    @Override // dy7, jz0, android.app.Dialog
    public final void show() {
        super.show();
        if (this.V1 instanceof p3d) {
            View[] viewArr = this.W1;
            if (viewArr[0] == null) {
                jla jlaVar = new jla(this, this.X1);
                viewArr[0] = jlaVar;
                this.b.addView(jlaVar, 0, zdf.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.m1.setPadding(0, 0, 0, 0);
        }
    }
}
