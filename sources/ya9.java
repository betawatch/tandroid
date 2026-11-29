// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ya9 extends r4 {
    public final /* synthetic */ byte d = 1;
    public final Object e;

    public ya9(za9 za9Var) {
        this.e = za9Var;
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
        bx7 bx7Var;
        switch (this.d) {
            case 1:
                hlc hlcVar = (hlc) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(hlc.class.getName());
                bx7 bx7Var2 = hlcVar.e;
                if (bx7Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (bx7Var = hlcVar.e) != null) {
                    accessibilityEvent.setItemCount(bx7Var.b());
                    accessibilityEvent.setFromIndex(hlcVar.f);
                    accessibilityEvent.setToIndex(hlcVar.f);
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
                za9 za9Var = (za9) obj;
                boolean e = za9Var.e();
                RecyclerView recyclerView = za9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(hlc.class.getName());
                hlc hlcVar = (hlc) obj;
                bx7 bx7Var = hlcVar.e;
                accessibilityNodeInfo.setScrollable(bx7Var != null && bx7Var.b() > 1);
                if (hlcVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (hlcVar.canScrollHorizontally(-1)) {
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
                za9 za9Var = (za9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = za9Var.e();
                    RecyclerView recyclerView = za9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        vi2 vi2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                hlc hlcVar = (hlc) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (hlcVar.canScrollHorizontally(1)) {
                            hlcVar.setCurrentItem(hlcVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && hlcVar.canScrollHorizontally(-1)) {
                        hlcVar.setCurrentItem(hlcVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public ya9(hlc hlcVar) {
        this.e = hlcVar;
    }
}
