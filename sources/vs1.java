// default package

import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vs1 extends e31 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ vf2 f;
    public final /* synthetic */ qx1 g;
    public final /* synthetic */ Object h;

    public /* synthetic */ vs1(qx1 qx1Var, int i, Object obj, vf2 vf2Var, byte b) {
        this.d = b;
        this.g = qx1Var;
        this.e = i;
        this.h = obj;
        this.f = vf2Var;
    }

    @Override // e31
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

    @Override // e31
    public final void d() {
        byte b = this.d;
        vf2 vf2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        qx1 qx1Var = this.g;
        switch (b) {
            case 0:
                qx1Var.Gc = i;
                qx1Var.Hc = 1;
                qx1Var.Ic = (CharacterStyle) obj;
                vf2Var.invalidate();
                break;
            default:
                qx1Var.Gc = i;
                qx1Var.Hc = 3;
                qx1Var.Jc = (String) obj;
                vf2Var.invalidate();
                break;
        }
    }
}
