// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v72 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v72(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        byte b = this.a;
        boolean z = false;
        z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((c82) obj).e0();
                break;
            case 1:
                z87 z87Var = (z87) obj;
                if (!z87Var.t0 && (view2 instanceof EditText)) {
                    hl.u1(z87Var.S);
                    hl.e3(new l87(z87Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((nk9) obj).A0();
                break;
            case 3:
                em9 em9Var = (em9) obj;
                if (view2 != null && em9Var.G(view2) != null) {
                    z = true;
                }
                em9Var.i3 = z;
                if (view2 instanceof tj9) {
                    em9Var.T3 = (tj9) view2;
                    break;
                }
                break;
            default:
                np9 np9Var = (np9) obj;
                np9Var.z();
                pp9 pp9Var = np9Var.w;
                if (pp9Var != null) {
                    pp9Var.invalidate();
                    break;
                }
                break;
        }
    }
}
