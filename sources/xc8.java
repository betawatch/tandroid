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
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_updateBusinessAwayMessage;
import org.telegram.tlgen.TLMethod_account_updateBusinessGreetingMessage;
import org.telegram.tlgen.TLMethod_messages_deleteQuickReplyShortcut;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xc8 implements guc, nf1, we, l45, iyc, NativeLifecycleLock.NativePointerCallable, oi6, iq8, ip8, OnSuccessListener, yn0, hg4, n8, x78, eyc, xw6, gc6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xc8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 19:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                b36 J0 = cn.J0(rqdVar, false);
                premiumPreviewFragment.s0 = J0;
                premiumPreviewFragment.a.setPadding(0, J0.b, 0, cn.M(48.0f) + premiumPreviewFragment.s0.d);
                uo9 uo9Var = premiumPreviewFragment.a;
                b36 b36Var = premiumPreviewFragment.s0;
                cn.z3(uo9Var, b36Var.a, 0, b36Var.c, 0);
                v29 v29Var = premiumPreviewFragment.Y;
                b36 b36Var2 = premiumPreviewFragment.s0;
                v29Var.setPadding(b36Var2.a, 0, b36Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.N;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.s0.a;
                    int M = cn.M(14.0f);
                    b36 b36Var3 = premiumPreviewFragment.s0;
                    frameLayout.setPadding(i, M, b36Var3.c, b36Var3.d);
                }
                break;
            default:
                kd9 kd9Var = (kd9) obj;
                kd9Var.L = rqdVar.a.f(647);
                kd9Var.h.requestLayout();
                break;
        }
        return rqd.b;
    }

    @Override // n8
    public final void b() {
        ((kz8) this.b).e();
    }

    @Override // xw6
    public final boolean c(yw6 yw6Var, boolean z) {
        y49 y49Var = (y49) this.b;
        if (!z) {
            return true;
        }
        y49Var.d.g0((Long) yw6Var.getTag(), yw6Var);
        return true;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        AudioSource lambda$createAudioSource$5;
        lambda$createAudioSource$5 = PeerConnectionFactory.lambda$createAudioSource$5((MediaConstraints) this.b, j);
        return lambda$createAudioSource$5;
    }

    @Override // oi6
    public final void d() {
        ((rn8) this.b).z0(true);
    }

    @Override // guc
    public final void g() {
        xub xubVar = (xub) this.b;
        TextView textView = xubVar.U0;
        boolean a = xubVar.h0.a();
        ImageView imageView = xubVar.R0;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // nf1
    public final long get() {
        return ((ei3) this.b).K();
    }

    @Override // ip8
    public final void h(int i, int i2) {
        wp8 wp8Var = (wp8) ((ta2) this.b).e;
        if (i == wp8Var.b) {
            wp8Var.K = i2;
        } else if (i == wp8Var.r) {
            wp8Var.T = i2;
        } else if (i == wp8Var.d) {
            wp8Var.M = i2;
        } else if (i == wp8Var.c) {
            wp8Var.L = i2;
        } else if (i == wp8Var.f) {
            wp8Var.N = i2;
        } else if (i == wp8Var.e) {
            wp8Var.O = i2;
        } else if (i == wp8Var.w) {
            wp8Var.V = i2;
        } else if (i == wp8Var.s) {
            wp8Var.U = i2;
        } else if (i == wp8Var.x) {
            wp8Var.W = i2;
        } else if (i == wp8Var.y) {
            wp8Var.b0 = i2;
        } else if (i == wp8Var.h) {
            wp8Var.P = i2;
        } else if (i == wp8Var.n) {
            wp8Var.Q = i2;
        }
        ko4 ko4Var = wp8Var.p0;
        if (ko4Var != null) {
            ko4Var.b(true, false, false);
        }
        wp8Var.d();
    }

    @Override // eyc
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((r49) this.b).d;
        if (num.intValue() != 0) {
            return xo6.E(num2.intValue(), ',');
        }
        if (privacyControlActivity.getUserConfig().p()) {
            return xo6.H(',', "Stars", num2.intValue());
        }
        if (privacyControlActivity.E0 == null) {
            SpannableString spannableString = new SpannableString("l");
            pr2 pr2Var = new pr2(R.drawable.msg_mini_lock3, 0);
            float M = cn.M(2.0f);
            float M2 = cn.M(1.0f);
            pr2Var.r = M;
            pr2Var.s = M2;
            spannableString.setSpan(pr2Var, 0, 1, 33);
            privacyControlActivity.E0 = spannableString;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) privacyControlActivity.E0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) xo6.H(',', "Stars", num2.intValue()));
        return spannableStringBuilder;
    }

    @Override // gc6
    public final void j(Exception exc) {
        rv rvVar = (rv) this.b;
        RectF rectF = ProfileActivity.o7;
        tk4.e("mlkit: failed to detect language in selection", exc);
        rvVar.run();
    }

    @Override // l45
    public final Object l(Object obj) {
        return Float.valueOf(((tt4) this.b).a / 100.0f);
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 5:
                ((PasskeysActivity) obj3).k0((htc) obj, (View) obj2);
                break;
            default:
                n09 n09Var = (n09) obj3;
                Object obj4 = ((htc) obj).H;
                if (obj4 instanceof fi7) {
                    fi7 fi7Var = (fi7) obj4;
                    Bundle bundle = new Bundle();
                    long E0 = fi7.E0(fi7Var.k);
                    TLRPC.Message message = fi7Var.k;
                    if (E0 >= 0) {
                        bundle.putLong("user_id", fi7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -fi7.E0(message));
                    }
                    bundle.putInt("message_id", fi7Var.i1());
                    yx1 yx1Var = new yx1(bundle);
                    e eVar = n09Var.a;
                    gq3.J3(yx1Var, fi7Var);
                    eVar.presentFragment(yx1Var);
                    break;
                }
                break;
        }
    }

    @Override // yn0
    public final void n(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                ((vu8) obj).j(canvas, i);
                break;
            default:
                cj9 cj9Var = (cj9) obj;
                canvas.save();
                RectF rectF = cj9Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + cn.M(30.0f));
                cj9Var.f(canvas, true, i);
                canvas.restore();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        sq8 sq8Var = (sq8) this.b;
        sq8Var.H0 = true;
        sq8Var.G0 = false;
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        yx8 yx8Var = (yx8) this.b;
        p5b p5bVar = yx8Var.f;
        wy4.d(p5bVar, yx8Var.L.e);
        int i2 = l8c.u6;
        yx1 yx1Var = yx8Var.d;
        p5bVar.setTextColor(or2.f(yx8Var.M.e, l8c.u0(i2, yx1Var.getResourceProvider()), l8c.u0(l8c.j7, yx1Var.getResourceProvider())));
    }

    @Override // we
    public final void y(ef efVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((rd8) obj).a.Z1.p();
                break;
            case 3:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                yxa.q = "";
                yxa.v = false;
                yxa.z();
                passcodeActivity.getMediaDataController().p();
                int childCount = passcodeActivity.c.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i4);
                        if (childAt instanceof b7c) {
                            n9c.X(((b7c) childAt).getTextView(), l8c.y6, null);
                        } else {
                            i4++;
                        }
                    }
                }
                j38.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                break;
            case 11:
                PhotoViewer photoViewer = (PhotoViewer) ((n61) obj).c;
                try {
                    cn.v2(photoViewer.V4, photoViewer.H, photoViewer.z2, true);
                    photoViewer.C(false, false);
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 14:
                ((xy8) obj).finishFragment();
                break;
            case 15:
                ((ry8) obj).a.V.p();
                break;
            case 17:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i5 = PopupNotificationActivity.f0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    break;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 23:
                RectF rectF = ProfileActivity.o7;
                ((e79) obj).a(1);
                break;
            case 27:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((jf8) obj).c;
                ArrayList arrayList = proxyListActivity.I;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    yxa.i((xxa) obj2);
                }
                if (yxa.x1 == null) {
                    proxyListActivity.d = false;
                }
                j38.e().n(proxyListActivity, j38.J4);
                j38.e().k(j38.J4, new Object[0]);
                j38.e().b(proxyListActivity, j38.J4);
                proxyListActivity.o0(true);
                ta2 ta2Var = proxyListActivity.a;
                if (ta2Var != null) {
                    if (yxa.x1 == null) {
                        i2 = proxyListActivity.useProxyRow;
                        ta2Var.h(i2, 0);
                    }
                    proxyListActivity.a.F();
                    break;
                }
                break;
            default:
                ri9 ri9Var = (ri9) ((v49) obj).b;
                i3 = ((e) ri9Var).currentAccount;
                vi9 f = vi9.f(i3);
                ArrayList arrayList2 = ri9Var.b;
                int i7 = f.a;
                int i8 = 0;
                while (i8 < arrayList2.size()) {
                    if (f.c(((Integer) arrayList2.get(i8)).intValue()) == null) {
                        arrayList2.remove(i8);
                        i8--;
                    }
                    i8++;
                }
                if (!arrayList2.isEmpty()) {
                    for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                        ui9 c = f.c(((Integer) arrayList2.get(i9)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLMethod_messages_deleteQuickReplyShortcut tLMethod_messages_deleteQuickReplyShortcut = new TLMethod_messages_deleteQuickReplyShortcut();
                        tLMethod_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i7).sendRequest(tLMethod_messages_deleteQuickReplyShortcut, new lj2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i7).sendRequest(new TLMethod_account_updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull b2 = pq7.v1(i7).b2(hwc.h(i7).e());
                            if (b2 != null) {
                                b2.flags2 &= -5;
                                b2.business_greeting_message = null;
                                et7.a0(i7).p2(b2, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i7).sendRequest(new TLMethod_account_updateBusinessAwayMessage(), null);
                            TLRPC.UserFull b22 = pq7.v1(i7).b2(hwc.h(i7).e());
                            if (b22 != null) {
                                b22.flags2 &= -9;
                                b22.business_away_message = null;
                                et7.a0(i7).p2(b22, true);
                            }
                        }
                    }
                    f.l();
                    et7 a0 = et7.a0(i7);
                    a0.a.b(new q71(a0, arrayList2, (byte) 24));
                    j38.f(i7).k(j38.H1, new Object[0]);
                }
                ri9Var.l0();
                break;
        }
    }

    @Override // oi6
    public final void a() {
    }

    @Override // oi6
    public final void e() {
    }

    @Override // oi6
    public final void f() {
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }
}
