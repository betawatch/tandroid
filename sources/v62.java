// default package

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class v62 extends b72 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // bi8, hi8
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        s62 s62Var = chatAttachAlertPhotoLayout.Q;
        ty tyVar = chatAttachAlertPhotoLayout.d.b;
        if (tyVar != null) {
            tyVar.setScaleX(1.0f);
            tyVar.setScaleY(1.0f);
        }
        int childCount = s62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = s62Var.getChildAt(i);
            if (childAt instanceof dd8) {
                dd8 dd8Var = (dd8) childAt;
                dd8Var.getImageView().getImageReceiver().v0(true, true);
                dd8Var.h(true);
            }
        }
        chatAttachAlertPhotoLayout.F0();
        ol.e3(new ap1(this, (byte) 24), 150L);
        chatAttachAlertPhotoLayout.P(ChatAttachAlertPhotoLayout.L1.size());
    }

    @Override // bi8, hi8
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (w22Var == null || w22Var.h1 == z) {
            return;
        }
        w22Var.T0(z, true);
        chatAttachAlertPhotoLayout.s1.a(!w22Var.h1, true);
    }

    @Override // bi8, hi8
    public final void F() {
        s62 s62Var = this.b.Q;
        int childCount = s62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = s62Var.getChildAt(i);
            if (childAt instanceof dd8) {
                ((dd8) childAt).h(true);
            }
        }
    }

    @Override // bi8, hi8
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        w22Var.u4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.J1;
        ls6 t0 = chatAttachAlertPhotoLayout.t0(i);
        if (t0 != null) {
            t0.s = pkcVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        if (hashMap.isEmpty() && t0 != null) {
            chatAttachAlertPhotoLayout.e0(t0, -1);
        }
        if (w22Var.M(w22Var.j0().getText())) {
            return;
        }
        w22Var.B();
        if (PhotoViewer.r0().v7) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
            if (!hashMap.isEmpty()) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    Object obj = hashMap.get(arrayList.get(i4));
                    if (obj instanceof ls6) {
                        ls6 ls6Var = (ls6) obj;
                        if (i4 == 0) {
                            CharSequence[] charSequenceArr = {PhotoViewer.r0().w7};
                            ls6Var.n = hw6.d0(ygc.t0).Y(charSequenceArr, false, true);
                            CharSequence charSequence = charSequenceArr[0];
                            ls6Var.a = charSequence;
                            if (w22Var.M(charSequence)) {
                                return;
                            }
                        } else {
                            ls6Var.a = null;
                        }
                    }
                }
            }
        }
        if (w22Var != null) {
            w22Var.M2 = false;
        }
        PhotoViewer.r0();
        PhotoViewer.r0().P = false;
        PhotoViewer.r0().v2 = false;
        qj.X(w22Var.N2, w22Var.k0(), w22Var.f0() + ChatAttachAlertPhotoLayout.L1.size(), new n62(this, z, i2, z2));
    }

    @Override // bi8, hi8
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        vg0 vg0Var;
        ii8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (vg0Var = w22Var.a2) != null && (closeIntoObject = ((sr5) vg0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.J1;
        dd8 s0 = chatAttachAlertPhotoLayout.s0(i);
        if (s0 == null) {
            return null;
        }
        int[] iArr = new int[2];
        s0.getImageView().getLocationInWindow(iArr);
        ii8 ii8Var = new ii8();
        ii8Var.b = iArr[0];
        ii8Var.c = iArr[1];
        ii8Var.d = chatAttachAlertPhotoLayout.Q;
        ImageReceiver imageReceiver = s0.getImageView().getImageReceiver();
        ii8Var.a = imageReceiver;
        ii8Var.e = imageReceiver.p();
        ii8Var.k = s0.getScale();
        ii8Var.i = (int) w22Var.i0();
        s0.h(false);
        return ii8Var;
    }

    @Override // bi8, hi8
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        dd8 s0 = chatAttachAlertPhotoLayout.s0(i);
        if (s0 != null) {
            s0.getImageView().r();
            ls6 t0 = chatAttachAlertPhotoLayout.t0(i);
            if (t0 != null) {
                int i2 = t0.C;
                if (t0.g != null) {
                    s0.getImageView().p(t0.g, null, xtb.R4);
                    return;
                }
                if (t0.c != null) {
                    s0.getImageView().p(t0.c, null, xtb.R4);
                    return;
                }
                if (t0.I == null) {
                    s0.getImageView().setImageDrawable(xtb.R4);
                    return;
                }
                s0.getImageView().s(t0.J, t0.K, true);
                if (t0.b) {
                    af0 imageView = s0.getImageView();
                    StringBuilder m = dn9.m(i2, "vthumb://", ":");
                    m.append(t0.I);
                    imageView.p(m.toString(), null, xtb.R4);
                    return;
                }
                af0 imageView2 = s0.getImageView();
                StringBuilder m2 = dn9.m(i2, "thumb://", ":");
                m2.append(t0.I);
                imageView2.p(m2.toString(), null, xtb.R4);
            }
        }
    }

    @Override // bi8, hi8
    public final long a() {
        e eVar = this.b.d.k1;
        if (eVar instanceof bw1) {
            return ((bw1) eVar).a();
        }
        return 0L;
    }

    @Override // bi8, hi8
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        dd8 s0 = this.b.s0(i);
        if (s0 != null) {
            s0.h(true);
        }
    }

    @Override // bi8, hi8
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        chatAttachAlertPhotoLayout.D0();
        chatAttachAlertPhotoLayout.I0(-1, true);
    }

    @Override // bi8, hi8
    public final void f(CharSequence charSequence) {
        CharSequence charSequence2;
        ArrayList arrayList;
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        if (hashMap.size() > 0) {
            ArrayList arrayList2 = ChatAttachAlertPhotoLayout.M1;
            if (arrayList2.size() > 0) {
                Object obj = hashMap.get(arrayList2.get(0));
                if (obj instanceof ls6) {
                    ls6 ls6Var = (ls6) obj;
                    charSequence2 = ls6Var.a;
                    arrayList = ls6Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof ps6) {
                    ps6 ps6Var = (ps6) obj;
                    charSequence2 = ps6Var.I;
                    arrayList = ps6Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    CharSequence spannableStringBuilder = !(charSequence2 instanceof Spannable) ? new SpannableStringBuilder(charSequence2) : charSequence2;
                    t87.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.d.j0().setText(om.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override // bi8, hi8
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
    }

    @Override // bi8, hi8
    public final gr5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        dd8 s0 = this.b.s0(i);
        if (s0 != null) {
            return s0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override // bi8, hi8
    public final boolean l() {
        w22 w22Var = this.b.d;
        return w22Var != null && (w22Var.k1 instanceof bw1);
    }

    @Override // bi8, hi8
    public final boolean p() {
        w22 w22Var = this.b.d;
        return (w22Var == null || w22Var.L2 == null) ? false : true;
    }

    @Override // bi8, hi8
    public final void r() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        this.b.I0(-1, false);
    }

    @Override // bi8, hi8
    public final boolean v() {
        t87 t87Var;
        w22 w22Var = this.b.d;
        return (w22Var == null || (t87Var = w22Var.L2) == null || !t87Var.p5()) ? false : true;
    }

    @Override // bi8, hi8
    public final boolean y() {
        w22 w22Var = this.b.d;
        return (w22Var.G0 || w22Var.I0) ? false : true;
    }

    @Override // bi8, hi8
    public final boolean z() {
        w22 w22Var = this.b.d;
        return w22Var != null && w22Var.h1;
    }
}
