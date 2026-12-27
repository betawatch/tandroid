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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yb8 implements gf1, ve, f45, cge, NativeLifecycleLock.NativePointerCallable, gi6, dp8, eo8, OnSuccessListener, un0, zf4, n8, v68, yfe, pw6, wb6, fj9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yb8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                r26 J0 = an.J0(h8fVar, false);
                premiumPreviewFragment.s0 = J0;
                premiumPreviewFragment.a.setPadding(0, J0.b, 0, an.M(48.0f) + premiumPreviewFragment.s0.d);
                pn9 pn9Var = premiumPreviewFragment.a;
                r26 r26Var = premiumPreviewFragment.s0;
                an.A3(pn9Var, r26Var.a, 0, r26Var.c, 0);
                r19 r19Var = premiumPreviewFragment.Y;
                r26 r26Var2 = premiumPreviewFragment.s0;
                r19Var.setPadding(r26Var2.a, 0, r26Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.N;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.s0.a;
                    int M = an.M(14.0f);
                    r26 r26Var3 = premiumPreviewFragment.s0;
                    frameLayout.setPadding(i, M, r26Var3.c, r26Var3.d);
                }
                break;
            default:
                gc9 gc9Var = (gc9) obj;
                gc9Var.L = h8fVar.a.f(647);
                gc9Var.h.requestLayout();
                break;
        }
        return h8f.b;
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        tw8 tw8Var = (tw8) this.b;
        j4b j4bVar = tw8Var.f;
        py4.d(j4bVar, tw8Var.L.e);
        int i2 = fqd.u6;
        qx1 qx1Var = tw8Var.d;
        j4bVar.setTextColor(fr2.f(tw8Var.M.e, fqd.u0(i2, qx1Var.getResourceProvider()), fqd.u0(fqd.j7, qx1Var.getResourceProvider())));
    }

    @Override // n8
    public final void b() {
        ((fy8) this.b).e();
    }

    @Override // pw6
    public final boolean c(qw6 qw6Var, boolean z) {
        u39 u39Var = (u39) this.b;
        if (!z) {
            return true;
        }
        u39Var.d.h0((Long) qw6Var.getTag(), qw6Var);
        return true;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        AudioSource lambda$createAudioSource$5;
        lambda$createAudioSource$5 = PeerConnectionFactory.lambda$createAudioSource$5((MediaConstraints) this.b, j);
        return lambda$createAudioSource$5;
    }

    @Override // gi6
    public final void d() {
        ((nm8) this.b).z0(true);
    }

    @Override // eo8
    public final void g(int i, int i2) {
        so8 so8Var = (so8) ((la2) this.b).e;
        if (i == so8Var.b) {
            so8Var.K = i2;
        } else if (i == so8Var.r) {
            so8Var.T = i2;
        } else if (i == so8Var.d) {
            so8Var.M = i2;
        } else if (i == so8Var.c) {
            so8Var.L = i2;
        } else if (i == so8Var.f) {
            so8Var.N = i2;
        } else if (i == so8Var.e) {
            so8Var.O = i2;
        } else if (i == so8Var.w) {
            so8Var.V = i2;
        } else if (i == so8Var.s) {
            so8Var.U = i2;
        } else if (i == so8Var.x) {
            so8Var.W = i2;
        } else if (i == so8Var.y) {
            so8Var.b0 = i2;
        } else if (i == so8Var.h) {
            so8Var.P = i2;
        } else if (i == so8Var.n) {
            so8Var.Q = i2;
        }
        co4 co4Var = so8Var.p0;
        if (co4Var != null) {
            co4Var.b(true, false, false);
        }
        so8Var.d();
    }

    @Override // gf1
    public final long get() {
        return ((al3) this.b).R();
    }

    @Override // yfe
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((m39) this.b).d;
        if (num.intValue() != 0) {
            return oo6.E(num2.intValue(), ',');
        }
        if (privacyControlActivity.getUserConfig().p()) {
            return oo6.H(',', "Stars", num2.intValue());
        }
        if (privacyControlActivity.E0 == null) {
            SpannableString spannableString = new SpannableString("l");
            gr2 gr2Var = new gr2(R.drawable.msg_mini_lock3, 0);
            float M = an.M(2.0f);
            float M2 = an.M(1.0f);
            gr2Var.r = M;
            gr2Var.s = M2;
            spannableString.setSpan(gr2Var, 0, 1, 33);
            privacyControlActivity.E0 = spannableString;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) privacyControlActivity.E0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) oo6.H(',', "Stars", num2.intValue()));
        return spannableStringBuilder;
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 4:
                ((PasskeysActivity) obj3).l0((zae) obj, (View) obj2);
                break;
            default:
                kz8 kz8Var = (kz8) obj3;
                Object obj4 = ((zae) obj).H;
                if (obj4 instanceof hh7) {
                    hh7 hh7Var = (hh7) obj4;
                    Bundle bundle = new Bundle();
                    long E0 = hh7.E0(hh7Var.k);
                    TLRPC.Message message = hh7Var.k;
                    if (E0 >= 0) {
                        bundle.putLong("user_id", hh7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -hh7.E0(message));
                    }
                    bundle.putInt("message_id", hh7Var.i1());
                    qx1 qx1Var = new qx1(bundle);
                    e eVar = kz8Var.a;
                    yp3.J3(qx1Var, hh7Var);
                    eVar.presentFragment(qx1Var);
                    break;
                }
                break;
        }
    }

    @Override // f45
    public final Object k(Object obj) {
        return Float.valueOf(((lt4) this.b).a / 100.0f);
    }

    @Override // un0
    public final void l(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                ((rt8) obj).j(canvas, i);
                break;
            default:
                xh9 xh9Var = (xh9) obj;
                canvas.save();
                RectF rectF = xh9Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + an.M(30.0f));
                xh9Var.f(canvas, true, i);
                canvas.restore();
                break;
        }
    }

    @Override // wb6
    public final void n(Exception exc) {
        pv pvVar = (pv) this.b;
        RectF rectF = ProfileActivity.o7;
        lk4.e("mlkit: failed to detect language in selection", exc);
        pvVar.run();
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((mc8) obj).a.Z1.p();
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                pwa.q = "";
                pwa.v = false;
                pwa.z();
                passcodeActivity.getMediaDataController().p();
                int childCount = passcodeActivity.c.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i4);
                        if (childAt instanceof wod) {
                            hrd.X(((wod) childAt).getTextView(), fqd.y6, null);
                        } else {
                            i4++;
                        }
                    }
                }
                q28.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                break;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) ((g61) obj).c;
                try {
                    an.v2(photoViewer.V4, photoViewer.H, photoViewer.z2, true);
                    photoViewer.B(false, false);
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 13:
                ((sx8) obj).finishFragment();
                break;
            case 14:
                ((mx8) obj).a.V.p();
                break;
            case 16:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i5 = PopupNotificationActivity.f0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
            case 22:
                RectF rectF = ProfileActivity.o7;
                ((a69) obj).a(1);
                break;
            case 26:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((ee8) obj).c;
                ArrayList arrayList = proxyListActivity.I;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    pwa.i((owa) obj2);
                }
                if (pwa.x1 == null) {
                    proxyListActivity.d = false;
                }
                q28.e().n(proxyListActivity, q28.J4);
                q28.e().k(q28.J4, new Object[0]);
                q28.e().b(proxyListActivity, q28.J4);
                proxyListActivity.p0(true);
                la2 la2Var = proxyListActivity.a;
                if (la2Var != null) {
                    if (pwa.x1 == null) {
                        i2 = proxyListActivity.useProxyRow;
                        la2Var.h(i2, 0);
                    }
                    proxyListActivity.a.F();
                    break;
                }
                break;
            default:
                mh9 mh9Var = (mh9) ((t39) obj).b;
                i3 = ((e) mh9Var).currentAccount;
                qh9 f = qh9.f(i3);
                ArrayList arrayList2 = mh9Var.b;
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
                        ph9 c = f.c(((Integer) arrayList2.get(i9)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        d3d d3dVar = new d3d();
                        d3dVar.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i7).sendRequest(d3dVar, new bj2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i7).sendRequest(new ntc(), null);
                            TLRPC.UserFull c2 = wp7.w1(i7).c2(aee.h(i7).e());
                            if (c2 != null) {
                                c2.flags2 &= -5;
                                c2.business_greeting_message = null;
                                ms7.b0(i7).q2(c2, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i7).sendRequest(new mtc(), null);
                            TLRPC.UserFull c22 = wp7.w1(i7).c2(aee.h(i7).e());
                            if (c22 != null) {
                                c22.flags2 &= -9;
                                c22.business_away_message = null;
                                ms7.b0(i7).q2(c22, true);
                            }
                        }
                    }
                    f.l();
                    ms7 b0 = ms7.b0(i7);
                    b0.a.b(new j71(b0, arrayList2, (byte) 24));
                    q28.f(i7).k(q28.H1, new Object[0]);
                }
                mh9Var.m0();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        np8 np8Var = (np8) this.b;
        np8Var.H0 = true;
        np8Var.G0 = false;
    }

    @Override // gi6
    public final void a() {
    }

    @Override // gi6
    public final void e() {
    }

    @Override // gi6
    public final void f() {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
