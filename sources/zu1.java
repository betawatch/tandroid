// default package

import android.text.style.CharacterStyle;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zu1 extends k21 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ View e;
    public final /* synthetic */ Object f;

    public zu1(cv1 cv1Var, hn1 hn1Var) {
        this.f = cv1Var;
        this.e = hn1Var;
    }

    @Override // k21
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    cm.g3(new bl1(this, (hn1) view, (byte) 21), 250L);
                    break;
                }
                break;
            default:
                if (!z) {
                    cm.g3(new vf7((mi6) view, (byte) 21), 240L);
                    break;
                }
                break;
        }
    }

    @Override // k21
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        View view = this.e;
        switch (b) {
            case 0:
                iv1 iv1Var = ((cv1) obj).a;
                hn1 hn1Var = (hn1) view;
                iv1Var.U.Bc = hn1Var.getMessageObject().f1();
                zw1 zw1Var = iv1Var.U;
                zw1Var.Cc = 4;
                zw1Var.Dc = null;
                hn1Var.getMessageObject().r = true;
                hn1Var.invalidate();
                break;
            default:
                ((mi6) view).setLoading((CharacterStyle) obj);
                break;
        }
    }

    public zu1(mi6 mi6Var, CharacterStyle characterStyle) {
        this.e = mi6Var;
        this.f = characterStyle;
    }
}
