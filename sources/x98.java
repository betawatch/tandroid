// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x98 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob8 b;

    public /* synthetic */ x98(ob8 ob8Var, byte b) {
        this.a = b;
        this.b = ob8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        ob8 ob8Var = this.b;
        switch (b) {
            case 0:
                if (!ob8Var.x0(true)) {
                    dy5 I = dy5.I(ob8Var.D0.w, ob8Var.v0, view);
                    I.b(R.drawable.msg_edit, qf6.M0(2131748553, null), new u98(ob8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, qf6.M0(2131748552, null), new u98(ob8Var, (byte) 7), ob8Var.E3 > 0);
                    I.Y(5);
                    I.f0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                ob8Var.F0.j(ob8Var.x0(false));
                break;
        }
        return true;
    }
}
