// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class xwc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xwc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((axc) obj).f();
                break;
            case 1:
                wyc wycVar = (wyc) obj;
                if (wycVar.S0 == animator) {
                    wycVar.S0 = null;
                    break;
                }
                break;
            case 2:
                uyc uycVar = (uyc) obj;
                uycVar.n = false;
                uycVar.r = null;
                uycVar.c.setLayerType(0, null);
                break;
            case 3:
                dzc dzcVar = (dzc) obj;
                dzcVar.O = 0.0f;
                dzcVar.P = 0.0f;
                dzcVar.c0 = null;
                break;
            case 4:
                c0d c0dVar = (c0d) obj;
                c0dVar.J = null;
                c0dVar.j0 = 1.0f;
                c0dVar.i0 = 0.0f;
                c0dVar.h0 = 0.0f;
                c0dVar.b();
                break;
            case 5:
                o1d o1dVar = (o1d) obj;
                EditTextBoldCursor editTextBoldCursor = o1dVar.b;
                if (o1dVar.s == animator) {
                    o1dVar.s = null;
                    o1dVar.a.setVisibility(o1dVar.E ? 4 : 0);
                    editTextBoldCursor.setVisibility(o1dVar.E ? 0 : 4);
                    if (o1dVar.E && !o1dVar.F) {
                        editTextBoldCursor.requestFocus();
                        ul.G3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 6:
                d2d d2dVar = (d2d) obj;
                d2dVar.n = null;
                d2dVar.d.setVisibility(d2dVar.x ? 4 : 0);
                d2dVar.f.setVisibility(d2dVar.y ? 0 : 4);
                break;
            case 7:
                ((v6d) obj).f0 = null;
                break;
            case 8:
                ((w7d) ((kv) obj).b).c.setVisibility(4);
                break;
            default:
                ((dcd) obj).L = null;
                break;
        }
    }
}
