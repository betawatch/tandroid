// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class yxc extends dq7 {
    public final /* synthetic */ ViewGroup S1;
    public final /* synthetic */ View[] T1;
    public final /* synthetic */ Context U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yxc(Context context, ViewGroup viewGroup, nvb nvbVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, nvbVar);
        this.S1 = viewGroup2;
        this.T1 = viewArr;
        this.U1 = context2;
    }

    @Override // dq7, rz0
    public final void J0(float f) {
        super.J0(f);
        if (this.S1 instanceof tqc) {
            this.q0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override // rz0
    public final boolean P0() {
        return !(this.S1 instanceof tqc);
    }

    @Override // dq7
    public final int T0() {
        return svb.w0(svb.d6, this.H0);
    }

    @Override // dq7, qy0, android.app.Dialog
    public final void show() {
        super.show();
        if (this.S1 instanceof tqc) {
            View[] viewArr = this.T1;
            if (viewArr[0] == null) {
                rba rbaVar = new rba(this, this.U1);
                viewArr[0] = rbaVar;
                this.b.addView(rbaVar, 0, n0f.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.j1.setPadding(0, 0, 0, 0);
        }
    }
}
