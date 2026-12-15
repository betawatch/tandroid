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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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

    @Override // ol8, ul8
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        chatAttachAlertPhotoLayout.M0();
        chatAttachAlertPhotoLayout.Q(ChatAttachAlertPhotoLayout.Y1.size());
    }

    @Override // ol8, ul8
    public final void F() {
        x20 x20Var = this.c.Q;
        int childCount = x20Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = x20Var.getChildAt(i);
            if (childAt instanceof qg8) {
                qg8 qg8Var = (qg8) childAt;
                qg8Var.a.getImageReceiver().v0(true, true);
                qg8Var.k(true);
            }
        }
    }

    @Override // ol8, ul8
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

    @Override // ol8, ul8
    public final void L(int i, qoc qocVar, boolean z, int i2, int i3, boolean z2) {
        b32 b32Var = this.c.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.X1;
        if (arrayList.isEmpty() || b32Var.W0) {
            return;
        }
        if (qocVar != null && i >= 0 && i < arrayList.size()) {
            ((qu6) arrayList.get(i)).s = qocVar;
        }
        e eVar = b32Var.k1;
        if (!(eVar instanceof gw1) || !((gw1) eVar).z()) {
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                qu6 qu6Var = (qu6) ChatAttachAlertPhotoLayout.X1.get(i4);
                if (qu6Var.x <= 0) {
                    bm.e(qu6Var.I);
                }
            }
        }
        b32Var.C();
        PhotoViewer.r0();
        PhotoViewer.r0().P = false;
        PhotoViewer.r0().v2 = false;
        dk.X(b32Var.N2, b32Var.k0(), b32Var.f0() + ChatAttachAlertPhotoLayout.Y1.size(), new t62(this, z2, z, i2));
    }

    @Override // ol8, ul8
    public final boolean T() {
        return false;
    }

    @Override // ol8, ul8
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        this.c.K0();
    }

    @Override // ol8, ul8
    public final boolean h() {
        return this.c.d.W2 != 1;
    }

    @Override // ol8, ul8
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.W1;
    }

    @Override // ol8, ul8
    public final tt5 k(int i) {
        return null;
    }

    @Override // ol8, ul8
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

    @Override // ol8, ul8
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
                    qu6 qu6Var = (qu6) ChatAttachAlertPhotoLayout.X1.get(i);
                    new File(qu6Var.I).delete();
                    if (qu6Var.h != null) {
                        new File(qu6Var.h).delete();
                    }
                    if (qu6Var.c != null) {
                        new File(qu6Var.c).delete();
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

    @Override // ol8, ul8
    public final boolean y() {
        b32 b32Var = this.c.d;
        return (b32Var.G0 || b32Var.I0) ? false : true;
    }
}
