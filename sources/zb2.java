// default package

import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zb2 extends bc2 {
    public xyb H0;

    @Override // bc2, zn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // bc2, zn1, rw5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // bc2, zn1
    public nh7 getCurrentPosition() {
        return null;
    }

    @Override // zn1
    public xd2 getItemType() {
        return xd2.M;
    }

    @Override // bc2, zn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // bc2, zn1, rw5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // bc2
    public final q8 j0(vh7 vh7Var, boolean z) {
        xyb xybVar = this.H0;
        if (xybVar == null) {
            xybVar = new xyb(getCurrentAccount(), this, getResourcesProvider());
            this.H0 = xybVar;
        }
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) vh7Var.k.action;
        xybVar.e = tL_messageActionSuggestBirthday.birthday;
        eod eodVar = new eod(TextUtils.concat(vh7Var.v, ":"), 13.0f, null);
        eodVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        eodVar.a();
        eodVar.o(xybVar.getWidth() - an.M(32.0f));
        xybVar.f = eodVar;
        int i = (tL_messageActionSuggestBirthday.birthday.flags & 1) != 0 ? 3 : 2;
        eod[] eodVarArr = new eod[i];
        xybVar.g = eodVarArr;
        xybVar.h = new eod[i];
        eodVarArr[0] = new eod(qo6.M0(2131751597, null), 11.0f, null);
        xybVar.h[0] = new eod(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, an.o());
        xybVar.g[1] = new eod(qo6.M0(2131751596, null), 11.0f, null);
        eod[] eodVarArr2 = xybVar.h;
        int i2 = tL_messageActionSuggestBirthday.birthday.month - 1;
        eodVarArr2[1] = new eod((i2 < 0 || i2 >= 12) ? String.valueOf(i2) : qo6.M0(new int[]{2131748728, 2131750752, 2131748322, 2131754126, 2131748301, 2131748706, 2131748708, 2131753849, 2131745121, 2131747395, 2131747400, 2131751528}[i2], null), 11.0f, an.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            xybVar.g[2] = new eod(qo6.M0(2131751592, null), 11.0f, null);
            xybVar.h[2] = new eod(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, an.o());
        }
        xybVar.i = !vh7Var.a4();
        krd krdVar = xybVar.c;
        xybVar.l.setColor(ord.q1(0.12f, krdVar != null ? krdVar.a() : ord.I.o() ? -1 : -16777216));
        xybVar.j = new eod(qo6.M0(2131743844, null), 14.0f, an.o());
        return this.H0;
    }
}
