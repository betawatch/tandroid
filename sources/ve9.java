// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ve9 extends r4 {
    public final /* synthetic */ byte d = 1;
    public final Object e;

    public ve9(we9 we9Var) {
        this.e = we9Var;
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
        a18 a18Var;
        switch (this.d) {
            case 1:
                vpc vpcVar = (vpc) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(vpc.class.getName());
                a18 a18Var2 = vpcVar.e;
                if (a18Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (a18Var = vpcVar.e) != null) {
                    accessibilityEvent.setItemCount(a18Var.b());
                    accessibilityEvent.setFromIndex(vpcVar.f);
                    accessibilityEvent.setToIndex(vpcVar.f);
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
                we9 we9Var = (we9) obj;
                boolean e = we9Var.e();
                RecyclerView recyclerView = we9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(vpc.class.getName());
                vpc vpcVar = (vpc) obj;
                a18 a18Var = vpcVar.e;
                accessibilityNodeInfo.setScrollable(a18Var != null && a18Var.b() > 1);
                if (vpcVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (vpcVar.canScrollHorizontally(-1)) {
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
                we9 we9Var = (we9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = we9Var.e();
                    RecyclerView recyclerView = we9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        dj2 dj2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                vpc vpcVar = (vpc) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (vpcVar.canScrollHorizontally(1)) {
                            vpcVar.setCurrentItem(vpcVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && vpcVar.canScrollHorizontally(-1)) {
                        vpcVar.setCurrentItem(vpcVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public ve9(vpc vpcVar) {
        this.e = vpcVar;
    }
}
