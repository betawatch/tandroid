// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.IntSupplier;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.FrameDecryptor;
import org.webrtc.FrameEncryptor;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y89 implements pfc, ev3, di9, vk3, fe, j1a, qo9, dh0, nm0, jp5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, k99, ld9, j99, h9b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y89(gg3 gg3Var, xb9 xb9Var) {
        this.a = (byte) 1;
        this.b = gg3Var;
    }

    @Override // vk3
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    public final void a(int i) {
        rh9 rh9Var = (rh9) this.b;
        rh9Var.c = i;
        rh9Var.e(i);
    }

    @Override // di9
    public final bw5 b(vi9 vi9Var) {
        return bw5.I((qj9) ((ha9) this.b).b, vi9Var);
    }

    @Override // ev3
    public final void c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ji9 ji9Var = (ji9) obj;
                vi9 vi9Var = ji9Var.d;
                ml0 ml0Var = ji9Var.f;
                if (ml0Var != null) {
                    ml0Var.s = true;
                    ml0Var.r = vi9Var.r2;
                }
                if (ml0Var != null) {
                    TL_iv.PageBlock pageBlock = ml0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = ep9.f(vi9Var.getText());
                    }
                }
                qk9 qk9Var = ji9Var.h;
                if (qk9Var != null && ji9Var.f != null) {
                    qk9Var.a.Y3();
                    break;
                }
                break;
            case 10:
                ((ho9) obj).g();
                break;
            default:
                po9 po9Var = (po9) obj;
                ml0 ml0Var2 = po9Var.a;
                if (ml0Var2 != null) {
                    ml0Var2.s = true;
                    ml0Var2.r = po9Var.r.r2;
                }
                po9Var.w();
                pk9 pk9Var = po9Var.F;
                if (pk9Var != null && po9Var.a != null) {
                    pk9Var.a.Y3();
                    break;
                }
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    @Override // k99
    public final boolean d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 24:
                sy9 sy9Var = (sy9) obj;
                ny0 ny0Var = sy9Var.c;
                s67 E = ny0Var.E(i);
                sy9 sy9Var2 = (sy9) ny0Var.d;
                if (E == null) {
                    return false;
                }
                if (!sy9Var.J.u()) {
                    sy9Var.J.e();
                    ny0Var.l(0, sy9Var2.r);
                }
                if (sy9Var.J.u()) {
                    sy9Var.J.h(E, view, 0);
                    if (!sy9Var.J.u()) {
                        ny0Var.l(0, sy9Var2.r);
                    }
                    wh4 wh4Var = sy9Var.K;
                    int e1 = E.e1();
                    wh4Var.a = s67.B0(E.k);
                    wh4Var.b = e1;
                }
                return true;
            default:
                return ((c5a) obj).a1(i, view);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ((RtpSender) obj).lambda$dispose$8(j);
                break;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // nm0
    public final int e(wqb wqbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    public final void f(Canvas canvas) {
        vt9 vt9Var = (vt9) this.b;
        Paint paint = vt9Var.K;
        RectF rectF = vt9Var.d;
        vt9Var.d(canvas);
        wt9 wt9Var = vt9Var.P;
        FrameLayout frameLayout = wt9Var.h;
        TextureView textureView = wt9Var.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float L = (1.0f - wt9Var.U) * hm.L(12.0f);
        rectF.set(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight());
        canvas.clipRect(rectF);
        paint.setColor(-16777216);
        canvas.drawRoundRect(rectF, L, L, paint);
        if (textureView.isAvailable() && textureView.isAttachedToWindow()) {
            canvas.translate(textureView.getLeft(), textureView.getTop());
            canvas.concat(textureView.getMatrix());
            textureView.draw(canvas);
        }
        canvas.restore();
    }

    @Override // j1a
    public final void g(float f) {
        s67 s67Var = ((um9) this.b).X;
        if (s67Var == null) {
            return;
        }
        s67Var.b0 = f;
        MediaController.z().k0(s67Var, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0125  */
    @Override // j99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(float f, float f2, int i, View view) {
        long j;
        l5a l5aVar = (l5a) this.b;
        LinkedHashMap linkedHashMap = l5aVar.g2;
        k5a k5aVar = l5aVar.T1;
        HashSet hashSet = l5aVar.Z1;
        if (view instanceof tnb) {
            linkedHashMap.clear();
            l5aVar.e1(true);
        } else if (view instanceof w5a) {
            w5a w5aVar = (w5a) view;
            TLRPC.User user = w5aVar.getUser();
            TLRPC.Chat chat = w5aVar.getChat();
            long j2 = user != null ? user.id : -chat.id;
            if (hashSet.contains(Long.valueOf(j2))) {
                hashSet.remove(Long.valueOf(j2));
            } else {
                hashSet.add(Long.valueOf(j2));
                Long valueOf = Long.valueOf(j2);
                if (user == null) {
                    user = chat;
                }
                linkedHashMap.put(valueOf, user);
            }
            if ((hashSet.size() == 11 && l5aVar.m2 == 1) || (hashSet.size() == oo0.g() + 1 && l5aVar.m2 == 2)) {
                hashSet.remove(Long.valueOf(j2));
                l5aVar.g1();
                return;
            }
            k5aVar.b(true, hashSet, new g5a(l5aVar, (byte) 1), null);
            l5aVar.j1(true, false);
            if (chat == null || de2.t0(chat) || !hashSet.contains(Long.valueOf(j2))) {
                j = 1;
                if (chat != null) {
                    l5aVar.Z0();
                }
            } else {
                Context context = l5aVar.r1.getContext();
                wqb wqbVar = l5aVar.J0;
                j = 1;
                ju juVar = new ju((Object) l5aVar, j2, (byte) 29);
                g5a g5aVar = new g5a(l5aVar, (byte) 2);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
                boolean V = de2.V(chat);
                String M0 = nd6.M0(V ? 2131753358 : 2131753356, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(V ? 2131753357 : 2131753355, null);
                alertDialog$Builder.j(nd6.M0(2131754479, "Add"), new o(atomicBoolean, g5aVar, (byte) 19));
                alertDialog$Builder.g(nd6.M0(2131752538, "Cancel"), new ou9((byte) 22));
                alertDialog$Builder.i(new hg(atomicBoolean, juVar, (byte) 4));
                alertDialog$Builder.o();
            }
            if (view instanceof n5a) {
                return;
            }
            long hashCode = ((n5a) view).getCountry().default_name.hashCode();
            if (hashSet.contains(Long.valueOf(hashCode))) {
                hashSet.remove(Long.valueOf(hashCode));
            } else {
                hashSet.add(Long.valueOf(hashCode));
            }
            if (hashSet.size() == oo0.i() + j && l5aVar.m2 == 3) {
                hashSet.remove(Long.valueOf(hashCode));
                l5aVar.g1();
                return;
            }
            k5aVar.b(true, hashSet, new g5a(l5aVar, (byte) 3), l5aVar.f2);
            if (TextUtils.isEmpty(l5aVar.i2)) {
                l5aVar.j1(true, false);
                return;
            }
            l5aVar.i2 = null;
            k5aVar.setText("");
            l5aVar.j1(false, false);
            l5aVar.j1(true, true);
            return;
        }
        j = 1;
        if (view instanceof n5a) {
        }
    }

    @Override // h9b
    public final void j(boolean z) {
        q6a q6aVar = (q6a) this.b;
        if (q6aVar != null) {
            q6aVar.c();
        }
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((u99) obj3).Q0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                break;
            case 1:
            default:
                View view = (View) obj2;
                if (((hl9[]) obj3)[0] != null && (view instanceof cp9)) {
                    ((cp9) view).A();
                    break;
                }
                break;
            case 2:
                ge9 ge9Var = (ge9) obj3;
                ebc ebcVar = (ebc) obj;
                he9 he9Var = ge9Var.w;
                if (ebcVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = ge9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption == null) {
                        TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = ge9Var.c;
                        if (tL_reportResultChooseOption == null) {
                            TLRPC.TL_reportResultAddComment tL_reportResultAddComment = ge9Var.d;
                            if (tL_reportResultAddComment == null) {
                                CharSequence charSequence = ebcVar.m;
                                int i = he9.v1;
                                he9Var.L0(charSequence, null, null);
                                break;
                            } else {
                                byte[] bArr = tL_reportResultAddComment.option;
                                if (bArr != null) {
                                    int i2 = he9.v1;
                                    he9Var.L0(null, bArr, null);
                                    break;
                                }
                            }
                        } else {
                            TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(ebcVar.d);
                            if (tL_messageReportOption != null) {
                                String str = tL_messageReportOption.text;
                                byte[] bArr2 = tL_messageReportOption.option;
                                int i3 = he9.v1;
                                he9Var.L0(str, bArr2, null);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(ebcVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str2 = tL_sponsoredMessageReportOption.text;
                            byte[] bArr3 = tL_sponsoredMessageReportOption.option;
                            int i4 = he9.v1;
                            he9Var.L0(str2, bArr3, null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // ld9
    public final void o(long j, n08 n08Var) {
        tyd.a(j, n08Var, ((h2a) this.b).c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (ye7.t1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // vk3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q(bl3 bl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u2c u2cVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                tl9 tl9Var = (tl9) obj;
                if (arrayList.isEmpty() || ((mh7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                tl9Var.run(((mh7) arrayList.get(0)).a);
                bl3Var.finishFragment();
                return true;
            default:
                hk3 hk3Var = (hk3) obj;
                int i3 = hk3Var.K0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = hk3Var.C0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((s67) hashMap.get((wh4) it.next()));
                }
                hashMap.clear();
                hk3Var.S(false);
                if (arrayList.size() > 1 || ((mh7) arrayList.get(0)).a == aec.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((mh7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            jaa.B(k5.a(i3).a).q0(haa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        jaa.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    bl3Var.finishFragment();
                } else {
                    long j3 = ((mh7) arrayList.get(0)).a;
                    Bundle l = ht2.l("scrollToTopOnResume", true);
                    if (!fh3.B(j3)) {
                        if (fh3.D(j3)) {
                            l.putLong("user_id", j3);
                        } else {
                            l.putLong("chat_id", -j3);
                        }
                        break;
                    } else {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    }
                    zv1 zv1Var = new zv1(l);
                    bl3Var.presentFragment(zv1Var, true);
                    zv1Var.dc(arrayList2);
                }
                return true;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                break;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                break;
        }
    }

    @Override // vk3
    public final boolean s(bl3 bl3Var) {
        byte b = this.a;
        return false;
    }

    @Override // j99
    public final boolean u(View view) {
        return false;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        ((pd7) this.b).run();
    }

    @Override // jp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        zt9 zt9Var = (zt9) this.b;
        if (!z || z2) {
            return;
        }
        zt9Var.a();
    }

    public /* synthetic */ y89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // j1a
    public final void i(float f) {
    }

    @Override // jp5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // jp5
    public final void G(int i, Drawable drawable) {
    }

    @Override // j99
    public final void r(View view, float f, float f2) {
    }
}
