// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vyf extends qm7 {
    public final /* synthetic */ ViewGroup V1;
    public final /* synthetic */ View[] W1;
    public final /* synthetic */ Context X1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vyf(Context context, ViewGroup viewGroup, ave aveVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, aveVar);
        this.V1 = viewGroup2;
        this.W1 = viewArr;
        this.X1 = context2;
    }

    @Override // qm7, nz0
    public final void K0(float f) {
        super.K0(f);
        if (this.V1 instanceof srf) {
            this.t0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override // nz0
    public final boolean Q0() {
        return !(this.V1 instanceof srf);
    }

    @Override // qm7
    public final int U0() {
        return eve.u0(eve.X5, this.K0);
    }

    @Override // qm7, ny0, android.app.Dialog
    public final void show() {
        super.show();
        if (this.V1 instanceof srf) {
            View[] viewArr = this.W1;
            if (viewArr[0] == null) {
                w3a w3aVar = new w3a(this, this.X1);
                viewArr[0] = w3aVar;
                this.b.addView(w3aVar, 0, f2i.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.m1.setPadding(0, 0, 0, 0);
        }
    }
}
