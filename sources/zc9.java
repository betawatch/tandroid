// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zc9 extends r4 {
    public final /* synthetic */ byte d = 0;
    public final Object e;

    public zc9(ad9 ad9Var) {
        this.e = ad9Var;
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
        cz7 cz7Var;
        switch (this.d) {
            case 1:
                hnc hncVar = (hnc) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(hnc.class.getName());
                cz7 cz7Var2 = hncVar.e;
                if (cz7Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (cz7Var = hncVar.e) != null) {
                    accessibilityEvent.setItemCount(cz7Var.b());
                    accessibilityEvent.setFromIndex(hncVar.f);
                    accessibilityEvent.setToIndex(hncVar.f);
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
                ad9 ad9Var = (ad9) obj;
                boolean e = ad9Var.e();
                RecyclerView recyclerView = ad9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(hnc.class.getName());
                hnc hncVar = (hnc) obj;
                cz7 cz7Var = hncVar.e;
                accessibilityNodeInfo.setScrollable(cz7Var != null && cz7Var.b() > 1);
                if (hncVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (hncVar.canScrollHorizontally(-1)) {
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
                ad9 ad9Var = (ad9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = ad9Var.e();
                    RecyclerView recyclerView = ad9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        qi2 qi2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                hnc hncVar = (hnc) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (hncVar.canScrollHorizontally(1)) {
                            hncVar.setCurrentItem(hncVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && hncVar.canScrollHorizontally(-1)) {
                        hncVar.setCurrentItem(hncVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public zc9(hnc hncVar) {
        this.e = hncVar;
    }
}
