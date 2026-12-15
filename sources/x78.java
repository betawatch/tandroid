// default package

import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.webrtc.AudioSource;
import org.webrtc.MediaConstraints;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x78 implements vmc, NativeLifecycleLock.NativePointerCallable, yb6, bi8, dh8, OnSuccessListener, vd, hm0, pb4, n8, vz7, rmc, dq6, q56, rb9, tf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x78(sh3 sh3Var, ei9 ei9Var) {
        this.a = (byte) 28;
        this.b = sh3Var;
    }

    @Override // n8
    public final void b() {
        ((dr8) this.b).e();
    }

    @Override // tf9
    public final boolean c(int i, View view) {
        pc9 pc9Var;
        qc9 qc9Var = (qc9) this.b;
        ArrayList arrayList = qc9Var.n;
        if (qc9Var.f.d(i) != 0 || (pc9Var = qc9Var.G) == null) {
            return true;
        }
        pc9Var.j(ab7.C1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
        return true;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        AudioSource lambda$createAudioSource$5;
        lambda$createAudioSource$5 = PeerConnectionFactory.lambda$createAudioSource$5((MediaConstraints) this.b, j);
        return lambda$createAudioSource$5;
    }

    @Override // dq6
    public final boolean d(eq6 eq6Var, boolean z) {
        pw8 pw8Var = (pw8) this.b;
        if (!z) {
            return true;
        }
        pw8Var.d.a0((Long) eq6Var.getTag(), eq6Var);
        return true;
    }

    @Override // yb6
    public final void e() {
        ((mf8) this.b).y0(true);
    }

    @Override // rmc
    public final Object f(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((iw8) this.b).d;
        if (num.intValue() != 0) {
            return hi6.E(num2.intValue(), ',');
        }
        if (privacyControlActivity.getUserConfig().p()) {
            return hi6.H(',', "Stars", num2.intValue());
        }
        if (privacyControlActivity.B0 == null) {
            SpannableString spannableString = new SpannableString("l");
            ip2 ip2Var = new ip2(R.drawable.msg_mini_lock3, 0);
            float M = bm.M(2.0f);
            float M2 = bm.M(1.0f);
            ip2Var.r = M;
            ip2Var.s = M2;
            spannableString.setSpan(ip2Var, 0, 1, 33);
            privacyControlActivity.B0 = spannableString;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) privacyControlActivity.B0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) hi6.H(',', "Stars", num2.intValue()));
        return spannableStringBuilder;
    }

    @Override // dh8
    public final void i(int i, int i2) {
        rh8 rh8Var = (rh8) ((t82) this.b).e;
        if (i == rh8Var.b) {
            rh8Var.H = i2;
        } else if (i == rh8Var.r) {
            rh8Var.Q = i2;
        } else if (i == rh8Var.d) {
            rh8Var.J = i2;
        } else if (i == rh8Var.c) {
            rh8Var.I = i2;
        } else if (i == rh8Var.f) {
            rh8Var.K = i2;
        } else if (i == rh8Var.e) {
            rh8Var.L = i2;
        } else if (i == rh8Var.w) {
            rh8Var.S = i2;
        } else if (i == rh8Var.s) {
            rh8Var.R = i2;
        } else if (i == rh8Var.x) {
            rh8Var.T = i2;
        } else if (i == rh8Var.y) {
            rh8Var.V = i2;
        } else if (i == rh8Var.h) {
            rh8Var.M = i2;
        } else if (i == rh8Var.n) {
            rh8Var.N = i2;
        }
        rj4 rj4Var = rh8Var.m0;
        if (rj4Var != null) {
            rj4Var.b(true, false, false);
        }
        rh8Var.d();
    }

    @Override // vmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((PasskeysActivity) obj3).e0((gic) obj, (View) obj2);
                break;
            case 13:
                gs8 gs8Var = (gs8) obj3;
                Object obj4 = ((gic) obj).H;
                if (obj4 instanceof ab7) {
                    ab7 ab7Var = (ab7) obj4;
                    Bundle bundle = new Bundle();
                    long B0 = ab7.B0(ab7Var.k);
                    TLRPC.Message message = ab7Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", ab7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -ab7.B0(message));
                    }
                    bundle.putInt("message_id", ab7Var.f1());
                    gw1 gw1Var = new gw1(bundle);
                    e eVar = gs8Var.a;
                    om3.C3(gw1Var, ab7Var);
                    eVar.presentFragment(gw1Var);
                    break;
                }
                break;
            case 27:
                dg9.U0((Canvas) obj, (RectF) obj2, ((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), ((dg9) obj3).o2);
                break;
            default:
                nk9 nk9Var = (nk9) obj3;
                gic gicVar = (gic) obj;
                ok9 ok9Var = nk9Var.w;
                if (gicVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = nk9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption == null) {
                        TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = nk9Var.c;
                        if (tL_reportResultChooseOption == null) {
                            TLRPC.TL_reportResultAddComment tL_reportResultAddComment = nk9Var.d;
                            if (tL_reportResultAddComment == null) {
                                CharSequence charSequence = gicVar.m;
                                int i = ok9.r1;
                                ok9Var.F0(charSequence, null, null);
                                break;
                            } else {
                                byte[] bArr = tL_reportResultAddComment.option;
                                if (bArr != null) {
                                    int i2 = ok9.r1;
                                    ok9Var.F0(null, bArr, null);
                                    break;
                                }
                            }
                        } else {
                            TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(gicVar.d);
                            if (tL_messageReportOption != null) {
                                String str = tL_messageReportOption.text;
                                byte[] bArr2 = tL_messageReportOption.option;
                                int i3 = ok9.r1;
                                ok9Var.F0(str, bArr2, null);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(gicVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str2 = tL_sponsoredMessageReportOption.text;
                            byte[] bArr3 = tL_sponsoredMessageReportOption.option;
                            int i4 = ok9.r1;
                            ok9Var.F0(str2, bArr3, null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // q56
    public final void k(Exception exc) {
        pu puVar = (pu) this.b;
        RectF rectF = ProfileActivity.s7;
        bg4.e("mlkit: failed to detect language in selection", exc);
        puVar.run();
    }

    @Override // hm0
    public final void n(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                ((qm8) obj).j(canvas, i);
                break;
            default:
                ka9 ka9Var = (ka9) obj;
                canvas.save();
                RectF rectF = ka9Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + bm.M(30.0f));
                ka9Var.f(canvas, true, i);
                canvas.restore();
                break;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) ((w41) obj).c;
                try {
                    bm.u2(photoViewer.S4, photoViewer.E, photoViewer.w2, true);
                    photoViewer.A(false, false);
                    break;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 9:
                ((qq8) obj).finishFragment();
                break;
            case 10:
                ((kq8) obj).a.S.p();
                break;
            case 12:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i4 = PopupNotificationActivity.c0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    break;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
            case 18:
                RectF rectF = ProfileActivity.s7;
                ((xx8) obj).a(1);
                break;
            case 22:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((d78) obj).c;
                ArrayList arrayList = proxyListActivity.F;
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    goa.i((foa) obj2);
                }
                if (goa.x1 == null) {
                    proxyListActivity.d = false;
                }
                rv7.e().n(proxyListActivity, rv7.F4);
                rv7.e().k(rv7.F4, new Object[0]);
                rv7.e().b(proxyListActivity, rv7.F4);
                proxyListActivity.i0(true);
                t82 t82Var = proxyListActivity.a;
                if (t82Var != null) {
                    if (goa.x1 == null) {
                        i2 = proxyListActivity.useProxyRow;
                        t82Var.h(i2, 0);
                    }
                    proxyListActivity.a.F();
                    break;
                }
                break;
            default:
                z99 z99Var = (z99) ((ow8) obj).b;
                i3 = ((e) z99Var).currentAccount;
                da9 f = da9.f(i3);
                ArrayList arrayList2 = z99Var.b;
                int i6 = f.a;
                int i7 = 0;
                while (i7 < arrayList2.size()) {
                    if (f.c(((Integer) arrayList2.get(i7)).intValue()) == null) {
                        arrayList2.remove(i7);
                        i7--;
                    }
                    i7++;
                }
                if (!arrayList2.isEmpty()) {
                    for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                        ca9 c = f.c(((Integer) arrayList2.get(i8)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLRPC.TL_messages_deleteQuickReplyShortcut tL_messages_deleteQuickReplyShortcut = new TLRPC.TL_messages_deleteQuickReplyShortcut();
                        tL_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_deleteQuickReplyShortcut, new eh2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i6).sendRequest(new TL_account.updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull Y1 = lj7.s1(i6).Y1(dlc.h(i6).e());
                            if (Y1 != null) {
                                Y1.flags2 &= -5;
                                Y1.business_greeting_message = null;
                                zl7.a0(i6).p2(Y1, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i6).sendRequest(new TL_account.updateBusinessAwayMessage(), null);
                            TLRPC.UserFull Y12 = lj7.s1(i6).Y1(dlc.h(i6).e());
                            if (Y12 != null) {
                                Y12.flags2 &= -9;
                                Y12.business_away_message = null;
                                zl7.a0(i6).p2(Y12, true);
                            }
                        }
                    }
                    f.l();
                    zl7 a0 = zl7.a0(i6);
                    a0.a.b(new z51(a0, arrayList2, (byte) 24));
                    rv7.f(i6).k(rv7.H1, new Object[0]);
                }
                z99Var.f0();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        li8 li8Var = (li8) this.b;
        li8Var.E0 = true;
        li8Var.D0 = false;
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                uw5 I0 = bm.I0(nddVar, false);
                premiumPreviewFragment.p0 = I0;
                premiumPreviewFragment.a.setPadding(0, I0.b, 0, bm.M(48.0f) + premiumPreviewFragment.p0.d);
                dg9 dg9Var = premiumPreviewFragment.a;
                uw5 uw5Var = premiumPreviewFragment.p0;
                bm.y3(dg9Var, uw5Var.a, 0, uw5Var.c, 0);
                mu8 mu8Var = premiumPreviewFragment.V;
                uw5 uw5Var2 = premiumPreviewFragment.p0;
                mu8Var.setPadding(uw5Var2.a, 0, uw5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.K;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.p0.a;
                    int M = bm.M(14.0f);
                    uw5 uw5Var3 = premiumPreviewFragment.p0;
                    frameLayout.setPadding(i, M, uw5Var3.c, uw5Var3.d);
                }
                break;
            default:
                x49 x49Var = (x49) obj;
                x49Var.I = nddVar.a.f(647);
                x49Var.h.requestLayout();
                break;
        }
        return ndd.b;
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        rp8 rp8Var = (rp8) this.b;
        vva vvaVar = rp8Var.f;
        vt4.d(vvaVar, rp8Var.I.e);
        int i2 = cyb.u6;
        gw1 gw1Var = rp8Var.d;
        vvaVar.setTextColor(hp2.f(rp8Var.J.e, cyb.u0(i2, gw1Var.getResourceProvider()), cyb.u0(cyb.j7, gw1Var.getResourceProvider())));
    }

    public /* synthetic */ x78(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yb6
    public final void a() {
    }

    @Override // yb6
    public final void g() {
    }

    @Override // yb6
    public final void h() {
    }

    @Override // pb4
    public final void E(float f, int i) {
    }
}
