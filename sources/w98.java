// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w98 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb8 b;

    public /* synthetic */ w98(nb8 nb8Var, byte b) {
        this.a = b;
        this.b = nb8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        nb8 nb8Var = this.b;
        switch (b) {
            case 0:
                if (!nb8Var.x0(true)) {
                    by5 I = by5.I(nb8Var.D0.w, nb8Var.v0, view);
                    I.b(R.drawable.msg_edit, of6.M0(2131748553, null), new t98(nb8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, of6.M0(2131748552, null), new t98(nb8Var, (byte) 7), nb8Var.E3 > 0);
                    I.Y(5);
                    I.f0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                nb8Var.F0.j(nb8Var.x0(false));
                break;
        }
        return true;
    }
}
