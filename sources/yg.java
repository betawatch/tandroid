// default package

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yg implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ ViewGroup f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ yg(FrameLayout frameLayout, trb trbVar, nx0 nx0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, xb7 xb7Var) {
        this.c = frameLayout;
        this.d = trbVar;
        this.e = nx0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = xb7Var;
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
                ks3 ks3Var = (ks3) obj2;
                pdd pddVar = (pdd) obj;
                ((boolean[]) obj5)[0] = false;
                int c = (int) (jj.c(null, (kt7) obj4, (kt7) callback, (kt7) viewGroup, (kt7) obj3) / 1000);
                int i = iArr[0];
                lu3 lu3Var = (lu3) ks3Var.c;
                int i2 = ks3Var.a;
                int i3 = ks3Var.b;
                Editable text = lu3Var.getText();
                pqb pqbVar = new pqb();
                pqbVar.a |= 128;
                pqbVar.b = i2;
                pqbVar.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = c;
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new qp4(text.subSequence(i2, i3).toString(), pqbVar, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                ju3 ju3Var = lu3Var.U1;
                if (ju3Var != null) {
                    ju3Var.n();
                }
                ((nx0) pddVar.b).y0.run();
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                trb trbVar = (trb) obj4;
                nx0 nx0Var = (nx0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                xb7 xb7Var = (xb7) obj;
                byte b2 = 2;
                if (wec.h(wec.t0).p()) {
                    jw5 I = jw5.I(nx0Var.c, trbVar, frameLayout2);
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        I.b(0, strArr[i4], new lh7(iArr2, iArr[i4], xb7Var, b2), false);
                    }
                    I.i = (byte) 1;
                    I.c0();
                    break;
                } else {
                    new e31(frameLayout, trbVar).Q(R.raw.star_premium_2, 36, hl.O2(xd6.M0(2131748243, null), -1, 2, new kc((byte) 1), null)).j();
                    break;
                }
        }
    }

    public /* synthetic */ yg(boolean[] zArr, kt7 kt7Var, kt7 kt7Var2, kt7 kt7Var3, kt7 kt7Var4, ks3 ks3Var, int[] iArr, pdd pddVar) {
        this.c = zArr;
        this.d = kt7Var;
        this.e = kt7Var2;
        this.f = kt7Var3;
        this.h = kt7Var4;
        this.n = ks3Var;
        this.b = iArr;
        this.r = pddVar;
    }
}
