// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zte implements fz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fue b;

    public /* synthetic */ zte(fue fueVar, byte b) {
        this.a = b;
        this.b = fueVar;
    }

    @Override // fz3
    public final void a(a8b a8bVar, float f, float f2) {
        byte b = this.a;
        fue fueVar = this.b;
        switch (b) {
            case 0:
                fueVar.C = f;
                fueVar.a.invalidate();
                break;
            case 1:
                fueVar.c0 = f;
                ik2 ik2Var = fueVar.a;
                ik2Var.invalidate();
                if (ik2Var.getParent() instanceof View) {
                    ((View) ik2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                fueVar.a0 = f;
                ik2 ik2Var2 = fueVar.a;
                ik2Var2.invalidate();
                if (ik2Var2.getParent() instanceof View) {
                    ((View) ik2Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
