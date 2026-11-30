// default package

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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

    public /* synthetic */ xg(FrameLayout frameLayout, kqb kqbVar, nx0 nx0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, va7 va7Var) {
        this.c = frameLayout;
        this.d = kqbVar;
        this.e = nx0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = va7Var;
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
                gs3 gs3Var = (gs3) obj2;
                wbd wbdVar = (wbd) obj;
                ((boolean[]) obj5)[0] = false;
                int c = (int) (ij.c(null, (cs7) obj4, (cs7) callback, (cs7) viewGroup, (cs7) obj3) / 1000);
                int i = iArr[0];
                hu3 hu3Var = (hu3) gs3Var.c;
                int i2 = gs3Var.a;
                int i3 = gs3Var.b;
                Editable text = hu3Var.getText();
                hpb hpbVar = new hpb();
                hpbVar.a |= 128;
                hpbVar.b = i2;
                hpbVar.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = c;
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new lp4(text.subSequence(i2, i3).toString(), hpbVar, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                fu3 fu3Var = hu3Var.U1;
                if (fu3Var != null) {
                    fu3Var.c();
                }
                ((nx0) wbdVar.b).y0.run();
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                kqb kqbVar = (kqb) obj4;
                nx0 nx0Var = (nx0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                va7 va7Var = (va7) obj;
                byte b2 = 2;
                if (pdc.h(pdc.t0).p()) {
                    gv5 I = gv5.I(nx0Var.c, kqbVar, frameLayout2);
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        I.b(0, strArr[i4], new ig7(iArr2, iArr[i4], va7Var, b2), false);
                    }
                    I.i = (byte) 1;
                    I.c0();
                    break;
                } else {
                    new e31(frameLayout, kqbVar).Q(R.raw.star_premium_2, 36, gl.O2(sc6.M0(2131748243, null), -1, 2, new jc((byte) 1), null)).j();
                    break;
                }
        }
    }

    public /* synthetic */ xg(boolean[] zArr, cs7 cs7Var, cs7 cs7Var2, cs7 cs7Var3, cs7 cs7Var4, gs3 gs3Var, int[] iArr, wbd wbdVar) {
        this.c = zArr;
        this.d = cs7Var;
        this.e = cs7Var2;
        this.f = cs7Var3;
        this.h = cs7Var4;
        this.n = gs3Var;
        this.b = iArr;
        this.r = wbdVar;
    }
}
