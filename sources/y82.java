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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class y82 extends f92 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // ws8, ct8
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        v82 v82Var = chatAttachAlertPhotoLayout.T;
        l00 l00Var = chatAttachAlertPhotoLayout.d.b;
        if (l00Var != null) {
            l00Var.setScaleX(1.0f);
            l00Var.setScaleY(1.0f);
        }
        int childCount = v82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = v82Var.getChildAt(i);
            if (childAt instanceof yn8) {
                yn8 yn8Var = (yn8) childAt;
                yn8Var.getImageView().getImageReceiver().u0(true, true);
                yn8Var.k(true);
            }
        }
        chatAttachAlertPhotoLayout.L0();
        cn.h3(new xq1(this, (byte) 26), 150L);
        chatAttachAlertPhotoLayout.O(ChatAttachAlertPhotoLayout.V1.size());
    }

    @Override // ws8, ct8
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        y42 y42Var = chatAttachAlertPhotoLayout.d;
        if (y42Var == null || y42Var.k1 == z) {
            return;
        }
        y42Var.T0(z, true);
        chatAttachAlertPhotoLayout.B1.a(!y42Var.k1, true);
    }

    @Override // ws8, ct8
    public final void F() {
        v82 v82Var = this.b.T;
        int childCount = v82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = v82Var.getChildAt(i);
            if (childAt instanceof yn8) {
                ((yn8) childAt).k(true);
            }
        }
    }

    @Override // ws8, ct8
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        y42 y42Var = chatAttachAlertPhotoLayout.d;
        y42Var.x4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.T1;
        l17 x0 = chatAttachAlertPhotoLayout.x0(i);
        if (x0 != null) {
            x0.s = bzcVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        if (hashMap.isEmpty() && x0 != null) {
            chatAttachAlertPhotoLayout.e0(x0, -1);
        }
        if (y42Var.L(y42Var.i0().getText())) {
            return;
        }
        y42Var.C();
        if (PhotoViewer.r0().z7) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
            if (!hashMap.isEmpty()) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    Object obj = hashMap.get(arrayList.get(i4));
                    if (obj instanceof l17) {
                        l17 l17Var = (l17) obj;
                        if (i4 == 0) {
                            CharSequence[] charSequenceArr = {PhotoViewer.r0().A7};
                            l17Var.n = i57.e0(yuc.w0).Z(charSequenceArr, false, true);
                            CharSequence charSequence = charSequenceArr[0];
                            l17Var.a = charSequence;
                            if (y42Var.L(charSequence)) {
                                return;
                            }
                        } else {
                            l17Var.a = null;
                        }
                    }
                }
            }
        }
        if (y42Var != null) {
            y42Var.P2 = false;
        }
        PhotoViewer.r0();
        PhotoViewer.r0().S = false;
        PhotoViewer.r0().y2 = false;
        el.X(y42Var.Q2, y42Var.j0(), y42Var.e0() + ChatAttachAlertPhotoLayout.V1.size(), new q82(this, z, i2, z2));
    }

    @Override // ws8, ct8
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        si0 si0Var;
        dt8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        y42 y42Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (si0Var = y42Var.d2) != null && (closeIntoObject = ((h06) si0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.T1;
        yn8 w0 = chatAttachAlertPhotoLayout.w0(i);
        if (w0 == null) {
            return null;
        }
        int[] iArr = new int[2];
        w0.getImageView().getLocationInWindow(iArr);
        dt8 dt8Var = new dt8();
        dt8Var.b = iArr[0];
        dt8Var.c = iArr[1];
        dt8Var.d = chatAttachAlertPhotoLayout.T;
        ImageReceiver imageReceiver = w0.getImageView().getImageReceiver();
        dt8Var.a = imageReceiver;
        dt8Var.e = imageReceiver.o();
        dt8Var.k = w0.getScale();
        dt8Var.i = (int) y42Var.h0();
        w0.k(false);
        return dt8Var;
    }

    @Override // ws8, ct8
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        yn8 w0 = chatAttachAlertPhotoLayout.w0(i);
        if (w0 != null) {
            w0.getImageView().r();
            l17 x0 = chatAttachAlertPhotoLayout.x0(i);
            if (x0 != null) {
                int i2 = x0.C;
                if (x0.g != null) {
                    w0.getImageView().p(x0.g, null, w0.getPlaceholder());
                    return;
                }
                if (x0.c != null) {
                    w0.getImageView().p(x0.c, null, w0.getPlaceholder());
                    return;
                }
                if (x0.I == null) {
                    w0.getImageView().setImageDrawable(w0.getPlaceholder());
                    return;
                }
                w0.getImageView().s(x0.J, x0.K, true);
                if (x0.b) {
                    yg0 imageView = w0.getImageView();
                    StringBuilder l = bxb.l(i2, "vthumb://", ":");
                    l.append(x0.I);
                    imageView.p(l.toString(), null, w0.getPlaceholder());
                    return;
                }
                yg0 imageView2 = w0.getImageView();
                StringBuilder l2 = bxb.l(i2, "thumb://", ":");
                l2.append(x0.I);
                imageView2.p(l2.toString(), null, w0.getPlaceholder());
            }
        }
    }

    @Override // ws8, ct8
    public final long a() {
        e eVar = this.b.d.n1;
        if (eVar instanceof wx1) {
            return ((wx1) eVar).a();
        }
        return 0L;
    }

    @Override // ws8, ct8
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        yn8 w0 = this.b.w0(i);
        if (w0 != null) {
            w0.k(true);
        }
    }

    @Override // ws8, ct8
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        chatAttachAlertPhotoLayout.J0();
        chatAttachAlertPhotoLayout.O0(-1, true);
    }

    @Override // ws8, ct8
    public final void f(CharSequence charSequence) {
        CharSequence charSequence2;
        ArrayList arrayList;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        if (hashMap.size() > 0) {
            ArrayList arrayList2 = ChatAttachAlertPhotoLayout.W1;
            if (arrayList2.size() > 0) {
                Object obj = hashMap.get(arrayList2.get(0));
                if (obj instanceof l17) {
                    l17 l17Var = (l17) obj;
                    charSequence2 = l17Var.a;
                    arrayList = l17Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof p17) {
                    p17 p17Var = (p17) obj;
                    charSequence2 = p17Var.I;
                    arrayList = p17Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    CharSequence spannableStringBuilder = !(charSequence2 instanceof Spannable) ? new SpannableStringBuilder(charSequence2) : charSequence2;
                    qh7.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.d.i0().setText(co.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override // ws8, ct8
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
    }

    @Override // ws8, ct8
    public final vz5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        yn8 w0 = this.b.w0(i);
        if (w0 != null) {
            return w0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override // ws8, ct8
    public final boolean l() {
        y42 y42Var = this.b.d;
        return y42Var != null && (y42Var.n1 instanceof wx1);
    }

    @Override // ws8, ct8
    public final boolean p() {
        y42 y42Var = this.b.d;
        return (y42Var == null || y42Var.O2 == null) ? false : true;
    }

    @Override // ws8, ct8
    public final void r() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        this.b.O0(-1, false);
    }

    @Override // ws8, ct8
    public final boolean v() {
        qh7 qh7Var;
        y42 y42Var = this.b.d;
        return (y42Var == null || (qh7Var = y42Var.O2) == null || !qh7Var.D5()) ? false : true;
    }

    @Override // ws8, ct8
    public final boolean y() {
        y42 y42Var = this.b.d;
        return (y42Var.J0 || y42Var.L0) ? false : true;
    }

    @Override // ws8, ct8
    public final boolean z() {
        y42 y42Var = this.b.d;
        return y42Var != null && y42Var.k1;
    }
}
