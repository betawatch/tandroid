// default package

import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class x92 extends z92 {
    public anb H0;

    @Override // z92, om1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // z92, om1, cr5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // z92, om1
    public oa7 getCurrentPosition() {
        return null;
    }

    @Override // om1
    public ub2 getItemType() {
        return ub2.M;
    }

    @Override // z92, om1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // z92, om1, cr5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // z92
    public final o8 k0(xa7 xa7Var, boolean z) {
        anb anbVar = this.H0;
        if (anbVar == null) {
            anbVar = new anb(getCurrentAccount(), this, getResourcesProvider());
            this.H0 = anbVar;
        }
        rec recVar = (rec) xa7Var.k.action;
        anbVar.e = recVar.birthday;
        qfe qfeVar = new qfe(TextUtils.concat(xa7Var.v, ":"), 13.0f, null);
        qfeVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        qfeVar.a();
        qfeVar.o(anbVar.getWidth() - nm.M(32.0f));
        anbVar.f = qfeVar;
        int i = (recVar.birthday.flags & 1) != 0 ? 3 : 2;
        qfe[] qfeVarArr = new qfe[i];
        anbVar.g = qfeVarArr;
        anbVar.h = new qfe[i];
        qfeVarArr[0] = new qfe(ki6.M0(2131751597, null), 11.0f, null);
        anbVar.h[0] = new qfe(String.valueOf(recVar.birthday.day), 11.0f, nm.o());
        anbVar.g[1] = new qfe(ki6.M0(2131751596, null), 11.0f, null);
        qfe[] qfeVarArr2 = anbVar.h;
        int i2 = recVar.birthday.month - 1;
        qfeVarArr2[1] = new qfe((i2 < 0 || i2 >= 12) ? String.valueOf(i2) : ki6.M0(new int[]{2131748728, 2131750752, 2131748322, 2131754126, 2131748301, 2131748706, 2131748708, 2131753849, 2131745121, 2131747395, 2131747400, 2131751528}[i2], null), 11.0f, nm.o());
        if ((recVar.birthday.flags & 1) != 0) {
            anbVar.g[2] = new qfe(ki6.M0(2131751592, null), 11.0f, null);
            anbVar.h[2] = new qfe(String.valueOf(recVar.birthday.year), 11.0f, nm.o());
        }
        anbVar.i = !xa7Var.b4();
        wie wieVar = anbVar.c;
        anbVar.l.setColor(aje.q1(0.12f, wieVar != null ? wieVar.a() : aje.I.o() ? -1 : -16777216));
        anbVar.j = new qfe(ki6.M0(2131743844, null), 14.0f, nm.o());
        return this.H0;
    }
}
