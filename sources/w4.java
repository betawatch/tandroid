// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import android.widget.Button;
import java.util.ArrayList;
import java.util.List;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class w4 extends AccessibilityNodeProvider {
    public final /* synthetic */ byte a = 1;
    public final Object b;

    public w4(vv6 vv6Var) {
        this.b = vv6Var;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        y49 y49Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v4 D = ((vv6) obj).D(i);
                if (D != null) {
                    return D.a;
                }
                return null;
            default:
                int[] iArr = {0, 0};
                b59 b59Var = (b59) obj;
                ArrayList arrayList = b59Var.a;
                b59Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(b59Var);
                    b59Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(b59Var, ((y49) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        y49Var = null;
                    } else if (((y49) arrayList.get(i3)).a == i) {
                        y49Var = (y49) arrayList.get(i3);
                    } else {
                        i3++;
                    }
                }
                if (y49Var == null) {
                    return null;
                }
                RectF rectF = y49Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(b59Var, i);
                obtain2.setParent(b59Var);
                obtain2.setPackageName(b59Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(y49Var.l.i());
                Rect rect = new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                obtain2.setBoundsInParent(rect);
                rect.offset(iArr[0], iArr[1]);
                obtain2.setBoundsInScreen(rect);
                return obtain2;
        }
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final List findAccessibilityNodeInfosByText(String str, int i) {
        switch (this.a) {
            case 0:
                ((vv6) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                v4 E = ((vv6) this.b).E(i);
                if (E == null) {
                    return null;
                }
                return E.a;
            default:
                return super.findFocus(i);
        }
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i, int i2, Bundle bundle) {
        y49 y49Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((vv6) obj).I(i, i2, bundle);
            default:
                b59 b59Var = (b59) obj;
                ArrayList arrayList = b59Var.a;
                if (i == -1) {
                    return b59Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        y49Var = null;
                    } else if (((y49) arrayList.get(i3)).a == i) {
                        y49Var = (y49) arrayList.get(i3);
                    } else {
                        i3++;
                    }
                }
                if (y49Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) b59Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(b59Var.getContext().getPackageName());
                            obtain.setSource(b59Var, i);
                            if (b59Var.getParent() != null) {
                                b59Var.getParent().requestSendAccessibilityEvent(b59Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        a59 a59Var = b59Var.y;
                        if (a59Var != null) {
                            ProfileActivity profileActivity = ((c59) a59Var).b;
                            RectF rectF = ProfileActivity.o7;
                            profileActivity.Q2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public w4(b59 b59Var) {
        this.b = b59Var;
    }
}
