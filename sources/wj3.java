// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wj3 extends bz1 {
    public final /* synthetic */ byte C0 = 4;
    public final /* synthetic */ Object D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj3(tm9 tm9Var, Context context, wue wueVar) {
        super(R.drawable.send_plane_24, wueVar, context, true);
        this.D0 = tm9Var;
    }

    @Override // bz1
    public final boolean b() {
        switch (this.C0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((zk9) this.D0).p0();
            default:
                return super.b();
        }
    }

    @Override // bz1
    public final boolean f() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 2:
                if (((zk9) obj).P0 || this.w > 0) {
                    break;
                }
                break;
            case 3:
                if (((tm9) obj).d0 || this.w > 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // bz1
    public final int getFillColor() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 1:
                int i = ave.ig;
                Drawable[] drawableArr = PhotoViewer.m9;
                return ((PhotoViewer) obj).x0(i);
            case 4:
                return ave.u0(ave.M5, ((bia) obj).K0);
            default:
                return super.getFillColor();
        }
    }

    @Override // bz1
    public final boolean j() {
        switch (this.C0) {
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
        switch (this.C0) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(rf6.G(((jl3) this.D0).N2.size(), "AccDescrShareInChats", new Object[0]));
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
    public wj3(zk9 zk9Var, Context context, int i, wue wueVar) {
        super(i, wueVar, context, true);
        this.D0 = zk9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj3(bia biaVar, Context context, wue wueVar) {
        super(R.drawable.send_plane_24, wueVar, context, false);
        this.D0 = biaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj3(jl3 jl3Var, Context context, wue wueVar) {
        super(R.drawable.send_plane_24, wueVar, context, false);
        this.D0 = jl3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj3(PhotoViewer photoViewer, Context context, wue wueVar) {
        super(R.drawable.send_plane_24, wueVar, context, false);
        this.D0 = photoViewer;
    }
}
