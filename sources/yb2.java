// default package

import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yb2 extends ac2 {
    public qxb H0;

    @Override // ac2, yn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // ac2, yn1, pw5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // ac2, yn1
    public zg7 getCurrentPosition() {
        return null;
    }

    @Override // yn1
    public wd2 getItemType() {
        return wd2.M;
    }

    @Override // ac2, yn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // ac2, yn1, pw5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // ac2
    public final q8 j0(hh7 hh7Var, boolean z) {
        qxb qxbVar = this.H0;
        if (qxbVar == null) {
            qxbVar = new qxb(getCurrentAccount(), this, getResourcesProvider());
            this.H0 = qxbVar;
        }
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) hh7Var.k.action;
        qxbVar.e = tL_messageActionSuggestBirthday.birthday;
        vmd vmdVar = new vmd(TextUtils.concat(hh7Var.v, ":"), 13.0f, null);
        vmdVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        vmdVar.a();
        vmdVar.o(qxbVar.getWidth() - an.M(32.0f));
        qxbVar.f = vmdVar;
        int i = (tL_messageActionSuggestBirthday.birthday.flags & 1) != 0 ? 3 : 2;
        vmd[] vmdVarArr = new vmd[i];
        qxbVar.g = vmdVarArr;
        qxbVar.h = new vmd[i];
        vmdVarArr[0] = new vmd(oo6.M0(2131751597, null), 11.0f, null);
        qxbVar.h[0] = new vmd(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, an.o());
        qxbVar.g[1] = new vmd(oo6.M0(2131751596, null), 11.0f, null);
        vmd[] vmdVarArr2 = qxbVar.h;
        int i2 = tL_messageActionSuggestBirthday.birthday.month - 1;
        vmdVarArr2[1] = new vmd((i2 < 0 || i2 >= 12) ? String.valueOf(i2) : oo6.M0(new int[]{2131748728, 2131750752, 2131748322, 2131754126, 2131748301, 2131748706, 2131748708, 2131753849, 2131745121, 2131747395, 2131747400, 2131751528}[i2], null), 11.0f, an.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            qxbVar.g[2] = new vmd(oo6.M0(2131751592, null), 11.0f, null);
            qxbVar.h[2] = new vmd(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, an.o());
        }
        qxbVar.i = !hh7Var.a4();
        bqd bqdVar = qxbVar.c;
        qxbVar.l.setColor(fqd.q1(0.12f, bqdVar != null ? bqdVar.a() : fqd.I.o() ? -1 : -16777216));
        qxbVar.j = new vmd(oo6.M0(2131743844, null), 14.0f, an.o());
        return this.H0;
    }
}
