// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class za4 extends kq6 {
    public final /* synthetic */ ab4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za4(ab4 ab4Var) {
        super((byte) 2);
        this.f = ab4Var;
    }

    @Override // kq6
    public final boolean D(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        ab4 ab4Var = this.f;
        View view = ab4Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = cif.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (ab4Var.l != i) {
                    return false;
                }
                ab4Var.l = TLObject.FLAG_31;
                ab4Var.m(i, 8);
                return true;
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    return ab4Var.k(i, i2);
                }
                if (ab4Var.k != i) {
                    return false;
                }
                ab4Var.k = TLObject.FLAG_31;
                view.invalidate();
                ab4Var.m(i, 65536);
                return true;
            }
            AccessibilityManager accessibilityManager = ab4Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = ab4Var.k) != i) {
                if (i4 != Integer.MIN_VALUE) {
                    ab4Var.k = TLObject.FLAG_31;
                    view.invalidate();
                    ab4Var.m(i4, 65536);
                }
                ab4Var.k = i;
                view.invalidate();
                ab4Var.m(i, 32768);
                return true;
            }
        } else if ((view.isFocused() || view.requestFocus()) && (i3 = ab4Var.l) != i) {
            if (i3 != Integer.MIN_VALUE) {
                ab4Var.l = TLObject.FLAG_31;
                ab4Var.m(i3, 8);
            }
            ab4Var.l = i;
            ab4Var.m(i, 8);
            return true;
        }
        return false;
    }

    @Override // kq6
    public final v4 g(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.f.j(i).a));
    }

    @Override // kq6
    public final v4 h(int i) {
        ab4 ab4Var = this.f;
        int i2 = i == 2 ? ab4Var.k : ab4Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return g(i2);
    }
}
