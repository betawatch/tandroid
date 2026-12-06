// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class xh0 extends ns4 {
    public int P = -1;

    public final boolean w(int i, String[] strArr, int[] iArr) {
        if (iArr == null) {
            iArr = new int[0];
        }
        if (strArr == null) {
            strArr = new String[0];
        }
        boolean z = iArr.length > 0 && iArr[0] == 0;
        if (i == 104) {
            if (!z) {
                y(R.raw.permission_request_camera, fg6.M0(2131742879, null));
                return true;
            }
            td5 td5Var = td5.o5;
            if (td5Var != null) {
                td5Var.n1.callOnClick();
                return true;
            }
        } else {
            if (i == 4 || i == 151) {
                if (z) {
                    rr5.z().e(null);
                    return true;
                }
                y(R.raw.permission_request_folder, i == 151 ? fg6.M0(2131746976, null) : fg6.M0(2131746974, null));
                return true;
            }
            if (i == 5) {
                if (z) {
                    nx2.r(this.P).l();
                    return true;
                }
                y(R.raw.permission_request_contacts, fg6.M0(2131746981, null));
                return false;
            }
            if (i == 3 || i == 150) {
                int min = Math.min(strArr.length, iArr.length);
                boolean z2 = true;
                boolean z3 = true;
                for (int i2 = 0; i2 < min; i2++) {
                    if ("android.permission.RECORD_AUDIO".equals(strArr[i2])) {
                        z2 = iArr[i2] == 0;
                    } else if ("android.permission.CAMERA".equals(strArr[i2])) {
                        z3 = iArr[i2] == 0;
                    }
                }
                if (i == 150 && (!z2 || !z3)) {
                    y(R.raw.permission_request_camera, fg6.M0(2131746984, null));
                    return true;
                }
                if (!z2) {
                    y(R.raw.permission_request_microphone, fg6.M0(2131746986, null));
                    return true;
                }
                if (!z3) {
                    y(R.raw.permission_request_camera, fg6.M0(2131746983, null));
                    return true;
                }
                if (fma.u0) {
                    CameraController.getInstance().initCamera(null);
                }
                return false;
            }
            if (i != 18 && i != 19 && i != 20 && i != 22) {
                int i3 = yt7.B4;
                int i4 = yt7.A4;
                if (i == 2) {
                    yt7 e = yt7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e.k(i3, new Object[0]);
                    return true;
                }
                if (i == 211) {
                    yt7 e2 = yt7.e();
                    if (z) {
                        i3 = i4;
                    }
                    e2.k(i3, 1);
                    return true;
                }
            } else if (!z) {
                y(R.raw.permission_request_camera, fg6.M0(2131746983, null));
            }
        }
        return true;
    }

    public final wd x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = svb.L5;
        alertDialog$Builder.l(i, 72, svb.x0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder U2 = ul.U2(str);
        wd wdVar = alertDialog$Builder.a;
        wdVar.U = U2;
        alertDialog$Builder.j(fg6.M0(2131746975, null), new wh0(this, (byte) 0));
        alertDialog$Builder.g(fg6.M0(2131751730, null), null);
        return wdVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}
