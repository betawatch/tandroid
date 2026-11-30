// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w68 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m88 b;

    public /* synthetic */ w68(m88 m88Var, byte b) {
        this.a = b;
        this.b = m88Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                if (!m88Var.v0(true)) {
                    gv5 I = gv5.I(m88Var.t0.w, m88Var.l0, view);
                    I.b(R.drawable.msg_edit, sc6.M0(2131748556, null), new t68(m88Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, sc6.M0(2131748555, null), new t68(m88Var, (byte) 7), m88Var.u3 > 0);
                    I.Y(5);
                    I.f0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                m88Var.v0.j(m88Var.v0(false));
                break;
        }
        return true;
    }
}
