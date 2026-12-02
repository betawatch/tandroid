// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;

    public /* synthetic */ vm1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        as1 as1Var;
        View sendButton;
        View sendButton2;
        byte b = this.a;
        Object[] objArr = 0;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ov1Var.M6;
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.Message message = ((z77) arrayList.get(i)).k;
                    if (message.mentioned && !message.media_unread) {
                        message.media_unread = false;
                    }
                }
                ov1Var.D6 = 0;
                ov1Var.getMessagesController().w3(ov1Var.l6, ov1Var.c());
                ov1Var.E6 = true;
                ov1Var.lc(false);
                m8 m8Var = ov1Var.i9;
                if (m8Var != null) {
                    m8Var.dismiss();
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = ov1Var.M6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((z77) arrayList2.get(i2)).g5();
                }
                ov1Var.A1 = 0;
                ov1Var.id(true);
                ov1Var.getMessagesController().B3(ov1Var.l6, ov1Var.c());
                m8 m8Var2 = ov1Var.i9;
                if (m8Var2 != null) {
                    m8Var2.dismiss();
                    break;
                }
                break;
            case 2:
                ArrayList arrayList3 = ov1Var.M6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.Message message2 = ((z77) arrayList3.get(i3)).k;
                    if (message2 != null) {
                        TLRPC.MessageMedia messageMedia = message2.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                            ((TLRPC.TL_messageMediaPoll) messageMedia).results.has_unread_votes = false;
                        }
                    }
                }
                ov1Var.B1 = 0;
                ov1Var.hd(true);
                ov1Var.getMessagesController().A3(ov1Var.l6, ov1Var.c());
                m8 m8Var3 = ov1Var.i9;
                if (m8Var3 != null) {
                    m8Var3.dismiss();
                    break;
                }
                break;
            case 3:
                ov1Var.a0.o1();
                break;
            case 4:
                ov1Var.e5();
                break;
            case 5:
                ov1Var.P4(false, false, false);
                break;
            case 6:
                ov1Var.P4(false, true, false);
                break;
            case 7:
                ov1Var.P4(true, false, false);
                break;
            case 8:
                int childCount = ov1Var.A0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = ov1Var.A0.getChildAt(i4);
                    if (childAt instanceof yc2) {
                        yc2 yc2Var = (yc2) childAt;
                        if (yc2Var.getMessageObject().D == 4) {
                            yc2Var.J1();
                        }
                    }
                }
                break;
            case 9:
                ds1 ds1Var = ov1Var.K8;
                if (ds1Var != null && ds1Var.getParent() != null) {
                    ov1Var.A0.l1();
                    ov1Var.M8.setDrawingReady(false);
                    ov1Var.K8.setTag(null);
                    ov1Var.m1.removeView(ov1Var.K8);
                    break;
                }
                break;
            case 10:
                gl.C2(ov1Var.Y0);
                break;
            case 11:
                TLRPC.UserFull userFull = ov1Var.t8;
                ov1Var.Hb(userFull != null ? userFull.theme : null);
                break;
            case 12:
                ov1Var.Q4 = null;
                ov1Var.N7();
                ov1Var.P7();
                break;
            case 13:
                ov1Var.resumeDelayedFragmentAnimation();
                is1 is1Var = ov1Var.va;
                gl.r(is1Var);
                is1Var.run();
                ov1Var.getNotificationCenter().o();
                break;
            case 14:
                if (ov1Var.getParentActivity() != null && ov1Var.fragmentView != null && (as1Var = ov1Var.a0) != null && (sendButton = as1Var.getSendButton()) != null && ov1Var.a0.getEditField() != null && ov1Var.a0.getEditField().getText().length() >= 5) {
                    boolean z = wja.a;
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    wja.K = System.currentTimeMillis();
                    int i5 = wja.J + 1;
                    wja.J = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", wja.K);
                    edit.apply();
                    if (ov1Var.v2 == null) {
                        kj5 x4 = ov1Var.x4(280.0f, 3, -1, true);
                        ov1Var.v2 = x4;
                        x4.v0 = 0.0f;
                        x4.w0 = gl.M(56.0f) / 2.0f;
                        ov1Var.v2.u(ue6.M0(2131745562, null));
                    }
                    ov1Var.v2.y(sendButton, true);
                    ov1Var.w2 = true;
                    break;
                }
                break;
            case 15:
                ov1Var.N9 = false;
                ov1Var.D7(true);
                break;
            case 16:
                ov1Var.I7 = null;
                r rVar = ov1Var.q3;
                if (rVar != null) {
                    zt5 cameraContainer = rVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, (Property<zt5, Float>) View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, (Property<zt5, Float>) View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, (Property<zt5, Float>) property, 0.0f), ObjectAnimator.ofFloat(ov1Var.q3.getButtonsLayout(), (Property<View, Float>) property, 0.0f), ObjectAnimator.ofInt(ov1Var.q3.getPaint(), rn.b, 0), ObjectAnimator.ofFloat(ov1Var.q3.getMuteImageView(), (Property<View, Float>) property, 0.0f));
                    animatorSet.addListener(new nq1(ov1Var, objArr == true ? 1 : 0));
                    animatorSet.start();
                    break;
                }
                break;
            case 17:
                if (ov1Var.getParentActivity() != null && ov1Var.fragmentView != null && ov1Var.a0 != null && ov1Var.eb == null && ov1Var.getMessagesController().M1(ov1Var.a()) <= 0 && (sendButton2 = ov1Var.a0.getSendButton()) != null && ov1Var.a0.getEditField() != null && ov1Var.a0.getEditField().getText().length() != 0) {
                    boolean z2 = wja.a;
                    SharedPreferences.Editor edit2 = fg7.e1().edit();
                    wja.M = System.currentTimeMillis();
                    int i6 = wja.L + 1;
                    wja.L = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", wja.M);
                    edit2.apply();
                    if (ov1Var.x2 == null) {
                        kj5 x42 = ov1Var.x4(280.0f, 3, -1, true);
                        ov1Var.x2 = x42;
                        x42.v0 = 0.0f;
                        x42.u(ue6.M0(2131745564, null));
                    }
                    ov1Var.x2.y(sendButton2, true);
                    ov1Var.y2 = true;
                    break;
                }
                break;
            case 18:
                ArrayList arrayList4 = ov1Var.M6;
                ov1Var.Ac = System.currentTimeMillis();
                if (ov1Var.A0 != null && ov1Var.D0 != null) {
                    int i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i8 = TLObject.FLAG_31;
                    for (int i9 = 0; i9 < ov1Var.A0.getChildCount(); i9++) {
                        View childAt2 = ov1Var.A0.getChildAt(i9);
                        if (childAt2 instanceof yc2) {
                            yc2 yc2Var2 = (yc2) childAt2;
                            if (yc2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < yc2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int e1 = ((z77) yc2Var2.getCurrentMessagesGroup().d.get(i10)).e1();
                                    i7 = Math.min(i7, e1);
                                    i8 = Math.max(i8, e1);
                                }
                            } else if (yc2Var2.getMessageObject() != null) {
                                int e12 = yc2Var2.getMessageObject().e1();
                                i7 = Math.min(i7, e12);
                                i8 = Math.max(i8, e12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            z77 z77Var = (z77) arrayList4.get(i11);
                            u77 u77Var = (u77) ov1Var.P6.f(z77Var.c1());
                            if (u77Var != null) {
                                ArrayList arrayList6 = u77Var.d;
                                if (!arrayList5.contains(Long.valueOf(u77Var.a))) {
                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                        z77 z77Var2 = (z77) arrayList6.get(i12);
                                        if (z77Var2 != null) {
                                            int e13 = z77Var2.e1();
                                            ov1Var.getMessagesController().j4.g(z77Var2, e13 >= i7 + (-7) && e13 <= i8 + 7, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(u77Var.a));
                                }
                            } else {
                                int e14 = z77Var.e1();
                                ov1Var.getMessagesController().j4.g(z77Var, e14 >= i7 + (-7) && e14 <= i8 + 7, false);
                            }
                        }
                    }
                }
                if (ov1Var.Z4 > 0 && ov1Var.X4 != null) {
                    ov1Var.getMessagesController().j4.g((z77) ov1Var.X4.get(Integer.valueOf(ov1Var.Z4)), true, false);
                }
                ov1Var.Dd();
                break;
            case 19:
                ov1Var.B7();
                ov1Var.fd(0, true);
                break;
            case 20:
                ov1Var.y6(false, true, 0.0f);
                break;
            case 21:
                ov1Var.ha();
                break;
            case 22:
                as1 as1Var2 = ov1Var.a0;
                if (as1Var2 != null) {
                    as1Var2.R0(true);
                    break;
                }
                break;
            case 23:
                ov1Var.y6(false, true, 0.0f);
                break;
            case 24:
                ov1Var.w9();
                break;
            case 25:
                ov1Var.y6(false, true, 0.0f);
                break;
            case 26:
                gl.C2(ov1Var.a1);
                break;
            case 27:
                ov1Var.Pa = null;
                ov1Var.Oa = -1;
                View view = ov1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    break;
                }
                break;
            case 28:
                ov1Var.z9();
                break;
            default:
                ov1Var.y1.d(true);
                break;
        }
    }
}
