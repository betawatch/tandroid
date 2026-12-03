// default package

import android.app.Activity;
import java.io.IOException;
import java.util.Locale;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf implements md, kv2 {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zf(wp wpVar, je6 je6Var, gx6 gx6Var, IOException iOException, boolean z) {
        this.c = wpVar;
        this.d = je6Var;
        this.e = gx6Var;
        this.f = iOException;
        this.b = z;
    }

    @Override // kv2
    public final void accept(Object obj) {
        wp wpVar = (wp) this.c;
        ((w37) obj).w(wpVar.b, (s37) wpVar.c, (je6) this.d, (gx6) this.e, (IOException) this.f, this.b);
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                fv7 fv7Var = (fv7) obj4;
                fv7 fv7Var2 = (fv7) obj3;
                fv7 fv7Var3 = (fv7) obj2;
                jf jfVar = (jf) obj;
                if (z) {
                    qj.d(fv7Var, fv7Var2, fv7Var3);
                }
                int value = fv7Var3.getValue();
                int value2 = fv7Var2.getValue();
                int value3 = fv7Var.getValue();
                b68 b68Var = (b68) jfVar.c;
                int i3 = jfVar.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) jfVar.d;
                if (i3 == 8) {
                    int[] iArr = b68Var.y;
                    iArr[0] = value;
                    iArr[1] = value2 + 1;
                    iArr[2] = value3;
                }
                editTextBoldCursor.setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(value3), Integer.valueOf(value2 + 1), Integer.valueOf(value)));
                break;
            case 1:
                lv1 lv1Var = (lv1) obj4;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                bw1 bw1Var = lv1Var.a;
                y0 y0Var = new y0(lv1Var, (ld2) obj3, (byte) 26);
                if (!((boolean[]) obj2)[0]) {
                    y0Var.a(Boolean.FALSE);
                    break;
                } else if (!z && (contentsettings == null || !contentsettings.sensitive_can_change)) {
                    y0Var.a(Boolean.TRUE);
                    break;
                } else {
                    Activity parentActivity = bw1Var.getParentActivity();
                    i2 = ((e) bw1Var).currentAccount;
                    ThemeActivity.H0(i2, bw1Var.getResourceProvider(), new y0(lv1Var, y0Var, (byte) 27), parentActivity);
                    break;
                }
            default:
                bw1 bw1Var2 = (bw1) obj;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                ox1 ox1Var = new ox1(bw1Var2, (t87) obj3, (dda) obj4, (TL_keyboard.KeyboardButtonProto) obj2, twoStepVerificationActivity, this.b);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = ox1Var;
                bw1Var2.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    public /* synthetic */ zf(lv1 lv1Var, ld2 ld2Var, boolean[] zArr, boolean z, TL_account.contentSettings contentsettings) {
        this.c = lv1Var;
        this.d = ld2Var;
        this.e = zArr;
        this.b = z;
        this.f = contentsettings;
    }

    public /* synthetic */ zf(dda ddaVar, boolean z, t87 t87Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, bw1 bw1Var) {
        this.c = ddaVar;
        this.b = z;
        this.d = t87Var;
        this.e = keyboardButtonProto;
        this.f = bw1Var;
    }

    public /* synthetic */ zf(boolean z, fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3, jf jfVar) {
        this.b = z;
        this.c = fv7Var;
        this.d = fv7Var2;
        this.e = fv7Var3;
        this.f = jfVar;
    }
}
