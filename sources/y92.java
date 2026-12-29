// default package

import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y92 extends aa2 {
    public ipb H0;

    @Override // aa2, pm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // aa2, pm1, er5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // aa2, pm1
    public ub7 getCurrentPosition() {
        return null;
    }

    @Override // pm1
    public vb2 getItemType() {
        return vb2.M;
    }

    @Override // aa2, pm1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // aa2, pm1, er5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // aa2
    public final o8 k0(dc7 dc7Var, boolean z) {
        ipb ipbVar = this.H0;
        if (ipbVar == null) {
            ipbVar = new ipb(getCurrentAccount(), this, getResourcesProvider());
            this.H0 = ipbVar;
        }
        jhc jhcVar = (jhc) dc7Var.k.action;
        ipbVar.e = jhcVar.birthday;
        mie mieVar = new mie(TextUtils.concat(dc7Var.v, ":"), 13.0f, null);
        mieVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        mieVar.a();
        mieVar.o(ipbVar.getWidth() - nm.M(32.0f));
        ipbVar.f = mieVar;
        int i = (jhcVar.birthday.flags & 1) != 0 ? 3 : 2;
        mie[] mieVarArr = new mie[i];
        ipbVar.g = mieVarArr;
        ipbVar.h = new mie[i];
        mieVarArr[0] = new mie(fj6.M0(2131751597, null), 11.0f, null);
        ipbVar.h[0] = new mie(String.valueOf(jhcVar.birthday.day), 11.0f, nm.o());
        ipbVar.g[1] = new mie(fj6.M0(2131751596, null), 11.0f, null);
        mie[] mieVarArr2 = ipbVar.h;
        int i2 = jhcVar.birthday.month - 1;
        mieVarArr2[1] = new mie((i2 < 0 || i2 >= 12) ? String.valueOf(i2) : fj6.M0(new int[]{2131748728, 2131750752, 2131748289, 2131754126, 2131748268, 2131748706, 2131748708, 2131753849, 2131745088, 2131747362, 2131747367, 2131751528}[i2], null), 11.0f, nm.o());
        if ((jhcVar.birthday.flags & 1) != 0) {
            ipbVar.g[2] = new mie(fj6.M0(2131751592, null), 11.0f, null);
            ipbVar.h[2] = new mie(String.valueOf(jhcVar.birthday.year), 11.0f, nm.o());
        }
        ipbVar.i = !dc7Var.c4();
        ule uleVar = ipbVar.c;
        ipbVar.l.setColor(yle.q1(0.12f, uleVar != null ? uleVar.a() : yle.I.o() ? -1 : -16777216));
        ipbVar.j = new mie(fj6.M0(2131743810, null), 14.0f, nm.o());
        return this.H0;
    }
}
