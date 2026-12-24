// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class xk3 extends b02 {
    public final /* synthetic */ Object A0;
    public final /* synthetic */ byte z0 = 3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk3(mt9 mt9Var, Context context, k0c k0cVar) {
        super(R.drawable.send_plane_24, k0cVar, context, true);
        this.A0 = mt9Var;
    }

    @Override // b02
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((sr9) this.A0).i0();
            default:
                return super.b();
        }
    }

    @Override // b02
    public final boolean d() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 2:
                if (((sr9) obj).M0 || this.w > 0) {
                    break;
                }
                break;
            case 3:
                if (((mt9) obj).a0 || this.w > 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // b02
    public final int getFillColor() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 1:
                int i = p0c.ig;
                Drawable[] drawableArr = PhotoViewer.f9;
                return ((PhotoViewer) obj).z0(i);
            case 4:
                return p0c.u0(p0c.M5, ((tpa) obj).H0);
            default:
                return super.getFillColor();
        }
    }

    @Override // b02
    public final boolean j() {
        switch (this.z0) {
            case 0:
            case 1:
            case 4:
                return true;
            case 2:
            case 3:
            default:
                return super.j();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.z0) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(wi6.G(((om3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk3(sr9 sr9Var, Context context, int i, k0c k0cVar) {
        super(i, k0cVar, context, true);
        this.A0 = sr9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk3(tpa tpaVar, Context context, k0c k0cVar) {
        super(R.drawable.send_plane_24, k0cVar, context, false);
        this.A0 = tpaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk3(om3 om3Var, Context context, k0c k0cVar) {
        super(R.drawable.send_plane_24, k0cVar, context, false);
        this.A0 = om3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk3(PhotoViewer photoViewer, Context context, k0c k0cVar) {
        super(R.drawable.send_plane_24, k0cVar, context, false);
        this.A0 = photoViewer;
    }
}
