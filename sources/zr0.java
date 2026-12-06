// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class zr0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ js0 b;

    public /* synthetic */ zr0(js0 js0Var, byte b) {
        this.a = b;
        this.b = js0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        js0 js0Var = this.b;
        switch (b) {
            case 0:
                lna lnaVar = js0Var.a0;
                idb idbVar = js0Var.a;
                lnaVar.a(idbVar == null ? "" : idbVar.E);
                break;
            default:
                js0Var.a0.b(js0Var.a.E);
                break;
        }
    }
}
