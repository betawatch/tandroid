// default package

import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ws1 extends f31 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ wf2 f;
    public final /* synthetic */ rx1 g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ws1(rx1 rx1Var, int i, Object obj, wf2 wf2Var, byte b) {
        this.d = b;
        this.g = rx1Var;
        this.e = i;
        this.h = obj;
        this.f = wf2Var;
    }

    @Override // f31
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    an.i3(new bf((Object) this, this.e, (byte) 15), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    an.i3(new bf((Object) this, this.e, (byte) 18), 240L);
                    break;
                }
                break;
        }
    }

    @Override // f31
    public final void d() {
        byte b = this.d;
        wf2 wf2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        rx1 rx1Var = this.g;
        switch (b) {
            case 0:
                rx1Var.Gc = i;
                rx1Var.Hc = 1;
                rx1Var.Ic = (CharacterStyle) obj;
                wf2Var.invalidate();
                break;
            default:
                rx1Var.Gc = i;
                rx1Var.Hc = 3;
                rx1Var.Jc = (String) obj;
                wf2Var.invalidate();
                break;
        }
    }
}
