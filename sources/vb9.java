// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vb9 extends r4 {
    public final /* synthetic */ byte d = 1;
    public final Object e;

    public vb9(wb9 wb9Var) {
        this.e = wb9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        if (r1.b() <= 1) goto L10;
     */
    @Override // r4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, AccessibilityEvent accessibilityEvent) {
        boolean z;
        yx7 yx7Var;
        switch (this.d) {
            case 1:
                emc emcVar = (emc) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(emc.class.getName());
                yx7 yx7Var2 = emcVar.e;
                if (yx7Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (yx7Var = emcVar.e) != null) {
                    accessibilityEvent.setItemCount(yx7Var.b());
                    accessibilityEvent.setFromIndex(emcVar.f);
                    accessibilityEvent.setToIndex(emcVar.f);
                    break;
                }
                break;
            default:
                super.b(view, accessibilityEvent);
                break;
        }
    }

    @Override // r4
    public final void c(View view, v4 v4Var) {
        byte b = this.d;
        Object obj = this.e;
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        switch (b) {
            case 0:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, v4Var.a);
                wb9 wb9Var = (wb9) obj;
                boolean e = wb9Var.e();
                RecyclerView recyclerView = wb9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(emc.class.getName());
                emc emcVar = (emc) obj;
                yx7 yx7Var = emcVar.e;
                accessibilityNodeInfo.setScrollable(yx7Var != null && yx7Var.b() > 1);
                if (emcVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (emcVar.canScrollHorizontally(-1)) {
                    v4Var.a(TLObject.FLAG_13);
                    break;
                }
                break;
        }
    }

    @Override // r4
    public final boolean d(View view, int i, Bundle bundle) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                wb9 wb9Var = (wb9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = wb9Var.e();
                    RecyclerView recyclerView = wb9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        xh2 xh2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                emc emcVar = (emc) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (emcVar.canScrollHorizontally(1)) {
                            emcVar.setCurrentItem(emcVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && emcVar.canScrollHorizontally(-1)) {
                        emcVar.setCurrentItem(emcVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public vb9(emc emcVar) {
        this.e = emcVar;
    }
}
