// default package

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wp9 extends r4 {
    public final /* synthetic */ byte d = 1;
    public final Object e;

    public wp9(xp9 xp9Var) {
        this.e = xp9Var;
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
        mb8 mb8Var;
        switch (this.d) {
            case 1:
                j5d j5dVar = (j5d) this.e;
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(j5d.class.getName());
                mb8 mb8Var2 = j5dVar.e;
                if (mb8Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (mb8Var = j5dVar.e) != null) {
                    accessibilityEvent.setItemCount(mb8Var.b());
                    accessibilityEvent.setFromIndex(j5dVar.f);
                    accessibilityEvent.setToIndex(j5dVar.f);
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
                xp9 xp9Var = (xp9) obj;
                boolean e = xp9Var.e();
                RecyclerView recyclerView = xp9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(j5d.class.getName());
                j5d j5dVar = (j5d) obj;
                mb8 mb8Var = j5dVar.e;
                accessibilityNodeInfo.setScrollable(mb8Var != null && mb8Var.b() > 1);
                if (j5dVar.canScrollHorizontally(1)) {
                    v4Var.a(TLObject.FLAG_12);
                }
                if (j5dVar.canScrollHorizontally(-1)) {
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
                xp9 xp9Var = (xp9) obj;
                if (!super.d(view, i, bundle)) {
                    boolean e = xp9Var.e();
                    RecyclerView recyclerView = xp9Var.d;
                    if (!e && recyclerView.getLayoutManager() != null) {
                        em2 em2Var = recyclerView.getLayoutManager().b.b;
                    }
                    break;
                }
                break;
            default:
                j5d j5dVar = (j5d) obj;
                if (!super.d(view, i, bundle)) {
                    if (i == 4096) {
                        if (j5dVar.canScrollHorizontally(1)) {
                            j5dVar.setCurrentItem(j5dVar.f + 1);
                            break;
                        }
                    } else if (i == 8192 && j5dVar.canScrollHorizontally(-1)) {
                        j5dVar.setCurrentItem(j5dVar.f - 1);
                        break;
                    }
                    break;
                }
                break;
        }
        return false;
    }

    public wp9(j5d j5dVar) {
        this.e = j5dVar;
    }
}
