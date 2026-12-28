// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ya4 extends pp6 {
    public final /* synthetic */ za4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya4(za4 za4Var) {
        super((byte) 2);
        this.f = za4Var;
    }

    @Override // pp6
    public final boolean D(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        za4 za4Var = this.f;
        View view = za4Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = fef.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (za4Var.l != i) {
                    return false;
                }
                za4Var.l = TLObject.FLAG_31;
                za4Var.m(i, 8);
                return true;
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    return za4Var.k(i, i2);
                }
                if (za4Var.k != i) {
                    return false;
                }
                za4Var.k = TLObject.FLAG_31;
                view.invalidate();
                za4Var.m(i, 65536);
                return true;
            }
            AccessibilityManager accessibilityManager = za4Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = za4Var.k) != i) {
                if (i4 != Integer.MIN_VALUE) {
                    za4Var.k = TLObject.FLAG_31;
                    view.invalidate();
                    za4Var.m(i4, 65536);
                }
                za4Var.k = i;
                view.invalidate();
                za4Var.m(i, 32768);
                return true;
            }
        } else if ((view.isFocused() || view.requestFocus()) && (i3 = za4Var.l) != i) {
            if (i3 != Integer.MIN_VALUE) {
                za4Var.l = TLObject.FLAG_31;
                za4Var.m(i3, 8);
            }
            za4Var.l = i;
            za4Var.m(i, 8);
            return true;
        }
        return false;
    }

    @Override // pp6
    public final v4 g(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.f.j(i).a));
    }

    @Override // pp6
    public final v4 h(int i) {
        za4 za4Var = this.f;
        int i2 = i == 2 ? za4Var.k : za4Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return g(i2);
    }
}
