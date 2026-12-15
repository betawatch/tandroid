// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zwc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zwc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                ((axc) this.b).c.e();
                bm.N3(((axc) this.b).a);
                if (((axc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((axc) this.b).a.getSystemService("window");
                    ((axc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((axc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    break;
                }
                break;
            case 1:
                gxc gxcVar = (gxc) this.b;
                AnimatorSet animatorSet = gxcVar.R;
                gxcVar.K = false;
                gxcVar.U.e = false;
                if (gxcVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                gxcVar.c();
                break;
            case 2:
                ((oxc) this.b).e.setVisibility(8);
                break;
            case 3:
                ((mzc) this.b).o();
                break;
            case 4:
                i1d i1dVar = (i1d) this.b;
                if (i1dVar.S0 == animator) {
                    i1dVar.S0 = null;
                    break;
                }
                break;
            case 5:
                g1d g1dVar = (g1d) this.b;
                g1dVar.n = false;
                g1dVar.r = null;
                g1dVar.c.setLayerType(0, null);
                break;
            case 6:
                o1d o1dVar = (o1d) this.b;
                o1dVar.O = 0.0f;
                o1dVar.P = 0.0f;
                o1dVar.c0 = null;
                break;
            case 7:
                o2d o2dVar = (o2d) this.b;
                o2dVar.J = null;
                o2dVar.j0 = 1.0f;
                o2dVar.i0 = 0.0f;
                o2dVar.h0 = 0.0f;
                o2dVar.b();
                break;
            case 8:
                c4d c4dVar = (c4d) this.b;
                EditTextBoldCursor editTextBoldCursor = c4dVar.b;
                if (c4dVar.s == animator) {
                    c4dVar.s = null;
                    c4dVar.a.setVisibility(c4dVar.E ? 4 : 0);
                    editTextBoldCursor.setVisibility(c4dVar.E ? 0 : 4);
                    if (c4dVar.E && !c4dVar.F) {
                        editTextBoldCursor.requestFocus();
                        bm.H3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 9:
                s4d s4dVar = (s4d) this.b;
                s4dVar.n = null;
                s4dVar.d.setVisibility(s4dVar.x ? 4 : 0);
                s4dVar.f.setVisibility(s4dVar.y ? 0 : 4);
                break;
            case 10:
                ((k9d) this.b).f0 = null;
                break;
            case 11:
                ((lad) ((pv) this.b).b).c.setVisibility(4);
                break;
            default:
                ((qed) this.b).L = null;
                break;
        }
    }
}
