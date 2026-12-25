// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wo9 extends r4 {
    public final /* synthetic */ byte d = 0;
    public final Object e;

    public wo9(xo9 xo9Var) {
        this.e = xo9Var;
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
        na8 na8Var;
        switch (this.d) {
            case 1:
                y3d y3dVar = (y3d) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(y3d.class.getName());
                na8 na8Var2 = y3dVar.e;
                if (na8Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (na8Var = y3dVar.e) != null) {
                    accessibilityEvent.setItemCount(na8Var.b());
                    accessibilityEvent.setFromIndex(y3dVar.f);
                    accessibilityEvent.setToIndex(y3dVar.f);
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
                xo9 xo9Var = (xo9) obj;
                boolean e = xo9Var.e();
                RecyclerView recyclerView = xo9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(y3d.class.getName());
                y3d y3dVar = (y3d) obj;
                na8 na8Var = y3dVar.e;
                accessibilityNodeInfo.setScrollable(na8Var != null && na8Var.b() > 1);
                if (y3dVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (y3dVar.canScrollHorizontally(-1)) {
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
                xo9 xo9Var = (xo9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = xo9Var.e();
                    RecyclerView recyclerView = xo9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        cm2 cm2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                y3d y3dVar = (y3d) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (y3dVar.canScrollHorizontally(1)) {
                            y3dVar.setCurrentItem(y3dVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && y3dVar.canScrollHorizontally(-1)) {
                        y3dVar.setCurrentItem(y3dVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public wo9(y3d y3dVar) {
        this.e = y3dVar;
    }
}
