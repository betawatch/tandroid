// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class zvc extends lp7 {
    public final /* synthetic */ ViewGroup S1;
    public final /* synthetic */ View[] T1;
    public final /* synthetic */ Context U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zvc(Context context, ViewGroup viewGroup, rtb rtbVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, rtbVar);
        this.S1 = viewGroup2;
        this.T1 = viewArr;
        this.U1 = context2;
    }

    @Override // lp7, lz0
    public final void J0(float f) {
        super.J0(f);
        if (this.S1 instanceof voc) {
            this.q0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override // lz0
    public final boolean P0() {
        return !(this.S1 instanceof voc);
    }

    @Override // lp7
    public final int T0() {
        return wtb.v0(wtb.d6, this.H0);
    }

    @Override // lp7, ky0, android.app.Dialog
    public final void show() {
        super.show();
        if (this.S1 instanceof voc) {
            View[] viewArr = this.T1;
            if (viewArr[0] == null) {
                x9a x9aVar = new x9a(this, this.U1);
                viewArr[0] = x9aVar;
                this.b.addView(x9aVar, 0, sye.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.j1.setPadding(0, 0, 0, 0);
        }
    }
}
