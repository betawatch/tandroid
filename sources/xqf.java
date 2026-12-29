// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xqf extends kt7 {
    public final /* synthetic */ ViewGroup V1;
    public final /* synthetic */ View[] W1;
    public final /* synthetic */ Context X1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xqf(Context context, ViewGroup viewGroup, ule uleVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, uleVar);
        this.V1 = viewGroup2;
        this.W1 = viewArr;
        this.X1 = context2;
    }

    @Override // kt7, d01
    public final void K0(float f) {
        super.K0(f);
        if (this.V1 instanceof qjf) {
            this.t0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override // d01
    public final boolean Q0() {
        return !(this.V1 instanceof qjf);
    }

    @Override // kt7
    public final int U0() {
        return yle.u0(yle.X5, this.K0);
    }

    @Override // kt7, dz0, android.app.Dialog
    public final void show() {
        super.show();
        if (this.V1 instanceof qjf) {
            View[] viewArr = this.W1;
            if (viewArr[0] == null) {
                kea keaVar = new kea(this, this.X1);
                viewArr[0] = keaVar;
                this.b.addView(keaVar, 0, euh.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.m1.setPadding(0, 0, 0, 0);
        }
    }
}
