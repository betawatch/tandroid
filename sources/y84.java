// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class y84 extends tm6 {
    public final /* synthetic */ z84 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y84(z84 z84Var) {
        super((byte) 2);
        this.f = z84Var;
    }

    @Override // tm6
    public final boolean D(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        z84 z84Var = this.f;
        View view = z84Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = fqf.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (z84Var.l != i) {
                    return false;
                }
                z84Var.l = TLObject.FLAG_31;
                z84Var.m(i, 8);
                return true;
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    return z84Var.k(i, i2);
                }
                if (z84Var.k != i) {
                    return false;
                }
                z84Var.k = TLObject.FLAG_31;
                view.invalidate();
                z84Var.m(i, 65536);
                return true;
            }
            AccessibilityManager accessibilityManager = z84Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = z84Var.k) != i) {
                if (i4 != Integer.MIN_VALUE) {
                    z84Var.k = TLObject.FLAG_31;
                    view.invalidate();
                    z84Var.m(i4, 65536);
                }
                z84Var.k = i;
                view.invalidate();
                z84Var.m(i, 32768);
                return true;
            }
        } else if ((view.isFocused() || view.requestFocus()) && (i3 = z84Var.l) != i) {
            if (i3 != Integer.MIN_VALUE) {
                z84Var.l = TLObject.FLAG_31;
                z84Var.m(i3, 8);
            }
            z84Var.l = i;
            z84Var.m(i, 8);
            return true;
        }
        return false;
    }

    @Override // tm6
    public final x4 l(int i) {
        return new x4(AccessibilityNodeInfo.obtain(this.f.j(i).a));
    }

    @Override // tm6
    public final x4 z(int i) {
        z84 z84Var = this.f;
        int i2 = i == 2 ? z84Var.k : z84Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return l(i2);
    }
}
