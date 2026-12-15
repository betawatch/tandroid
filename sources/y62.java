// default package

import android.provider.Settings;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class y62 extends h72 {
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ChatAttachAlertPhotoLayout c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        super(chatAttachAlertPhotoLayout);
        this.c = chatAttachAlertPhotoLayout;
        this.b = z;
    }

    @Override // ul8, am8
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        chatAttachAlertPhotoLayout.M0();
        chatAttachAlertPhotoLayout.Q(ChatAttachAlertPhotoLayout.Y1.size());
    }

    @Override // ul8, am8
    public final void F() {
        x20 x20Var = this.c.Q;
        int childCount = x20Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = x20Var.getChildAt(i);
            if (childAt instanceof wg8) {
                wg8 wg8Var = (wg8) childAt;
                wg8Var.a.getImageReceiver().v0(true, true);
                wg8Var.k(true);
            }
        }
    }

    @Override // ul8, am8
    public final boolean J() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (!chatAttachAlertPhotoLayout.d.W0) {
            int i = Settings.System.getInt(chatAttachAlertPhotoLayout.getContext().getContentResolver(), "accelerometer_rotation", 0);
            if (this.b || i == 1) {
                return true;
            }
        }
        return false;
    }

    @Override // ul8, am8
    public final void L(int i, bpc bpcVar, boolean z, int i2, int i3, boolean z2) {
        b32 b32Var = this.c.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.X1;
        if (arrayList.isEmpty() || b32Var.W0) {
            return;
        }
        if (bpcVar != null && i >= 0 && i < arrayList.size()) {
            ((wu6) arrayList.get(i)).s = bpcVar;
        }
        e eVar = b32Var.k1;
        if (!(eVar instanceof gw1) || !((gw1) eVar).z()) {
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                wu6 wu6Var = (wu6) ChatAttachAlertPhotoLayout.X1.get(i4);
                if (wu6Var.x <= 0) {
                    bm.e(wu6Var.I);
                }
            }
        }
        b32Var.C();
        PhotoViewer.r0();
        PhotoViewer.r0().P = false;
        PhotoViewer.r0().v2 = false;
        dk.X(b32Var.N2, b32Var.k0(), b32Var.f0() + ChatAttachAlertPhotoLayout.Y1.size(), new t62(this, z2, z, i2));
    }

    @Override // ul8, am8
    public final boolean T() {
        return false;
    }

    @Override // ul8, am8
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        this.c.K0();
    }

    @Override // ul8, am8
    public final boolean h() {
        return this.c.d.W2 != 1;
    }

    @Override // ul8, am8
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.W1;
    }

    @Override // ul8, am8
    public final yt5 k(int i) {
        return null;
    }

    @Override // ul8, am8
    public final void n() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        TextView textView = chatAttachAlertPhotoLayout.B0;
        chatAttachAlertPhotoLayout.F0 = false;
        if (ChatAttachAlertPhotoLayout.W1) {
            b32 b32Var = chatAttachAlertPhotoLayout.d;
            b32Var.d3.C1(0, true, true, 0, 0, 0L, b32Var.w0(), false, 0L);
            return;
        }
        if (!chatAttachAlertPhotoLayout.n0) {
            chatAttachAlertPhotoLayout.H0(false);
        }
        textView.setVisibility(0);
        chatAttachAlertPhotoLayout.K.setVisibility(0);
        textView.setAlpha(1.0f);
        chatAttachAlertPhotoLayout.b1(false);
    }

    @Override // ul8, am8
    public final boolean t() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (chatAttachAlertPhotoLayout.n0 && chatAttachAlertPhotoLayout.e0 != null) {
            bm.g3(new hp1(this, (byte) 25), 1000L);
            chatAttachAlertPhotoLayout.x0.b(false, 0.0f);
            chatAttachAlertPhotoLayout.N0 = 0.0f;
            chatAttachAlertPhotoLayout.e0.setZoom(0.0f);
            CameraController.getInstance().startPreview(chatAttachAlertPhotoLayout.e0.getCameraSession());
        }
        if (chatAttachAlertPhotoLayout.F0) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.X1;
            if (arrayList.size() == 1) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    wu6 wu6Var = (wu6) ChatAttachAlertPhotoLayout.X1.get(i);
                    new File(wu6Var.I).delete();
                    if (wu6Var.h != null) {
                        new File(wu6Var.h).delete();
                    }
                    if (wu6Var.c != null) {
                        new File(wu6Var.c).delete();
                    }
                }
                ChatAttachAlertPhotoLayout.X1.clear();
                ChatAttachAlertPhotoLayout.Z1.clear();
                ChatAttachAlertPhotoLayout.Y1.clear();
                chatAttachAlertPhotoLayout.B0.setVisibility(4);
                chatAttachAlertPhotoLayout.K.setVisibility(8);
                chatAttachAlertPhotoLayout.S.f();
                chatAttachAlertPhotoLayout.M.f();
                chatAttachAlertPhotoLayout.d.m1(0);
            }
        }
        return true;
    }

    @Override // ul8, am8
    public final boolean y() {
        b32 b32Var = this.c.d;
        return (b32Var.G0 || b32Var.I0) ? false : true;
    }
}
