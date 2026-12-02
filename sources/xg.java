// default package

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ ViewGroup f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ xg(FrameLayout frameLayout, atb atbVar, yx0 yx0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, yc7 yc7Var) {
        this.c = frameLayout;
        this.d = atbVar;
        this.e = yx0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = yc7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.r;
        Object obj2 = this.n;
        Object obj3 = this.h;
        int[] iArr = this.b;
        ViewGroup viewGroup = this.f;
        KeyEvent.Callback callback = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                et3 et3Var = (et3) obj2;
                sed sedVar = (sed) obj;
                ((boolean[]) obj5)[0] = false;
                int c = (int) (ij.c(null, (pu7) obj4, (pu7) callback, (pu7) viewGroup, (pu7) obj3) / 1000);
                int i = iArr[0];
                fv3 fv3Var = (fv3) et3Var.c;
                int i2 = et3Var.a;
                int i3 = et3Var.b;
                Editable text = fv3Var.getText();
                wrb wrbVar = new wrb();
                wrbVar.a |= 128;
                wrbVar.b = i2;
                wrbVar.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = c;
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new mq4(text.subSequence(i2, i3).toString(), wrbVar, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                dv3 dv3Var = fv3Var.U1;
                if (dv3Var != null) {
                    dv3Var.p();
                }
                ((yx0) sedVar.a).w0.run();
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                atb atbVar = (atb) obj4;
                yx0 yx0Var = (yx0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                yc7 yc7Var = (yc7) obj;
                byte b2 = 2;
                if (dgc.h(dgc.t0).p()) {
                    hx5 I = hx5.I(yx0Var.c, atbVar, frameLayout2);
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        I.b(0, strArr[i4], new li7(iArr2, iArr[i4], yc7Var, b2), false);
                    }
                    I.i = (byte) 1;
                    I.c0();
                    break;
                } else {
                    new p31(frameLayout, atbVar).Q(R.raw.star_premium_2, 36, gl.O2(ue6.M0(2131748240, null), -1, 2, new jc((byte) 1), null)).j();
                    break;
                }
        }
    }

    public /* synthetic */ xg(boolean[] zArr, pu7 pu7Var, pu7 pu7Var2, pu7 pu7Var3, pu7 pu7Var4, et3 et3Var, int[] iArr, sed sedVar) {
        this.c = zArr;
        this.d = pu7Var;
        this.e = pu7Var2;
        this.f = pu7Var3;
        this.h = pu7Var4;
        this.n = et3Var;
        this.b = iArr;
        this.r = sedVar;
    }
}
