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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class y4 extends AccessibilityNodeProvider {
    public final /* synthetic */ byte a = 1;
    public final Object b;

    public y4(pk6 pk6Var) {
        this.b = pk6Var;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        xq8 xq8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                x4 f = ((pk6) obj).f(i);
                if (f != null) {
                    return f.a;
                }
                return null;
            default:
                int[] iArr = {0, 0};
                ar8 ar8Var = (ar8) obj;
                ArrayList arrayList = ar8Var.a;
                ar8Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(ar8Var);
                    ar8Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(ar8Var, ((xq8) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        xq8Var = null;
                    } else if (((xq8) arrayList.get(i3)).a == i) {
                        xq8Var = (xq8) arrayList.get(i3);
                    } else {
                        i3++;
                    }
                }
                if (xq8Var == null) {
                    return null;
                }
                RectF rectF = xq8Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(ar8Var, i);
                obtain2.setParent(ar8Var);
                obtain2.setPackageName(ar8Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(xq8Var.l.i());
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
                ((pk6) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                x4 l = ((pk6) this.b).l(i);
                if (l == null) {
                    return null;
                }
                return l.a;
            default:
                return super.findFocus(i);
        }
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i, int i2, Bundle bundle) {
        xq8 xq8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((pk6) obj).z(i, i2, bundle);
            default:
                ar8 ar8Var = (ar8) obj;
                ArrayList arrayList = ar8Var.a;
                if (i == -1) {
                    return ar8Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        xq8Var = null;
                    } else if (((xq8) arrayList.get(i3)).a == i) {
                        xq8Var = (xq8) arrayList.get(i3);
                    } else {
                        i3++;
                    }
                }
                if (xq8Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) ar8Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(ar8Var.getContext().getPackageName());
                            obtain.setSource(ar8Var, i);
                            if (ar8Var.getParent() != null) {
                                ar8Var.getParent().requestSendAccessibilityEvent(ar8Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        zq8 zq8Var = ar8Var.y;
                        if (zq8Var != null) {
                            ProfileActivity profileActivity = ((br8) zq8Var).b;
                            RectF rectF = ProfileActivity.o7;
                            profileActivity.Q2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public y4(ar8 ar8Var) {
        this.b = ar8Var;
    }
}
